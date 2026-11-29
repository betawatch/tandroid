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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements fe, RequestTimeDelegate, dt, j99, ylc, i58, fh7, cac, l01, p01, RequestDelegateTimestamp {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fh7
    public final void A(boolean z) {
        rs0 rs0Var = (rs0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        zv1 j0 = rs0Var.j0();
        if (j0 != null) {
            j0.removeSelfFromStack();
        }
        rs0Var.finishFragment();
        rs0Var.getNotificationCenter().k(op7.J2, Long.valueOf(rs0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override // ylc
    public final void a(View view, RectF rectF) {
        jm0 jm0Var = (jm0) this.b;
        WeakReference weakReference = (WeakReference) this.c;
        jm0Var.i(rectF.left, rectF.top);
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // p01
    public final void b(o01 o01Var) {
        int i;
        o01 o01Var2;
        q01 q01Var = (q01) this.b;
        p01 p01Var = (p01) this.c;
        if (o01Var.a != 0 || q01Var.b != 0) {
            p01Var.b(o01Var);
            return;
        }
        int i2 = o01Var.c;
        String probeListenerAudio = i2 > 0 ? NativeInstance.probeListenerAudio(o01Var.b, i2) : null;
        if (probeListenerAudio == null) {
            o01Var2 = new o01(o01Var.a, o01Var.b, o01Var.c, o01Var.d, 0, o01Var.f);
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
            o01Var2 = new o01(o01Var.a, o01Var.b, o01Var.c, o01Var.d, Math.max(i, 0), hashMap);
        }
        p01Var.b(o01Var2);
    }

    @Override // i58
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                to0 to0Var = (to0) obj2;
                to0 to0Var2 = (to0) obj;
                if (i != 1) {
                    if (i != 3) {
                        to0Var2.a(null);
                        break;
                    }
                } else {
                    to0Var.a(null);
                    break;
                }
                break;
            default:
                rfc rfcVar = (rfc) obj2;
                rfc rfcVar2 = (rfc) obj;
                if (i != 1) {
                    if (i != 3) {
                        rfcVar2.a(null);
                        break;
                    }
                } else {
                    rfcVar.a(null);
                    break;
                }
                break;
        }
    }

    @Override // l01
    public final void cancel() {
        g11 g11Var = (g11) this.b;
        g11Var.b.removeCallbacks((x30) this.c);
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            cpb cpbVar = oVar.Q0;
            if (cpbVar != null) {
                boolean w = cpbVar.w();
                cpb cpbVar2 = oVar.Q0;
                if (w) {
                    cpbVar2.e(false);
                    return;
                }
                cpbVar2.e(false);
            }
            ey adapter = mVar.getAdapter();
            if ((view instanceof mx) && adapter.F != null) {
                mx mxVar = (mx) view;
                if (oVar.I0 == 0) {
                    if ((!mxVar.c || f >= view.getMeasuredWidth() / 2) && !mxVar.d) {
                        TLObject d2 = ye7.t1(oVar.Y).d2("previews");
                        if (d2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) d2);
                            return;
                        }
                        int i2 = aec.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new mu(oVar, i2, j));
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
            if (w2 instanceof tx) {
                w2 = ((tx) w2).b;
            }
            if (w2 instanceof TL_iv.pageBlockChannel) {
                ye7.t1(oVar.Y).I3(de2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                oVar.l(false, true);
                return;
            }
            if (w2 instanceof zx) {
                zx zxVar = (zx) w2;
                oVar.O(zxVar.a.articles.get(zxVar.b).url, null, null);
                return;
            }
            if (w2 instanceof TL_iv.pageBlockDetails) {
                View v = org.telegram.ui.o.v(view);
                if (v instanceof ov) {
                    oVar.d = null;
                    oVar.f = null;
                    if (adapter.e.indexOf(pageBlock) >= 0) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                        pageblockdetails.open = !pageblockdetails.open;
                        int b = adapter.b();
                        adapter.M();
                        int abs = Math.abs(adapter.b() - b);
                        ov ovVar = (ov) v;
                        ovVar.f.a(pageblockdetails.open ? 0.0f : 1.0f);
                        ovVar.invalidate();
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

    @Override // cac
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((au0) this.b).p0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        i11 i11Var = (i11) this.b;
        d01 d01Var = (d01) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        i11Var.e.execute(new gc7((Object) i11Var, (Object) arrayList, (Object) d01Var, j2, (byte) 3));
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fe
    public final void v(ie ieVar, int i) {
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
                l11 g = ieVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new lc(objArr2 == true ? 1 : 0), new p((Object) b1Var, (Object) g, (Object) tL_aiComposeTone, (byte) (objArr == true ? 1 : 0)));
                break;
            case 1:
                ((ao) obj2).A(((boolean[]) obj)[0]);
                break;
            case 2:
                TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                ld6 F0 = nd6.D0().F0(b10.i(tL_langPackLanguage.official ? "remote_" : "unofficial_", tL_langPackLanguage.lang_code));
                if (F0 == null) {
                    F0 = new ld6();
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
                nd6.D0().c(F0, true, false, false, true, aec.t0, null);
                launchActivity.y0(true);
                break;
            case 3:
                t82 t82Var = (t82) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                boolean z2 = zArr[1];
                bl3 bl3Var = (bl3) t82Var.b;
                ArrayList arrayList = (ArrayList) t82Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z) {
                        bl3Var.getMessagesController().A4(longValue, bl3Var.getMessagesController().Y1(l), null, null, false);
                    }
                    if (z2) {
                        bl3Var.getMessagesController().V(0, longValue, true);
                    }
                    bl3Var.getMessagesController().u(longValue);
                }
                bl3Var.A3(false);
                break;
            case 4:
                ieVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                break;
            case 5:
                SharedPreferences.Editor edit = ye7.t1(aec.t0).X3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                break;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((uu2) obj).accept(Boolean.FALSE);
                break;
            case 7:
                hh7 hh7Var = (hh7) obj;
                int i4 = ((int[]) obj2)[0];
                if (i4 == 0) {
                    i2 = 900;
                } else if (i4 != 1) {
                    i2 = i4 == 2 ? 28800 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                hh7Var.a(i2);
                break;
            case 8:
                nj njVar = (nj) obj2;
                rfc rfcVar = (rfc) obj;
                String trim = njVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim) ? false : jk.a.matcher(trim.trim()).matches()) {
                    rfcVar.a(trim);
                    ieVar.dismiss();
                    break;
                } else {
                    hm.z3(njVar);
                    break;
                }
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((ns7) obj).getValue();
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
                    p0a.i(aec.t0).z(encryptedChat, null);
                    nh7 a0 = nh7.a0(aec.t0);
                    a0.a.c(new of7(a0, encryptedChat, objArr3 == true ? 1 : 0));
                    break;
                }
                break;
            case 10:
                ((fh7) obj2).A(((boolean[]) obj)[0]);
                break;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((bu6) obj).run();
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
                tz tzVar = (tz) obj2;
                pz pzVar = (pz) obj;
                try {
                    int parseInt = Integer.parseInt(pzVar.getText().toString().trim());
                    tzVar.c1(parseInt);
                    tzVar.X1.setValue(parseInt);
                    ieVar.dismiss();
                    break;
                } catch (Throwable th) {
                    hm.z3(pzVar);
                    fd4.g(th, true);
                    return;
                }
            case 16:
                ieVar.dismiss();
                ((w70) obj2).b0((View) obj, true);
                break;
            case 18:
                ((dn0) obj2).j0((HashSet) obj);
                break;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((g5a) obj).run();
                break;
            case 20:
                ((to0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                break;
            case 25:
                qw0 qw0Var = (qw0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = ye7.t1(qw0Var.N).r1(qw0Var.V);
                ConnectionsManager.getInstance(qw0Var.N).sendRequest(allowsendmessage, new fo0((Object) qw0Var, obj, (Object) ieVar, (byte) 8));
                break;
        }
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        hm.c3(new ag2(this.b, j, this.c, (byte) 10));
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
