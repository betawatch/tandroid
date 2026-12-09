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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements vd, RequestTimeDelegate, bt, we9, nrc, ua8, dl7, rfc, u01, y01, RequestDelegateTimestamp {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // nrc
    public final void a(View view, RectF rectF) {
        qm0 qm0Var = (qm0) this.b;
        WeakReference weakReference = (WeakReference) this.c;
        qm0Var.i(rectF.left, rectF.top);
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // y01
    public final void b(x01 x01Var) {
        int i;
        x01 x01Var2;
        z01 z01Var = (z01) this.b;
        y01 y01Var = (y01) this.c;
        if (x01Var.a != 0 || z01Var.b != 0) {
            y01Var.b(x01Var);
            return;
        }
        int i2 = x01Var.c;
        String probeListenerAudio = i2 > 0 ? NativeInstance.probeListenerAudio(x01Var.b, i2) : null;
        if (probeListenerAudio == null) {
            x01Var2 = new x01(x01Var.a, x01Var.b, x01Var.c, x01Var.d, 0, x01Var.f);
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
            x01Var2 = new x01(x01Var.a, x01Var.b, x01Var.c, x01Var.d, Math.max(i, 0), hashMap);
        }
        y01Var.b(x01Var2);
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            pub pubVar = oVar.Q0;
            if (pubVar != null) {
                boolean w = pubVar.w();
                pub pubVar2 = oVar.Q0;
                if (w) {
                    pubVar2.e(false);
                    return;
                }
                pubVar2.e(false);
            }
            ay adapter = mVar.getAdapter();
            if ((view instanceof jx) && adapter.F != null) {
                jx jxVar = (jx) view;
                if (oVar.I0 == 0) {
                    if ((!jxVar.c || f >= view.getMeasuredWidth() / 2) && !jxVar.d) {
                        TLObject c2 = xi7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = njc.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new ju(oVar, i2, j));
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
            if (w2 instanceof qx) {
                w2 = ((qx) w2).b;
            }
            if (w2 instanceof TL_iv.pageBlockChannel) {
                xi7.s1(oVar.Y).I3(we2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                oVar.l(false, true);
                return;
            }
            if (w2 instanceof wx) {
                wx wxVar = (wx) w2;
                oVar.O(wxVar.a.articles.get(wxVar.b).url, null, null);
                return;
            }
            if (w2 instanceof TL_iv.pageBlockDetails) {
                View v = org.telegram.ui.o.v(view);
                if (v instanceof lv) {
                    oVar.d = null;
                    oVar.f = null;
                    if (adapter.e.indexOf(pageBlock) >= 0) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                        pageblockdetails.open = !pageblockdetails.open;
                        int b = adapter.b();
                        adapter.M();
                        int abs = Math.abs(adapter.b() - b);
                        lv lvVar = (lv) v;
                        lvVar.f.a(pageblockdetails.open ? 0.0f : 1.0f);
                        lvVar.invalidate();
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

    @Override // u01
    public final void cancel() {
        p11 p11Var = (p11) this.b;
        p11Var.b.removeCallbacks((f40) this.c);
    }

    @Override // ua8
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                bp0 bp0Var = (bp0) obj2;
                bp0 bp0Var2 = (bp0) obj;
                if (i != 1) {
                    if (i != 3) {
                        bp0Var2.a(null);
                        break;
                    }
                } else {
                    bp0Var.a(null);
                    break;
                }
                break;
            default:
                glc glcVar = (glc) obj2;
                glc glcVar2 = (glc) obj;
                if (i != 1) {
                    if (i != 3) {
                        glcVar2.a(null);
                        break;
                    }
                } else {
                    glcVar.a(null);
                    break;
                }
                break;
        }
    }

    @Override // dl7
    public final void g(boolean z) {
        zs0 zs0Var = (zs0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        kw1 j0 = zs0Var.j0();
        if (j0 != null) {
            j0.removeSelfFromStack();
        }
        zs0Var.finishFragment();
        zs0Var.getNotificationCenter().k(dv7.L2, Long.valueOf(zs0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override // rfc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((ju0) this.b).p0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void m(de deVar, int i) {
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
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new tc(objArr2 == true ? 1 : 0), new p((Object) b1Var, (Object) h, (Object) tL_aiComposeTone, (byte) (objArr == true ? 1 : 0)));
                break;
            case 1:
                ((zn) obj2).g(((boolean[]) obj)[0]);
                break;
            case 2:
                TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                hh6 F0 = kh6.D0().F0(k10.i(tL_langPackLanguage.official ? "remote_" : "unofficial_", tL_langPackLanguage.lang_code));
                if (F0 == null) {
                    F0 = new hh6();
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
                kh6.D0().c(F0, true, false, false, true, njc.t0, null);
                launchActivity.y0(true);
                break;
            case 3:
                n92 n92Var = (n92) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                boolean z2 = zArr[1];
                bm3 bm3Var = (bm3) n92Var.b;
                ArrayList arrayList = (ArrayList) n92Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z) {
                        bm3Var.getMessagesController().A4(longValue, bm3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z2) {
                        bm3Var.getMessagesController().V(0, longValue, true);
                    }
                    bm3Var.getMessagesController().u(longValue);
                }
                bm3Var.z3(false);
                break;
            case 4:
                deVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                break;
            case 5:
                SharedPreferences.Editor edit = xi7.s1(njc.t0).Z3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                break;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((vv2) obj).accept(Boolean.FALSE);
                break;
            case 7:
                fl7 fl7Var = (fl7) obj;
                int i4 = ((int[]) obj2)[0];
                if (i4 == 0) {
                    i2 = 900;
                } else if (i4 != 1) {
                    i2 = i4 == 2 ? 28800 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                fl7Var.a(i2);
                break;
            case 8:
                hj hjVar = (hj) obj2;
                glc glcVar = (glc) obj;
                String trim = hjVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim) ? false : dk.a.matcher(trim.trim()).matches()) {
                    glcVar.a(trim);
                    deVar.dismiss();
                    break;
                } else {
                    bm.C3(hjVar);
                    break;
                }
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((by7) obj).getValue();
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
                    t5a.i(njc.t0).z(encryptedChat, null);
                    ml7 a0 = ml7.a0(njc.t0);
                    a0.a.b(new lj7(a0, encryptedChat, objArr3 == true ? 1 : 0));
                    break;
                }
                break;
            case 10:
                ((dl7) obj2).g(((boolean[]) obj)[0]);
                break;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((wx6) obj).run();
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
                e00 e00Var = (e00) obj2;
                a00 a00Var = (a00) obj;
                try {
                    int parseInt = Integer.parseInt(a00Var.getText().toString().trim());
                    e00Var.W0(parseInt);
                    e00Var.T1.setValue(parseInt);
                    deVar.dismiss();
                    break;
                } catch (Throwable th) {
                    bm.C3(a00Var);
                    mf4.g(th, true);
                    return;
                }
            case 16:
                deVar.dismiss();
                ((e80) obj2).b0((View) obj, true);
                break;
            case 18:
                ((ln0) obj2).j0((HashSet) obj);
                break;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((maa) obj).run();
                break;
            case 20:
                ((bp0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                break;
            case 25:
                zw0 zw0Var = (zw0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = xi7.s1(zw0Var.N).q1(zw0Var.V);
                ConnectionsManager.getInstance(zw0Var.N).sendRequest(allowsendmessage, new no0((Object) zw0Var, obj, (Object) deVar, (byte) 8));
                break;
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        r11 r11Var = (r11) this.b;
        m01 m01Var = (m01) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        r11Var.e.execute(new eg7((Object) r11Var, (Object) arrayList, (Object) m01Var, j2, (byte) 3));
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        bm.f3(new tg2(this.b, j, this.c, (byte) 10));
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
