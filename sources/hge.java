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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hge implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hge(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        vn2 vn2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((fn3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((fn3) this.b).a((bxb) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                o1b o1bVar = (o1b) this.c;
                nm.g(charSequence);
                o1bVar.run();
                break;
            case 3:
                dz0 dz0Var = (dz0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                dz0Var.dismiss();
                if (!zArr[0]) {
                    mk7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                yoe yoeVar = (yoe) this.b;
                Context context = (Context) this.c;
                if (yoeVar.getParentActivity() != null) {
                    j75 j75Var = new j75(yoeVar.getParentActivity(), (ule) null);
                    ((dz0) j75Var.b).x0 = false;
                    LinearLayout j = y69.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(fj6.M0(2131752035, null));
                    sh4.w(textView, yle.d5, null, 1, 20.0f);
                    j.addView(textView, euh.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new r52((byte) 26));
                    ((dz0) j75Var.b).Q = j;
                    ArrayList arrayList = new ArrayList();
                    int size = yle.F.size();
                    while (b2 < size) {
                        xle xleVar = (xle) yle.F.get(b2);
                        TLRPC.TL_theme tL_theme = xleVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(xleVar);
                        }
                        b2++;
                    }
                    nme nmeVar = new nme(context, yoeVar, arrayList, new ArrayList(), j75Var);
                    j.addView(nmeVar, euh.k(0.0f, 7.0f, 0.0f, 1.0f, -1, ex7.d2));
                    nmeVar.J1(yoeVar.fragmentView.getMeasuredWidth());
                    yoeVar.showDialog((dz0) j75Var.b);
                    break;
                }
                break;
            case 5:
                rye ryeVar = (rye) this.b;
                ht1 ht1Var = (ht1) this.c;
                ryeVar.d();
                yv1 yv1Var = ht1Var.a;
                cwe n0 = cwe.n0(-yv1Var.q6, 0L);
                n0.H = yv1Var;
                yv1Var.presentFragment(n0);
                break;
            case 6:
                r2f r2fVar = (r2f) this.b;
                f8f f8fVar = (f8f) this.c;
                r2fVar.e2 = false;
                r2fVar.O0();
                f8fVar.O(true);
                r2fVar.z0();
                break;
            case 7:
                m2f m2fVar = (m2f) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = m2fVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(i63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                ((a4f) this.b).l0((String) this.c);
                break;
            case 9:
                w61 w61Var = (w61) this.b;
                dz0 dz0Var2 = (dz0) this.c;
                if (w61Var.M > 0) {
                    nm.F3(3.0f, w61Var, null);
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
                o8e o8eVar = new o8e();
                o8eVar.msg_id = message.id;
                e eVar = undoView.s;
                o8eVar.peer = eVar.getMessagesController().p1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(o8eVar, new dra(undoView, (byte) 17), 2);
                break;
            case 11:
                g9f g9fVar = (g9f) this.b;
                File file = (File) this.c;
                Activity X = nm.X(g9fVar.getContext());
                if (X != null) {
                    nm.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    g9fVar.dismiss();
                    break;
                }
                break;
            case 12:
                naf nafVar = (naf) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = nafVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    nafVar.g2.remove(l);
                }
                nafVar.U0();
                nafVar.T1.b(true, hashSet, new gaf(nafVar, (byte) 5), null);
                nafVar.c1(true, true);
                nafVar.V0();
                break;
            case 13:
                final naf nafVar2 = (naf) this.b;
                final k2d k2dVar = (k2d) this.c;
                h16 I = h16.I(nafVar2.c, nafVar2.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, fj6.M0(2131745124, null), new Runnable() { // from class: kaf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        k2d k2dVar2 = k2dVar;
                        naf nafVar3 = nafVar2;
                        switch (b3) {
                            case 0:
                                if (k2dVar2 != null) {
                                    e eVar2 = nafVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", k2dVar2.id);
                                        eVar2.presentFragment(new yv1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        ai0 ai0Var = new ai0();
                                        ai0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", k2dVar2.id);
                                            T.showAsSheet(new yv1(bundle2), ai0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (k2dVar2 != null) {
                                    e eVar3 = nafVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", k2dVar2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            ai0 ai0Var2 = new ai0();
                                            ai0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", k2dVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), ai0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, fj6.M0(2131747318, null), new Runnable() { // from class: kaf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        k2d k2dVar2 = k2dVar;
                        naf nafVar3 = nafVar2;
                        switch (b3) {
                            case 0:
                                if (k2dVar2 != null) {
                                    e eVar2 = nafVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", k2dVar2.id);
                                        eVar2.presentFragment(new yv1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        ai0 ai0Var = new ai0();
                                        ai0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", k2dVar2.id);
                                            T.showAsSheet(new yv1(bundle2), ai0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (k2dVar2 != null) {
                                    e eVar3 = nafVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", k2dVar2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            ai0 ai0Var2 = new ai0();
                                            ai0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", k2dVar2.id);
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
                ((VideoAds) this.b).lambda$show$18((trc) this.c, view);
                break;
            case 16:
                ((fk8) ((odf) this.b).g).a((String) this.c);
                break;
            case 17:
                jlf jlfVar = (jlf) this.b;
                Activity activity = (Activity) this.c;
                naf nafVar3 = jlfVar.Q;
                if (nafVar3 != null) {
                    nafVar3.dismiss();
                    jlfVar.Q = null;
                }
                naf nafVar4 = new naf(activity, jlfVar.a, new x73());
                k2d k2dVar2 = jlfVar.c;
                long j2 = k2dVar2 != null ? k2dVar2.id : 0L;
                k2d k2dVar3 = jlfVar.d;
                long[] jArr = {j2, k2dVar3 != null ? k2dVar3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    nafVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                nafVar4.b1(false, true);
                nafVar4.s2 = new lr0((byte) 4);
                jlfVar.Q = nafVar4;
                nafVar4.show();
                break;
            case 18:
                boolean[] zArr2 = (boolean[]) this.b;
                oi2 oi2Var = (oi2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                oi2Var.c(z, true);
                break;
            case 19:
                amf amfVar = (amf) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        jlf.n((Activity) context2, amfVar.Q);
                        break;
                    }
                }
                break;
            case 20:
                tqf tqfVar = (tqf) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    tqfVar.dismiss();
                    pvf pvfVar = new pvf();
                    pvfVar.v0(nftitem);
                    T.presentFragment(pvfVar);
                    break;
                }
                break;
            case 21:
                wh2 wh2Var = (wh2) this.b;
                kt7[] kt7VarArr = (kt7[]) this.c;
                wh2Var.run();
                kt7VarArr[0].dismiss();
                break;
            case 22:
                oi2 oi2Var2 = (oi2) this.b;
                TextView textView2 = (TextView) this.c;
                oi2Var2.c(!oi2Var2.b(), true);
                textView2.setVisibility(oi2Var2.b() ? 0 : 8);
                break;
            case 23:
                ((xvf) this.b).r0((Context) this.c);
                break;
            case 24:
                dz0 dz0Var3 = (dz0) this.b;
                eqf eqfVar = (eqf) this.c;
                dz0Var3.dismiss();
                eqfVar.run();
                break;
            case 25:
                dz0 dz0Var4 = (dz0) this.b;
                eqf eqfVar2 = (eqf) this.c;
                dz0Var4.dismiss();
                eqfVar2.run();
                break;
            default:
                w61 w61Var2 = (w61) this.b;
                int[] iArr = (int[]) this.c;
                if (!w61Var2.U && (vn2Var = zxf.d) != null) {
                    w61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] l2 = vn2Var.l();
                        if4 if4Var = new if4(applicationContext, t75.c);
                        String str = (String) vn2Var.e;
                        b8g b8gVar = if4Var.i;
                        o6h o6hVar = new o6h(b8gVar, str, "/tg-wear-auth/answer", l2);
                        b8gVar.b.d(0, o6hVar);
                        iig.a(o6hVar, ach.e).addOnSuccessListener(new ue8((Object) vn2Var, (Object) w61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new xxf(w61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        w61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}
