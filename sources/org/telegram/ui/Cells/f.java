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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class f extends ye9 implements nu7 {
    public static final byte[] r3 = new byte[1024];
    public boolean g3;
    public final xs h3;
    public final HashMap i3;
    public final HashMap j3;
    public iwb k3;
    public final e l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final byte o3;
    public int p3;
    public final org.telegram.ui.ActionBar.e q3;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, org.telegram.ui.ActionBar.e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, null);
        this.i3 = new HashMap();
        this.j3 = new HashMap();
        this.m3 = arrayList2;
        this.n3 = arrayList;
        this.o3 = i;
        this.q3 = eVar;
        if (i == 2) {
            hxb.h(jwb.h5, null, this);
        } else {
            hxb.h(jwb.d6, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        xs xsVar = new xs((byte) 18);
        this.h3 = xsVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        xsVar.i1(0);
        setLayoutManager(xsVar);
        e eVar2 = new e(this, context);
        this.l3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new me9() { // from class: org.telegram.ui.Cells.a
            @Override // me9
            public final void d(int i2, View view) {
                iwb iwbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.I1(iwbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.A0(left - am.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.A0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new oe9() { // from class: org.telegram.ui.Cells.b
            @Override // oe9
            public final boolean d(int i2, View view) {
                f.this.J1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void G1(iwb iwbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == iwbVar && themesHorizontalListCell$InnerThemeView.c()) {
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
            iwb C0 = this.o3 == 1 ? jwb.J : jwb.C0();
            this.k3 = C0;
            ArrayList arrayList = this.n3;
            int indexOf = arrayList.indexOf(C0);
            if (indexOf >= 0 || (indexOf = this.m3.indexOf(this.k3) + arrayList.size()) >= 0) {
                this.h3.g1(indexOf, (i - am.M(76.0f)) / 2);
            }
        }
    }

    public final void I1(iwb iwbVar, View view) {
        TLRPC.TL_theme tL_theme = iwbVar.G;
        if (tL_theme != null) {
            if (!iwbVar.V) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.q3;
                if (eVar != null) {
                    eVar.presentFragment(new hzb(iwbVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.o3 == 1 || iwbVar.o()) ? "lastDarkTheme" : "lastDayTheme", iwbVar.k());
        edit.commit();
        if (this.o3 == 1) {
            if (iwbVar == jwb.J) {
                return;
            }
            boolean z = jwb.I == jwb.J;
            jwb.J = iwbVar;
            if (z) {
                jwb.l(true);
            }
        } else if (iwbVar == jwb.C0()) {
            return;
        } else {
            jwb.K1(iwbVar, false, -1, view);
        }
        K1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.b0.o3 == 1 ? jwb.J : jwb.C0()), true);
            }
        }
        p14.q(iwbVar, iwbVar.Z);
        if (this.o3 != 1) {
            jwb.M1(this.q3);
        }
    }

    public abstract void K1();

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ru7.a2) {
            if (i == ru7.b2) {
                this.i3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        File file = (File) objArr[1];
        iwb iwbVar = (iwb) this.i3.get(str);
        if (iwbVar != null) {
            this.i3.remove(str);
            if (this.j3.remove(iwbVar) != null) {
                Utilities.e.b(new ezb(this, iwbVar, file, (byte) 2));
            } else {
                G1(iwbVar);
            }
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            ru7.f(i).b(this, ru7.a2);
            ru7.f(i).b(this, ru7.b2);
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            ru7.f(i).n(this, ru7.a2);
            ru7.f(i).n(this, ru7.b2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.g3) {
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(20.0f) : 0), getMeasuredHeight() - 1, jwb.j0);
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
        this.g3 = z;
    }

    public void J1(iwb iwbVar) {
    }
}
