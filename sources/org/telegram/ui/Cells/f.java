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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class f extends bi9 implements tw7 {
    public static final byte[] q3 = new byte[1024];
    public boolean f3;
    public final ys g3;
    public final HashMap h3;
    public final HashMap i3;
    public o0c j3;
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
            r1c.h(p0c.b5, null, this);
        } else {
            r1c.h(p0c.X5, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        ys ysVar = new ys((byte) 18);
        this.g3 = ysVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        ysVar.i1(0);
        setLayoutManager(ysVar);
        e eVar2 = new e(this, context);
        this.k3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new ph9() { // from class: org.telegram.ui.Cells.a
            @Override // ph9
            public final void e(int i2, View view) {
                o0c o0cVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.J1(o0cVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.C0(left - bm.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.C0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new rh9() { // from class: org.telegram.ui.Cells.b
            @Override // rh9
            public final boolean e(int i2, View view) {
                f.this.K1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void H1(o0c o0cVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == o0cVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.V = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void I1(int i) {
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            o0c B0 = this.n3 == 1 ? p0c.J : p0c.B0();
            this.j3 = B0;
            ArrayList arrayList = this.m3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf >= 0 || (indexOf = this.l3.indexOf(this.j3) + arrayList.size()) >= 0) {
                this.g3.g1(indexOf, (i - bm.M(76.0f)) / 2);
            }
        }
    }

    public final void J1(o0c o0cVar, View view) {
        TLRPC.TL_theme tL_theme = o0cVar.G;
        if (tL_theme != null) {
            if (!o0cVar.V) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.p3;
                if (eVar != null) {
                    eVar.presentFragment(new t3c(o0cVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.n3 == 1 || o0cVar.o()) ? "lastDarkTheme" : "lastDayTheme", o0cVar.k());
        edit.commit();
        if (this.n3 == 1) {
            if (o0cVar == p0c.J) {
                return;
            }
            boolean z = p0c.I == p0c.J;
            p0c.J = o0cVar;
            if (z) {
                p0c.l(true);
            }
        } else if (o0cVar == p0c.B0()) {
            return;
        } else {
            p0c.J1(o0cVar, false, -1, view);
        }
        L1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.b0.n3 == 1 ? p0c.J : p0c.B0()), true);
            }
        }
        e24.q(o0cVar, o0cVar.Z);
        if (this.n3 != 1) {
            p0c.L1(this.p3);
        }
    }

    public abstract void L1();

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != xw7.a2) {
            if (i == xw7.b2) {
                this.h3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        File file = (File) objArr[1];
        o0c o0cVar = (o0c) this.h3.get(str);
        if (o0cVar != null) {
            this.h3.remove(str);
            if (this.i3.remove(o0cVar) != null) {
                Utilities.e.b(new djb(this, o0cVar, file, (byte) 12));
            } else {
                H1(o0cVar);
            }
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            xw7.f(i).b(this, xw7.a2);
            xw7.f(i).b(this, xw7.b2);
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            xw7.f(i).n(this, xw7.a2);
            xw7.f(i).n(this, xw7.b2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3) {
            canvas.drawLine(wi6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, p0c.h0);
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
        this.f3 = z;
    }

    public void K1(o0c o0cVar) {
    }
}
