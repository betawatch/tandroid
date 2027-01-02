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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ppe implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ppe(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ll2 ll2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((ik3) this.b).a((jlb) this.c);
                break;
            case 1:
                CharSequence charSequence = (CharSequence) this.b;
                npa npaVar = (npa) this.c;
                pm.g(charSequence);
                npaVar.run();
                break;
            case 2:
                ny0 ny0Var = (ny0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ny0Var.dismiss();
                if (!zArr[0]) {
                    rd7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 3:
                yxe yxeVar = (yxe) this.b;
                Context context = (Context) this.c;
                if (yxeVar.getParentActivity() != null) {
                    t25 t25Var = new t25(yxeVar.getParentActivity(), null);
                    ((ny0) t25Var.a).x0 = false;
                    LinearLayout j = s98.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(md6.M0(2131752035, null));
                    vd4.x(textView, eve.d5, null, 1, 20.0f);
                    j.addView(textView, f2i.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new a42((byte) 26));
                    ((ny0) t25Var.a).Q = j;
                    ArrayList arrayList = new ArrayList();
                    int size = eve.F.size();
                    while (b2 < size) {
                        dve dveVar = (dve) eve.F.get(b2);
                        i1d i1dVar = dveVar.J;
                        if (i1dVar == null || i1dVar.document != null) {
                            arrayList.add(dveVar);
                        }
                        b2++;
                    }
                    sve sveVar = new sve(context, yxeVar, arrayList, new ArrayList(), t25Var);
                    j.addView(sveVar, f2i.k(0.0f, 7.0f, 0.0f, 1.0f, -1, jq7.d2));
                    sveVar.J1(yxeVar.fragmentView.getMeasuredWidth());
                    yxeVar.showDialog((ny0) t25Var.a);
                    break;
                }
                break;
            case 4:
                d7f d7fVar = (d7f) this.b;
                wp1 wp1Var = (wp1) this.c;
                d7fVar.d();
                ku1 ku1Var = wp1Var.b;
                a5f l0 = a5f.l0(-ku1Var.q6, 0L);
                l0.H = ku1Var;
                ku1Var.presentFragment(l0);
                break;
            case 5:
                abf abfVar = (abf) this.b;
                jgf jgfVar = (jgf) this.c;
                abfVar.e2 = false;
                abfVar.O0();
                jgfVar.O(true);
                abfVar.z0();
                break;
            case 6:
                vaf vafVar = (vaf) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = vafVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(q33.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 7:
                ((icf) this.b).j0((String) this.c);
                break;
            case 8:
                e61 e61Var = (e61) this.b;
                ny0 ny0Var2 = (ny0) this.c;
                if (e61Var.M > 0) {
                    pm.F3(3.0f, e61Var, null);
                    yx0.H.a();
                    break;
                } else {
                    ny0Var2.dismiss();
                    break;
                }
            case 9:
                UndoView undoView = (UndoView) this.b;
                a9c a9cVar = (a9c) this.c;
                int i2 = UndoView.m0;
                undoView.d(true, 1);
                xhe xheVar = new xhe();
                xheVar.msg_id = a9cVar.id;
                e eVar = undoView.s;
                xheVar.peer = eVar.getMessagesController().p1(a9cVar.peer_id);
                eVar.getConnectionsManager().sendRequest(xheVar, new xfa(undoView, (byte) 17), 2);
                break;
            case 10:
                jhf jhfVar = (jhf) this.b;
                File file = (File) this.c;
                Activity X = pm.X(jhfVar.getContext());
                if (X != null) {
                    pm.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    jhfVar.dismiss();
                    break;
                }
                break;
            case 11:
                pif pifVar = (pif) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = pifVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    pifVar.g2.remove(l);
                }
                pifVar.U0();
                pifVar.T1.b(true, hashSet, new iif(pifVar, (byte) 5), null);
                pifVar.c1(true, true);
                pifVar.V0();
                break;
            case 12:
                final pif pifVar2 = (pif) this.b;
                final w8d w8dVar = (w8d) this.c;
                uv5 I = uv5.I(pifVar2.c, pifVar2.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, md6.M0(2131745124, null), new Runnable() { // from class: lif
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        w8d w8dVar2 = w8dVar;
                        pif pifVar3 = pifVar2;
                        switch (b3) {
                            case 0:
                                if (w8dVar2 != null) {
                                    e eVar2 = pifVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", w8dVar2.id);
                                        eVar2.presentFragment(new ku1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        th0 th0Var = new th0();
                                        th0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", w8dVar2.id);
                                            T.showAsSheet(new ku1(bundle2), th0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (w8dVar2 != null) {
                                    e eVar3 = pifVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", w8dVar2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            th0 th0Var2 = new th0();
                                            th0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", w8dVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), th0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, md6.M0(2131747318, null), new Runnable() { // from class: lif
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        w8d w8dVar2 = w8dVar;
                        pif pifVar3 = pifVar2;
                        switch (b3) {
                            case 0:
                                if (w8dVar2 != null) {
                                    e eVar2 = pifVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", w8dVar2.id);
                                        eVar2.presentFragment(new ku1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        th0 th0Var = new th0();
                                        th0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", w8dVar2.id);
                                            T.showAsSheet(new ku1(bundle2), th0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (w8dVar2 != null) {
                                    e eVar3 = pifVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", w8dVar2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            th0 th0Var2 = new th0();
                                            th0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", w8dVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), th0Var2);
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
            case 13:
                ((VideoAds) this.b).lambda$show$18((zvc) this.c, view);
                break;
            case 14:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                break;
            case 15:
                ((rc8) ((rlf) this.b).g).a((String) this.c);
                break;
            case 16:
                ktf ktfVar = (ktf) this.b;
                Activity activity = (Activity) this.c;
                pif pifVar3 = ktfVar.Q;
                if (pifVar3 != null) {
                    pifVar3.dismiss();
                    ktfVar.Q = null;
                }
                pif pifVar4 = new pif(activity, ktfVar.a, new d53());
                w8d w8dVar2 = ktfVar.c;
                long j2 = w8dVar2 != null ? w8dVar2.id : 0L;
                w8d w8dVar3 = ktfVar.d;
                long[] jArr = {j2, w8dVar3 != null ? w8dVar3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    pifVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                pifVar4.b1(false, true);
                pifVar4.s2 = new ar0((byte) 4);
                ktfVar.Q = pifVar4;
                pifVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                gg2 gg2Var = (gg2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                gg2Var.c(z, true);
                break;
            case 18:
                buf bufVar = (buf) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        ktf.n((Activity) context2, bufVar.Q);
                        break;
                    }
                }
                break;
            case 19:
                r71 r71Var = (r71) this.b;
                bvd bvdVar = (bvd) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    r71Var.dismiss();
                    j3g j3gVar = new j3g();
                    j3gVar.v0(bvdVar);
                    T.presentFragment(j3gVar);
                    break;
                }
                break;
            case 20:
                of2 of2Var = (of2) this.b;
                qm7[] qm7VarArr = (qm7[]) this.c;
                of2Var.run();
                qm7VarArr[0].dismiss();
                break;
            case 21:
                gg2 gg2Var2 = (gg2) this.b;
                TextView textView2 = (TextView) this.c;
                gg2Var2.c(!gg2Var2.b(), true);
                textView2.setVisibility(gg2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((q3g) this.b).r0((Context) this.c);
                break;
            case 23:
                ny0 ny0Var3 = (ny0) this.b;
                eyf eyfVar = (eyf) this.c;
                ny0Var3.dismiss();
                eyfVar.run();
                break;
            case 24:
                ny0 ny0Var4 = (ny0) this.b;
                eyf eyfVar2 = (eyf) this.c;
                ny0Var4.dismiss();
                eyfVar2.run();
                break;
            default:
                e61 e61Var2 = (e61) this.b;
                int[] iArr = (int[]) this.c;
                if (!e61Var2.U && (ll2Var = o5g.d) != null) {
                    e61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] j3 = ll2Var.j();
                        mb4 mb4Var = new mb4(applicationContext, c35.c);
                        String str = (String) ll2Var.e;
                        nfg nfgVar = mb4Var.i;
                        vdh vdhVar = new vdh(nfgVar, str, "/tg-wear-auth/answer", j3);
                        nfgVar.b.d(0, vdhVar);
                        spg.a(vdhVar, hjh.f).addOnSuccessListener(new k78((Object) ll2Var, (Object) e61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new m5g(e61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        e61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}
