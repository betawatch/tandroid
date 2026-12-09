// default package

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ahb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ahb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ao2 ao2Var;
        CharSequence charSequence = null;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ehb ehbVar = (ehb) this.b;
                xdb xdbVar = (xdb) this.c;
                lw3 lw3Var = ehbVar.P1;
                try {
                    charSequence = ((ClipboardManager) ehbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ehbVar.getContext());
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                if (charSequence != null) {
                    lw3Var.d.setText(charSequence.toString());
                    kw3 kw3Var = lw3Var.d;
                    kw3Var.setSelection(0, kw3Var.getText().length());
                }
                xdbVar.run();
                break;
            case 1:
                gkb gkbVar = (gkb) this.b;
                new qhb((Activity) this.c, gkbVar.c, true, gkbVar.y0, new rib(gkbVar, (byte) 21), gkbVar.a).show();
                break;
            case 2:
                ((gm3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 3:
                ((gm3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 4:
                CharSequence charSequence2 = (CharSequence) this.b;
                fqa fqaVar = (fqa) this.c;
                bm.g(charSequence2);
                fqaVar.run();
                break;
            case 5:
                vy0 vy0Var = (vy0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vy0Var.dismiss();
                if (!zArr[0]) {
                    xi7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                mzb mzbVar = (mzb) this.b;
                Context context = (Context) this.c;
                if (mzbVar.getParentActivity() != null) {
                    oo6 oo6Var = new oo6(mzbVar.getParentActivity(), null);
                    ((vy0) oo6Var.a).u0 = false;
                    LinearLayout j = op9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(kh6.M0(2131752070, null));
                    bh4.w(textView, nwb.j5, null, 1, 20.0f);
                    j.addView(textView, k1f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new kzb((byte) 0));
                    ((vy0) oo6Var.a).N = j;
                    ArrayList arrayList = new ArrayList();
                    int size = nwb.F.size();
                    while (b2 < size) {
                        mwb mwbVar = (mwb) nwb.F.get(b2);
                        TLRPC.TL_theme tL_theme = mwbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(mwbVar);
                        }
                        b2++;
                    }
                    cxb cxbVar = new cxb(context, mzbVar, arrayList, new ArrayList(), oo6Var);
                    j.addView(cxbVar, k1f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, dv7.d2));
                    cxbVar.H1(mzbVar.fragmentView.getMeasuredWidth());
                    mzbVar.showDialog((vy0) oo6Var.a);
                    break;
                }
                break;
            case 7:
                z8c z8cVar = (z8c) this.b;
                nt1 nt1Var = (nt1) this.c;
                z8cVar.d();
                kw1 kw1Var = nt1Var.a;
                l6c f0 = l6c.f0(-kw1Var.l6, 0L);
                f0.E = kw1Var;
                kw1Var.presentFragment(f0);
                break;
            case 8:
                ncc nccVar = (ncc) this.b;
                bic bicVar = (bic) this.c;
                nccVar.b2 = false;
                nccVar.N0();
                bicVar.O(true);
                nccVar.y0();
                break;
            case 9:
                icc iccVar = (icc) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = iccVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(t63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 10:
                lt1 lt1Var = (lt1) this.b;
                ((o8) this.c).d(true);
                rcc.a(lt1Var.getContext(), lt1Var.d);
                break;
            case 11:
                l61 l61Var = (l61) this.b;
                vy0 vy0Var2 = (vy0) this.c;
                if (l61Var.J > 0) {
                    bm.D3(3.0f, l61Var, null);
                    gy0.E.a();
                    break;
                } else {
                    vy0Var2.dismiss();
                    break;
                }
            case 12:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new uu9(undoView, (byte) 20), 2);
                break;
            case 13:
                zic zicVar = (zic) this.b;
                File file = (File) this.c;
                Activity X = bm.X(zicVar.getContext());
                if (X != null) {
                    bm.v2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    zicVar.dismiss();
                    break;
                }
                break;
            case 14:
                ikc ikcVar = (ikc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = ikcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    ikcVar.d2.remove(l);
                }
                ikcVar.T0();
                ikcVar.Q1.b(true, hashSet, new ckc(ikcVar, (byte) 5), null);
                ikcVar.b1(true, true);
                ikcVar.U0();
                break;
            case 15:
                final ikc ikcVar2 = (ikc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                wz5 I = wz5.I(ikcVar2.c, ikcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, kh6.M0(2131745265, null), new Runnable() { // from class: fkc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        ikc ikcVar3 = ikcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ikcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new kw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        jh0 jh0Var = new jh0();
                                        jh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new kw1(bundle2), jh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ikcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            jh0 jh0Var2 = new jh0();
                                            jh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), jh0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, kh6.M0(2131747452, null), new Runnable() { // from class: fkc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        ikc ikcVar3 = ikcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ikcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new kw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        jh0 jh0Var = new jh0();
                                        jh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new kw1(bundle2), jh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ikcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            jh0 jh0Var2 = new jh0();
                                            jh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), jh0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.c0();
                break;
            case 16:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                break;
            case 17:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                break;
            case 18:
                etc etcVar = (etc) this.b;
                Activity activity = (Activity) this.c;
                ikc ikcVar3 = etcVar.N;
                if (ikcVar3 != null) {
                    ikcVar3.dismiss();
                    etcVar.N = null;
                }
                ikc ikcVar4 = new ikc(activity, etcVar.a, new f83());
                TLRPC.User user2 = etcVar.c;
                long j2 = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = etcVar.d;
                long[] jArr = {j2, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    ikcVar4.o2.add(Long.valueOf(jArr[i3]));
                }
                ikcVar4.a1(false, true);
                ikcVar4.p2 = new xq0((byte) 4);
                etcVar.N = ikcVar4;
                ikcVar4.show();
                break;
            case 19:
                boolean[] zArr2 = (boolean[]) this.b;
                ri2 ri2Var = (ri2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ri2Var.c(z, true);
                break;
            case 20:
                vtc vtcVar = (vtc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        etc.n((Activity) context2, vtcVar.N);
                        break;
                    }
                }
                break;
            case 21:
                myc mycVar = (myc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    mycVar.dismiss();
                    i3d i3dVar = new i3d();
                    i3dVar.n0(nftitem);
                    S.presentFragment(i3dVar);
                    break;
                }
                break;
            case 22:
                im1 im1Var = (im1) this.b;
                lr7[] lr7VarArr = (lr7[]) this.c;
                im1Var.run();
                lr7VarArr[0].dismiss();
                break;
            case 23:
                ri2 ri2Var2 = (ri2) this.b;
                TextView textView2 = (TextView) this.c;
                ri2Var2.c(!ri2Var2.b(), true);
                textView2.setVisibility(ri2Var2.b() ? 0 : 8);
                break;
            case 24:
                ((q3d) this.b).i0((Context) this.c);
                break;
            case 25:
                vy0 vy0Var3 = (vy0) this.b;
                wxc wxcVar = (wxc) this.c;
                vy0Var3.dismiss();
                wxcVar.run();
                break;
            case 26:
                vy0 vy0Var4 = (vy0) this.b;
                wxc wxcVar2 = (wxc) this.c;
                vy0Var4.dismiss();
                wxcVar2.run();
                break;
            case 27:
                vy0 vy0Var5 = (vy0) this.b;
                wxc wxcVar3 = (wxc) this.c;
                vy0Var5.dismiss();
                if (wxcVar3 != null) {
                    wxcVar3.run();
                    break;
                }
                break;
            default:
                l61 l61Var2 = (l61) this.b;
                int[] iArr = (int[]) this.c;
                if (!l61Var2.R && (ao2Var = s5d.d) != null) {
                    l61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = ao2Var.h();
                        ae4 ae4Var = new ae4(applicationContext, j55.c);
                        String str = (String) ao2Var.e;
                        tfd tfdVar = ae4Var.i;
                        mee meeVar = new mee(tfdVar, str, "/tg-wear-auth/answer", h);
                        tfdVar.b.d(0, meeVar);
                        zpd.a(meeVar, dl5.f).addOnSuccessListener(new ic8((Object) ao2Var, (Object) l61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new q5d(l61Var2, (byte) 0));
                        break;
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                        l61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}
