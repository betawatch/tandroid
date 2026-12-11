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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o03 extends e {
    public ye9 a;
    public l54 b;
    public l03 c;
    public z42 d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public boolean n;
    public n03 r;
    public final ArrayList s;

    public o03(ArrayList arrayList, boolean z) {
        super(null);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.s = new ArrayList(arrayList);
        }
        this.h = z;
    }

    public static avb a0(Context context) {
        avb avbVar = new avb(context);
        avbVar.setPadding(am.M(jh6.a0 ? 16.0f : 12.0f), 0, am.M(jh6.a0 ? 12.0f : 16.0f), 0);
        hd hdVar = new hd();
        hdVar.b = new rx2(avbVar, (byte) 1);
        avbVar.addOnAttachStateChangeListener(hdVar);
        return avbVar;
    }

    public static SpannableStringBuilder b0(k03 k03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = jh6.E0(k03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new j03((byte) 0), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) k03Var.a);
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(jh6.M0(2131752093, null));
        hxb.h(jwb.d6, null, this.actionBar);
        a aVar = this.actionBar;
        int i = jwb.G6;
        hxb.l(aVar, 1, i, null);
        byte b = 3;
        hxb.l(this.actionBar, 3, jwb.u8, null);
        hxb.l(this.actionBar, 5, i, null);
        byte b2 = 8;
        this.actionBar.setActionBarMenuOnItemClick(new ii2(this, b2));
        t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new y20(this, b2);
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        this.actionBar.P(jwb.x0(null, jwb.y6, false), true);
        this.actionBar.P(jwb.x0(null, i, false), false);
        this.actionBar.setSearchCursorColor(jwb.x0(null, i, false));
        this.f = false;
        this.e = false;
        l03 l03Var = new l03(this, context, this.s, this.n);
        this.c = l03Var;
        this.d = new z42(this, context, l03Var.s);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l54 l54Var = new l54(context, null);
        this.b = l54Var;
        l54Var.c();
        this.b.setShowAtCenter(true);
        this.b.setText(jh6.M0(2131747829, null));
        ye9 ye9Var = new ye9(context, null);
        this.a = ye9Var;
        ye9Var.setSectionsType(3);
        this.a.setEmptyView(this.b);
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setFastScrollEnabled(0);
        this.a.setFastScrollVisible(true);
        this.a.setLayoutManager(new pa6(1, false));
        this.a.setAdapter(this.c);
        this.a.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 17));
        this.a.setOnScrollListener(new pq2(this, b));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.C8));
        arrayList.add(new jxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.D8));
        arrayList.add(new jxb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l7));
        arrayList.add(new jxb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.m7));
        arrayList.add(new jxb(this.a, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.n7));
        arrayList.add(new jxb(this.b, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return vo2.h(jwb.x0(null, jwb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l03 l03Var = this.c;
        if (l03Var != null) {
            l03Var.X(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.P(jwb.x0(null, jwb.y6, false), true);
                a aVar2 = this.actionBar;
                int i = jwb.G6;
                aVar2.P(jwb.x0(null, i, false), false);
                this.actionBar.setSearchCursorColor(jwb.x0(null, i, false));
            }
            ye9 ye9Var = this.a;
            if (ye9Var != null) {
                ye9Var.E1();
                if (this.a.getFastScroll() != null) {
                    this.a.getFastScroll().invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
