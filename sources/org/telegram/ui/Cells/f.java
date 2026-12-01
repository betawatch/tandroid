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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class f extends tb9 implements jr7 {
    public static final byte[] q3 = new byte[1024];
    public boolean f3;
    public final yr g3;
    public final HashMap h3;
    public final HashMap i3;
    public btb j3;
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
            aub.h(ctb.h5, null, this);
        } else {
            aub.h(ctb.d6, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        yr yrVar = new yr((byte) 18);
        this.g3 = yrVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        yrVar.i1(0);
        setLayoutManager(yrVar);
        e eVar2 = new e(this, context);
        this.k3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new hb9() { // from class: org.telegram.ui.Cells.a
            @Override // hb9
            public final void c(int i2, View view) {
                btb btbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.H1(btbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.A0(left - gl.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.A0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new jb9() { // from class: org.telegram.ui.Cells.b
            @Override // jb9
            public final boolean c(int i2, View view) {
                f.this.I1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void F1(btb btbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == btbVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.V = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void G1(int i) {
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            btb B0 = this.n3 == 1 ? ctb.J : ctb.B0();
            this.j3 = B0;
            ArrayList arrayList = this.m3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf >= 0 || (indexOf = this.l3.indexOf(this.j3) + arrayList.size()) >= 0) {
                this.g3.g1(indexOf, (i - gl.M(76.0f)) / 2);
            }
        }
    }

    public final void H1(btb btbVar, View view) {
        TLRPC.TL_theme tL_theme = btbVar.G;
        if (tL_theme != null) {
            if (!btbVar.V) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.p3;
                if (eVar != null) {
                    eVar.presentFragment(new awb(btbVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.n3 == 1 || btbVar.o()) ? "lastDarkTheme" : "lastDayTheme", btbVar.k());
        edit.commit();
        if (this.n3 == 1) {
            if (btbVar == ctb.J) {
                return;
            }
            boolean z = ctb.I == ctb.J;
            ctb.J = btbVar;
            if (z) {
                ctb.l(true);
            }
        } else if (btbVar == ctb.B0()) {
            return;
        } else {
            ctb.I1(btbVar, false, -1, view);
        }
        J1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.b0.n3 == 1 ? ctb.J : ctb.B0()), true);
            }
        }
        n04.q(btbVar, btbVar.Z);
        if (this.n3 != 1) {
            ctb.K1(this.p3);
        }
    }

    public abstract void J1();

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != nr7.Y1) {
            if (i == nr7.Z1) {
                this.h3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        File file = (File) objArr[1];
        btb btbVar = (btb) this.h3.get(str);
        if (btbVar != null) {
            this.h3.remove(str);
            if (this.i3.remove(btbVar) != null) {
                Utilities.e.c(new pxa((Object) this, (Object) btbVar, (Object) file, (byte) 28));
            } else {
                F1(btbVar);
            }
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            nr7.f(i).b(this, nr7.Y1);
            nr7.f(i).b(this, nr7.Z1);
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            nr7.f(i).n(this, nr7.Y1);
            nr7.f(i).n(this, nr7.Z1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3) {
            canvas.drawLine(ve6.a0 ? 0.0f : gl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(20.0f) : 0), getMeasuredHeight() - 1, ctb.j0);
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        l1();
    }

    public void setDrawDivider(boolean z) {
        this.f3 = z;
    }

    public void I1(btb btbVar) {
    }
}
