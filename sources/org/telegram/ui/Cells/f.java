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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class f extends u99 implements kp7 {
    public static final byte[] q3 = new byte[1024];
    public boolean f3;
    public final zs g3;
    public final HashMap h3;
    public final HashMap i3;
    public arb j3;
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
            asb.h(brb.h5, null, this);
        } else {
            asb.h(brb.d6, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        zs zsVar = new zs((byte) 18);
        this.g3 = zsVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        zsVar.i1(0);
        setLayoutManager(zsVar);
        e eVar2 = new e(this, context);
        this.k3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new i99() { // from class: org.telegram.ui.Cells.a
            @Override // i99
            public final void d(int i2, View view) {
                arb arbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.D1(arbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.y0(left - hm.L(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.y0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new k99() { // from class: org.telegram.ui.Cells.b
            @Override // k99
            public final boolean d(int i2, View view) {
                f.this.E1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void B1(arb arbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == arbVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.V = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void C1(int i) {
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            arb B0 = this.n3 == 1 ? brb.J : brb.B0();
            this.j3 = B0;
            ArrayList arrayList = this.m3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf >= 0 || (indexOf = this.l3.indexOf(this.j3) + arrayList.size()) >= 0) {
                this.g3.g1(indexOf, (i - hm.L(76.0f)) / 2);
            }
        }
    }

    public final void D1(arb arbVar, View view) {
        TLRPC.TL_theme tL_theme = arbVar.G;
        if (tL_theme != null) {
            if (!arbVar.V) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.p3;
                if (eVar != null) {
                    eVar.presentFragment(new aub(arbVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.n3 == 1 || arbVar.o()) ? "lastDarkTheme" : "lastDayTheme", arbVar.k());
        edit.commit();
        if (this.n3 == 1) {
            if (arbVar == brb.J) {
                return;
            }
            boolean z = brb.I == brb.J;
            brb.J = arbVar;
            if (z) {
                brb.l(true);
            }
        } else if (arbVar == brb.B0()) {
            return;
        } else {
            brb.I1(arbVar, false, -1, view);
        }
        F1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.b0.n3 == 1 ? brb.J : brb.B0()), true);
            }
        }
        j04.q(arbVar, arbVar.Z);
        if (this.n3 != 1) {
            brb.K1(this.p3);
        }
    }

    public abstract void F1();

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != op7.Y1) {
            if (i == op7.Z1) {
                this.h3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        File file = (File) objArr[1];
        arb arbVar = (arb) this.h3.get(str);
        if (arbVar != null) {
            this.h3.remove(str);
            if (this.i3.remove(arbVar) != null) {
                Utilities.e.c(new kza(this, arbVar, file, (byte) 23));
            } else {
                B1(arbVar);
            }
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            op7.f(i).b(this, op7.Y1);
            op7.f(i).b(this, op7.Z1);
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            op7.f(i).n(this, op7.Y1);
            op7.f(i).n(this, op7.Z1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3) {
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(20.0f) : 0), getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        j1();
    }

    public void setDrawDivider(boolean z) {
        this.f3 = z;
    }

    public void E1(arb arbVar) {
    }
}
