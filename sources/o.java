// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JsPromptResult;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements fd, RequestTimeDelegate, ds, ga9, vmc, g68, mh7, zac, mz0, qz0, RequestDelegateTimestamp {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // mh7
    public final void A(boolean z) {
        rr0 rr0Var = (rr0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        cv1 i0 = rr0Var.i0();
        if (i0 != null) {
            i0.removeSelfFromStack();
        }
        rr0Var.finishFragment();
        rr0Var.getNotificationCenter().k(lq7.J2, Long.valueOf(rr0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override // vmc
    public final void a(View view, RectF rectF) {
        jl0 jl0Var = (jl0) this.b;
        WeakReference weakReference = (WeakReference) this.c;
        jl0Var.i(rectF.left, rectF.top);
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // qz0
    public final void b(pz0 pz0Var) {
        int i;
        pz0 pz0Var2;
        rz0 rz0Var = (rz0) this.b;
        qz0 qz0Var = (qz0) this.c;
        if (pz0Var.a != 0 || rz0Var.b != 0) {
            qz0Var.b(pz0Var);
            return;
        }
        int i2 = pz0Var.c;
        String probeListenerAudio = i2 > 0 ? NativeInstance.probeListenerAudio(pz0Var.b, i2) : null;
        if (probeListenerAudio == null) {
            pz0Var2 = new pz0(pz0Var.a, pz0Var.b, pz0Var.c, pz0Var.d, 0, pz0Var.f);
        } else {
            String[] split = probeListenerAudio.split("\n");
            try {
                i = Integer.parseInt(split[0]);
            } catch (NumberFormatException unused) {
                i = 0;
            }
            HashMap hashMap = new HashMap();
            for (int i3 = 1; i3 < split.length; i3++) {
                int lastIndexOf = split[i3].lastIndexOf(61);
                if (lastIndexOf > 0) {
                    try {
                        hashMap.put(split[i3].substring(0, lastIndexOf), Integer.valueOf(Integer.parseInt(split[i3].substring(lastIndexOf + 1))));
                    } catch (NumberFormatException unused2) {
                    }
                }
            }
            pz0Var2 = new pz0(pz0Var.a, pz0Var.b, pz0Var.c, pz0Var.d, Math.max(i, 0), hashMap);
        }
        qz0Var.b(pz0Var2);
    }

    @Override // g68
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                tn0 tn0Var = (tn0) obj2;
                tn0 tn0Var2 = (tn0) obj;
                if (i != 1) {
                    if (i != 3) {
                        tn0Var2.a(null);
                        break;
                    }
                } else {
                    tn0Var.a(null);
                    break;
                }
                break;
            default:
                ngc ngcVar = (ngc) obj2;
                ngc ngcVar2 = (ngc) obj;
                if (i != 1) {
                    if (i != 3) {
                        ngcVar2.a(null);
                        break;
                    }
                } else {
                    ngcVar.a(null);
                    break;
                }
                break;
        }
    }

    @Override // mz0
    public final void cancel() {
        h01 h01Var = (h01) this.b;
        h01Var.b.removeCallbacks((z20) this.c);
    }

    @Override // zac
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((at0) this.b).o0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override // ga9
    public final void h(float f, float f2, int i, View view) {
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            ypb ypbVar = oVar.Q0;
            if (ypbVar != null) {
                boolean w = ypbVar.w();
                ypb ypbVar2 = oVar.Q0;
                if (w) {
                    ypbVar2.e(false);
                    return;
                }
                ypbVar2.e(false);
            }
            dx adapter = mVar.getAdapter();
            if ((view instanceof mw) && adapter.F != null) {
                mw mwVar = (mw) view;
                if (oVar.I0 == 0) {
                    if ((!mwVar.c || f >= view.getMeasuredWidth() / 2) && !mwVar.d) {
                        TLObject c2 = ef7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = wec.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new mt(oVar, i2, j));
                        return;
                    }
                    return;
                }
                return;
            }
            if (i < 0 || i >= adapter.d.size()) {
                return;
            }
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
            TL_iv.PageBlock w2 = org.telegram.ui.o.w(pageBlock);
            if (w2 instanceof tw) {
                w2 = ((tw) w2).b;
            }
            if (w2 instanceof TL_iv.pageBlockChannel) {
                ef7.s1(oVar.Y).H3(gd2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                oVar.l(false, true);
                return;
            }
            if (w2 instanceof zw) {
                zw zwVar = (zw) w2;
                oVar.O(zwVar.a.articles.get(zwVar.b).url, null, null);
                return;
            }
            if (w2 instanceof TL_iv.pageBlockDetails) {
                View v = org.telegram.ui.o.v(view);
                if (v instanceof ou) {
                    oVar.d = null;
                    oVar.f = null;
                    if (adapter.e.indexOf(pageBlock) >= 0) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                        pageblockdetails.open = !pageblockdetails.open;
                        int b = adapter.b();
                        adapter.M();
                        int abs = Math.abs(adapter.b() - b);
                        ou ouVar = (ou) v;
                        ouVar.f.a(pageblockdetails.open ? 0.0f : 1.0f);
                        ouVar.invalidate();
                        if (abs != 0) {
                            int i3 = i + 1;
                            if (pageblockdetails.open) {
                                adapter.p(i3, abs);
                            } else {
                                adapter.q(i3, abs);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        j01 j01Var = (j01) this.b;
        ez0 ez0Var = (ez0) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        j01Var.e.execute(new lc7((Object) j01Var, (Object) arrayList, (Object) ez0Var, j2, (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        int i2 = 3600;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                m01 g = idVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new ic(objArr2 == true ? 1 : 0), new p((Object) b1Var, (Object) g, (Object) tL_aiComposeTone, (byte) (objArr == true ? 1 : 0)));
                break;
            case 1:
                ((an) obj2).A(((boolean[]) obj)[0]);
                break;
            case 2:
                TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                ud6 F0 = xd6.D0().F0(b00.i(tL_langPackLanguage.official ? "remote_" : "unofficial_", tL_langPackLanguage.lang_code));
                if (F0 == null) {
                    F0 = new ud6();
                    F0.a = tL_langPackLanguage.native_name;
                    F0.b = tL_langPackLanguage.name;
                    F0.c = tL_langPackLanguage.lang_code;
                    F0.e = tL_langPackLanguage.base_lang_code;
                    F0.f = tL_langPackLanguage.plural_code;
                    F0.g = tL_langPackLanguage.rtl;
                    if (tL_langPackLanguage.official) {
                        F0.d = "remote";
                    } else {
                        F0.d = "unofficial";
                    }
                }
                xd6.D0().c(F0, true, false, false, true, wec.t0, null);
                launchActivity.y0(true);
                break;
            case 3:
                x72 x72Var = (x72) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                boolean z2 = zArr[1];
                gk3 gk3Var = (gk3) x72Var.b;
                ArrayList arrayList = (ArrayList) x72Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z) {
                        gk3Var.getMessagesController().z4(longValue, gk3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z2) {
                        gk3Var.getMessagesController().V(0, longValue, true);
                    }
                    gk3Var.getMessagesController().u(longValue);
                }
                gk3Var.z3(false);
                break;
            case 4:
                idVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                break;
            case 5:
                SharedPreferences.Editor edit = ef7.s1(wec.t0).X3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                break;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((yt2) obj).accept(Boolean.FALSE);
                break;
            case 7:
                oh7 oh7Var = (oh7) obj;
                int i4 = ((int[]) obj2)[0];
                if (i4 == 0) {
                    i2 = 900;
                } else if (i4 != 1) {
                    i2 = i4 == 2 ? 28800 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                oh7Var.a(i2);
                break;
            case 8:
                ni niVar = (ni) obj2;
                ngc ngcVar = (ngc) obj;
                String trim = niVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim) ? false : jj.a.matcher(trim.trim()).matches()) {
                    ngcVar.a(trim);
                    idVar.dismiss();
                    break;
                } else {
                    hl.A3(niVar);
                    break;
                }
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((kt7) obj).getValue();
                if (value >= 0 && value < 16) {
                    encryptedChat.ttl = value;
                } else if (value == 16) {
                    encryptedChat.ttl = 30;
                } else if (value == 17) {
                    encryptedChat.ttl = 60;
                } else if (value == 18) {
                    encryptedChat.ttl = 3600;
                } else if (value == 19) {
                    encryptedChat.ttl = 86400;
                } else if (value == 20) {
                    encryptedChat.ttl = 604800;
                }
                if (i5 != encryptedChat.ttl) {
                    o1a.i(wec.t0).z(encryptedChat, null);
                    uh7 a0 = uh7.a0(wec.t0);
                    a0.a.c(new uf7(a0, encryptedChat, objArr3 == true ? 1 : 0));
                    break;
                }
                break;
            case 10:
                ((mh7) obj2).A(((boolean[]) obj)[0]);
                break;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((ju6) obj).run();
                break;
            case 12:
            case 13:
            case 14:
            case 17:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                boolean[] zArr2 = (boolean[]) obj2;
                JsPromptResult jsPromptResult = (JsPromptResult) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.cancel();
                    break;
                }
                break;
            case 15:
                ty tyVar = (ty) obj2;
                py pyVar = (py) obj;
                try {
                    int parseInt = Integer.parseInt(pyVar.getText().toString().trim());
                    tyVar.c1(parseInt);
                    tyVar.X1.setValue(parseInt);
                    idVar.dismiss();
                    break;
                } catch (Throwable th) {
                    hl.A3(pyVar);
                    ed4.g(th, true);
                    return;
                }
            case 16:
                idVar.dismiss();
                ((w60) obj2).a0((View) obj, true);
                break;
            case 18:
                ((dm0) obj2).i0((HashSet) obj);
                break;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((g6a) obj).run();
                break;
            case 20:
                ((tn0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                break;
            case 25:
                rv0 rv0Var = (rv0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = ef7.s1(rv0Var.N).q1(rv0Var.V);
                ConnectionsManager.getInstance(rv0Var.N).sendRequest(allowsendmessage, new fn0((Object) rv0Var, obj, (Object) idVar, (byte) 8));
                break;
        }
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        hl.d3(new ef2(this.b, j, this.c, (byte) 10));
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }
}
