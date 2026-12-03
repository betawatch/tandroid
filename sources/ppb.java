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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ppb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final stb c;
    public final boa d;
    public final pc0 e;
    public final bf0 f;
    public final fn8 h;
    public final vn n;
    public u87 r;
    public boolean s;
    public boolean w;
    public qic x;
    public boolean y;

    public ppb(int i, long j, stb stbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = stbVar;
        setOrientation(1);
        x91 x91Var = new x91((byte) 9, context, this);
        x91Var.W(tr8.d(null, i, j, wtb.I.o()));
        boa boaVar = new boa(context, i);
        this.d = boaVar;
        x91Var.addView(boaVar, sye.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.f = bf0Var;
        bf0Var.setRoundRadius(pl.M(21.0f));
        x91Var.addView(bf0Var, sye.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(x91Var, sye.r(-1, -2, 7));
        fn8 fn8Var = new fn8(context, 0, null, stbVar);
        this.h = fn8Var;
        EditTextBoldCursor textView = fn8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        fn8Var.setTextRight(es7.y1);
        ImageView k = en4.k(context, R.drawable.menu_delete_old);
        uub.s(k, wtb.y6, stbVar, PorterDuff.Mode.SRC_IN);
        fn8Var.addView(k, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        d5f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        vn vnVar = new vn(context, false, true, false);
        this.n = vnVar;
        vnVar.n = false;
        vnVar.setTypeface(pl.o());
        uub.U(vnVar, wtb.q7, stbVar);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setGravity(17);
        vnVar.setAllowCancel(true);
        vnVar.setScaleProperty(0.6f);
        fn8Var.addView(vnVar, sye.d(56, 50.0f, es7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new ql6(this, (byte) 17));
        addView(fn8Var, sye.r(-1, -2, 7));
        boaVar.setDelegate(new jpb(this, textView, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final stb stbVar) {
        String str2;
        int i2;
        ly0 ly0Var;
        int i3;
        int i4;
        boolean z4;
        ly0 ly0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        stb stbVar2 = stbVar;
        TLRPC.Chat M0 = ah7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        ly0 g = ep9.g(1, stbVar2, context, true);
        LinearLayout i7 = ep9.i(context, 1);
        g.N = i7;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        bf0 bf0Var = new bf0(context);
        bf0Var.setImageResource(R.drawable.large_user_tag);
        bf0Var.setBackground(wtb.K(pl.M(80.0f), i8));
        i7.addView(bf0Var, sye.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = wtb.G6;
        TextView b = t6f.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(qf6.M0(z5 ? 2131743913 : z ? 2131743921 : 2131743915, null));
        i7.addView(b, sye.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = t6f.b(context, 14.0f, i9, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(pl.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752164;
            } else if (z) {
                i5 = 2131752165;
            } else {
                str2 = "";
            }
            str2 = qf6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                ly0Var = g;
                spannableStringBuilder.setSpan(new br4(wtb.ee, null), 0, spannableStringBuilder.length(), 33);
                b2.setText(pl.I2(pl.U2(qf6.a0(null, null, !z5 ? 2131743914 : z ? 2131743922 : 2131743916, mhc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                i7.addView(b2, sye.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                i7.addView(linearLayout, sye.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                for (i3 = 2; i4 < i3; i3 = 2) {
                    mpb mpbVar = new mpb(context, i6);
                    mpbVar.setDelegate(new npb(i4 == 1, z5));
                    opb opbVar = new opb(context, stbVar2, mpbVar);
                    opbVar.W(tr8.d(null, i6, j, wtb.I.o()));
                    opbVar.addView(mpbVar, sye.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(opbVar, sye.q(0, -1, 1.0f, es7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    opbVar.setClipToOutline(true);
                    opbVar.setOutlineProvider(new ipb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = ah7.s1(i6).y1(user.id);
                    tL_message.peer_id = ah7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    u87 u87Var = new u87(i6, tL_message, true, false);
                    u87Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new e98(pl.M(200.0f)), 0, 1, 33);
                    spannableStringBuilder2.setSpan(new e98(pl.M(160.0f)), 2, 3, 33);
                    u87Var.v = spannableStringBuilder2;
                    mpbVar.i6 = true;
                    mpbVar.n6 = oe2.T(M0) && M0.megagroup;
                    u87Var.n0(null);
                    mpbVar.z3(u87Var, null, false, false, false, false);
                    mpbVar.setTranslationX(-pl.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    stbVar2 = stbVar;
                }
                b61 i10 = zzb.i(24, stbVar, context, true);
                z4 = (!oe2.w(25, M0) && (!z || ((!z2 && z3) || mhc.D(user)))) || (oe2.h(M0) && mhc.D(user));
                if (!z4 && !oe2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = t6f.b(context, 12.0f, wtb.y6, false, null);
                    ep9.p(b3, 1, null, 2131752536);
                    i7.addView(b3, sye.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                i7.addView(i10, sye.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i10.setText(q0b.f2(qf6.M0(2131743526, null)));
                    ly0 ly0Var3 = ly0Var;
                    i10.setOnClickListener(new aob(ly0Var3, zArr, (byte) 2));
                    ly0Var2 = ly0Var3;
                } else {
                    final ly0 ly0Var4 = ly0Var;
                    i10.setText(qf6.M0(mhc.D(user) ? TextUtils.isEmpty(str) ? 2131743920 : 2131743918 : TextUtils.isEmpty(str) ? 2131743919 : 2131743917, null));
                    ly0Var2 = ly0Var4;
                    i10.setOnClickListener(new View.OnClickListener() { // from class: gpb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ly0.this.dismiss();
                            ppb.c(context, i, j, user, str, z, z2, stbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            ah7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                ly0Var2.O0 = true;
                ly0Var2.p0(wtb.d6);
                ly0Var2.n(new qn1(zArr, (byte) 8));
                if (ah7.e1().getInt("showchattagsinfo", 3) > 0 && z4) {
                    c(context, i, j, user, str, z, z2, stbVar);
                    return;
                }
                ly0Var2.show();
            }
            i2 = -12539616;
        }
        ly0Var = g;
        Paint paint = new Paint(1);
        paint.setColor(wtb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new lpb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        b2.setText(pl.I2(pl.U2(qf6.a0(null, null, !z5 ? 2131743914 : z ? 2131743922 : 2131743916, mhc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        i7.addView(b2, sye.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        i7.addView(linearLayout2, sye.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        b61 i102 = zzb.i(24, stbVar, context, true);
        if (oe2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = t6f.b(context, 12.0f, wtb.y6, false, null);
            ep9.p(b32, 1, null, 2131752536);
            i7.addView(b32, sye.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        i7.addView(i102, sye.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        ly0Var2.O0 = true;
        ly0Var2.p0(wtb.d6);
        ly0Var2.n(new qn1(zArr2, (byte) 8));
        if (ah7.e1().getInt("showchattagsinfo", 3) > 0) {
        }
        ly0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, stb stbVar) {
        ah7 s1 = ah7.s1(i);
        s1.M0(Long.valueOf(-j));
        ly0 g = ep9.g(1, stbVar, context, true);
        LinearLayout i2 = ep9.i(context, 1);
        g.N = i2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = wtb.G6;
        TextView b = t6f.b(context, 20.0f, i3, true, null);
        b.setText(qf6.M0(2131748370, null));
        linearLayout.addView(b, sye.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        uub.s(imageView, i3, stbVar, PorterDuff.Mode.SRC_IN);
        int i4 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i4, stbVar), 1, pl.M(18.0f));
        qub M = uub.M(i4);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, stbVar);
        linearLayout.addView(imageView, sye.t(32, 32, 21, 0, 0, 10, 0));
        i2.addView(linearLayout, sye.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final b61 i5 = zzb.i(24, stbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i5.setText(qf6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748375 : z3 ? 2131748376 : 2131748377, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        ppb ppbVar = new ppb(i, j, stbVar, context);
        ppbVar.setClipToOutline(true);
        ppbVar.setOutlineProvider(new kpb());
        uub.h(wtb.d6, stbVar, ppbVar);
        ppbVar.a(user, str, z, z2, new qic() { // from class: fpb
            @Override // qic
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i5.i(qf6.M0((isEmpty && !z && z5) ? 2131748375 : z5 ? 2131748376 : 2131748377, null), true, true);
            }
        });
        i2.addView(ppbVar, sye.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        grb grbVar = new grb(22, stbVar, context);
        grbVar.setText(mhc.D(user) ? qf6.M0(2131748372, null) : qf6.a0(null, null, 2131748371, mhc.r(user)));
        i2.addView(grbVar, sye.t(-1, -2, 7, 0, 0, 0, 0));
        i2.addView(i5, sye.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.p0(wtb.a7);
        i5.setOnClickListener(new bh1(i5, ppbVar, s1, j, user, strArr, i, g, (!TextUtils.isEmpty(str) || z || z2) ? false : true, stbVar));
        imageView.setOnClickListener(new zg(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = ppbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, qic qicVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = ah7.s1(i).y1(user.id);
        ah7 s1 = ah7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        u87 u87Var = new u87(i, tL_message, true, false);
        this.r = u87Var;
        u87Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = pl.q;
        spannableStringBuilder.setSpan(new e98((int) Math.min(point.x * 0.5f, pl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new e98((int) Math.min(point.x * 0.44f, pl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        boa boaVar = this.d;
        boaVar.i6 = z3;
        boaVar.n6 = oe2.T(M0) && M0.megagroup;
        this.r.n0(null);
        boaVar.z3(this.r, null, false, false, false, false);
        pc0 pc0Var = this.e;
        pc0Var.q(user);
        this.f.g(user, pc0Var);
        this.x = qicVar;
        this.y = true;
        this.h.o(str, qf6.M0((!TextUtils.isEmpty(str) || z) ? 2131748373 : 2131748374, null), false);
        this.y = false;
    }
}
