// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f03 extends e {
    public kf9 a;
    public g64 b;
    public c03 c;
    public t42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public e03 r;
    public final ArrayList s;

    public f03(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static rhe h0(Context context) {
        rhe rheVar = new rhe(context);
        rheVar.setPadding(nm.M(ki6.a0 ? 16.0f : 12.0f), 0, nm.M(ki6.a0 ? 12.0f : 16.0f), 0);
        ge geVar = new ge();
        geVar.b = new jx2(rheVar, (byte) 1);
        rheVar.addOnAttachStateChangeListener(geVar);
        return rheVar;
    }

    public static SpannableStringBuilder i0(b03 b03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ki6.E0(b03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new a03((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) b03Var.a);
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(ki6.M0(2131752057, null));
        cke.h(aje.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = aje.A6;
        cke.l(aVar, 1, i, null);
        cke.l(this.actionBar, 3, aje.o8, null);
        cke.l(this.actionBar, 5, i, null);
        byte b = 8;
        this.actionBar.setActionBarMenuOnItemClick(new fi2(this, b));
        r7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new s30(this, b);
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        this.actionBar.Q(aje.v0(null, aje.s6, false), true);
        this.actionBar.Q(aje.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(aje.v0(null, i, false));
        this.f = false;
        this.e = false;
        c03 c03Var = new c03(this, context, this.s, this.n);
        this.c = c03Var;
        this.d = new t42(this, context, c03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g64 g64Var = new g64(context, null);
        this.b = g64Var;
        g64Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(ki6.M0(2131747736, null));
        kf9 kf9Var = new kf9(context, null);
        this.a = kf9Var;
        kf9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new tb6(1, false));
        this.a.setAdapter(this.c);
        this.a.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 18));
        this.a.setOnScrollListener(new eq2(this, (byte) 4));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w8));
        arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x8));
        arrayList.add(new eke(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f7));
        arrayList.add(new eke(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.g7));
        arrayList.add(new eke(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.h7));
        arrayList.add(new eke(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return ro2.h(aje.v0(null, aje.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        c03 c03Var = this.c;
        if (c03Var != null) {
            c03Var.X(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.Q(aje.v0(null, aje.s6, false), true);
                a aVar2 = this.actionBar;
                int i = aje.A6;
                aVar2.Q(aje.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(aje.v0(null, i, false));
            }
            kf9 kf9Var = this.a;
            if (kf9Var != null) {
                kf9Var.F1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
