// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Display;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.PopupMenu;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ol4 extends ActionMode {
    public final Context a;
    public final ActionMode.Callback2 b;
    public final Menu c;
    public final Rect d;
    public final Rect e;
    public final Rect f;
    public final int[] g;
    public final int[] h;
    public final int[] i;
    public final Rect j;
    public final Rect k;
    public final Rect l;
    public final View m;
    public final Point n;
    public final int o;
    public final ml4 p = new ml4(this, (byte) 0);
    public final ml4 q = new ml4(this, (byte) 1);
    public final ym4 r;
    public final nl4 s;

    public ol4(Context context, ActionMode.Callback2 callback2, View view, ym4 ym4Var) {
        this.a = context;
        this.b = callback2;
        PopupMenu popupMenu = new PopupMenu(context, null);
        Menu menu = popupMenu.getMenu();
        this.c = menu;
        setType(1);
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: kl4
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                ol4 ol4Var = ol4.this;
                return ol4Var.b.onActionItemClicked(ol4Var, menuItem);
            }
        });
        this.d = new Rect();
        this.e = new Rect();
        this.f = new Rect();
        int[] iArr = new int[2];
        this.g = iArr;
        this.h = new int[2];
        this.i = new int[2];
        this.j = new Rect();
        this.k = new Rect();
        this.l = new Rect();
        this.m = view;
        view.getLocationOnScreen(iArr);
        this.o = pm.M(20.0f);
        this.n = new Point();
        ym4Var.e = menu;
        ym4Var.g = new MenuItem.OnMenuItemClickListener() { // from class: ll4
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                ol4 ol4Var = ol4.this;
                return ol4Var.b.onActionItemClicked(ol4Var, menuItem);
            }
        };
        this.r = ym4Var;
        nl4 nl4Var = new nl4(ym4Var);
        this.s = nl4Var;
        nl4Var.b = false;
        nl4Var.c = false;
        nl4Var.d = false;
        nl4Var.e = true;
        nl4Var.f = true;
    }

    public static boolean a(Rect rect, Rect rect2) {
        return rect.left <= rect2.right && rect2.left <= rect.right && rect.top <= rect2.bottom && rect2.top <= rect.bottom;
    }

    public final void b() {
        Rect rect = this.d;
        Rect rect2 = this.e;
        rect2.set(rect);
        View view = this.m;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            parent.getChildVisibleRect(view, rect2, null);
            int[] iArr = this.i;
            rect2.offset(iArr[0], iArr[1]);
        } else {
            int[] iArr2 = this.g;
            rect2.offset(iArr2[0], iArr2[1]);
        }
        Display defaultDisplay = ((WindowManager) this.a.getSystemService(WindowManager.class)).getDefaultDisplay();
        Point point = this.n;
        defaultDisplay.getRealSize(point);
        int i = point.x;
        int i2 = point.y;
        Rect rect3 = this.l;
        rect3.set(0, 0, i, i2);
        boolean a = a(rect2, rect3);
        nl4 nl4Var = this.s;
        Rect rect4 = this.f;
        if (a) {
            Rect rect5 = this.j;
            if (a(rect2, rect5)) {
                nl4Var.d = false;
                rect2.set(Math.max(rect2.left, rect5.left), Math.max(rect2.top, rect5.top), Math.min(rect2.right, rect5.right), Math.min(rect2.bottom, rect5.bottom + this.o));
                if (!rect2.equals(rect4)) {
                    Runnable runnable = this.p;
                    view.removeCallbacks(runnable);
                    nl4Var.getClass();
                    if (System.currentTimeMillis() - nl4Var.g > 500) {
                        nl4Var.c = true;
                    }
                    view.postDelayed(runnable, 50L);
                    ym4 ym4Var = this.r;
                    ym4Var.c.set(rect2);
                    if (ym4Var.b.e()) {
                        ym4Var.c();
                    }
                }
                nl4Var.a();
                rect4.set(rect2);
            }
        }
        nl4Var.d = true;
        rect2.setEmpty();
        nl4Var.a();
        rect4.set(rect2);
    }

    public final void c() {
        View view = this.m;
        int[] iArr = this.g;
        view.getLocationOnScreen(iArr);
        View rootView = view.getRootView();
        int[] iArr2 = this.i;
        rootView.getLocationOnScreen(iArr2);
        Rect rect = this.j;
        view.getGlobalVisibleRect(rect);
        rect.offset(iArr2[0], iArr2[1]);
        int[] iArr3 = this.h;
        boolean equals = Arrays.equals(iArr, iArr3);
        Rect rect2 = this.k;
        if (equals && rect.equals(rect2)) {
            return;
        }
        b();
        iArr3[0] = iArr[0];
        iArr3[1] = iArr[1];
        rect2.set(rect);
    }

    @Override // android.view.ActionMode
    public final void finish() {
        ym4 ym4Var = this.r;
        ym4Var.a.removeOnLayoutChangeListener(ym4Var.l);
        wm4 wm4Var = ym4Var.b;
        if (!wm4Var.F) {
            wm4Var.G = false;
            wm4Var.F = true;
            wm4Var.x.cancel();
            wm4Var.w.start();
            wm4Var.D.setEmpty();
        }
        nl4 nl4Var = this.s;
        nl4Var.f = false;
        ym4 ym4Var2 = nl4Var.a;
        ym4Var2.a.removeOnLayoutChangeListener(ym4Var2.l);
        wm4 wm4Var2 = ym4Var2.b;
        if (!wm4Var2.F) {
            wm4Var2.G = false;
            wm4Var2.F = true;
            wm4Var2.x.cancel();
            wm4Var2.w.start();
            wm4Var2.D.setEmpty();
        }
        ml4 ml4Var = this.p;
        View view = this.m;
        view.removeCallbacks(ml4Var);
        view.removeCallbacks(this.q);
        this.b.onDestroyActionMode(this);
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return null;
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return this.c;
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return new MenuInflater(this.a);
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return null;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return null;
    }

    @Override // android.view.ActionMode
    public final void hide(long j) {
        if (j == -1) {
            j = ViewConfiguration.getDefaultActionModeHideDuration();
        }
        long min = Math.min(3000L, j);
        View view = this.m;
        ml4 ml4Var = this.q;
        view.removeCallbacks(ml4Var);
        if (min <= 0) {
            ml4Var.run();
            return;
        }
        nl4 nl4Var = this.s;
        nl4Var.b = true;
        nl4Var.a();
        view.postDelayed(ml4Var, min);
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.b.onPrepareActionMode(this, this.c);
        invalidateContentRect();
    }

    @Override // android.view.ActionMode
    public final void invalidateContentRect() {
        ActionMode.Callback2 callback2 = this.b;
        View view = this.m;
        Rect rect = this.d;
        callback2.onGetContentRect(this, view, rect);
        if (rect.left == 0 && rect.right == 0) {
            rect.left = 1;
            rect.right = 1;
        }
        b();
    }

    @Override // android.view.ActionMode
    public final void onWindowFocusChanged(boolean z) {
        nl4 nl4Var = this.s;
        nl4Var.e = z;
        nl4Var.a();
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i) {
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i) {
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
    }
}
