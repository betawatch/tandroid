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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tld implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tld(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jq2 jq2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((eq3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((eq3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                jbb jbbVar = (jbb) this.c;
                an.g(charSequence);
                jbbVar.run();
                break;
            case 3:
                d01 d01Var = (d01) this.b;
                boolean[] zArr = (boolean[]) this.c;
                d01Var.dismiss();
                if (!zArr[0]) {
                    kq7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                tud tudVar = (tud) this.b;
                Context context = (Context) this.c;
                if (tudVar.getParentActivity() != null) {
                    mgf mgfVar = new mgf(tudVar.getParentActivity(), (krd) null);
                    ((d01) mgfVar.b).x0 = false;
                    LinearLayout j = de9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(qo6.M0(2131752035, null));
                    kl4.w(textView, ord.d5, null, 1, 20.0f);
                    j.addView(textView, tzg.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new q72((byte) 26));
                    ((d01) mgfVar.b).Q = j;
                    ArrayList arrayList = new ArrayList();
                    int size = ord.F.size();
                    while (b2 < size) {
                        nrd nrdVar = (nrd) ord.F.get(b2);
                        TLRPC.TL_theme tL_theme = nrdVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(nrdVar);
                        }
                        b2++;
                    }
                    dsd dsdVar = new dsd(context, tudVar, arrayList, new ArrayList(), mgfVar);
                    j.addView(dsdVar, tzg.k(0.0f, 7.0f, 0.0f, 1.0f, -1, e38.d2));
                    dsdVar.J1(tudVar.fragmentView.getMeasuredWidth());
                    tudVar.showDialog((d01) mgfVar.b);
                    break;
                }
                break;
            case 5:
                n4e n4eVar = (n4e) this.b;
                tu1 tu1Var = (tu1) this.c;
                n4eVar.d();
                rx1 rx1Var = tu1Var.a;
                a2e n0 = a2e.n0(-rx1Var.q6, 0L);
                n0.H = rx1Var;
                rx1Var.presentFragment(n0);
                break;
            case 6:
                l8e l8eVar = (l8e) this.b;
                wde wdeVar = (wde) this.c;
                l8eVar.e2 = false;
                l8eVar.O0();
                wdeVar.O(true);
                l8eVar.z0();
                break;
            case 7:
                f8e f8eVar = (f8e) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = f8eVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(d93.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                qu1 qu1Var = (qu1) this.b;
                ((o8) this.c).d(true);
                p8e.a(qu1Var.getContext(), qu1Var.d);
                break;
            case 9:
                z71 z71Var = (z71) this.b;
                d01 d01Var2 = (d01) this.c;
                if (z71Var.M > 0) {
                    an.F3(3.0f, z71Var, null);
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
                tdd tddVar = new tdd();
                tddVar.msg_id = message.id;
                e eVar = undoView.s;
                tddVar.peer = eVar.getMessagesController().q1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tddVar, new sja(undoView, (byte) 18), 2);
                break;
            case 11:
                yee yeeVar = (yee) this.b;
                File file = (File) this.c;
                Activity X = an.X(yeeVar.getContext());
                if (X != null) {
                    an.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    yeeVar.dismiss();
                    break;
                }
                break;
            case 12:
                gge ggeVar = (gge) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = ggeVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    ggeVar.g2.remove(l);
                }
                ggeVar.U0();
                ggeVar.T1.b(true, hashSet, new age(ggeVar, (byte) 5), null);
                ggeVar.c1(true, true);
                ggeVar.V0();
                break;
            case 13:
                final gge ggeVar2 = (gge) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                y66 I = y66.I(ggeVar2.c, ggeVar2.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, qo6.M0(2131745157, null), new Runnable() { // from class: dge
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        gge ggeVar3 = ggeVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ggeVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new rx1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        ti0 ti0Var = new ti0();
                                        ti0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            T.showAsSheet(new rx1(bundle2), ti0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ggeVar3.q1;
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
                I.b(R.drawable.msg_openprofile, qo6.M0(2131747351, null), new Runnable() { // from class: dge
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        gge ggeVar3 = ggeVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ggeVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new rx1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        ti0 ti0Var = new ti0();
                                        ti0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            T.showAsSheet(new rx1(bundle2), ti0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ggeVar3.q1;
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
                yqe yqeVar = (yqe) this.b;
                Activity activity = (Activity) this.c;
                gge ggeVar3 = yqeVar.Q;
                if (ggeVar3 != null) {
                    ggeVar3.dismiss();
                    yqeVar.Q = null;
                }
                gge ggeVar4 = new gge(activity, yqeVar.a, new ta3());
                TLRPC.User user2 = yqeVar.c;
                long j2 = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = yqeVar.d;
                long[] jArr = {j2, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    ggeVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                ggeVar4.b1(false, true);
                ggeVar4.s2 = new js0((byte) 4);
                yqeVar.Q = ggeVar4;
                ggeVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                al2 al2Var = (al2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                al2Var.c(z, true);
                break;
            case 18:
                sre sreVar = (sre) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        yqe.n((Activity) context2, sreVar.Q);
                        break;
                    }
                }
                break;
            case 19:
                mwe mweVar = (mwe) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    mweVar.dismiss();
                    k1f k1fVar = new k1f();
                    k1fVar.v0(nftitem);
                    T.presentFragment(k1fVar);
                    break;
                }
                break;
            case 20:
                ik2 ik2Var = (ik2) this.b;
                lz7[] lz7VarArr = (lz7[]) this.c;
                ik2Var.run();
                lz7VarArr[0].dismiss();
                break;
            case 21:
                al2 al2Var2 = (al2) this.b;
                TextView textView2 = (TextView) this.c;
                al2Var2.c(!al2Var2.b(), true);
                textView2.setVisibility(al2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((r1f) this.b).r0((Context) this.c);
                break;
            case 23:
                d01 d01Var3 = (d01) this.b;
                xve xveVar = (xve) this.c;
                d01Var3.dismiss();
                xveVar.run();
                break;
            case 24:
                d01 d01Var4 = (d01) this.b;
                xve xveVar2 = (xve) this.c;
                d01Var4.dismiss();
                xveVar2.run();
                break;
            default:
                z71 z71Var2 = (z71) this.b;
                int[] iArr = (int[]) this.c;
                if (!z71Var2.U && (jq2Var = s3f.d) != null) {
                    z71Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = jq2Var.h();
                        aj4 aj4Var = new aj4(applicationContext, ub5.c);
                        String str = (String) jq2Var.e;
                        xdf xdfVar = aj4Var.i;
                        mcg mcgVar = new mcg(xdfVar, str, "/tg-wear-auth/answer", h);
                        xdfVar.b.d(0, mcgVar);
                        gof.a(mcgVar, yhg.e).addOnSuccessListener(new fl8((Object) jq2Var, (Object) z71Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new q3f(z71Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        z71Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}
