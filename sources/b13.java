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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b13 extends e {
    public gg9 a;
    public c64 b;
    public y03 c;
    public z42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public a13 r;
    public final ArrayList s;

    public b13(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static ywb a0(Context context) {
        ywb ywbVar = new ywb(context);
        ywbVar.setPadding(bm.M(ki6.a0 ? 16.0f : 12.0f), 0, bm.M(ki6.a0 ? 12.0f : 16.0f), 0);
        id idVar = new id();
        idVar.b = new dy2(ywbVar, (byte) 1);
        ywbVar.addOnAttachStateChangeListener(idVar);
        return ywbVar;
    }

    public static SpannableStringBuilder b0(x03 x03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ki6.E0(x03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new w03((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) x03Var.a);
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.C6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(ki6.M0(2131752093, null));
        izb.h(gyb.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = gyb.A6;
        izb.l(aVar, 1, i, null);
        byte b = 3;
        izb.l(this.actionBar, 3, gyb.o8, null);
        izb.l(this.actionBar, 5, i, null);
        byte b2 = 8;
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, b2));
        t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new y20(this, b2);
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        this.actionBar.P(gyb.v0(null, gyb.s6, false), true);
        this.actionBar.P(gyb.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(gyb.v0(null, i, false));
        this.f = false;
        this.e = false;
        y03 y03Var = new y03(this, context, this.s, this.n);
        this.c = y03Var;
        this.d = new z42(this, context, y03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.b = c64Var;
        c64Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(ki6.M0(2131747813, null));
        gg9 gg9Var = new gg9(context, null);
        this.a = gg9Var;
        gg9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new qb6(1, false));
        this.a.setAdapter(this.c);
        this.a.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        frameLayout.addView(this.a, l3f.c(-1.0f, -1));
        frameLayout.addView(this.b, l3f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new br2(this, b));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.w8));
        arrayList.add(new kzb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.x8));
        arrayList.add(new kzb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.f7));
        arrayList.add(new kzb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.g7));
        arrayList.add(new kzb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.h7));
        arrayList.add(new kzb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(gyb.v0(null, gyb.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        y03 y03Var = this.c;
        if (y03Var != null) {
            y03Var.X(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.P(gyb.v0(null, gyb.s6, false), true);
                a aVar2 = this.actionBar;
                int i = gyb.A6;
                aVar2.P(gyb.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(gyb.v0(null, i, false));
            }
            gg9 gg9Var = this.a;
            if (gg9Var != null) {
                gg9Var.E1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
