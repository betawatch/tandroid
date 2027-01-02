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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sx2 extends e {
    public a89 a;
    public q24 b;
    public px2 c;
    public d32 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public rx2 r;
    public final ArrayList s;

    public sx2(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static tte e0(Context context) {
        tte tteVar = new tte(context);
        tteVar.setPadding(pm.M(md6.a0 ? 16.0f : 12.0f), 0, pm.M(md6.a0 ? 12.0f : 16.0f), 0);
        ie ieVar = new ie();
        ieVar.b = new yu2(tteVar, (byte) 1);
        tteVar.addOnAttachStateChangeListener(ieVar);
        return tteVar;
    }

    public static SpannableStringBuilder g0(ox2 ox2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = md6.E0(ox2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new nx2((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) ox2Var.a);
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(md6.M0(2131752057, null));
        fwe.h(eve.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = eve.A6;
        fwe.l(aVar, 1, i, null);
        fwe.l(this.actionBar, 3, eve.o8, null);
        fwe.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 9));
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.O();
        a.L = new m30(this, (byte) 8);
        a.setSearchFieldHint(md6.M0(2131745365, null));
        this.actionBar.Q(eve.v0(null, eve.s6, false), true);
        this.actionBar.Q(eve.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(eve.v0(null, i, false));
        this.f = false;
        this.e = false;
        px2 px2Var = new px2(this, context, this.s, this.n);
        this.c = px2Var;
        this.d = new d32(this, context, px2Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        q24 q24Var = new q24(context, null);
        this.b = q24Var;
        q24Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(md6.M0(2131747703, null));
        a89 a89Var = new a89(context, null);
        this.a = a89Var;
        a89Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new h66(1, false));
        this.a.setAdapter(this.c);
        this.a.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        frameLayout.addView(this.a, f2i.c(-1.0f, -1));
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 18));
        this.a.setOnScrollListener(new un2(this, (byte) 4));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.w8));
        arrayList.add(new hwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.x8));
        arrayList.add(new hwe(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f7));
        arrayList.add(new hwe(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.g7));
        arrayList.add(new hwe(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.h7));
        arrayList.add(new hwe(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return im2.h(eve.v0(null, eve.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        px2 px2Var = this.c;
        if (px2Var != null) {
            px2Var.X(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.Q(eve.v0(null, eve.s6, false), true);
                a aVar2 = this.actionBar;
                int i = eve.A6;
                aVar2.Q(eve.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(eve.v0(null, i, false));
            }
            a89 a89Var = this.a;
            if (a89Var != null) {
                a89Var.F1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
