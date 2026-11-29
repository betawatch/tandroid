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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tmb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final wqb c;
    public final hla d;
    public final rc0 e;
    public final df0 f;
    public final lk8 h;
    public final jo n;
    public s67 r;
    public boolean s;
    public boolean w;
    public rfc x;
    public boolean y;

    public tmb(int i, long j, wqb wqbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = wqbVar;
        setOrientation(1);
        y91 y91Var = new y91((byte) 9, context, this);
        y91Var.U(ap8.d(null, i, j, brb.I.o()));
        hla hlaVar = new hla(context, i);
        this.d = hlaVar;
        y91Var.addView(hlaVar, dve.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.f = df0Var;
        df0Var.setRoundRadius(hm.L(21.0f));
        y91Var.addView(df0Var, dve.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(y91Var, dve.r(-1, -2, 7));
        lk8 lk8Var = new lk8(context, 0, null, wqbVar);
        this.h = lk8Var;
        EditTextBoldCursor textView = lk8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        lk8Var.setTextRight(op7.y1);
        ImageView k = te4.k(context, R.drawable.menu_delete_old);
        asb.s(k, brb.y6, wqbVar, PorterDuff.Mode.SRC_IN);
        lk8Var.addView(k, dve.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        s1f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        jo joVar = new jo(context, false, true, false);
        this.n = joVar;
        joVar.n = false;
        joVar.setTypeface(hm.o());
        asb.U(joVar, brb.q7, wqbVar);
        joVar.setTextSize(hm.L(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        lk8Var.addView(joVar, dve.d(56, 50.0f, op7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new ti6(this, (byte) 18));
        addView(lk8Var, dve.r(-1, -2, 7));
        hlaVar.setDelegate(new nmb(this, textView, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final wqb wqbVar) {
        String str2;
        int i2;
        my0 my0Var;
        int i3;
        int i4;
        boolean z4;
        my0 my0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        wqb wqbVar2 = wqbVar;
        TLRPC.Chat N0 = ye7.t1(i6).N0(Long.valueOf(-j));
        if (N0 == null) {
            return;
        }
        my0 h = mk9.h(1, wqbVar2, context, true);
        LinearLayout j2 = mk9.j(context, 1);
        h.O = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        df0 df0Var = new df0(context);
        df0Var.setImageResource(R.drawable.large_user_tag);
        df0Var.setBackground(brb.K(hm.L(80.0f), i7));
        j2.addView(df0Var, dve.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = brb.G6;
        TextView b = k3f.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(nd6.M0(z5 ? 2131743898 : z ? 2131743906 : 2131743900, null));
        j2.addView(b, dve.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = k3f.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(hm.L(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752140;
            } else if (z) {
                i5 = 2131752141;
            } else {
                str2 = "";
            }
            str2 = nd6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                my0Var = h;
                spannableStringBuilder.setSpan(new kp4(brb.ee, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(hm.G2(hm.S2(nd6.a0(null, null, !z5 ? 2131743899 : z ? 2131743907 : 2131743901, nec.k(user, true), N0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, dve.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, dve.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    qmb qmbVar = new qmb(context, i6);
                    qmbVar.setDelegate(new rmb(i4 == 1, z5));
                    smb smbVar = new smb(context, wqbVar2, qmbVar);
                    smbVar.U(ap8.d(null, i6, j, brb.I.o()));
                    smbVar.addView(qmbVar, dve.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(smbVar, dve.q(0, -1, 1.0f, op7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    smbVar.setClipToOutline(true);
                    smbVar.setOutlineProvider(new mmb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = ye7.t1(i6).z1(user.id);
                    tL_message.peer_id = ye7.t1(i6).z1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    s67 s67Var = new s67(i6, tL_message, true, false);
                    s67Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new m68(hm.L(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new m68(hm.L(160.0f)), 2, 3, 33);
                    s67Var.v = spannableStringBuilder2;
                    qmbVar.f6 = true;
                    qmbVar.k6 = de2.T(N0) && N0.megagroup;
                    s67Var.n0(null);
                    qmbVar.z3(s67Var, null, false, false, false, false);
                    qmbVar.setTranslationX(-hm.L(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    wqbVar2 = wqbVar;
                }
                c61 i9 = yqb.i(24, wqbVar, context, true);
                z4 = (!de2.w(25, N0) && (!z || ((!z2 && z3) || nec.D(user)))) || (de2.h(N0) && nec.D(user));
                if (!z4 && !de2.w(25, N0) && !N0.creator && N0.admin_rights == null && !z2) {
                    TextView b3 = k3f.b(context, 12.0f, brb.y6, false, null);
                    mk9.q(b3, 1, null, 2131752512);
                    j2.addView(b3, dve.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(i9, dve.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i9.setText(sxa.l2(nd6.M0(2131743511, null)));
                    my0 my0Var3 = my0Var;
                    i9.setOnClickListener(new jmb((Object) my0Var3, (Object) zArr, (byte) 0));
                    my0Var2 = my0Var3;
                } else {
                    final my0 my0Var4 = my0Var;
                    i9.setText(nd6.M0(nec.D(user) ? TextUtils.isEmpty(str) ? 2131743905 : 2131743903 : TextUtils.isEmpty(str) ? 2131743904 : 2131743902, null));
                    my0Var2 = my0Var4;
                    i9.setOnClickListener(new View.OnClickListener() { // from class: kmb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            my0.this.dismiss();
                            tmb.c(context, i, j, user, str, z, z2, wqbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            ye7.f1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                my0Var2.Q0 = true;
                my0Var2.u0(brb.d6);
                my0Var2.n(new on1(zArr, (byte) 7));
                if (ye7.f1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    my0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, wqbVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        my0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(brb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new pmb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(hm.G2(hm.S2(nd6.a0(null, null, !z5 ? 2131743899 : z ? 2131743907 : 2131743901, nec.k(user, true), N0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, dve.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, dve.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        c61 i92 = yqb.i(24, wqbVar, context, true);
        if (de2.w(25, N0)) {
        }
        if (!z4) {
            TextView b32 = k3f.b(context, 12.0f, brb.y6, false, null);
            mk9.q(b32, 1, null, 2131752512);
            j2.addView(b32, dve.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(i92, dve.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        my0Var2.Q0 = true;
        my0Var2.u0(brb.d6);
        my0Var2.n(new on1(zArr2, (byte) 7));
        if (ye7.f1().getInt("showchattagsinfo", 3) <= 0) {
        }
        my0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, wqb wqbVar) {
        ye7 t1 = ye7.t1(i);
        t1.N0(Long.valueOf(-j));
        my0 h = mk9.h(1, wqbVar, context, true);
        LinearLayout j2 = mk9.j(context, 1);
        h.O = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = brb.G6;
        TextView b = k3f.b(context, 20.0f, i2, true, null);
        b.setText(nd6.M0(2131748349, null));
        linearLayout.addView(b, dve.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        asb.s(imageView, i2, wqbVar, PorterDuff.Mode.SRC_IN);
        int i3 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i3, wqbVar), 1, hm.L(18.0f));
        wrb M = asb.M(i3);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, wqbVar);
        linearLayout.addView(imageView, dve.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, dve.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final c61 i4 = yqb.i(24, wqbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i4.setText(nd6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748354 : z3 ? 2131748355 : 2131748356, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        tmb tmbVar = new tmb(i, j, wqbVar, context);
        tmbVar.setClipToOutline(true);
        tmbVar.setOutlineProvider(new omb());
        asb.h(brb.d6, wqbVar, tmbVar);
        tmbVar.a(user, str, z, z2, new rfc() { // from class: imb
            @Override // rfc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i4.i(nd6.M0((isEmpty && !z && z5) ? 2131748354 : z5 ? 2131748355 : 2131748356, null), true, true);
            }
        });
        j2.addView(tmbVar, dve.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        job jobVar = new job(22, wqbVar, context);
        jobVar.setText(nec.D(user) ? nd6.M0(2131748351, null) : nd6.a0(null, null, 2131748350, nec.r(user)));
        j2.addView(jobVar, dve.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i4, dve.t(-1, 48, 7, 14, 19, 14, 12));
        h.Q0 = true;
        h.u0(brb.a7);
        i4.setOnClickListener(new zg1(i4, tmbVar, t1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, wqbVar));
        imageView.setOnClickListener(new rh(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = tmbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, rfc rfcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = ye7.t1(i).z1(user.id);
        ye7 t1 = ye7.t1(i);
        long j = this.b;
        tL_message.peer_id = t1.z1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        s67 s67Var = new s67(i, tL_message, true, false);
        this.r = s67Var;
        s67Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = hm.q;
        spannableStringBuilder.setSpan(new m68((int) Math.min(point.x * 0.5f, hm.L(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new m68((int) Math.min(point.x * 0.44f, hm.L(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
        boolean z3 = N0 != null;
        hla hlaVar = this.d;
        hlaVar.f6 = z3;
        hlaVar.k6 = de2.T(N0) && N0.megagroup;
        this.r.n0(null);
        hlaVar.z3(this.r, null, false, false, false, false);
        rc0 rc0Var = this.e;
        rc0Var.q(user);
        this.f.g(user, rc0Var);
        this.x = rfcVar;
        this.y = true;
        this.h.o(str, nd6.M0((!TextUtils.isEmpty(str) || z) ? 2131748352 : 2131748353, null), false);
        this.y = false;
    }
}
