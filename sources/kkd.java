// default package

import android.app.Activity;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kkd implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kkd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        iq2 iq2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((dq3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((dq3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                uab uabVar = (uab) this.c;
                an.g(charSequence);
                uabVar.run();
                break;
            case 3:
                d01 d01Var = (d01) this.b;
                boolean[] zArr = (boolean[]) this.c;
                d01Var.dismiss();
                if (!zArr[0]) {
                    wp7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                jtd jtdVar = (jtd) this.b;
                Context context = (Context) this.c;
                if (jtdVar.getParentActivity() != null) {
                    xef xefVar = new xef(jtdVar.getParentActivity(), (bqd) null);
                    ((d01) xefVar.b).x0 = false;
                    LinearLayout j = dd9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(oo6.M0(2131752035, null));
                    jl4.w(textView, fqd.d5, null, 1, 20.0f);
                    j.addView(textView, hyg.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new p72((byte) 26));
                    ((d01) xefVar.b).Q = j;
                    ArrayList arrayList = new ArrayList();
                    int size = fqd.F.size();
                    while (b2 < size) {
                        eqd eqdVar = (eqd) fqd.F.get(b2);
                        TLRPC.TL_theme tL_theme = eqdVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(eqdVar);
                        }
                        b2++;
                    }
                    uqd uqdVar = new uqd(context, jtdVar, arrayList, new ArrayList(), xefVar);
                    j.addView(uqdVar, hyg.k(0.0f, 7.0f, 0.0f, 1.0f, -1, q28.d2));
                    uqdVar.J1(jtdVar.fragmentView.getMeasuredWidth());
                    jtdVar.showDialog((d01) xefVar.b);
                    break;
                }
                break;
            case 5:
                a3e a3eVar = (a3e) this.b;
                su1 su1Var = (su1) this.c;
                a3eVar.d();
                qx1 qx1Var = su1Var.a;
                n0e n0 = n0e.n0(-qx1Var.q6, 0L);
                n0.H = qx1Var;
                qx1Var.presentFragment(n0);
                break;
            case 6:
                z6e z6eVar = (z6e) this.b;
                kce kceVar = (kce) this.c;
                z6eVar.e2 = false;
                z6eVar.O0();
                kceVar.O(true);
                z6eVar.z0();
                break;
            case 7:
                t6e t6eVar = (t6e) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = t6eVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(c93.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                pu1 pu1Var = (pu1) this.b;
                ((o8) this.c).d(true);
                d7e.a(pu1Var.getContext(), pu1Var.d);
                break;
            case 9:
                y71 y71Var = (y71) this.b;
                d01 d01Var2 = (d01) this.c;
                if (y71Var.M > 0) {
                    an.F3(3.0f, y71Var, null);
                    oz0.H.a();
                    break;
                } else {
                    d01Var2.dismiss();
                    break;
                }
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.m0;
                undoView.d(1, true);
                jcd jcdVar = new jcd();
                jcdVar.msg_id = message.id;
                e eVar = undoView.s;
                jcdVar.peer = eVar.getMessagesController().q1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(jcdVar, new sia(undoView, (byte) 18), 2);
                break;
            case 11:
                mde mdeVar = (mde) this.b;
                File file = (File) this.c;
                Activity X = an.X(mdeVar.getContext());
                if (X != null) {
                    an.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    mdeVar.dismiss();
                    break;
                }
                break;
            case 12:
                uee ueeVar = (uee) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = ueeVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    ueeVar.g2.remove(l);
                }
                ueeVar.U0();
                ueeVar.T1.b(true, hashSet, new oee(ueeVar, (byte) 5), null);
                ueeVar.c1(true, true);
                ueeVar.V0();
                break;
            case 13:
                final uee ueeVar2 = (uee) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                w66 I = w66.I(ueeVar2.c, ueeVar2.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, oo6.M0(2131745157, null), new Runnable() { // from class: ree
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        uee ueeVar3 = ueeVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ueeVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new qx1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        ti0 ti0Var = new ti0();
                                        ti0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            T.showAsSheet(new qx1(bundle2), ti0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ueeVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            ti0 ti0Var2 = new ti0();
                                            ti0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), ti0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, oo6.M0(2131747351, null), new Runnable() { // from class: ree
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        uee ueeVar3 = ueeVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ueeVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new qx1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        ti0 ti0Var = new ti0();
                                        ti0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            T.showAsSheet(new qx1(bundle2), ti0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ueeVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            ti0 ti0Var2 = new ti0();
                                            ti0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), ti0Var2);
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
            case 14:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                break;
            case 15:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                break;
            case 16:
                jpe jpeVar = (jpe) this.b;
                Activity activity = (Activity) this.c;
                uee ueeVar3 = jpeVar.Q;
                if (ueeVar3 != null) {
                    ueeVar3.dismiss();
                    jpeVar.Q = null;
                }
                uee ueeVar4 = new uee(activity, jpeVar.a, new sa3());
                TLRPC.User user2 = jpeVar.c;
                long j2 = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = jpeVar.d;
                long[] jArr = {j2, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    ueeVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                ueeVar4.b1(false, true);
                ueeVar4.s2 = new js0((byte) 4);
                jpeVar.Q = ueeVar4;
                ueeVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                zk2 zk2Var = (zk2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                zk2Var.c(z, true);
                break;
            case 18:
                dqe dqeVar = (dqe) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        jpe.n((Activity) context2, dqeVar.Q);
                        break;
                    }
                }
                break;
            case 19:
                yue yueVar = (yue) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    yueVar.dismiss();
                    vze vzeVar = new vze();
                    vzeVar.v0(nftitem);
                    T.presentFragment(vzeVar);
                    break;
                }
                break;
            case 20:
                hk2 hk2Var = (hk2) this.b;
                xy7[] xy7VarArr = (xy7[]) this.c;
                hk2Var.run();
                xy7VarArr[0].dismiss();
                break;
            case 21:
                zk2 zk2Var2 = (zk2) this.b;
                TextView textView2 = (TextView) this.c;
                zk2Var2.c(!zk2Var2.b(), true);
                textView2.setVisibility(zk2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((c0f) this.b).r0((Context) this.c);
                break;
            case 23:
                d01 d01Var3 = (d01) this.b;
                jue jueVar = (jue) this.c;
                d01Var3.dismiss();
                jueVar.run();
                break;
            case 24:
                d01 d01Var4 = (d01) this.b;
                jue jueVar2 = (jue) this.c;
                d01Var4.dismiss();
                jueVar2.run();
                break;
            default:
                y71 y71Var2 = (y71) this.b;
                int[] iArr = (int[]) this.c;
                if (!y71Var2.U && (iq2Var = d2f.d) != null) {
                    y71Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = iq2Var.h();
                        zi4 zi4Var = new zi4(applicationContext, tb5.c);
                        String str = (String) iq2Var.e;
                        icf icfVar = zi4Var.i;
                        xag xagVar = new xag(icfVar, str, "/tg-wear-auth/answer", h);
                        icfVar.b.d(0, xagVar);
                        smf.a(xagVar, jgg.e).addOnSuccessListener(new ek8((Object) iq2Var, (Object) y71Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new b2f(y71Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        y71Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}
