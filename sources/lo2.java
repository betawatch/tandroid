// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo2 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lo2(xjf xjfVar, e eVar, int i, jw7 jw7Var) {
        this.a = (byte) 2;
        this.d = xjfVar;
        this.c = eVar;
        this.b = i;
        this.e = jw7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        char c = 1;
        Object[] objArr = 0;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                e eVar = (e) obj4;
                jlb jlbVar = (jlb) obj3;
                long j = ((jlb) obj2).id;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                boolean T = lc2.T(jlbVar);
                int i2 = this.b;
                if (T) {
                    long j2 = jlbVar.id;
                    rd7.w1(i2).b3(-j2, j, false, booleanValue, new e00((Object) eVar, j2, (byte) (c == true ? 1 : 0)));
                    break;
                } else {
                    bf bfVar = new bf(3, null, eVar.getContext());
                    bfVar.r(250L);
                    rd7.w1(i2).R(eVar.getParentActivity(), jlbVar.id, eVar, new mo2(bfVar, eVar, i2, j, booleanValue), null);
                    break;
                }
            case 1:
                wy3 wy3Var = (wy3) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = wy3Var.l1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    wy3Var.dismiss();
                    w31.g(eVar2, new f1b(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    break;
                }
                break;
            case 2:
                e eVar3 = (e) obj4;
                jw7 jw7Var = (jw7) obj2;
                ((xjf) obj3).a(Boolean.FALSE);
                if (((Boolean) obj).booleanValue()) {
                    if (LaunchActivity.T() != eVar3 || yhf.w0 != i) {
                        w31 Q = d41.Y().Q(R.raw.contact_check, 36, md6.M0(2131749169, null));
                        Q.j = 5000;
                        Q.j();
                        break;
                    } else {
                        jw7Var.run();
                        break;
                    }
                } else {
                    w31 Q2 = d41.Y().Q(R.raw.error, 36, md6.M0(2131749168, null));
                    Q2.j = 5000;
                    Q2.j();
                    break;
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                y06 y06Var = (y06) obj3;
                Long l = (Long) obj2;
                g0d g0dVar = (g0d) obj;
                String str = LaunchActivity.I1;
                try {
                    y06Var.run();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                LaunchActivity.R();
                if (g0dVar == null) {
                    d41 Y = d41.Y();
                    if (Y != null) {
                        sr2.u(null, 2131744113, Y, R.raw.story_bomb2, 36);
                        break;
                    }
                } else {
                    Bundle bundle = new Bundle();
                    if (l.longValue() > 0) {
                        bundle.putLong("user_id", l.longValue());
                        bundle.putBoolean("my_profile", l.longValue() == yhf.h(launchActivity.S).e());
                    } else {
                        bundle.putLong("chat_id", -l.longValue());
                    }
                    bundle.putInt("open_story_album_id", i);
                    launchActivity.u0(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 4:
                kxc kxcVar = (kxc) obj4;
                String str2 = (String) obj3;
                nqa nqaVar = (nqa) obj2;
                if (((Boolean) obj).booleanValue()) {
                    nva.v(i, false).O(kxcVar.slug);
                    nqaVar.run();
                    ww7.x(kxcVar, md6.a0(null, null, 2131749284, str2), null);
                    break;
                } else {
                    ww7.q(i, kxcVar.slug, false);
                    ww7.x(kxcVar, md6.a0(null, null, 2131749484, str2), null);
                    break;
                }
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                fcf fcfVar = (fcf) obj3;
                n57 n57Var = (n57) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (i == photoViewer.S4) {
                    photoViewer.q5 = str3;
                    if (!fcfVar.w() || !fcfVar.c(n57Var, photoViewer.q5)) {
                        photoViewer.s0.u(19);
                        photoViewer.s0.u(20);
                        break;
                    } else {
                        boolean z = photoViewer.p5;
                        t7 t7Var = photoViewer.s0;
                        if (z) {
                            t7Var.T(20);
                            photoViewer.s0.u(19);
                            break;
                        } else {
                            t7Var.T(19);
                            photoViewer.s0.u(20);
                            break;
                        }
                    }
                }
                break;
            case 6:
                wl9 wl9Var = (wl9) obj4;
                em0 em0Var = (em0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == wl9Var.M && wl9Var.y == em0Var) {
                    Editable text = wl9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (qj2 qj2Var : (qj2[]) text.getSpans(0, text.length(), qj2.class)) {
                            text.removeSpan(qj2Var);
                        }
                        qj2[] qj2VarArr = (qj2[]) spannableString.getSpans(0, spannableString.length(), qj2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < qj2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(qj2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(qj2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(qj2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        wl9Var.L = str4;
                        break;
                    }
                }
                break;
            case 7:
                bta btaVar = (bta) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                rq6 rq6Var = (rq6) obj2;
                if (((Boolean) obj).booleanValue()) {
                    btaVar.h2(arrayList2, i + 1, rq6Var);
                    break;
                }
                break;
            case 8:
                bta btaVar2 = (bta) obj4;
                rq6 rq6Var2 = (rq6) obj3;
                kxc kxcVar2 = (kxc) obj2;
                if (((Boolean) obj).booleanValue()) {
                    pm.i3(new kq1((Object) kxcVar2.slug, this.b, (Object) new qe9(btaVar2, rq6Var2, (byte) 16), 0, (byte) 12), bta.E3[0]);
                    break;
                } else {
                    btaVar2.v2();
                    rq6Var2.a(Boolean.FALSE);
                    break;
                }
            case 9:
                a61 a61Var = (a61) obj4;
                Context context = (Context) obj3;
                ave aveVar = (ave) obj2;
                btc btcVar = (btc) obj;
                if (btcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a61Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) b61.b(md6.M0(2131744636, null), new yba(this.b, (Object) context, (Object) aveVar, (Object) btcVar, (byte) 7), aveVar, null));
                    a61Var.setText(spannableStringBuilder);
                    break;
                }
                break;
            case 10:
                qaf qafVar = (qaf) obj4;
                String str5 = (String) obj3;
                h1d h1dVar = (h1d) obj2;
                String str6 = (String) obj;
                int i4 = qafVar.R1;
                int i5 = this.b;
                if (i5 == i4) {
                    String i6 = LocalTranslate.i(str6);
                    if (i6 == null) {
                        if (qafVar.N1) {
                            qafVar.dismiss();
                            break;
                        } else {
                            jaf jafVar = qafVar.v1.f;
                            String str7 = qafVar.u1;
                            qafVar.t1 = str7;
                            jafVar.setText(qaf.H0(str7, null, null));
                            break;
                        }
                    } else if (i6.equals(str5)) {
                        qafVar.N1 = false;
                        qafVar.y1.setText(qafVar.J0(h1dVar));
                        qafVar.S0();
                        qafVar.G1.D(qafVar.x1);
                        break;
                    } else {
                        LocalTranslate.d(i6, str5, new z9f(qafVar, i5, h1dVar, i6, str5, (byte) 0), new aaf(qafVar, i5, objArr == true ? 1 : 0));
                        break;
                    }
                }
                break;
            case 11:
                vv7 vv7Var = (vv7) obj3;
                x55 x55Var = (x55) obj2;
                xjf xjfVar = (xjf) obj;
                if (bjf.c(i, (String) obj4)) {
                    vv7Var.dismiss();
                    xjfVar.a(null);
                    break;
                } else {
                    xjfVar.a(x55Var);
                    break;
                }
            case 12:
                String str8 = (String) obj4;
                w8d w8dVar = (w8d) obj3;
                vv7 vv7Var2 = (vv7) obj2;
                String str9 = (String) obj;
                if ("WALLET_SEND_UNCERTAIN".equals(str9)) {
                    bjf.h(i, str8, w8dVar.id);
                    ajf.j(ajf.k(), str9);
                    break;
                } else {
                    bjf.a(i, str8);
                    ajf.j(vv7Var2.j(), str9);
                    break;
                }
            default:
                DictationAsr.D0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((xjf) obj2).a(Integer.valueOf(i));
                break;
        }
    }

    public /* synthetic */ lo2(ny0 ny0Var, Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = ny0Var;
        this.d = obj;
        this.b = i;
        this.e = obj2;
    }

    public /* synthetic */ lo2(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ lo2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ lo2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
