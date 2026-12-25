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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g33 extends e {
    public un9 a;
    public aa4 b;
    public d33 c;
    public w62 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public f33 r;
    public final ArrayList s;

    public g33(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static u5c g0(Context context) {
        u5c u5cVar = new u5c(context);
        u5cVar.setPadding(cn.M(uo6.a0 ? 16.0f : 12.0f), 0, cn.M(uo6.a0 ? 12.0f : 16.0f), 0);
        ke keVar = new ke();
        keVar.b = new j03(u5cVar, (byte) 1);
        u5cVar.addOnAttachStateChangeListener(keVar);
        return u5cVar;
    }

    public static SpannableStringBuilder h0(c33 c33Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = uo6.E0(c33Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new b33((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) c33Var.a);
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(uo6.M0(2131752057, null));
        f8c.h(d7c.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = d7c.A6;
        f8c.l(aVar, 1, i, null);
        f8c.l(this.actionBar, 3, d7c.o8, null);
        f8c.l(this.actionBar, 5, i, null);
        byte b = 8;
        this.actionBar.setActionBarMenuOnItemClick(new zk2(this, b));
        t7 a = this.actionBar.z().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new j40(this, b);
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        this.actionBar.Q(d7c.v0(null, d7c.s6, false), true);
        this.actionBar.Q(d7c.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(d7c.v0(null, i, false));
        this.f = false;
        this.e = false;
        d33 d33Var = new d33(this, context, this.s, this.n);
        this.c = d33Var;
        this.d = new w62(this, context, d33Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        aa4 aa4Var = new aa4(context, null);
        this.b = aa4Var;
        aa4Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(uo6.M0(2131747736, null));
        un9 un9Var = new un9(context, null);
        this.a = un9Var;
        un9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new bi6(1, false));
        this.a.setAdapter(this.c);
        this.a.setVerticalScrollbarPosition(uo6.a0 ? 1 : 2);
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 18));
        this.a.setOnScrollListener(new zs2(this, (byte) 4));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.w8));
        arrayList.add(new h8c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.x8));
        arrayList.add(new h8c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f7));
        arrayList.add(new h8c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.g7));
        arrayList.add(new h8c(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.h7));
        arrayList.add(new h8c(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mr2.h(d7c.v0(null, d7c.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        d33 d33Var = this.c;
        if (d33Var != null) {
            d33Var.X(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.Q(d7c.v0(null, d7c.s6, false), true);
                a aVar2 = this.actionBar;
                int i = d7c.A6;
                aVar2.Q(d7c.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(d7c.v0(null, i, false));
            }
            un9 un9Var = this.a;
            if (un9Var != null) {
                un9Var.F1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
