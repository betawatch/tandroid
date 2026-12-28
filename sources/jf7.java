// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.RectF;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jf7(q77 q77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, gj7 gj7Var, xl7 xl7Var) {
        this.a = (byte) 21;
        this.c = q77Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = gj7Var;
        this.f = xl7Var;
    }

    private final void a() {
        zu7 zu7Var = (zu7) this.b;
        uu7 uu7Var = (uu7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        zu7Var.g.remove(uu7Var);
        if (uu7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof ied ? ((ied) tLObject).result : null;
        if (tL_error != null) {
            g59.r(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                zu7Var.l = true;
            }
        }
        byte b = 0;
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = uu7Var.b[i];
            if (uu7Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                zu7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    zu7Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    xu7 b2 = xu7.b(zu7Var.a);
                    String str4 = (String) zu7Var.c.get(zu7.g(message));
                    b2.getClass();
                    yu7 yu7Var = new yu7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    yu7Var.a = str4;
                    yu7Var.b = tL_textWithEntities;
                    b2.b.put(str3, yu7Var);
                    vu7 vu7Var = b2.f;
                    if (vu7Var != null) {
                        nm.r(vu7Var);
                    }
                    vu7 vu7Var2 = new vu7(b2, b);
                    b2.f = vu7Var2;
                    nm.i3(vu7Var2, 2000L);
                }
                zu7Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        ((u98) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (l01) this.d, (TLObject) this.e, (jmd) this.f);
    }

    private final void c() {
        rj9 rj9Var;
        rj9 rj9Var2;
        v61 v61Var;
        uj9 uj9Var = (uj9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        ms1 ms1Var = uj9Var.k1;
        if ((ms1Var.getCurrentView() instanceof tj9) && (v61Var = ((tj9) ms1Var.getCurrentView()).s) != null) {
            v61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!uj9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = uj9Var.s1;
                    String charSequence2 = charSequence.toString();
                    int i = yv1.Yd;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        Bundle bundle = new Bundle();
                        if (fj3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        T.presentFragment(new yv1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    rj9 rj9Var3 = uj9Var.t1;
                    if (rj9Var3 != null) {
                        rj9Var3.k();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (rj9Var = uj9Var.t1) != null) {
                    rj9Var.c();
                }
                uj9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof r6d;
        if (!z && !(tLObject instanceof qlc) && !(tLObject instanceof plc)) {
            if (tLObject instanceof q6d) {
                gj7.w1(uj9Var.a).o0(false);
                rj9 rj9Var4 = uj9Var.t1;
                if (rj9Var4 != null) {
                    rj9Var4.j();
                    uj9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof s6d) || (tLObject instanceof rlc)) && (rj9Var2 = uj9Var.t1) != null) {
                rj9Var2.c();
                uj9Var.dismiss();
                return;
            }
            return;
        }
        ms1Var.E(ms1Var.b + 1);
        tj9 tj9Var = (tj9) ms1Var.getViewPages()[1];
        if (tj9Var != null) {
            t4f t4fVar = tj9Var.f;
            if (tLObject instanceof qlc) {
                tj9Var.b = null;
                tj9Var.c = (qlc) tLObject;
                tj9Var.d = null;
                t4fVar.j3.O(false);
            } else if (tLObject instanceof plc) {
                tj9Var.b((plc) tLObject);
            } else if (z) {
                tj9Var.b = (r6d) tLObject;
                tj9Var.c = null;
                tj9Var.d = null;
                t4fVar.j3.O(false);
            }
            if (charSequence != null) {
                fq0 fq0Var = tj9Var.h;
                ((TextView) fq0Var.b).setText(charSequence);
                ((TextView) fq0Var.b).getText();
                fq0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), TLObject.FLAG_31));
                if (t4fVar != null) {
                    t4fVar.j3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x07d1, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x080a, code lost:
    
        if (r9.creator != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0806, code lost:
    
        if ((r11 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L270;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x039a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0289 -> B:77:0x028c). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        yie yieVar;
        HashMap<String, String> hashMap;
        String str;
        lwb lwbVar;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 11;
        byte b2 = 7;
        byte b3 = 27;
        byte b4 = 2;
        Uri uri = null;
        r9 = null;
        qzc qzcVar = null;
        r9 = null;
        r9 = null;
        Uri uri2 = null;
        uri = null;
        uri = null;
        uri = null;
        long j = 0;
        boolean z4 = true;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.b;
                s1d s1dVar = (s1d) this.c;
                u1d u1dVar = (u1d) this.d;
                vie vieVar = (vie) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (gj7Var.O2 == null || gj7Var.P2.s == null || s1dVar == null) {
                    return;
                }
                s1dVar.settings = u1dVar;
                s1dVar.flags |= 4;
                vieVar.c = s1dVar.slug;
                zie zieVar = vieVar.p;
                if (zieVar != null && ((yieVar = vieVar.q) != null ? yieVar.y == vieVar : zieVar.m0 == vieVar)) {
                    vieVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(s1dVar);
                gj7Var.getMessagesStorage().u1(2, arrayList);
                TLRPC.PhotoSize y = og4.y(s1dVar.document.thumbs, yv7.q5, false, null, false);
                if (y != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(y.location.volume_id);
                    sb.append("_");
                    xt5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", emb.k(sb, y.location.local_id, "@100_100"), yt5.c(y, s1dVar.document));
                }
                yv7.e().k(yv7.o4, s1dVar.slug);
                ArrayList arrayList2 = gj7Var.P2.s;
                if (arrayList2 == null || vieVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(sg2.e(gj7Var.currentAccount).s(vieVar.n, str2, vieVar, null, null)));
                return;
            case 1:
                vfa vfaVar = (vfa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z5 = true;
                vfaVar.getMessagesController().q4(arrayList3, true);
                vfaVar.getMessagesController().j4(arrayList4, true);
                vfaVar.getMessagesController().n4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    xa7 xa7Var = new xa7(vfaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z5);
                    long h1 = xa7Var.h1();
                    if (h1 != j && (hashMap = xa7Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != h1)) {
                        xa7Var.k.params.put("final", "1");
                    }
                    vfaVar.j0(j, xa7Var, true);
                    i++;
                    z5 = true;
                    j = 0;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        xa7 xa7Var2 = new xa7(vfaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        xa7Var2.r1 = true;
                        vfaVar.j0(0L, xa7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((ck0) this.b).l((Activity) this.c, (j5) this.d, (m8c) this.e, (List) this.f, (thg) this.h, true);
                return;
            case 3:
                hx0 hx0Var = (hx0) this.b;
                TLObject tLObject = (TLObject) this.c;
                h2e h2eVar = (h2e) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                wie wieVar = hx0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new u41(hx0Var, wieVar).I(R.raw.error, ki6.M0(2131753083, null), nm.Q2(aje.u0(aje.pj, wieVar), ki6.a0(null, null, 2131753085, str4))).j();
                            return;
                        } else {
                            new u41(hx0Var, wieVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof pzc) {
                    hz7.b(false, hx0Var.Q, h2eVar, (pzc) tLObject, null, null, null, false, hx0Var);
                    return;
                } else if (tLObject instanceof nzc) {
                    hz7.b(false, hx0Var.Q, h2eVar, (nzc) tLObject, null, null, null, false, hx0Var);
                    return;
                } else {
                    if (tLObject instanceof ozc) {
                        qk.m0(hx0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                hx0 hx0Var2 = (hx0) this.b;
                File file2 = (File) this.f;
                ze zeVar = (ze) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    zeVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new jy6(file2, iArr, new xg7((Object) hx0Var2, (Object) iArr, (Object) file2, (Object) zeVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), b3));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                kd6 kd6Var = (kd6) this.e;
                dz0 dz0Var = (dz0) this.f;
                wie wieVar2 = (wie) this.h;
                if (tLObject2 instanceof ngd) {
                    String str8 = ((ngd) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new ia1(frameLayout, atomicBoolean, kd6Var, str9, (byte) 0));
                    duration.addListener(new i8(atomicBoolean, kd6Var, str9));
                    duration.start();
                    new u41(dz0Var.H, wieVar2).I(R.raw.linkbroken, ki6.M0(2131749117, null), ki6.M0(2131749118, null)).j();
                    return;
                }
                return;
            case 6:
                jh1 jh1Var = (jh1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                vg1 vg1Var = (vg1) this.h;
                tub tubVar = jh1Var.f;
                jh1Var.d0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof tic) {
                        if (pe2.T(tubVar)) {
                            gj7 messagesController = jh1Var.getMessagesController();
                            long j2 = channelParticipant.peer.user_id;
                            xo6 xo6Var = (xo6) messagesController.v1.f(tubVar.id);
                            TLRPC.ChannelParticipant channelParticipant2 = xo6Var == null ? null : (TLRPC.ChannelParticipant) xo6Var.f(j2);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            vub P0 = jh1Var.getMessagesController().P0(tubVar.id);
                            if (P0 != null && (lwbVar = P0.participants) != null) {
                                int size2 = lwbVar.participants.size();
                                while (true) {
                                    if (b5 < size2) {
                                        TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(b5);
                                        if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                            if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                                break;
                                            }
                                        } else {
                                            b5++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (pe2.x(tubVar, channelParticipant, 6) || pe2.x(tubVar, channelParticipant, 7)) {
                        str = null;
                        h50.t(null, 2131745624, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    h50.t(str, 2131753683, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                vg1Var.run();
                return;
            case 7:
                yv1 yv1Var = (yv1) this.b;
                kr1 kr1Var = (kr1) this.c;
                od2 od2Var = (od2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                kr1Var.c(false);
                g16 L = g16.L(yv1Var, od2Var);
                q2a q2aVar = new q2a(yv1Var.getParentActivity(), yv1Var.Na);
                L.p = new on1(q2aVar, b5);
                L.b(R.drawable.msg_copy, ki6.M0(2131751689, null), new wn1(yv1Var, q2aVar, str10, (byte) 2), false);
                if (tLObject3 instanceof ped) {
                    ped pedVar = (ped) tLObject3;
                    ArrayList<eqb> arrayList11 = pedVar.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        eqb eqbVar = arrayList11.get(i3);
                        i3++;
                        eqb eqbVar2 = eqbVar;
                        L.b(R.drawable.msg_payment_card, eqbVar2.name, new nj1(yv1Var, eqbVar2, b), false);
                    }
                    if (!TextUtils.isEmpty(pedVar.title)) {
                        L.k();
                        L.p(13, nm.M(200.0f), pedVar.title);
                    }
                }
                q2aVar.e(L);
                q2aVar.f(od2Var, characterStyle, null, false);
                yv1Var.showDialog(q2aVar);
                return;
            case 8:
                c cVar = (c) this.b;
                nkf nkfVar = (nkf) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                fz1 fz1Var = (fz1) this.e;
                RectF rectF = (RectF) this.f;
                tkf tkfVar = (tkf) this.h;
                cVar.getClass();
                nkfVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                fz1Var.setLayoutParams(layoutParams);
                fz1Var.post(new sg7((Object) cVar, (Object) frameLayout2, (Object) fz1Var, (Object) tkfVar, (Object) nkfVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                bl2 bl2Var = (bl2) this.d;
                vxe vxeVar = (vxe) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                xp3[] xp3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.O((xp3) bl2Var.b)) {
                        DictationAsr.h0(jArr);
                        vxeVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.N((xp3) bl2Var.b)) {
                            DictationAsr.t0(runnableArr[0]);
                            runnableArr[0] = null;
                            vxeVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                ArrayList arrayList12 = (ArrayList) this.b;
                rfb rfbVar = (rfb) this.c;
                bl2 bl2Var2 = (bl2) this.d;
                vp3 vp3Var = (vp3) this.e;
                ifb ifbVar = (ifb) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                try {
                    DictationAsr.I0(arrayList12, rfbVar, bl2Var2, vp3Var, ifbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    tg4.e("Dictation: tinyasr: transcription failed", th);
                    if (rfbVar != null) {
                        rfbVar.close();
                    }
                    nm.h3(new zg3(zArr2, ifbVar, (byte) 15));
                    return;
                }
            case 11:
                final w45 w45Var = (w45) this.b;
                ze zeVar2 = (ze) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                qd7 qd7Var = (qd7) this.e;
                final d8f d8fVar = (d8f) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                zeVar2.dismiss();
                if (tLObject4 instanceof sed) {
                    qd7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof red)) {
                    if (tL_error2 != null) {
                        new u41(w45Var.c, w45Var.K0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w45Var.K0, w45Var.getContext());
                alertDialog$Builder.a.V = ki6.M0(2131749614, null);
                alertDialog$Builder.a.X = xa7.i0(((red) tLObject4).reason, false);
                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                final ze o = alertDialog$Builder.o();
                final ry3 ry3Var = o.n;
                if (ry3Var != null) {
                    ry3Var.setOnLinkPressListener(new jd6() { // from class: e45
                        @Override // jd6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            d8f d8fVar2 = d8fVar;
                            if (d8fVar2 != null) {
                                d8fVar2.a(Boolean.FALSE);
                            }
                            w45.this.dismiss();
                            clickableSpan.onClick(ry3Var);
                        }
                    });
                    return;
                }
                return;
            case 12:
                za5 za5Var = (za5) this.b;
                TLMethod tLMethod = (TLMethod) this.c;
                xa5 xa5Var = (xa5) this.d;
                ua5 ua5Var = (ua5) this.e;
                ua5 ua5Var2 = (ua5) this.f;
                bsf bsfVar = (bsf) this.h;
                za5Var.u = null;
                za5Var.n(tLMethod, false, xa5Var, ua5Var, ua5Var2, bsfVar);
                return;
            case 13:
                sc5 sc5Var = (sc5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                aa5 aa5Var = (aa5) this.d;
                ssc sscVar = (ssc) this.e;
                ewf ewfVar = (ewf) this.f;
                org.telegram.ui.Wallet.c cVar2 = sc5Var.b;
                if (!TextUtils.equals(str12, cVar2.A()) || !Arrays.equals(bArr, cVar2.G())) {
                    aa5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                jce jceVar = new jce();
                jceVar.session_id = sscVar.id;
                jceVar.body = (byte[]) ewfVar.d;
                sc5Var.f.sendRequestTyped(jceVar, new lc(b5), new iz4(aa5Var, b2));
                return;
            case 14:
                sc5 sc5Var2 = (sc5) this.b;
                String str13 = (String) this.h;
                d8f d8fVar2 = (d8f) this.c;
                pc5 pc5Var = (pc5) this.d;
                oa5 oa5Var = (oa5) this.e;
                fce fceVar = (fce) this.f;
                if (str13 != null) {
                    d8fVar2.a(str13);
                    return;
                } else if (!sc5Var2.A(pc5Var) || sc5Var2.i(pc5Var)) {
                    d8fVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    sc5Var2.f.sendRequestTyped(fceVar, new lc(b5), new zn1(sc5Var2, d8fVar2, pc5Var, oa5Var, fceVar, (byte) 5));
                    return;
                }
            case 15:
                sc5 sc5Var3 = (sc5) this.b;
                pc5 pc5Var2 = (pc5) this.c;
                oa5 oa5Var2 = (oa5) this.d;
                aa5 aa5Var2 = (aa5) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str14 = (String) this.h;
                if (!sc5Var3.A(pc5Var2) || sc5Var3.i(pc5Var2)) {
                    sc5Var3.y(pc5Var2, oa5Var2, null, 0, "Request expired or wallet changed", aa5Var2);
                    return;
                } else {
                    sc5Var3.y(pc5Var2, oa5Var2, jSONObject, jSONObject != null ? -1 : 0, str14, aa5Var2);
                    return;
                }
            case 16:
                sc5 sc5Var4 = (sc5) this.b;
                String str15 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                ewf ewfVar2 = (ewf) this.d;
                byte[] bArr3 = (byte[]) ewfVar2.c;
                jg2 jg2Var = (jg2) this.e;
                ssc sscVar2 = (ssc) this.f;
                org.telegram.ui.Wallet.c cVar3 = sc5Var4.b;
                if (!TextUtils.equals(str15, cVar3.A()) || !Arrays.equals(bArr2, cVar3.G())) {
                    Arrays.fill(bArr3, (byte) 0);
                    jg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                a9c a9cVar = new a9c();
                a9cVar.session_id = sscVar2.id;
                a9cVar.challenge_answer = bArr3;
                a9cVar.body = (byte[]) ewfVar2.d;
                a9cVar.proof = (y1d) ewfVar2.e;
                jg2Var.a(a9cVar, null);
                return;
            case 17:
                fd5 fd5Var = (fd5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                mp1 mp1Var = (mp1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                rc5 rc5Var = (rc5) this.h;
                if (fd5Var.e || fd5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new th6(nm.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(ki6.V(null, null, 2131742562, spannableStringBuilder));
                mp1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(rc5Var, new pb5(fd5Var, iArr2, cVar4, textView, rc5Var, mp1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(ki6.M0(2131742346, null));
                mp1Var.run();
                return;
            case 18:
                rj6 rj6Var = (rj6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                ek6.U.remove(rj6Var);
                rj6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 19:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                d8f d8fVar3 = (d8f) this.d;
                ze zeVar3 = (ze) this.e;
                boolean[] zArr4 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    try {
                    } catch (Exception e) {
                        e = e;
                        z = false;
                        z4 = z3;
                        tg4.g(e, z4);
                        z2 = z;
                        if (z2) {
                        }
                        if (zeVar3 != null) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = nm.q0(0, "jpg");
                    ContentValues contentValues = new ContentValues();
                    Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                    z3 = true;
                    contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                    contentValues.put("_display_name", q0);
                    contentValues.put("mime_type", "image/jpeg");
                    contentValues.put("mime_type", "image/jpeg");
                    Uri insert = a.b.getContentResolver().insert(contentUri, contentValues);
                    if (insert != null) {
                        OutputStream openOutputStream = a.b.getContentResolver().openOutputStream(insert);
                        if (openOutputStream != null) {
                            try {
                                MediaController.G0(file3, file4, openOutputStream, zArr3);
                                z = !zArr3[0];
                            } finally {
                            }
                        } else {
                            z = false;
                        }
                        if (openOutputStream != null) {
                            try {
                                openOutputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                z4 = z3;
                                tg4.g(e, z4);
                                z2 = z;
                                if (z2) {
                                }
                                if (zeVar3 != null) {
                                }
                            }
                        }
                        if (z) {
                            uri = insert;
                        } else {
                            try {
                                a.b.getContentResolver().delete(insert, null, null);
                            } catch (Exception unused) {
                            }
                        }
                        z2 = z;
                        if (z2 && d8fVar3 != null) {
                            nm.h3(new bu6(d8fVar3, uri, b5));
                        }
                        if (zeVar3 != null) {
                            nm.h3(new au6(zeVar3, zArr4, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z3 = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, nm.q0(0, "jpg"));
                    if (!file6.exists()) {
                        file6.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                    try {
                        MediaController.G0(file3, file4, fileOutputStream, zArr3);
                        fileOutputStream.close();
                        if (zArr3[0]) {
                            file6.delete();
                        } else {
                            nm.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z2 = true;
                            if (z2) {
                                nm.h3(new bu6(d8fVar3, uri, b5));
                            }
                            if (zeVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z2 = false;
                if (z2) {
                }
                if (zeVar3 != null) {
                }
            case 20:
                xa7 xa7Var3 = (xa7) this.b;
                File file7 = (File) this.f;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                ze zeVar4 = (ze) this.d;
                boolean[] zArr5 = (boolean[]) this.e;
                rm1 rm1Var = (rm1) this.h;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                File a = yv9.a(xa7Var3, file7, atomicBoolean2, new ee(zeVar4, true ? 1 : 0));
                if (!atomicBoolean2.get()) {
                    if (a != null) {
                        file7 = a;
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            uri2 = MediaController.c0(1, file7, null);
                        } else {
                            File file8 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                            file8.mkdirs();
                            File file9 = new File(file8, nm.q0(1, "mp4"));
                            if (nm.E(file7, file9)) {
                                nm.d(file9.getAbsoluteFile());
                                uri2 = Uri.fromFile(file9);
                            }
                        }
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                    }
                }
                Uri uri3 = uri2;
                if (a != null) {
                    a.delete();
                }
                nm.h3(new ke5((Object) zArr5, (Object) zeVar4, (Object) uri3, (Object) rm1Var, (byte) 24));
                return;
            case 21:
                q77 q77Var = (q77) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                gj7 gj7Var2 = (gj7) this.b;
                xl7 xl7Var = (xl7) this.f;
                x77 x77Var = q77Var.e;
                String str19 = x77Var.u0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    l7d l7dVar = (l7d) tLObject5;
                    if (!l7dVar.users.isEmpty()) {
                        qzc qzcVar2 = l7dVar.users.get(0);
                        gj7Var2.p4(qzcVar2, false, false);
                        xl7Var.r1(l7dVar.users, null, true, true);
                        qzcVar = qzcVar2;
                    }
                }
                x77Var.R(qzcVar);
                x77Var.x0 = 0;
                return;
            case 22:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                wie wieVar3 = (wie) this.d;
                v61 v61Var = (v61) this.e;
                i81 i81Var = (i81) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new u41(h31.a(context), wieVar3).g0(tL_error4, false);
                    return;
                }
                v61Var.setLoading(false);
                i81Var.dismiss();
                du2.v(null, 2131746519, new u41(h31.a(context), wieVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 23:
                gj7 gj7Var3 = (gj7) this.b;
                ze zeVar5 = (ze) this.c;
                lr1 lr1Var = (lr1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (zeVar5 != null) {
                    try {
                        zeVar5.dismiss();
                    } catch (Exception e5) {
                        tg4.g(e5, true);
                    }
                }
                if (lr1Var != null) {
                    lr1Var.c(false);
                }
                pcd pcdVar = (pcd) tLObject6;
                gj7Var3.q4(pcdVar.users, false);
                gj7Var3.j4(pcdVar.chats, false);
                gj7Var3.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                eVar.presentFragment(new yv1(bundle), true);
                return;
            case 24:
                gu7 gu7Var = (gu7) this.b;
                bu1 bu1Var = (bu1) this.c;
                kd6 kd6Var2 = (kd6) this.d;
                String str20 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                bu1Var.c(false);
                st7 st7Var = gu7Var.a;
                if (st7Var.getParentActivity() != null) {
                    g16 L2 = g16.L(st7Var, kd6Var2);
                    q2a e6 = gu7Var.e(L2);
                    L2.b(R.drawable.msg_copy, ki6.M0(2131751689, null), new du7(gu7Var, e6, str20, b4), false);
                    if (tLObject7 instanceof ped) {
                        ped pedVar2 = (ped) tLObject7;
                        ArrayList<eqb> arrayList13 = pedVar2.open_urls;
                        int size4 = arrayList13.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            eqb eqbVar3 = arrayList13.get(i4);
                            i4++;
                            eqb eqbVar4 = eqbVar3;
                            L2.b(R.drawable.msg_payment_card, eqbVar4.name, new yj7(gu7Var, eqbVar4, b3), false);
                        }
                        if (!TextUtils.isEmpty(pedVar2.title)) {
                            L2.k();
                            L2.p(13, nm.M(200.0f), pedVar2.title);
                        }
                    }
                    gu7Var.h(e6, L2, kd6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 25:
                gu7 gu7Var2 = (gu7) this.b;
                g16 g16Var = (g16) this.c;
                xa7 xa7Var4 = (xa7) this.d;
                String str21 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                q2a q2aVar2 = (q2a) this.f;
                g16Var.J0 = true;
                if (!TextUtils.isEmpty(xa7Var4.z)) {
                    str21 = xa7Var4.z.toString();
                } else if (!TextUtils.isEmpty(xa7Var4.v)) {
                    str21 = xa7Var4.v.toString();
                }
                String str22 = str21;
                nm.G(gu7Var2.a.getParentActivity(), 1000 * tL_messageEntityFormattedDate.date, str22.length() > 21 ? str22.substring(0, 21).concat("...") : str22, str22, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                q2aVar2.dismiss();
                return;
            case 26:
                a();
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                r6d r6dVar = (r6d) this.b;
                Context context2 = (Context) this.c;
                wie wieVar4 = (wie) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                or9 or9Var = (or9) this.h;
                uj9 uj9Var = new uj9(context2, wieVar4, 0L, bArr4);
                uj9Var.F0(r6dVar);
                uj9Var.t1 = new fha(eVar2, context2, wieVar4, or9Var, (byte) 16);
                uj9Var.show();
                return;
        }
    }

    public /* synthetic */ jf7(hx0 hx0Var, File file, ze zeVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = hx0Var;
        this.f = file;
        this.c = zeVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ jf7(xa7 xa7Var, File file, AtomicBoolean atomicBoolean, ze zeVar, boolean[] zArr, rm1 rm1Var) {
        this.a = (byte) 20;
        this.b = xa7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = zeVar;
        this.e = zArr;
        this.h = rm1Var;
    }

    public /* synthetic */ jf7(u98 u98Var, TLRPC.TL_error tL_error, String str, l01 l01Var, TLObject tLObject, jmd jmdVar) {
        this.a = (byte) 27;
        this.b = u98Var;
        this.c = tL_error;
        this.h = str;
        this.d = l01Var;
        this.e = tLObject;
        this.f = jmdVar;
    }

    public /* synthetic */ jf7(File file, File file2, boolean[] zArr, d8f d8fVar, ze zeVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = d8fVar;
        this.e = zeVar;
        this.h = zArr2;
    }

    public /* synthetic */ jf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ jf7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ jf7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ jf7(Runnable[] runnableArr, boolean[] zArr, bl2 bl2Var, vxe vxeVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = bl2Var;
        this.e = vxeVar;
        this.h = str;
        this.f = jArr;
    }
}
