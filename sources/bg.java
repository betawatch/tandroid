// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg implements jhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ bg(f31 f31Var, rs7 rs7Var, boolean z, boolean[] zArr, e eVar, TLRPC.Chat chat, Activity activity, int i, krd krdVar) {
        this.d = f31Var;
        this.e = rs7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = chat;
        this.i = activity;
        this.b = i;
        this.j = krdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jhe
    public final void a(Object obj, Object obj2) {
        String str;
        pgc pgcVar;
        byte b = this.a;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        boolean z = this.c;
        Object obj9 = this.d;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                rs7 rs7Var = (rs7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                TLRPC.Chat chat = (TLRPC.Chat) obj5;
                Activity activity = (Activity) obj4;
                krd krdVar = (krd) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                ((f31) obj9).c(false);
                TLRPC.User user2 = user instanceof TLRPC.TL_userEmpty ? null : user;
                if (user2 != null) {
                    og ogVar = new og((Object) activity, (Object) chat, (Object) user2, this.b, (Object) rs7Var, (Object) krdVar, (byte) 0);
                    pg pgVar = new pg(rs7Var, (byte) 0);
                    if (eVar != null && eVar.getParentActivity() != null && chat != null) {
                        Context context = eVar.getContext();
                        TLRPC.User f = mfe.h(eVar.getCurrentAccount()).f();
                        boolean V = yg2.V(chat);
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setClipToPadding(false);
                        frameLayout.setClipChildren(false);
                        vg0 vg0Var = new vg0(context);
                        je0 je0Var = new je0((krd) null);
                        je0Var.q(f);
                        vg0Var.setRoundRadius(an.M(30.0f));
                        vg0Var.g(f, je0Var);
                        frameLayout.addView(vg0Var, tzg.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                        qsd.s(imageView, ord.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        frameLayout.addView(imageView, tzg.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                        lj ljVar = new lj(context);
                        je0 je0Var2 = new je0((krd) null);
                        je0Var2.q(user2);
                        ljVar.setRoundRadius(an.M(30.0f));
                        ljVar.g(user2, je0Var2);
                        frameLayout.addView(ljVar, tzg.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                        vg0 vg0Var2 = new vg0(context);
                        je0 je0Var3 = new je0((krd) null);
                        je0Var3.p(chat);
                        vg0Var2.setRoundRadius(an.M(12.0f));
                        vg0Var2.g(chat, je0Var3);
                        frameLayout.addView(vg0Var2, tzg.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.P0 = -1.0f;
                        dfVar.Z = frameLayout;
                        dfVar.V = qo6.M0(V ? 2131748639 : 2131748631, null);
                        dfVar.X = an.X2(qo6.a0(null, null, V ? 2131748640 : 2131748632, zfe.r(user2), chat.title));
                        alertDialog$Builder.g(qo6.M0(2131754163, null), new l0(ogVar, (byte) 13));
                        alertDialog$Builder.h(qo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(qo6.M0(V ? 2131748643 : 2131748629, null), new l0(pgVar, (byte) 14));
                        dfVar.show();
                        View d = dfVar.d(-1);
                        if (d instanceof TextView) {
                            qsd.X((TextView) d, ord.k7, null);
                            break;
                        }
                    }
                } else {
                    rs7Var.p(z || zArr[0]);
                    break;
                }
                break;
            default:
                df5 df5Var = (df5) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                bf5 bf5Var = (bf5) obj7;
                ye5 ye5Var = (ye5) obj6;
                af5 af5Var = (af5) obj5;
                p1f p1fVar = (p1f) obj4;
                ee5 ee5Var = (ee5) obj3;
                yqc yqcVar = (yqc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (this.b == df5Var.s) {
                    df5Var.t = -1;
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else if (yqcVar != null) {
                        String a = bf5Var.a(yqcVar);
                        if (a == null) {
                            c F = c.F(df5Var.a);
                            if (!F.K()) {
                                if (yqcVar.value + 5000000 <= F.C()) {
                                    pe5 pe5Var = new pe5(yqcVar.destination, yqcVar.value, yqcVar.body, null, 3);
                                    switch (ye5Var.a) {
                                        case 1:
                                            pgcVar = pgc.c;
                                            break;
                                        default:
                                            pgcVar = pgc.a;
                                            break;
                                    }
                                    long a2 = af5Var.a(yqcVar);
                                    pe5Var.k = pgcVar;
                                    pe5Var.l = a2;
                                    TL_wallet.walletStakingInfo walletstakinginfo = df5Var.b;
                                    F.w0(pe5Var, ee5Var, new vo7(df5Var, walletstakinginfo, F, (byte) 22), new xe5(df5Var, walletstakinginfo, objArr == true ? 1 : 0));
                                    break;
                                } else {
                                    ee5Var.a("WALLET_STAKING_BALANCE_LOW");
                                    break;
                                }
                            } else {
                                ee5Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                break;
                            }
                        } else {
                            mk4.d("wallet staking: prepared value " + yqcVar.value + " refused");
                            ee5Var.a(a);
                            break;
                        }
                    } else {
                        str = "NULL_RESPONSE";
                    }
                    if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        ee5Var.a(str);
                        break;
                    } else {
                        ul7 ul7Var = new ul7((Object) df5Var, (Object) tLMethod, (Object) bf5Var, (Object) ye5Var, (Object) af5Var, (Object) p1fVar, (byte) 12);
                        df5Var.u = ul7Var;
                        an.i3(ul7Var, 1500L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bg(df5 df5Var, int i, boolean z, TLMethod tLMethod, bf5 bf5Var, ye5 ye5Var, af5 af5Var, p1f p1fVar, ee5 ee5Var) {
        this.d = df5Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = bf5Var;
        this.g = ye5Var;
        this.h = af5Var;
        this.i = p1fVar;
        this.j = ee5Var;
    }
}
