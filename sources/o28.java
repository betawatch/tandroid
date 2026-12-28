// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.widget.ImageView;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o28(jf8 jf8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 12;
        this.d = jf8Var;
        this.b = tL_error;
        this.c = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:253:0x07fb, code lost:
    
        if (r10 != 2) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0805, code lost:
    
        if (r10 == 3) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x080b, code lost:
    
        if (r1.Q == 2) goto L231;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0868 A[LOOP:4: B:276:0x0863->B:278:0x0868, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0872 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x081f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        EditTextBoldCursor[] editTextBoldCursorArr;
        int i4;
        dqb dqbVar;
        boolean[] zArr;
        float f;
        ImageReceiver imageReceiver;
        dqb dqbVar2;
        cn cnVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        pv1 pv1Var = null;
        char c = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                ((q28) this.d).p0((TLObject) this.c, (TLRPC.TL_error) this.b);
                break;
            case 1:
                u98 u98Var = (u98) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                u98Var.I1();
                if (tL_error == null) {
                    q5d q5dVar = (q5d) tLObject;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                    alertDialog$Builder.a.X = ki6.a0("RestoreEmailSent", null, 2131745641, q5dVar.email_pattern);
                    alertDialog$Builder.a.V = ki6.M0(2131745639, null);
                    alertDialog$Builder.j(ki6.M0(2131747396, null), new ln6(u98Var, q5dVar, (byte) 20));
                    Dialog showDialog = u98Var.showDialog(alertDialog$Builder.a);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(tL_error.text).intValue();
                    u98Var.X1(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    u98Var.X1(ki6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
            case 2:
                ((jf4) this.d).Q(((TLRPC.TL_error) this.b).text, (String) this.c);
                break;
            case 3:
                l98 l98Var = (l98) this.d;
                byte[] bArr = (byte[]) this.b;
                String str = (String) this.c;
                SecureRandom secureRandom = Utilities.b;
                u98 u98Var2 = l98Var.e;
                secureRandom.setSeed(u98Var2.N.secure_random);
                ind indVar = new ind();
                p3d p3dVar = u98Var2.N;
                vhc vhcVar = p3dVar.current_algo;
                if (vhcVar instanceof whc) {
                    indVar.password = qwh.d(bArr, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar);
                }
                indVar.new_settings = new q3d();
                byte[] r1 = u98.r1();
                u98Var2.g1 = r1;
                u98Var2.f1 = Utilities.g(Utilities.o(32L, r1, 0));
                umc umcVar = u98Var2.N.new_secure_algo;
                if (umcVar instanceof vmc) {
                    vmc vmcVar = (vmc) umcVar;
                    byte[] m = Utilities.m(nm.k1(str), vmcVar.salt);
                    u98Var2.i1 = m;
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(m, 0, bArr2, 0, 32);
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(u98Var2.i1, 32, bArr3, 0, 16);
                    byte[] bArr4 = u98Var2.g1;
                    Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
                    indVar.new_settings.new_secure_settings = new enc();
                    q3d q3dVar = indVar.new_settings;
                    enc encVar = q3dVar.new_secure_settings;
                    encVar.secure_algo = vmcVar;
                    encVar.secure_secret = u98Var2.g1;
                    encVar.secure_secret_id = u98Var2.f1;
                    q3dVar.flags |= 4;
                }
                i = ((e) u98Var2).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(indVar, new i98(l98Var, objArr == true ? 1 : 0));
                break;
            case 4:
                q98 q98Var = (q98) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                tnd tndVar = (tnd) this.c;
                int i5 = q98Var.P;
                u98 u98Var3 = q98Var.U;
                u98Var3.I1();
                q98Var.N = false;
                if (tL_error2 == null) {
                    q98Var.s();
                    q98Var.r();
                    u98Var3.F1.p(u98Var3.I, (String) u98Var3.w1.get("phone"), null, null, null, null, null, null, null, null, new m88(u98Var3, (byte) 6), null);
                    break;
                } else {
                    q98Var.O = tL_error2.text;
                    if (i5 == 3) {
                        int i6 = q98Var.Q;
                        i2 = 4;
                        if (i6 != 4) {
                        }
                        q98Var.q();
                        if (i5 == 2) {
                            nm.D3(true);
                            yv7.e().a(q98Var, yv7.p4);
                        } else if (i5 == 3) {
                            nm.C3(true);
                            yv7.e().a(q98Var, yv7.q4);
                        }
                        q98Var.M = true;
                        if (i5 != 3) {
                            i4 = ((e) u98Var3).currentAccount;
                            qk.c0(i4, tL_error2, u98Var3, tndVar, new Object[0]);
                        }
                        u98Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                            i3 = 0;
                            while (true) {
                                editTextBoldCursorArr = q98Var.d;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    editTextBoldCursorArr[0].requestFocus();
                                    break;
                                } else {
                                    editTextBoldCursorArr[i3].setText("");
                                    i3++;
                                }
                            }
                        } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            q98Var.c(true);
                            u98Var3.V1(null, 0, true);
                            break;
                        }
                    } else {
                        i2 = 4;
                    }
                    if (i5 == 2) {
                        int i7 = q98Var.Q;
                        if (i7 != i2) {
                        }
                        q98Var.q();
                        if (i5 == 2) {
                        }
                        q98Var.M = true;
                        if (i5 != 3) {
                        }
                        u98Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        i3 = 0;
                        while (true) {
                            editTextBoldCursorArr = q98Var.d;
                            if (i3 >= editTextBoldCursorArr.length) {
                            }
                            editTextBoldCursorArr[i3].setText("");
                            i3++;
                        }
                    }
                    if (i5 == i2) {
                        break;
                    }
                    if (i5 == 2) {
                    }
                    q98Var.M = true;
                    if (i5 != 3) {
                    }
                    u98Var3.Y1(true, false);
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    i3 = 0;
                    while (true) {
                        editTextBoldCursorArr = q98Var.d;
                        if (i3 >= editTextBoldCursorArr.length) {
                        }
                        editTextBoldCursorArr[i3].setText("");
                        i3++;
                    }
                }
                break;
            case 5:
                m mVar = (m) this.d;
                mgd mgdVar = (mgd) this.b;
                wu7 wu7Var = (wu7) this.c;
                mVar.getClass();
                mVar.I0 = mgdVar;
                wu7Var.run();
                mVar.R0(false);
                mVar.V0(true, false);
                break;
            case 6:
                ((m) this.d).H0((TLRPC.TL_error) this.b, (TLMethod) this.c);
                break;
            case 7:
                ((m) this.d).C0((TLRPC.TL_error) this.b, (w6e) this.c);
                break;
            case 8:
                ((m) this.d).u0((p3d) this.b, (byte[]) this.c);
                break;
            case 9:
                he8 he8Var = (he8) this.d;
                id9 id9Var = (id9) this.b;
                View view = (View) this.c;
                bf8 bf8Var = he8Var.a;
                bf8Var.Y2 = true;
                af8 af8Var = bf8Var.s1;
                ImageReceiver imageReceiver2 = bf8Var.P2;
                boolean[] zArr2 = {false};
                heb hebVar = bf8Var.i0;
                hebVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new bm(hebVar, (byte) 2)).setDuration(150L).start();
                int M = nm.M(8.0f);
                heb hebVar2 = new heb(bf8Var.getContext(), bf8Var.b1);
                bf8Var.i0 = hebVar2;
                hebVar2.setPadding(M, M, M, M);
                bf8Var.h0.addView(bf8Var.i0, nqh.e(40, 40, 3));
                cn cnVar2 = bf8Var.S2;
                if (cnVar2 != null) {
                    cnVar2.o(bf8Var);
                    bf8Var.S2 = null;
                }
                en enVar = bf8Var.Q2;
                if (enVar != null) {
                    enVar.d(bf8Var);
                    bf8Var.Q2 = null;
                }
                bf8Var.T2 = false;
                if (id9Var.g != 0) {
                    bf8Var.T2 = true;
                    cn cnVar3 = new cn(2, bf8Var.g2, id9Var.g);
                    bf8Var.S2 = cnVar3;
                    cnVar3.b(bf8Var);
                } else if (id9Var.f != null && (dqbVar = (dqb) sy6.e0(bf8Var.g2).r.get(id9Var.f)) != null) {
                    bf8Var.R2.W(null, null, yt5.b(dqbVar.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = dqbVar.around_animation;
                    String a = ed9.a();
                    yt5 b = yt5.b(document3);
                    zArr = zArr2;
                    f = 0.0f;
                    imageReceiver2.b0(b, a, null, null, null, 0);
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().J(0, false, true);
                    }
                    bf8Var.i0.setReaction(id9Var);
                    if (bf8Var.h1) {
                        TL_stories.StoryItem storyItem2 = af8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new esc();
                            }
                            TL_stories.StoryItem storyItem3 = af8Var.a;
                            dsc dscVar = storyItem3.views;
                            dscVar.reactions_count++;
                            ld9.b(null, storyItem3.sent_reaction, dscVar);
                            bf8Var.c1(true);
                        }
                    }
                    if (id9Var.g != 0 && (cnVar = bf8Var.i0.f) != null) {
                        en a2 = en.a(cnVar, false, true);
                        bf8Var.Q2 = a2;
                        a2.f(bf8Var);
                    }
                    bf8Var.w1.i0(bf8Var.f1, af8Var.a, id9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    bf8Var.getLocationInWindow(iArr2);
                    bf8Var.a3 = iArr[0] - iArr2[0];
                    bf8Var.b3 = iArr[1] - iArr2[1];
                    bf8Var.c3 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    bf8Var.Z2 = f;
                    bf8Var.invalidate();
                    heb hebVar3 = bf8Var.i0;
                    hebVar3.setAllowDrawReaction(false);
                    imageReceiver = hebVar3.e;
                    if (id9Var.g == 0 && (dqbVar2 = (dqb) sy6.e0(b6f.w0).r.get(id9Var.f)) != null) {
                        imageReceiver.b0(yt5.b(dqbVar2.center_icon), "40_40_nolimit", null, "tgs", dqbVar2, 1);
                        imageReceiver.L(0);
                    }
                    ofFloat.addUpdateListener(new tl(he8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new i8(he8Var, zArr, hebVar3, (byte) 11));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    bf8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                f = 0.0f;
                bf8Var.i0.setReaction(id9Var);
                if (bf8Var.h1) {
                }
                if (id9Var.g != 0) {
                    en a22 = en.a(cnVar, false, true);
                    bf8Var.Q2 = a22;
                    a22.f(bf8Var);
                }
                bf8Var.w1.i0(bf8Var.f1, af8Var.a, id9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                bf8Var.getLocationInWindow(iArr22);
                bf8Var.a3 = iArr3[0] - iArr22[0];
                bf8Var.b3 = iArr3[1] - iArr22[1];
                bf8Var.c3 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                bf8Var.Z2 = f;
                bf8Var.invalidate();
                heb hebVar32 = bf8Var.i0;
                hebVar32.setAllowDrawReaction(false);
                imageReceiver = hebVar32.e;
                if (id9Var.g == 0) {
                    imageReceiver.b0(yt5.b(dqbVar2.center_icon), "40_40_nolimit", null, "tgs", dqbVar2, 1);
                    imageReceiver.L(0);
                }
                ofFloat2.addUpdateListener(new tl(he8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new i8(he8Var, zArr, hebVar32, (byte) 11));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                bf8Var.Q0(false);
                break;
            case 10:
                qdb qdbVar = (qdb) this.d;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.b;
                d8f d8fVar = (d8f) this.c;
                for (int i8 = 0; i8 < qdbVar.i.size(); i8++) {
                    xa7 xa7Var = (xa7) qdbVar.i.get(i8);
                    if (xa7Var != null && (storyItem = xa7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        d8fVar.a(document2);
                        break;
                    }
                }
                d8fVar.a(null);
                break;
            case 11:
                we8 we8Var = (we8) this.d;
                x73 x73Var = (x73) this.b;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.c;
                bf8 bf8Var2 = we8Var.x;
                qk.P(bf8Var2.getContext(), null, x73Var, new bd8((Object) we8Var, (Object) storyItem5, (Object) x73Var, (byte) (c == true ? 1 : 0)));
                we8 we8Var2 = bf8Var2.X0;
                if (we8Var2 != null) {
                    we8Var2.a();
                    break;
                }
                break;
            case 12:
                jf8 jf8Var = (jf8) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error3 == null) {
                    jf8Var.q1 = (xzb) tLObject2;
                    vub P0 = gj7.w1(jf8Var.a).P0(jf8Var.o1);
                    if (P0 != null) {
                        P0.exported_invite = jf8Var.q1;
                    }
                    jf8Var.n1.setLink(jf8Var.q1.link);
                }
                jf8Var.p1 = false;
                break;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                hi8 hi8Var = (hi8) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.E4.d0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                nm.r(hi8Var);
                nm.i3(hi8Var, 800L);
                break;
            case 14:
                PhotoViewer photoViewer2 = (PhotoViewer) this.d;
                au5 au5Var = (au5) this.b;
                String str2 = (String) this.c;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                au5Var.a();
                if (str2.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = (byte) 2;
                    photoViewer2.z4 = str2;
                    break;
                }
                break;
            case 15:
                PhotoViewer photoViewer3 = (PhotoViewer) this.d;
                boolean[] zArr3 = (boolean[]) this.b;
                bj8 bj8Var = (bj8) this.c;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                if (!zArr3[0]) {
                    ImageView imageView = photoViewer3.A3;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SurfaceView surfaceView = photoViewer3.G2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    zArr3[0] = true;
                    bj8Var.run();
                    break;
                }
                break;
            case 16:
                zk8 zk8Var = (zk8) this.d;
                zk8 zk8Var2 = (zk8) this.b;
                int[] iArr4 = (int[]) this.c;
                PhotoViewer photoViewer4 = zk8Var.d;
                if (photoViewer4.H != null && zk8Var2 == photoViewer4.H8) {
                    photoViewer4.H8 = null;
                    photoViewer4.A8 = iArr4[5];
                    photoViewer4.s8 = iArr4[4];
                    photoViewer4.t8 = iArr4[7];
                    float f2 = photoViewer4.q8 / 8;
                    PhotoViewer photoViewer5 = zk8Var.d;
                    photoViewer4.B8 = (long) ((f2 * photoViewer5.s8) / 1000.0f);
                    boolean z = photoViewer5.u8;
                    PhotoViewer photoViewer6 = zk8Var.d;
                    if (z) {
                        photoViewer6.l8 = iArr4[8];
                        photoViewer6.T2();
                        if (zk8Var.d.i8 > zk8Var.d.j8 - 1) {
                            PhotoViewer photoViewer7 = zk8Var.d;
                            photoViewer7.i8 = photoViewer7.j8 - 1;
                        }
                        PhotoViewer photoViewer8 = zk8Var.d;
                        if (!photoViewer8.L4) {
                            x9f x9fVar = photoViewer8.n1;
                            boolean z2 = photoViewer8.j8 > 1;
                            PhotoViewer photoViewer9 = zk8Var.d;
                            x9fVar.a(Math.min(photoViewer9.o8, zk8Var.d.p8), z2, photoViewer9.r);
                        }
                        if (y21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(zk8Var.d.j8);
                            sb.append(" w = ");
                            sb.append(zk8Var.d.m8);
                            sb.append(" h = ");
                            sb.append(zk8Var.d.n8);
                            sb.append(" r = ");
                            h50.q(zk8Var.d.l8, sb);
                        }
                        zk8Var.d.Y7.invalidate();
                    } else {
                        if (!photoViewer6.L4) {
                            photoViewer6.n1.a(Math.min(photoViewer6.o8, zk8Var.d.p8), false, photoViewer6.r);
                        }
                        zk8Var.d.j8 = 0;
                    }
                    zk8Var.d.Q2();
                    zk8Var.d.K2();
                    break;
                }
                break;
            case 17:
                bw bwVar = (bw) this.d;
                String str3 = (String) this.b;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.c;
                xk8 xk8Var = (xk8) bwVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + xk8Var.x).put("platform", "DESKTOP"))).put("videoId", xk8Var.x).toString().getBytes("UTF-8"));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr5 = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr5);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = twh.c(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (xk8Var.L == 0) {
                                    xk8Var.s = optString;
                                    break;
                                } else {
                                    xk8Var.f(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr5, 0, read);
                        }
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
                break;
            case 18:
                go8 go8Var = (go8) this.d;
                adf adfVar = (adf) this.b;
                laf lafVar = (laf) this.c;
                dt4 dt4Var = go8Var.c;
                dt4Var.getClass();
                adfVar.u0(new cdf(lafVar, dt4Var));
                break;
            case 19:
                vq8 vq8Var = (vq8) this.d;
                yv1 yv1Var = (yv1) this.b;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.c;
                xa7 xa7Var2 = vq8Var.L;
                byte[] bArr6 = pollAnswer.option;
                if (xa7Var2 != null && (message = xa7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    xa7.E0(message);
                    pv1Var = new pv1();
                    pv1Var.a = xa7Var2;
                    pv1Var.b = -1;
                    pv1Var.c = -1;
                    pv1Var.h = true;
                    pv1Var.e = bArr6;
                    pv1Var.f();
                }
                yv1Var.tc(xa7Var2, pv1Var);
                vq8Var.b(false);
                break;
            case 20:
                ir8 ir8Var = (ir8) this.d;
                hr8 hr8Var = (hr8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (ir8Var.isShowing()) {
                    ir8Var.t1.remove(hr8Var);
                    if (tLObject3 != null) {
                        jed jedVar = (jed) tLObject3;
                        gj7.w1(ir8Var.a).q4(jedVar.users, false);
                        hr8Var.b.addAll(jedVar.votes);
                        hr8Var.c = jedVar.next_offset;
                        ir8Var.z0(null);
                        ir8Var.l1.X(true);
                        break;
                    }
                }
                break;
            case 21:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                premiumPreviewFragment.getClass();
                if (tL_error4 != null) {
                    u41.e0(tL_error4);
                    break;
                } else if (!emb.d(hqb.b, tLObject4)) {
                    emb.w(null, 2131743328, u41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 22:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                HashSet hashSet = (HashSet) this.c;
                RectF rectF = ProfileActivity.o7;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    qzc qzcVar = (qzc) arrayList.get(i9);
                    if (!hashSet.contains(Long.valueOf(qzcVar.id))) {
                        vub vubVar = profileActivity.y2;
                        if (vubVar.participants == null) {
                            vubVar.participants = new mwb();
                        }
                        if (pe2.T(profileActivity.I2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new tic();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = qzcVar.id;
                            channelParticipant.date = profileActivity.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = qzcVar.id;
                            profileActivity.y2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                            tL_chatParticipant.user_id = qzcVar.id;
                            tL_chatParticipant.inviter_id = b6f.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.y2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.y2.participants_count++;
                        profileActivity.getMessagesController().p4(qzcVar, false, false);
                    }
                }
                profileActivity.w4(true, false);
                break;
            case 23:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                String str4 = (String) this.b;
                String str5 = (String) this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (nm.g(str4)) {
                    u41.b0(profileActivity2).i(str5).j();
                    break;
                }
                break;
            case 24:
                ProfileActivity profileActivity3 = (ProfileActivity) this.d;
                xr1 xr1Var = (xr1) this.b;
                yv1 yv1Var2 = (yv1) this.c;
                RectF rectF3 = ProfileActivity.o7;
                r92 r92Var = xr1Var.e;
                ViewGroup viewGroup = (ViewGroup) yv1Var2.fragmentView;
                RectF rectF4 = wff.h;
                wff.c(r92Var, viewGroup, rectF4);
                profileActivity3.y6 = rectF4.left;
                profileActivity3.j2();
                break;
            case 25:
                u41.D((jh1) this.d, (qzc) this.b, ((tub) this.c).title).j();
                break;
            case 26:
                loa loaVar = (loa) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                e eVar = (e) this.c;
                loaVar.M = -1;
                if (tL_error5 != null) {
                    u41.b0(eVar).g0(tL_error5, false);
                    break;
                }
                break;
            case 27:
                q29 q29Var = (q29) this.d;
                dmc dmcVar = (dmc) this.b;
                p45 p45Var = (p45) this.c;
                if (!q29Var.d && dmcVar.pinned_to_top && !dmcVar.unsaved) {
                    p45Var.d(false, true);
                    q29Var.e.r(dmcVar, false, false);
                }
                dmcVar.unsaved = !dmcVar.unsaved;
                p45Var.i(dmcVar, true, q29Var.d);
                q29Var.a.e.n(dmcVar, dmcVar.unsaved);
                v6e v6eVar = new v6e();
                v6eVar.stargift = q29Var.e.h(dmcVar);
                v6eVar.unsave = dmcVar.unsaved;
                ConnectionsManager.getInstance(q29Var.b).sendRequest(v6eVar, null);
                break;
            case 28:
                q29 q29Var2 = (q29) this.d;
                dmc dmcVar2 = (dmc) this.b;
                g16 g16Var = (g16) this.c;
                loa loaVar2 = q29Var2.a;
                loaVar2.e.k(q29Var2.e.d, dmcVar2);
                g16Var.v();
                loaVar2.r();
                iqc c2 = loaVar2.e.c(q29Var2.e.d);
                if (c2 != null) {
                    u41.b0(loaVar2.a).R(dmcVar2.gift.getDocument(), nm.X2(ki6.a0(null, null, 2131749914, c3b.s1(dmcVar2.gift), c2.title))).j();
                    break;
                }
                break;
            default:
                j49 j49Var = (j49) this.d;
                j49Var.Y = new e49((e) this.b, (TL_wallet.card) this.c, objArr2 == true ? 1 : 0);
                j49Var.dismiss();
                break;
        }
    }

    public /* synthetic */ o28(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
