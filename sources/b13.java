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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b13 extends e {
    public eg9 a;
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

    public static wwb a0(Context context) {
        wwb wwbVar = new wwb(context);
        wwbVar.setPadding(bm.M(ii6.a0 ? 16.0f : 12.0f), 0, bm.M(ii6.a0 ? 12.0f : 16.0f), 0);
        id idVar = new id();
        idVar.b = new dy2(wwbVar, (byte) 1);
        wwbVar.addOnAttachStateChangeListener(idVar);
        return wwbVar;
    }

    public static SpannableStringBuilder b0(x03 x03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ii6.E0(x03Var.d);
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
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.C6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(ii6.M0(2131752093, null));
        gzb.h(eyb.X5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = eyb.A6;
        gzb.l(aVar, 1, i, null);
        byte b = 3;
        gzb.l(this.actionBar, 3, eyb.o8, null);
        gzb.l(this.actionBar, 5, i, null);
        byte b2 = 8;
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, b2));
        t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new y20(this, b2);
        a.setSearchFieldHint(ii6.M0(2131745476, null));
        this.actionBar.P(eyb.v0(null, eyb.s6, false), true);
        this.actionBar.P(eyb.v0(null, i, false), false);
        this.actionBar.setSearchCursorColor(eyb.v0(null, i, false));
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
        this.b.setText(ii6.M0(2131747813, null));
        eg9 eg9Var = new eg9(context, null);
        this.a = eg9Var;
        eg9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new ob6(1, false));
        this.a.setAdapter(this.c);
        this.a.setVerticalScrollbarPosition(ii6.a0 ? 1 : 2);
        frameLayout.addView(this.a, j3f.c(-1.0f, -1));
        frameLayout.addView(this.b, j3f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new br2(this, b));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.w8));
        arrayList.add(new izb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.x8));
        arrayList.add(new izb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.f7));
        arrayList.add(new izb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.g7));
        arrayList.add(new izb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.h7));
        arrayList.add(new izb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.W6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(eyb.v0(null, eyb.X5, true)) > 0.699999988079071d;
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
                aVar.P(eyb.v0(null, eyb.s6, false), true);
                a aVar2 = this.actionBar;
                int i = eyb.A6;
                aVar2.P(eyb.v0(null, i, false), false);
                this.actionBar.setSearchCursorColor(eyb.v0(null, i, false));
            }
            eg9 eg9Var = this.a;
            if (eg9Var != null) {
                eg9Var.E1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
