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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lde implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lde(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        un2 un2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((en3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((en3) this.b).a((tub) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                r0b r0bVar = (r0b) this.c;
                nm.g(charSequence);
                r0bVar.run();
                break;
            case 3:
                dz0 dz0Var = (dz0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                dz0Var.dismiss();
                if (!zArr[0]) {
                    gj7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                zle zleVar = (zle) this.b;
                Context context = (Context) this.c;
                if (zleVar.getParentActivity() != null) {
                    i75 i75Var = new i75(zleVar.getParentActivity(), (wie) null);
                    ((dz0) i75Var.b).x0 = false;
                    LinearLayout j = g59.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(ki6.M0(2131752035, null));
                    rh4.w(textView, aje.d5, null, 1, 20.0f);
                    j.addView(textView, nqh.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new q52((byte) 26));
                    ((dz0) i75Var.b).Q = j;
                    ArrayList arrayList = new ArrayList();
                    int size = aje.F.size();
                    while (b2 < size) {
                        zie zieVar = (zie) aje.F.get(b2);
                        TLRPC.TL_theme tL_theme = zieVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(zieVar);
                        }
                        b2++;
                    }
                    pje pjeVar = new pje(context, zleVar, arrayList, new ArrayList(), i75Var);
                    j.addView(pjeVar, nqh.k(0.0f, 7.0f, 0.0f, 1.0f, -1, yv7.d2));
                    pjeVar.J1(zleVar.fragmentView.getMeasuredWidth());
                    zleVar.showDialog((dz0) i75Var.b);
                    break;
                }
                break;
            case 5:
                nve nveVar = (nve) this.b;
                ft1 ft1Var = (ft1) this.c;
                nveVar.d();
                yv1 yv1Var = ft1Var.a;
                zse n0 = zse.n0(-yv1Var.q6, 0L);
                n0.H = yv1Var;
                yv1Var.presentFragment(n0);
                break;
            case 6:
                ize izeVar = (ize) this.b;
                o4f o4fVar = (o4f) this.c;
                izeVar.e2 = false;
                izeVar.O0();
                o4fVar.O(true);
                izeVar.z0();
                break;
            case 7:
                dze dzeVar = (dze) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = dzeVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(h63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                ct1 ct1Var = (ct1) this.b;
                ((m8) this.c).d(true);
                mze.a(ct1Var.getContext(), ct1Var.d);
                break;
            case 9:
                v61 v61Var = (v61) this.b;
                dz0 dz0Var2 = (dz0) this.c;
                if (v61Var.M > 0) {
                    nm.F3(3.0f, v61Var, null);
                    oy0.H.a();
                    break;
                } else {
                    dz0Var2.dismiss();
                    break;
                }
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.m0;
                undoView.d(1, true);
                r5e r5eVar = new r5e();
                r5eVar.msg_id = message.id;
                e eVar = undoView.s;
                r5eVar.peer = eVar.getMessagesController().p1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(r5eVar, new kpa(undoView, (byte) 17), 2);
                break;
            case 11:
                o5f o5fVar = (o5f) this.b;
                File file = (File) this.c;
                Activity X = nm.X(o5fVar.getContext());
                if (X != null) {
                    nm.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    o5fVar.dismiss();
                    break;
                }
                break;
            case 12:
                u6f u6fVar = (u6f) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = u6fVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    u6fVar.g2.remove(l);
                }
                u6fVar.U0();
                u6fVar.T1.b(true, hashSet, new o6f(u6fVar, (byte) 5), null);
                u6fVar.c1(true, true);
                u6fVar.V0();
                break;
            case 13:
                final u6f u6fVar2 = (u6f) this.b;
                final qzc qzcVar = (qzc) this.c;
                g16 I = g16.I(u6fVar2.c, u6fVar2.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ki6.M0(2131745157, null), new Runnable() { // from class: r6f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        qzc qzcVar2 = qzcVar;
                        u6f u6fVar3 = u6fVar2;
                        switch (b3) {
                            case 0:
                                if (qzcVar2 != null) {
                                    e eVar2 = u6fVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", qzcVar2.id);
                                        eVar2.presentFragment(new yv1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        ai0 ai0Var = new ai0();
                                        ai0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", qzcVar2.id);
                                            T.showAsSheet(new yv1(bundle2), ai0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (qzcVar2 != null) {
                                    e eVar3 = u6fVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", qzcVar2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            ai0 ai0Var2 = new ai0();
                                            ai0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", qzcVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), ai0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, ki6.M0(2131747351, null), new Runnable() { // from class: r6f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        qzc qzcVar2 = qzcVar;
                        u6f u6fVar3 = u6fVar2;
                        switch (b3) {
                            case 0:
                                if (qzcVar2 != null) {
                                    e eVar2 = u6fVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", qzcVar2.id);
                                        eVar2.presentFragment(new yv1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        ai0 ai0Var = new ai0();
                                        ai0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", qzcVar2.id);
                                            T.showAsSheet(new yv1(bundle2), ai0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (qzcVar2 != null) {
                                    e eVar3 = u6fVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", qzcVar2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            ai0 ai0Var2 = new ai0();
                                            ai0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", qzcVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), ai0Var2);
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
                ((VideoAds) this.b).lambda$show$18((bpc) this.c, view);
                break;
            case 16:
                lhf lhfVar = (lhf) this.b;
                Activity activity = (Activity) this.c;
                u6f u6fVar3 = lhfVar.Q;
                if (u6fVar3 != null) {
                    u6fVar3.dismiss();
                    lhfVar.Q = null;
                }
                u6f u6fVar4 = new u6f(activity, lhfVar.a, new w73());
                qzc qzcVar2 = lhfVar.c;
                long j2 = qzcVar2 != null ? qzcVar2.id : 0L;
                qzc qzcVar3 = lhfVar.d;
                long[] jArr = {j2, qzcVar3 != null ? qzcVar3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    u6fVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                u6fVar4.b1(false, true);
                u6fVar4.s2 = new lr0((byte) 4);
                lhfVar.Q = u6fVar4;
                u6fVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                ni2 ni2Var = (ni2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ni2Var.c(z, true);
                break;
            case 18:
                eif eifVar = (eif) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        lhf.n((Activity) context2, eifVar.Q);
                        break;
                    }
                }
                break;
            case 19:
                zmf zmfVar = (zmf) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    zmfVar.dismiss();
                    wrf wrfVar = new wrf();
                    wrfVar.v0(nftitem);
                    T.presentFragment(wrfVar);
                    break;
                }
                break;
            case 20:
                vh2 vh2Var = (vh2) this.b;
                fs7[] fs7VarArr = (fs7[]) this.c;
                vh2Var.run();
                fs7VarArr[0].dismiss();
                break;
            case 21:
                ni2 ni2Var2 = (ni2) this.b;
                TextView textView2 = (TextView) this.c;
                ni2Var2.c(!ni2Var2.b(), true);
                textView2.setVisibility(ni2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((dsf) this.b).r0((Context) this.c);
                break;
            case 23:
                dz0 dz0Var3 = (dz0) this.b;
                kmf kmfVar = (kmf) this.c;
                dz0Var3.dismiss();
                kmfVar.run();
                break;
            case 24:
                dz0 dz0Var4 = (dz0) this.b;
                kmf kmfVar2 = (kmf) this.c;
                dz0Var4.dismiss();
                kmfVar2.run();
                break;
            default:
                v61 v61Var2 = (v61) this.b;
                int[] iArr = (int[]) this.c;
                if (!v61Var2.U && (un2Var = cuf.d) != null) {
                    v61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] l2 = un2Var.l();
                        hf4 hf4Var = new hf4(applicationContext, s75.c);
                        String str = (String) un2Var.e;
                        h4g h4gVar = hf4Var.i;
                        u2h u2hVar = new u2h(h4gVar, str, "/tg-wear-auth/answer", l2);
                        h4gVar.b.d(0, u2hVar);
                        peg.a(u2hVar, g8h.e).addOnSuccessListener(new bd8((Object) un2Var, (Object) v61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new auf(v61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        v61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}
