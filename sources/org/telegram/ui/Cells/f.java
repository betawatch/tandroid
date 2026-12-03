package org.telegram.ui.Cells;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class f extends mc9 implements as7 {
    public static final byte[] q3 = new byte[1024];
    public boolean f3;
    public final ms g3;
    public final HashMap h3;
    public final HashMap i3;
    public vtb j3;
    public final e k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final byte n3;
    public int o3;
    public final org.telegram.ui.ActionBar.e p3;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, org.telegram.ui.ActionBar.e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, null);
        this.h3 = new HashMap();
        this.i3 = new HashMap();
        this.l3 = arrayList2;
        this.m3 = arrayList;
        this.n3 = i;
        this.p3 = eVar;
        if (i == 2) {
            uub.h(wtb.h5, null, this);
        } else {
            uub.h(wtb.d6, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        ms msVar = new ms((byte) 18);
        this.g3 = msVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        msVar.i1(0);
        setLayoutManager(msVar);
        e eVar2 = new e(this, context);
        this.k3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new ac9() { // from class: org.telegram.ui.Cells.a
            @Override // ac9
            public final void c(int i2, View view) {
                vtb vtbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.I1(vtbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.A0(left - pl.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.A0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new cc9() { // from class: org.telegram.ui.Cells.b
            @Override // cc9
            public final boolean c(int i2, View view) {
                f.this.J1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void G1(vtb vtbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == vtbVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.V = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void H1(int i) {
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            vtb B0 = this.n3 == 1 ? wtb.J : wtb.B0();
            this.j3 = B0;
            ArrayList arrayList = this.m3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf >= 0 || (indexOf = this.l3.indexOf(this.j3) + arrayList.size()) >= 0) {
                this.g3.g1(indexOf, (i - pl.M(76.0f)) / 2);
            }
        }
    }

    public final void I1(vtb vtbVar, View view) {
        TLRPC.TL_theme tL_theme = vtbVar.G;
        if (tL_theme != null) {
            if (!vtbVar.V) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.p3;
                if (eVar != null) {
                    eVar.presentFragment(new uwb(vtbVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.n3 == 1 || vtbVar.o()) ? "lastDarkTheme" : "lastDayTheme", vtbVar.k());
        edit.commit();
        if (this.n3 == 1) {
            if (vtbVar == wtb.J) {
                return;
            }
            boolean z = wtb.I == wtb.J;
            wtb.J = vtbVar;
            if (z) {
                wtb.l(true);
            }
        } else if (vtbVar == wtb.B0()) {
            return;
        } else {
            wtb.I1(vtbVar, false, -1, view);
        }
        K1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.b0.n3 == 1 ? wtb.J : wtb.B0()), true);
            }
        }
        i14.q(vtbVar, vtbVar.Z);
        if (this.n3 != 1) {
            wtb.K1(this.p3);
        }
    }

    public abstract void K1();

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.Y1) {
            if (i == es7.Z1) {
                this.h3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        File file = (File) objArr[1];
        vtb vtbVar = (vtb) this.h3.get(str);
        if (vtbVar != null) {
            this.h3.remove(str);
            if (this.i3.remove(vtbVar) != null) {
                Utilities.e.b(new jya((Object) this, (Object) vtbVar, (Object) file, (byte) 29));
            } else {
                G1(vtbVar);
            }
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            es7.f(i).b(this, es7.Y1);
            es7.f(i).b(this, es7.Z1);
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            es7.f(i).n(this, es7.Y1);
            es7.f(i).n(this, es7.Z1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3) {
            canvas.drawLine(qf6.a0 ? 0.0f : pl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(20.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        m1();
    }

    public void setDrawDivider(boolean z) {
        this.f3 = z;
    }

    public void J1(vtb vtbVar) {
    }
}
