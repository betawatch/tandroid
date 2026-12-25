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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class f extends un9 implements r28 {
    public static final byte[] t3 = new byte[1024];
    public boolean i3;
    public final au j3;
    public final HashMap k3;
    public final HashMap l3;
    public c7c m3;
    public final e n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public final byte q3;
    public int r3;
    public final org.telegram.ui.ActionBar.e s3;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, org.telegram.ui.ActionBar.e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, null);
        this.k3 = new HashMap();
        this.l3 = new HashMap();
        this.o3 = arrayList2;
        this.p3 = arrayList;
        this.q3 = i;
        this.s3 = eVar;
        if (i == 2) {
            f8c.h(d7c.b5, null, this);
        } else {
            f8c.h(d7c.X5, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        au auVar = new au((byte) 18);
        this.j3 = auVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        auVar.i1(0);
        setLayoutManager(auVar);
        e eVar2 = new e(this, context);
        this.n3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new in9() { // from class: org.telegram.ui.Cells.a
            @Override // in9
            public final void d(int i2, View view) {
                c7c c7cVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.K1(c7cVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.C0(left - cn.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.C0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new kn9() { // from class: org.telegram.ui.Cells.b
            @Override // kn9
            public final boolean d(int i2, View view) {
                f.this.L1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void I1(c7c c7cVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == c7cVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.Y = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void J1(int i) {
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            c7c B0 = this.q3 == 1 ? d7c.J : d7c.B0();
            this.m3 = B0;
            ArrayList arrayList = this.p3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf >= 0 || (indexOf = this.o3.indexOf(this.m3) + arrayList.size()) >= 0) {
                this.j3.g1(indexOf, (i - cn.M(76.0f)) / 2);
            }
        }
    }

    public final void K1(c7c c7cVar, View view) {
        TLRPC.TL_theme tL_theme = c7cVar.J;
        if (tL_theme != null) {
            if (!c7cVar.Y) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.s3;
                if (eVar != null) {
                    eVar.presentFragment(new hac(c7cVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.q3 == 1 || c7cVar.o()) ? "lastDarkTheme" : "lastDayTheme", c7cVar.k());
        edit.commit();
        if (this.q3 == 1) {
            if (c7cVar == d7c.J) {
                return;
            }
            boolean z = d7c.I == d7c.J;
            d7c.J = c7cVar;
            if (z) {
                d7c.l(true);
            }
        } else if (c7cVar == d7c.B0()) {
            return;
        } else {
            d7c.K1(c7cVar, false, -1, view);
        }
        M1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.e0.q3 == 1 ? d7c.J : d7c.B0()), true);
            }
        }
        f64.r(c7cVar, c7cVar.c0);
        if (this.q3 != 1) {
            d7c.M1(this.s3);
        }
    }

    public abstract void M1();

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.a2) {
            if (i == v28.b2) {
                this.k3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        File file = (File) objArr[1];
        c7c c7cVar = (c7c) this.k3.get(str);
        if (c7cVar != null) {
            this.k3.remove(str);
            if (this.l3.remove(c7cVar) != null) {
                Utilities.e.b(new gob(this, c7cVar, file, (byte) 13));
            } else {
                I1(c7cVar);
            }
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            v28.f(i).b(this, v28.a2);
            v28.f(i).b(this, v28.b2);
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            v28.f(i).n(this, v28.a2);
            v28.f(i).n(this, v28.b2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.i3) {
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(20.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        n1();
    }

    public void setDrawDivider(boolean z) {
        this.i3 = z;
    }

    public void L1(c7c c7cVar) {
    }
}
