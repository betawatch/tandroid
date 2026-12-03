// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class opb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final rtb c;
    public final aoa d;
    public final oc0 e;
    public final af0 f;
    public final en8 h;
    public final un n;
    public s87 r;
    public boolean s;
    public boolean w;
    public pic x;
    public boolean y;

    public opb(int i, long j, rtb rtbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = rtbVar;
        setOrientation(1);
        w91 w91Var = new w91((byte) 9, context, this);
        w91Var.W(sr8.d(null, i, j, wtb.I.o()));
        aoa aoaVar = new aoa(context, i);
        this.d = aoaVar;
        w91Var.addView(aoaVar, sye.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.f = af0Var;
        af0Var.setRoundRadius(ol.M(21.0f));
        w91Var.addView(af0Var, sye.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(w91Var, sye.r(-1, -2, 7));
        en8 en8Var = new en8(context, 0, null, rtbVar);
        this.h = en8Var;
        EditTextBoldCursor textView = en8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        en8Var.setTextRight(ds7.y1);
        ImageView k = ig4.k(context, R.drawable.menu_delete_old);
        uub.s(k, wtb.y6, rtbVar, PorterDuff.Mode.SRC_IN);
        en8Var.addView(k, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        d5f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        un unVar = new un(context, false, true, false);
        this.n = unVar;
        unVar.n = false;
        unVar.setTypeface(ol.o());
        uub.U(unVar, wtb.q7, rtbVar);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setGravity(17);
        unVar.setAllowCancel(true);
        unVar.setScaleProperty(0.6f);
        en8Var.addView(unVar, sye.d(56, 50.0f, ds7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new ol6(this, (byte) 17));
        addView(en8Var, sye.r(-1, -2, 7));
        aoaVar.setDelegate(new ipb(this, textView, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final rtb rtbVar) {
        String str2;
        int i2;
        ky0 ky0Var;
        int i3;
        int i4;
        boolean z4;
        ky0 ky0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        rtb rtbVar2 = rtbVar;
        TLRPC.Chat M0 = yg7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        ky0 h = cn9.h(1, rtbVar2, context, true);
        LinearLayout j2 = cn9.j(context, 1);
        h.N = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        af0 af0Var = new af0(context);
        af0Var.setImageResource(R.drawable.large_user_tag);
        af0Var.setBackground(wtb.K(ol.M(80.0f), i7));
        j2.addView(af0Var, sye.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = wtb.G6;
        TextView b = t6f.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(of6.M0(z5 ? 2131743916 : z ? 2131743924 : 2131743918, null));
        j2.addView(b, sye.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = t6f.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(ol.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752164;
            } else if (z) {
                i5 = 2131752165;
            } else {
                str2 = "";
            }
            str2 = of6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                ky0Var = h;
                spannableStringBuilder.setSpan(new zq4(wtb.ee, null), 0, spannableStringBuilder.length(), 33);
                b2.setText(ol.H2(ol.T2(of6.a0(null, null, !z5 ? 2131743917 : z ? 2131743925 : 2131743919, lhc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, sye.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, sye.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                for (i3 = 2; i4 < i3; i3 = 2) {
                    lpb lpbVar = new lpb(context, i6);
                    lpbVar.setDelegate(new mpb(i4 == 1, z5));
                    npb npbVar = new npb(context, rtbVar2, lpbVar);
                    npbVar.W(sr8.d(null, i6, j, wtb.I.o()));
                    npbVar.addView(lpbVar, sye.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(npbVar, sye.q(0, -1, 1.0f, ds7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    npbVar.setClipToOutline(true);
                    npbVar.setOutlineProvider(new hpb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = yg7.s1(i6).y1(user.id);
                    tL_message.peer_id = yg7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    s87 s87Var = new s87(i6, tL_message, true, false);
                    s87Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new d98(ol.M(200.0f)), 0, 1, 33);
                    spannableStringBuilder2.setSpan(new d98(ol.M(160.0f)), 2, 3, 33);
                    s87Var.v = spannableStringBuilder2;
                    lpbVar.i6 = true;
                    lpbVar.n6 = ne2.T(M0) && M0.megagroup;
                    s87Var.n0(null);
                    lpbVar.z3(s87Var, null, false, false, false, false);
                    lpbVar.setTranslationX(-ol.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    rtbVar2 = rtbVar;
                }
                a61 i9 = ttb.i(24, rtbVar, context, true);
                z4 = (!ne2.w(25, M0) && (!z || ((!z2 && z3) || lhc.D(user)))) || (ne2.h(M0) && lhc.D(user));
                if (!z4 && !ne2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = t6f.b(context, 12.0f, wtb.y6, false, null);
                    cn9.q(b3, 1, null, 2131752536);
                    j2.addView(b3, sye.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(i9, sye.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i9.setText(p0b.f2(of6.M0(2131743529, null)));
                    ky0 ky0Var3 = ky0Var;
                    i9.setOnClickListener(new znb(ky0Var3, zArr, (byte) 2));
                    ky0Var2 = ky0Var3;
                } else {
                    final ky0 ky0Var4 = ky0Var;
                    i9.setText(of6.M0(lhc.D(user) ? TextUtils.isEmpty(str) ? 2131743923 : 2131743921 : TextUtils.isEmpty(str) ? 2131743922 : 2131743920, null));
                    ky0Var2 = ky0Var4;
                    i9.setOnClickListener(new View.OnClickListener() { // from class: fpb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ky0.this.dismiss();
                            opb.c(context, i, j, user, str, z, z2, rtbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            yg7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                ky0Var2.O0 = true;
                ky0Var2.p0(wtb.d6);
                ky0Var2.n(new pn1(zArr, (byte) 8));
                if (yg7.e1().getInt("showchattagsinfo", 3) > 0 && z4) {
                    c(context, i, j, user, str, z, z2, rtbVar);
                    return;
                }
                ky0Var2.show();
            }
            i2 = -12539616;
        }
        ky0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(wtb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new kpb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        b2.setText(ol.H2(ol.T2(of6.a0(null, null, !z5 ? 2131743917 : z ? 2131743925 : 2131743919, lhc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, sye.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, sye.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        a61 i92 = ttb.i(24, rtbVar, context, true);
        if (ne2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = t6f.b(context, 12.0f, wtb.y6, false, null);
            cn9.q(b32, 1, null, 2131752536);
            j2.addView(b32, sye.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(i92, sye.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        ky0Var2.O0 = true;
        ky0Var2.p0(wtb.d6);
        ky0Var2.n(new pn1(zArr2, (byte) 8));
        if (yg7.e1().getInt("showchattagsinfo", 3) > 0) {
        }
        ky0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, rtb rtbVar) {
        yg7 s1 = yg7.s1(i);
        s1.M0(Long.valueOf(-j));
        ky0 h = cn9.h(1, rtbVar, context, true);
        LinearLayout j2 = cn9.j(context, 1);
        h.N = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = wtb.G6;
        TextView b = t6f.b(context, 20.0f, i2, true, null);
        b.setText(of6.M0(2131748370, null));
        linearLayout.addView(b, sye.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        uub.s(imageView, i2, rtbVar, PorterDuff.Mode.SRC_IN);
        int i3 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i3, rtbVar), 1, ol.M(18.0f));
        qub M = uub.M(i3);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, rtbVar);
        linearLayout.addView(imageView, sye.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, sye.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final a61 i4 = ttb.i(24, rtbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i4.setText(of6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748375 : z3 ? 2131748376 : 2131748377, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        opb opbVar = new opb(i, j, rtbVar, context);
        opbVar.setClipToOutline(true);
        opbVar.setOutlineProvider(new jpb());
        uub.h(wtb.d6, rtbVar, opbVar);
        opbVar.a(user, str, z, z2, new pic() { // from class: epb
            @Override // pic
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i4.i(of6.M0((isEmpty && !z && z5) ? 2131748375 : z5 ? 2131748376 : 2131748377, null), true, true);
            }
        });
        j2.addView(opbVar, sye.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        frb frbVar = new frb(22, rtbVar, context);
        frbVar.setText(lhc.D(user) ? of6.M0(2131748372, null) : of6.a0(null, null, 2131748371, lhc.r(user)));
        j2.addView(frbVar, sye.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i4, sye.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(wtb.a7);
        i4.setOnClickListener(new ah1(i4, opbVar, s1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, rtbVar));
        imageView.setOnClickListener(new yg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = opbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, pic picVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = yg7.s1(i).y1(user.id);
        yg7 s1 = yg7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        s87 s87Var = new s87(i, tL_message, true, false);
        this.r = s87Var;
        s87Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = ol.q;
        spannableStringBuilder.setSpan(new d98((int) Math.min(point.x * 0.5f, ol.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new d98((int) Math.min(point.x * 0.44f, ol.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        aoa aoaVar = this.d;
        aoaVar.i6 = z3;
        aoaVar.n6 = ne2.T(M0) && M0.megagroup;
        this.r.n0(null);
        aoaVar.z3(this.r, null, false, false, false, false);
        oc0 oc0Var = this.e;
        oc0Var.q(user);
        this.f.g(user, oc0Var);
        this.x = picVar;
        this.y = true;
        this.h.o(str, of6.M0((!TextUtils.isEmpty(str) || z) ? 2131748373 : 2131748374, null), false);
        this.y = false;
    }
}
