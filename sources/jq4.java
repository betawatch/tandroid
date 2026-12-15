// default package

import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Property;
import android.util.Size;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jq4 {
    public static final vp4 p = new vp4();
    public static final List q;
    public static final List r;
    public final View a;
    public final hq4 b;
    public Menu e;
    public final int i;
    public Runnable j;
    public gh0 k;
    public final cyb n;
    public final tm0 o;
    public final Rect c = new Rect();
    public final Rect d = new Rect();
    public ArrayList f = new ArrayList();
    public MenuItem.OnMenuItemClickListener g = p;
    public boolean h = true;
    public final wp4 l = new wp4(this);
    public final v23 m = new v23((byte) 18);

    static {
        Integer valueOf = Integer.valueOf(R.id.menu_regular);
        Integer valueOf2 = Integer.valueOf(R.id.menu_bold);
        Integer valueOf3 = Integer.valueOf(R.id.menu_italic);
        Integer valueOf4 = Integer.valueOf(R.id.menu_strike);
        Integer valueOf5 = Integer.valueOf(R.id.menu_mono);
        Integer valueOf6 = Integer.valueOf(R.id.menu_underline);
        Integer valueOf7 = Integer.valueOf(R.id.menu_spoiler);
        Integer valueOf8 = Integer.valueOf(R.id.menu_link);
        Integer valueOf9 = Integer.valueOf(R.id.menu_quote);
        q = Arrays.asList(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, valueOf6, valueOf7, valueOf8, valueOf9, Integer.valueOf(R.id.menu_date));
        r = Arrays.asList(valueOf2, valueOf3, valueOf4, valueOf8, valueOf5, valueOf6, valueOf7, valueOf9);
    }

    public jq4(Context context, View view, int i, cyb cybVar, tm0 tm0Var) {
        this.a = view;
        this.i = i;
        this.o = tm0Var;
        this.n = cybVar;
        this.b = new hq4(this, context, view);
    }

    public static AnimatorSet a(RelativeLayout relativeLayout, int i, AnimatorListenerAdapter animatorListenerAdapter) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(relativeLayout, (Property<RelativeLayout, Float>) View.ALPHA, 1.0f, 0.0f).setDuration(100L));
        animatorSet.setStartDelay(i);
        animatorSet.addListener(animatorListenerAdapter);
        return animatorSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(View view, MenuItem menuItem, boolean z) {
        boolean z2;
        ViewGroup viewGroup = (ViewGroup) view;
        TextView textView = (TextView) viewGroup.getChildAt(0);
        textView.setEllipsize(null);
        if (TextUtils.isEmpty(menuItem.getTitle())) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(menuItem.getTitle());
        }
        textView.setPaddingRelative(0, 0, 0, 0);
        if (z) {
            if (r.contains(Integer.valueOf(menuItem.getItemId()))) {
                z2 = true;
                viewGroup.getChildAt(2).setVisibility(z2 ? 0 : 8);
            }
        }
        z2 = false;
        viewGroup.getChildAt(2).setVisibility(z2 ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LinearLayout b(Context context, MenuItem menuItem, boolean z, boolean z2, boolean z3) {
        int u0;
        int i;
        int i2;
        int i3;
        ImageView imageView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(bm.M(48.0f));
        linearLayout.setMinimumHeight(bm.M(z ? 42.0f : 48.0f));
        linearLayout.setPaddingRelative(bm.M(16.0f), 0, bm.M(16.0f), 0);
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setFocusable(false);
        textView.setImportantForAccessibility(2);
        textView.setFocusableInTouchMode(false);
        int i4 = gyb.c6;
        cyb cybVar = this.n;
        int u02 = gyb.u0(i4, cybVar);
        int i5 = this.i;
        if (i5 == 0) {
            i = gyb.d5;
            u0 = gyb.u0(i, cybVar);
            izb.X(textView, i, cybVar);
        } else {
            if (i5 == 2) {
                textView.setTextColor(-328966);
                i2 = -328966;
                u02 = 553648127;
                i = -1;
                if (!z2) {
                    i3 = 12;
                } else {
                    if (!z3) {
                        linearLayout.setBackground(gyb.c0(u02, 2, -1));
                        textView.setPaddingRelative(bm.M(11.0f), 0, 0, 0);
                        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, bm.M(z ? 42.0f : 48.0f)));
                        linearLayout.addView(new Space(context), new LinearLayout.LayoutParams(-1, 1, 1.0f));
                        ImageView k = jo4.k(context, R.drawable.msg_mini_lock3);
                        k.setScaleType(ImageView.ScaleType.CENTER);
                        if (i5 != 2) {
                            if (i < 0) {
                                i = gyb.A6;
                            }
                            ezb K = izb.K(0.4f, i);
                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                            int i6 = K.a;
                            float f = K.d;
                            int P = izb.P(i6, -1, 2, f, cybVar);
                            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
                            k.setColorFilter(porterDuffColorFilter);
                            imageView = k;
                            izb.N(imageView, 5, i6, -1, 2, f, cybVar, P, porterDuffColorFilter).h = mode;
                        } else {
                            imageView = k;
                            imageView.setColorFilter(new PorterDuffColorFilter(gyb.p1(0.4f, i2), PorterDuff.Mode.SRC_IN));
                        }
                        imageView.setVisibility(8);
                        linearLayout.addView(imageView, l3f.q(-2, -1, 0.0f, 0, 12, 0, 0, 0));
                        if (menuItem != null) {
                            e(linearLayout, menuItem, this.j != null);
                        }
                        return linearLayout;
                    }
                    i3 = 0;
                }
                int i7 = !z3 ? 12 : 0;
                linearLayout.setBackground(gyb.X(u02, i3, i7, i7, !z2 ? 12 : 0));
                textView.setPaddingRelative(bm.M(11.0f), 0, 0, 0);
                linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, bm.M(z ? 42.0f : 48.0f)));
                linearLayout.addView(new Space(context), new LinearLayout.LayoutParams(-1, 1, 1.0f));
                ImageView k2 = jo4.k(context, R.drawable.msg_mini_lock3);
                k2.setScaleType(ImageView.ScaleType.CENTER);
                if (i5 != 2) {
                }
                imageView.setVisibility(8);
                linearLayout.addView(imageView, l3f.q(-2, -1, 0.0f, 0, 12, 0, 0, 0));
                if (menuItem != null) {
                }
                return linearLayout;
            }
            if (i5 == 1) {
                i = gyb.A6;
                u0 = gyb.u0(i, cybVar);
                izb.X(textView, i, cybVar);
            } else {
                u0 = gyb.u0(gyb.A6, cybVar);
                i = -1;
            }
        }
        i2 = u0;
        if (!z2) {
        }
        if (!z3) {
        }
        linearLayout.setBackground(gyb.X(u02, i3, i7, i7, !z2 ? 12 : 0));
        textView.setPaddingRelative(bm.M(11.0f), 0, 0, 0);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, bm.M(z ? 42.0f : 48.0f)));
        linearLayout.addView(new Space(context), new LinearLayout.LayoutParams(-1, 1, 1.0f));
        ImageView k22 = jo4.k(context, R.drawable.msg_mini_lock3);
        k22.setScaleType(ImageView.ScaleType.CENTER);
        if (i5 != 2) {
        }
        imageView.setVisibility(8);
        linearLayout.addView(imageView, l3f.q(-2, -1, 0.0f, 0, 12, 0, 0, 0));
        if (menuItem != null) {
        }
        return linearLayout;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r26.h != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        List list;
        boolean z;
        int i;
        List list2;
        boolean z2;
        ArrayList d = d(this.e);
        Collections.sort(d, this.m);
        ArrayList arrayList = this.f;
        hq4 hq4Var = this.b;
        if (arrayList != null && d.size() == this.f.size()) {
            int size = d.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    MenuItem menuItem = (MenuItem) d.get(i2);
                    MenuItem menuItem2 = (MenuItem) this.f.get(i2);
                    if (menuItem.getItemId() != menuItem2.getItemId() || !TextUtils.equals(menuItem.getTitle(), menuItem2.getTitle()) || !Objects.equals(menuItem.getIcon(), menuItem2.getIcon()) || menuItem.getGroupId() != menuItem2.getGroupId()) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        boolean z3 = hq4Var.F;
        Rect rect = hq4Var.A;
        jq4 jq4Var = hq4Var.Q;
        boolean z4 = true;
        if (!z3) {
            hq4Var.G = false;
            hq4Var.F = true;
            hq4Var.x.cancel();
            hq4Var.w.start();
            hq4Var.D.setEmpty();
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.g;
        Size size2 = hq4Var.H;
        hq4Var.K = onMenuItemClickListener;
        hq4Var.b();
        hq4Var.I = null;
        hq4Var.J = null;
        hq4Var.N = false;
        hq4Var.n();
        uyb uybVar = hq4Var.g;
        uybVar.removeAllViews();
        uybVar.setPaddingRelative(0, 0, 0, 0);
        fq4 fq4Var = hq4Var.h;
        ArrayAdapter arrayAdapter = (ArrayAdapter) fq4Var.getAdapter();
        arrayAdapter.clear();
        fq4Var.setAdapter((ListAdapter) arrayAdapter);
        hq4Var.f.removeAllViews();
        hq4Var.b.getWindowVisibleDisplayFrame(rect);
        int min = Math.min(bm.M(400.0f), rect.width() - (bm.M(16.0f) << 1));
        LinkedList linkedList = new LinkedList(d);
        Iterator it = linkedList.iterator();
        int i3 = min;
        boolean z5 = true;
        while (true) {
            boolean hasNext = it.hasNext();
            List list3 = r;
            if (!hasNext) {
                list = list3;
                z = z4;
                break;
            }
            MenuItem menuItem3 = (MenuItem) it.next();
            boolean hasNext2 = it.hasNext();
            boolean z6 = !hasNext2;
            z = z4;
            if (menuItem3 == null || jq4Var.j == null || !list3.contains(Integer.valueOf(menuItem3.getItemId()))) {
                int i4 = i3;
                list = list3;
                LinearLayout b = jq4Var.b(hq4Var.a, menuItem3, false, z5, z6);
                b.setGravity(17);
                int i5 = min;
                b.setPaddingRelative((int) ((z5 ? 1.5d : 1.0d) * b.getPaddingStart()), b.getPaddingTop(), (int) (b.getPaddingEnd() * (hasNext2 ? 1.0d : 1.5d)), b.getPaddingBottom());
                b.measure(0, 0);
                min = i5;
                int min2 = Math.min(b.getMeasuredWidth(), min);
                boolean z7 = min2 <= i4 - size2.getWidth() ? z : false;
                boolean z8 = (hasNext2 || min2 > i4) ? false : z;
                if (!z7 && !z8) {
                    break;
                }
                b.setTag(menuItem3);
                b.setOnClickListener(hq4Var.L);
                uybVar.addView(b);
                ViewGroup.LayoutParams layoutParams = b.getLayoutParams();
                layoutParams.width = min2;
                b.setLayoutParams(layoutParams);
                i3 = i4 - min2;
                it.remove();
                z4 = z;
                z5 = false;
            } else {
                z4 = z;
            }
        }
        if (linkedList.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            uybVar.setPaddingRelative(0, 0, size2.getWidth(), 0);
        }
        uybVar.measure(i, i);
        hq4Var.J = new Size(uybVar.getMeasuredWidth(), uybVar.getMeasuredHeight());
        if (!linkedList.isEmpty()) {
            ArrayAdapter arrayAdapter2 = (ArrayAdapter) fq4Var.getAdapter();
            arrayAdapter2.clear();
            if (jq4Var.j != null) {
                Collections.sort(linkedList, new v23((byte) 19));
            }
            int size3 = linkedList.size();
            boolean N3 = oj7.s1(ilc.t0).N3();
            int i6 = 0;
            while (i6 < size3) {
                MenuItem menuItem4 = (MenuItem) linkedList.get(i6);
                if (jq4Var.j == null) {
                    z2 = z;
                    list2 = list;
                } else {
                    list2 = list;
                    z2 = list2.contains(Integer.valueOf(menuItem4.getItemId())) ? !N3 : z;
                }
                if (z2) {
                    arrayAdapter2.add(menuItem4);
                }
                i6++;
                list = list2;
            }
            fq4Var.setAdapter((ListAdapter) arrayAdapter2);
            if (hq4Var.M) {
                fq4Var.setY(0.0f);
            } else {
                fq4Var.setY(size2.getHeight());
            }
            int count = fq4Var.getAdapter().getCount();
            int i7 = 0;
            for (int i8 = 0; i8 < count; i8++) {
                MenuItem menuItem5 = (MenuItem) fq4Var.getAdapter().getItem(i8);
                gq4 gq4Var = hq4Var.q;
                LinearLayout linearLayout = gq4Var.a;
                e(linearLayout, menuItem5, gq4Var.e.Q.j != null ? z : false);
                linearLayout.measure(0, 0);
                i7 = Math.max(linearLayout.getMeasuredWidth(), i7);
            }
            Size size4 = new Size(Math.max(i7, size2.getWidth()), hq4Var.a(4));
            hq4Var.I = size4;
            hq4.m(fq4Var, size4);
        }
        hq4Var.p();
        this.f = d;
        boolean e = hq4Var.e();
        Point point = hq4Var.B;
        PopupWindow popupWindow = hq4Var.c;
        Rect rect2 = this.d;
        Rect rect3 = this.c;
        if (e) {
            if (!rect2.equals(rect3) && hq4Var.e() && popupWindow.isShowing()) {
                hq4Var.b();
                hq4Var.i(rect3);
                hq4Var.h();
                popupWindow.update(point.x, point.y, popupWindow.getWidth(), popupWindow.getHeight());
            }
        } else if (!hq4Var.e()) {
            hq4Var.G = false;
            hq4Var.F = false;
            hq4Var.w.cancel();
            hq4Var.x.cancel();
            hq4Var.b();
            hq4Var.i(rect3);
            hq4Var.h();
            popupWindow.showAtLocation(hq4Var.b, 0, point.x, point.y);
            hq4Var.v.start();
        }
        this.h = false;
        rect2.set(rect3);
    }

    public final ArrayList d(Menu menu) {
        gh0 gh0Var;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; menu != null && i < menu.size(); i++) {
            MenuItem item = menu.getItem(i);
            if (item.isVisible() && item.isEnabled()) {
                SubMenu subMenu = item.getSubMenu();
                if (subMenu != null) {
                    arrayList.addAll(d(subMenu));
                } else if ((item.getItemId() != R.id.menu_quote || (gh0Var = this.k) == null || ((Boolean) gh0Var.run()).booleanValue()) && item.getItemId() != 16908353 && item.getItemId() != 16909808 && (item.getItemId() != R.id.menu_regular || this.j == null)) {
                    arrayList.add(item);
                }
            }
        }
        return arrayList;
    }
}
