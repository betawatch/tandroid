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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m03 extends e {
    public ce9 a;
    public j54 b;
    public j03 c;
    public z42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public l03 r;
    public final ArrayList s;

    public m03(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static iub Z(Context context) {
        iub iubVar = new iub(context);
        iubVar.setPadding(ul.M(fg6.a0 ? 16.0f : 12.0f), 0, ul.M(fg6.a0 ? 12.0f : 16.0f), 0);
        jd jdVar = new jd();
        jdVar.b = new px2(iubVar, (byte) 1);
        iubVar.addOnAttachStateChangeListener(jdVar);
        return iubVar;
    }

    public static SpannableStringBuilder a0(i03 i03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = fg6.E0(i03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new h03((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) i03Var.a);
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(fg6.M0(2131752092, null));
        qwb.h(svb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = svb.G6;
        qwb.l(aVar, 1, i, null);
        byte b = 3;
        qwb.l(this.actionBar, 3, svb.u8, null);
        qwb.l(this.actionBar, 5, i, null);
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 7));
        t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new u20(this, (byte) 8);
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        this.actionBar.P(svb.x0(null, svb.y6, false), true);
        this.actionBar.P(svb.x0(null, i, false), false);
        this.actionBar.setSearchCursorColor(svb.x0(null, i, false));
        this.f = false;
        this.e = false;
        j03 j03Var = new j03(this, context, this.s, this.n);
        this.c = j03Var;
        this.d = new z42(this, context, j03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.b = j54Var;
        j54Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(fg6.M0(2131747846, null));
        ce9 ce9Var = new ce9(context, null);
        this.a = ce9Var;
        ce9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new l96(1, false));
        this.a.setAdapter(this.c);
        this.a.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
        frameLayout.addView(this.a, n0f.c(-1.0f, -1));
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new lq2(this, b));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.C8));
        arrayList.add(new swb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.D8));
        arrayList.add(new swb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l7));
        arrayList.add(new swb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.m7));
        arrayList.add(new swb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.n7));
        arrayList.add(new swb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return qo2.h(svb.x0(null, svb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        j03 j03Var = this.c;
        if (j03Var != null) {
            j03Var.X(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.P(svb.x0(null, svb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = svb.G6;
                aVar2.P(svb.x0(null, i, false), false);
                this.actionBar.setSearchCursorColor(svb.x0(null, i, false));
            }
            ce9 ce9Var = this.a;
            if (ce9Var != null) {
                ce9Var.E1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
