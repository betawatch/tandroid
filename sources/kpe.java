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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kpe implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kpe(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        hm2 hm2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((ol3) this.b).a((iqb) this.c);
                break;
            case 1:
                CharSequence charSequence = (CharSequence) this.b;
                jua juaVar = (jua) this.c;
                pm.g(charSequence);
                juaVar.run();
                break;
            case 2:
                sy0 sy0Var = (sy0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                sy0Var.dismiss();
                if (!zArr[0]) {
                    gg7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 3:
                uxe uxeVar = (uxe) this.b;
                Context context = (Context) this.c;
                if (uxeVar.getParentActivity() != null) {
                    jt2 jt2Var = new jt2(uxeVar.getParentActivity(), (wue) null);
                    ((sy0) jt2Var.b).x0 = false;
                    LinearLayout j = dd8.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(rf6.M0(2131752035, null));
                    of4.x(textView, ave.d5, null, 1, 20.0f);
                    j.addView(textView, g2i.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new n42((byte) 26));
                    ((sy0) jt2Var.b).Q = j;
                    ArrayList arrayList = new ArrayList();
                    int size = ave.F.size();
                    while (b2 < size) {
                        zue zueVar = (zue) ave.F.get(b2);
                        c1d c1dVar = zueVar.J;
                        if (c1dVar == null || c1dVar.document != null) {
                            arrayList.add(zueVar);
                        }
                        b2++;
                    }
                    ove oveVar = new ove(context, uxeVar, arrayList, new ArrayList(), jt2Var);
                    j.addView(oveVar, g2i.k(0.0f, 7.0f, 0.0f, 1.0f, -1, ws7.d2));
                    oveVar.J1(uxeVar.fragmentView.getMeasuredWidth());
                    uxeVar.showDialog((sy0) jt2Var.b);
                    break;
                }
                break;
            case 4:
                b7f b7fVar = (b7f) this.b;
                gr1 gr1Var = (gr1) this.c;
                b7fVar.d();
                wu1 wu1Var = gr1Var.a;
                y4f m0 = y4f.m0(-wu1Var.q6, 0L);
                m0.H = wu1Var;
                wu1Var.presentFragment(m0);
                break;
            case 5:
                zaf zafVar = (zaf) this.b;
                kgf kgfVar = (kgf) this.c;
                zafVar.e2 = false;
                zafVar.O0();
                kgfVar.O(true);
                zafVar.y0();
                break;
            case 6:
                uaf uafVar = (uaf) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = uafVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(t43.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 7:
                ((hcf) this.b).k0((String) this.c);
                break;
            case 8:
                k61 k61Var = (k61) this.b;
                sy0 sy0Var2 = (sy0) this.c;
                if (k61Var.M > 0) {
                    pm.F3(3.0f, k61Var, null);
                    dy0.H.a();
                    break;
                } else {
                    sy0Var2.dismiss();
                    break;
                }
            case 9:
                UndoView undoView = (UndoView) this.b;
                fac facVar = (fac) this.c;
                int i2 = UndoView.m0;
                undoView.d(true, 1);
                phe pheVar = new phe();
                pheVar.msg_id = facVar.id;
                e eVar = undoView.s;
                pheVar.peer = eVar.getMessagesController().p1(facVar.peer_id);
                eVar.getConnectionsManager().sendRequest(pheVar, new oka(undoView, (byte) 17), 2);
                break;
            case 10:
                khf khfVar = (khf) this.b;
                File file = (File) this.c;
                Activity X = pm.X(khfVar.getContext());
                if (X != null) {
                    pm.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    khfVar.dismiss();
                    break;
                }
                break;
            case 11:
                qif qifVar = (qif) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = qifVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    qifVar.g2.remove(l);
                }
                qifVar.U0();
                qifVar.T1.b(true, hashSet, new jif(qifVar, (byte) 5), null);
                qifVar.c1(true, true);
                qifVar.V0();
                break;
            case 12:
                final qif qifVar2 = (qif) this.b;
                final s8d s8dVar = (s8d) this.c;
                wx5 I = wx5.I(qifVar2.c, qifVar2.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, rf6.M0(2131745124, null), new Runnable() { // from class: mif
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        s8d s8dVar2 = s8dVar;
                        qif qifVar3 = qifVar2;
                        switch (b3) {
                            case 0:
                                if (s8dVar2 != null) {
                                    e eVar2 = qifVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", s8dVar2.id);
                                        eVar2.presentFragment(new wu1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        uh0 uh0Var = new uh0();
                                        uh0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", s8dVar2.id);
                                            T.showAsSheet(new wu1(bundle2), uh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (s8dVar2 != null) {
                                    e eVar3 = qifVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", s8dVar2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            uh0 uh0Var2 = new uh0();
                                            uh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", s8dVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), uh0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, rf6.M0(2131747318, null), new Runnable() { // from class: mif
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        s8d s8dVar2 = s8dVar;
                        qif qifVar3 = qifVar2;
                        switch (b3) {
                            case 0:
                                if (s8dVar2 != null) {
                                    e eVar2 = qifVar3.q1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", s8dVar2.id);
                                        eVar2.presentFragment(new wu1(bundle));
                                        break;
                                    } else {
                                        e T = LaunchActivity.T();
                                        uh0 uh0Var = new uh0();
                                        uh0Var.a = true;
                                        if (T != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", s8dVar2.id);
                                            T.showAsSheet(new wu1(bundle2), uh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (s8dVar2 != null) {
                                    e eVar3 = qifVar3.q1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", s8dVar2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != null) {
                                            uh0 uh0Var2 = new uh0();
                                            uh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", s8dVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle4, null), uh0Var2);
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
                ((VideoAds) this.b).lambda$show$18((cwc) this.c, view);
                break;
            case 14:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                break;
            case 15:
                ((kf8) ((rlf) this.b).g).a((String) this.c);
                break;
            case 16:
                mtf mtfVar = (mtf) this.b;
                Activity activity = (Activity) this.c;
                qif qifVar3 = mtfVar.Q;
                if (qifVar3 != null) {
                    qifVar3.dismiss();
                    mtfVar.Q = null;
                }
                qif qifVar4 = new qif(activity, mtfVar.a, new i63());
                s8d s8dVar2 = mtfVar.c;
                long j2 = s8dVar2 != null ? s8dVar2.id : 0L;
                s8d s8dVar3 = mtfVar.d;
                long[] jArr = {j2, s8dVar3 != null ? s8dVar3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    qifVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                qifVar4.b1(false, true);
                qifVar4.s2 = new dr0((byte) 4);
                mtfVar.Q = qifVar4;
                qifVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                bh2 bh2Var = (bh2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                bh2Var.c(z, true);
                break;
            case 18:
                duf dufVar = (duf) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        mtf.n((Activity) context2, dufVar.Q);
                        break;
                    }
                }
                break;
            case 19:
                x71 x71Var = (x71) this.b;
                wud wudVar = (wud) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    x71Var.dismiss();
                    m3g m3gVar = new m3g();
                    m3gVar.u0(wudVar);
                    T.presentFragment(m3gVar);
                    break;
                }
                break;
            case 20:
                jg2 jg2Var = (jg2) this.b;
                ep7[] ep7VarArr = (ep7[]) this.c;
                jg2Var.run();
                ep7VarArr[0].dismiss();
                break;
            case 21:
                bh2 bh2Var2 = (bh2) this.b;
                TextView textView2 = (TextView) this.c;
                bh2Var2.c(!bh2Var2.b(), true);
                textView2.setVisibility(bh2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((t3g) this.b).q0((Context) this.c);
                break;
            case 23:
                sy0 sy0Var3 = (sy0) this.b;
                hyf hyfVar = (hyf) this.c;
                sy0Var3.dismiss();
                hyfVar.run();
                break;
            case 24:
                sy0 sy0Var4 = (sy0) this.b;
                hyf hyfVar2 = (hyf) this.c;
                sy0Var4.dismiss();
                hyfVar2.run();
                break;
            default:
                k61 k61Var2 = (k61) this.b;
                int[] iArr = (int[]) this.c;
                if (!k61Var2.U && (hm2Var = s5g.d) != null) {
                    k61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] m = hm2Var.m();
                        fd4 fd4Var = new fd4(applicationContext, y45.c);
                        String str = (String) hm2Var.e;
                        rfg rfgVar = fd4Var.i;
                        ceh cehVar = new ceh(rfgVar, str, "/tg-wear-auth/answer", m);
                        rfgVar.b.d(0, cehVar);
                        zpg.a(cehVar, ojh.f).addOnSuccessListener(new da8((Object) hm2Var, (Object) k61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new q5g(k61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        k61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}
