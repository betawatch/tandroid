// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Shader;
import android.net.Uri;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bac(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLObject b2;
        TLObject b22;
        kdb kdbVar;
        no3 no3Var;
        int i;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((yac) this.c).J(((at1) this.b).b, false, false);
                break;
            case 1:
                ((TwoStepVerificationActivity) this.b).r0((byte[]) this.c);
                break;
            case 2:
                ((TwoStepVerificationActivity) this.b).q0((TLRPC.TL_error) this.c);
                break;
            case 3:
                ((TwoStepVerificationActivity) this.b).j0((TL_account.updatePasswordSettings) this.c);
                break;
            case 4:
                ((odc) this.b).t0((String) this.c);
                break;
            case 5:
                odc odcVar = (odc) this.b;
                Runnable runnable = (Runnable) this.c;
                em2[] em2VarArr = odcVar.x.f;
                int length = em2VarArr.length;
                while (i2 < length) {
                    em2VarArr[i2].E(0.0f);
                    i2++;
                }
                runnable.run();
                break;
            case 6:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i3 = UndoView.j0;
                if (tLObject instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
                    break;
                }
                break;
            case 7:
                ((bec) this.b).E.onClick((sqb) this.c);
                break;
            case 8:
                xgc xgcVar = (xgc) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                xgcVar.getClass();
                if (tLObject2 != null) {
                    xgcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject2).period / 60;
                    xgcVar.getNotificationCenter().k(ds7.v5, new Object[0]);
                    xgcVar.r0 = false;
                    xgcVar.s0 = System.currentTimeMillis();
                    break;
                }
                break;
            case 9:
                bhc bhcVar = (bhc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList2 = bhcVar.e;
                ArrayList arrayList3 = bhcVar.d;
                if (tLObject3 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject3).chats);
                }
                yg7.s1(bhcVar.a).b4(arrayList3, false);
                bhcVar.c = false;
                bhcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                break;
            case 10:
                shc shcVar = (shc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = shcVar.a2;
                arrayList4.clear();
                shcVar.m2 = -1;
                if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                    yg7 s1 = yg7.s1(shcVar.a);
                    s1.i4(tL_contacts_found.users, false);
                    s1.b4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i4);
                        i4++;
                        long n = uh3.n(peer);
                        if (!hashSet.contains(Long.valueOf(n)) && (b22 = s1.b2(n)) != null) {
                            arrayList4.add(b22);
                            hashSet.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList6 = tL_contacts_found.results;
                    int size3 = arrayList6.size();
                    while (i2 < size3) {
                        TLRPC.Peer peer2 = arrayList6.get(i2);
                        i2++;
                        long n2 = uh3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                shcVar.b1(true, true);
                break;
            case 11:
                sga sgaVar = (sga) this.b;
                ub6 ub6Var = (ub6) this.c;
                if (sgaVar.a instanceof i2) {
                    ub6Var.cancel(false);
                    break;
                }
                break;
            case 12:
                ((VideoAds) this.b).lambda$showPremium$19((cq8) this.c);
                break;
            case 13:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                break;
            case 14:
                ((VideoAds) this.b).lambda$show$16((pic) this.c);
                break;
            case 15:
                qh5.U0((Context) this.b, null, (v73) this.c, null);
                break;
            case 16:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                break;
            case 17:
                ((VideoFileRenderer) this.b).lambda$onFrame$0((VideoFrame) this.c);
                break;
            case 18:
                ((VideoFileRenderer) this.b).lambda$release$2((CountDownLatch) this.c);
                break;
            case 19:
                llc llcVar = (llc) this.b;
                f84 f84Var = (f84) this.c;
                Throwable cause = f84Var.getCause();
                if (!(cause instanceof kq6) || (!cause.toString().contains("av1") && !cause.toString().contains("av01"))) {
                    TextureView textureView = llcVar.n;
                    if (textureView != null && ((!llcVar.F && (cause instanceof mq6)) || (cause instanceof rlb))) {
                        llcVar.F = true;
                        if (llcVar.d != null) {
                            ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                            if (viewGroup != null) {
                                int indexOfChild = viewGroup.indexOfChild(llcVar.n);
                                viewGroup.removeView(llcVar.n);
                                viewGroup.addView(llcVar.n, indexOfChild);
                            }
                            vq3 vq3Var = llcVar.b;
                            if (vq3Var == null) {
                                t84 t84Var = llcVar.d;
                                TextureView textureView2 = llcVar.n;
                                t84Var.y1();
                                if (textureView2 != null && textureView2 == t84Var.X) {
                                    t84Var.y1();
                                    t84Var.i1();
                                    t84Var.q1(null);
                                    t84Var.f1(0, 0);
                                }
                                llcVar.d.s1(llcVar.n);
                                ArrayList arrayList7 = llcVar.O;
                                if (arrayList7 != null) {
                                    llcVar.j0(arrayList7, llcVar.P);
                                } else {
                                    boolean z = llcVar.W;
                                    Uri uri = llcVar.S;
                                    String str = llcVar.U;
                                    if (z) {
                                        llcVar.k0(uri, str, llcVar.T, llcVar.V);
                                    } else {
                                        llcVar.i0(uri, str);
                                    }
                                }
                                llcVar.g0();
                                break;
                            } else {
                                vq3Var.postRunnable(new cyb(llcVar, (byte) 21));
                                break;
                            }
                        }
                    } else {
                        llcVar.K.onError(llcVar, f84Var);
                        break;
                    }
                } else {
                    ue4.g(f84Var, true);
                    ue4.d("av1 codec failed, we think this codec is not supported");
                    yg7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = llc.n0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList8 = llcVar.O;
                    if (arrayList8 != null) {
                        int i5 = 0;
                        while (i5 < arrayList8.size()) {
                            ilc ilcVar = (ilc) arrayList8.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList9 = ilcVar.d;
                                if (i6 < arrayList9.size()) {
                                    klc klcVar = (klc) arrayList9.get(i6);
                                    if (!TextUtils.isEmpty(klcVar.m) && !llc.C0(klcVar.m)) {
                                        arrayList9.remove(i6);
                                        i6--;
                                    }
                                    i6++;
                                } else {
                                    if (arrayList9.isEmpty()) {
                                        arrayList8.remove(i5);
                                        i5--;
                                    }
                                    i5++;
                                }
                            }
                        }
                        arrayList = arrayList8;
                    }
                    llcVar.O = arrayList;
                    if (arrayList != null) {
                        llcVar.j0(arrayList, llcVar.P);
                        break;
                    }
                }
                break;
            case 20:
                ((llc) ((ur9) this.b).f).L.t(true, (float[]) this.c);
                break;
            case 21:
                mlc mlcVar = (mlc) this.b;
                if (mlcVar.b == ((kdb[]) this.c)[0]) {
                    if (yg7.e1().getBoolean("asr_video_captions", false) && (no3Var = (kdbVar = mlcVar.b).f) != null && (DictationAsr.D((lo3) no3Var.b) || DictationAsr.z((lo3) kdbVar.f.b))) {
                        mlcVar.b();
                    }
                    mlcVar.a.a();
                    break;
                }
                break;
            case 22:
                mlc mlcVar2 = (mlc) this.b;
                if (mlcVar2.b == ((kdb) this.c) && mlcVar2.d) {
                    mlcVar2.d();
                    break;
                }
                break;
            case 23:
                pib pibVar = (pib) this.b;
                gm2 gm2Var = (gm2) this.c;
                wlc wlcVar = (wlc) pibVar.c;
                String str2 = gic.a;
                ((o84) wlcVar).a.G.K(gm2Var);
                break;
            case 24:
                pib pibVar2 = (pib) this.b;
                hmc hmcVar = (hmc) this.c;
                wlc wlcVar2 = (wlc) pibVar2.c;
                String str3 = gic.a;
                t84 t84Var2 = ((o84) wlcVar2).a;
                t84Var2.k0 = hmcVar;
                t84Var2.m.e(25, new bc3(hmcVar));
                break;
            case 25:
                pib pibVar3 = (pib) this.b;
                Exception exc = (Exception) this.c;
                wlc wlcVar3 = (wlc) pibVar3.c;
                String str4 = gic.a;
                dc3 dc3Var = ((o84) wlcVar3).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1030, new dw2(U, exc, (byte) 18));
                break;
            case 26:
                pib pibVar4 = (pib) this.b;
                String str5 = (String) this.c;
                wlc wlcVar4 = (wlc) pibVar4.c;
                String str6 = gic.a;
                dc3 dc3Var2 = ((o84) wlcVar4).a.s;
                bk U2 = dc3Var2.U();
                dc3Var2.V(U2, 1019, new dw2(U2, str5, (byte) 25));
                break;
            case 27:
                zlc zlcVar = (zlc) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                pe4.H(zlcVar.s);
                ol.d3(new bac(zlcVar, pe4.J(document), (byte) 28));
                break;
            case 28:
                zlc zlcVar2 = (zlc) this.b;
                zlcVar2.e = (File) this.c;
                zlcVar2.a();
                break;
            default:
                dmc dmcVar = (dmc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (dmcVar.x != null) {
                        Bitmap bitmap2 = dmcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        dmcVar.w = dmcVar.x;
                    }
                    dmcVar.x = bitmap;
                    Bitmap bitmap3 = dmcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    dmcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(dmcVar.M);
                    dmcVar.K.setShader(dmcVar.H);
                    dmcVar.invalidate();
                    int M = ol.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = dmcVar.getLayoutParams();
                    if (dmcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        dmcVar.setVisibility(0);
                        dmcVar.requestLayout();
                    }
                }
                dmcVar.f = null;
                break;
        }
    }
}
