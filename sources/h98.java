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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h98(nm8 nm8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 12;
        this.d = nm8Var;
        this.b = tL_error;
        this.c = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:253:0x07f7, code lost:
    
        if (r10 != 2) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0801, code lost:
    
        if (r10 == 3) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0807, code lost:
    
        if (r1.Q == 2) goto L231;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0864 A[LOOP:4: B:276:0x085f->B:278:0x0864, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x086e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x081b  */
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
        TLRPC.TL_availableReaction tL_availableReaction;
        boolean[] zArr;
        float f;
        ImageReceiver imageReceiver;
        TLRPC.TL_availableReaction tL_availableReaction2;
        pn pnVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        fx1 fx1Var = null;
        char c = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                ((j98) this.d).p0((TLObject) this.c, (TLRPC.TL_error) this.b);
                break;
            case 1:
                rg8 rg8Var = (rg8) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                rg8Var.I1();
                if (tL_error == null) {
                    chc chcVar = (chc) tLObject;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg8Var.getParentActivity());
                    alertDialog$Builder.a.X = oo6.a0("RestoreEmailSent", null, 2131745641, chcVar.email_pattern);
                    alertDialog$Builder.a.V = oo6.M0(2131745639, null);
                    alertDialog$Builder.j(oo6.M0(2131747396, null), new rt6(rg8Var, chcVar, (byte) 20));
                    Dialog showDialog = rg8Var.showDialog(alertDialog$Builder.a);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    rg8Var.X1(oo6.M0(R.string.AppName, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    rg8Var.X1(oo6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
            case 2:
                ((ts4) this.d).Y(((TLRPC.TL_error) this.b).text, (String) this.c);
                break;
            case 3:
                hg8 hg8Var = (hg8) this.d;
                byte[] bArr = (byte[]) this.b;
                String str = (String) this.c;
                SecureRandom secureRandom = Utilities.b;
                rg8 rg8Var2 = hg8Var.e;
                secureRandom.setSeed(rg8Var2.N.secure_random);
                vtc vtcVar = new vtc();
                TL_account.Password password = rg8Var2.N;
                f5c f5cVar = password.current_algo;
                if (f5cVar instanceof g5c) {
                    vtcVar.password = o4h.d(bArr, password.srp_id, password.srp_B, (g5c) f5cVar);
                }
                vtcVar.new_settings = new TL_account.passwordInputSettings();
                byte[] r1 = rg8.r1();
                rg8Var2.g1 = r1;
                rg8Var2.f1 = Utilities.g(Utilities.o(32L, r1));
                o6c o6cVar = rg8Var2.N.new_secure_algo;
                if (o6cVar instanceof p6c) {
                    p6c p6cVar = (p6c) o6cVar;
                    byte[] m = Utilities.m(an.k1(str), p6cVar.salt);
                    rg8Var2.i1 = m;
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(m, 0, bArr2, 0, 32);
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(rg8Var2.i1, 32, bArr3, 0, 16);
                    byte[] bArr4 = rg8Var2.g1;
                    Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
                    vtcVar.new_settings.new_secure_settings = new y6c();
                    TL_account.passwordInputSettings passwordinputsettings = vtcVar.new_settings;
                    y6c y6cVar = passwordinputsettings.new_secure_settings;
                    y6cVar.secure_algo = p6cVar;
                    y6cVar.secure_secret = rg8Var2.g1;
                    y6cVar.secure_secret_id = rg8Var2.f1;
                    passwordinputsettings.flags |= 4;
                }
                i = ((e) rg8Var2).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(vtcVar, new eg8(hg8Var, objArr == true ? 1 : 0));
                break;
            case 4:
                ng8 ng8Var = (ng8) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                guc gucVar = (guc) this.c;
                int i5 = ng8Var.P;
                rg8 rg8Var3 = ng8Var.U;
                rg8Var3.I1();
                ng8Var.N = false;
                if (tL_error2 == null) {
                    ng8Var.r();
                    ng8Var.q();
                    rg8Var3.F1.c(rg8Var3.I, (String) rg8Var3.w1.get("phone"), null, null, null, null, null, null, null, null, new hf8(rg8Var3, (byte) 6), null);
                    break;
                } else {
                    ng8Var.O = tL_error2.text;
                    if (i5 == 3) {
                        int i6 = ng8Var.Q;
                        i2 = 4;
                        if (i6 != 4) {
                        }
                        ng8Var.p();
                        if (i5 == 2) {
                            an.D3(true);
                            q28.e().a(ng8Var, q28.p4);
                        } else if (i5 == 3) {
                            an.C3(true);
                            q28.e().a(ng8Var, q28.q4);
                        }
                        ng8Var.M = true;
                        if (i5 != 3) {
                            i4 = ((e) rg8Var3).currentAccount;
                            dl.c0(i4, tL_error2, rg8Var3, gucVar, new Object[0]);
                        }
                        rg8Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                            i3 = 0;
                            while (true) {
                                editTextBoldCursorArr = ng8Var.d;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    editTextBoldCursorArr[0].requestFocus();
                                    break;
                                } else {
                                    editTextBoldCursorArr[i3].setText("");
                                    i3++;
                                }
                            }
                        } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            ng8Var.c(true);
                            rg8Var3.V1(null, 0, true);
                            break;
                        }
                    } else {
                        i2 = 4;
                    }
                    if (i5 == 2) {
                        int i7 = ng8Var.Q;
                        if (i7 != i2) {
                        }
                        ng8Var.p();
                        if (i5 == 2) {
                        }
                        ng8Var.M = true;
                        if (i5 != 3) {
                        }
                        rg8Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        i3 = 0;
                        while (true) {
                            editTextBoldCursorArr = ng8Var.d;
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
                    ng8Var.M = true;
                    if (i5 != 3) {
                    }
                    rg8Var3.Y1(true, false);
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    i3 = 0;
                    while (true) {
                        editTextBoldCursorArr = ng8Var.d;
                        if (i3 >= editTextBoldCursorArr.length) {
                        }
                        editTextBoldCursorArr[i3].setText("");
                        i3++;
                    }
                }
                break;
            case 5:
                p pVar = (p) this.d;
                TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = (TLRPC.TL_payments_validatedRequestedInfo) this.b;
                n18 n18Var = (n18) this.c;
                pVar.getClass();
                pVar.I0 = tL_payments_validatedRequestedInfo;
                n18Var.run();
                pVar.R0(false);
                pVar.V0(true, false);
                break;
            case 6:
                ((p) this.d).H0((TLRPC.TL_error) this.b, (TLMethod) this.c);
                break;
            case 7:
                ((p) this.d).C0((TLRPC.TL_error) this.b, (odd) this.c);
                break;
            case 8:
                ((p) this.d).u0((TL_account.Password) this.b, (byte[]) this.c);
                break;
            case 9:
                ll8 ll8Var = (ll8) this.d;
                kl9 kl9Var = (kl9) this.b;
                View view = (View) this.c;
                fm8 fm8Var = ll8Var.a;
                fm8Var.Y2 = true;
                em8 em8Var = fm8Var.s1;
                ImageReceiver imageReceiver2 = fm8Var.P2;
                boolean[] zArr2 = {false};
                rob robVar = fm8Var.i0;
                robVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new om(robVar, (byte) 2)).setDuration(150L).start();
                int M = an.M(8.0f);
                rob robVar2 = new rob(fm8Var.getContext(), fm8Var.b1);
                fm8Var.i0 = robVar2;
                robVar2.setPadding(M, M, M, M);
                fm8Var.h0.addView(fm8Var.i0, hyg.e(40, 40, 3));
                pn pnVar2 = fm8Var.S2;
                if (pnVar2 != null) {
                    pnVar2.o(fm8Var);
                    fm8Var.S2 = null;
                }
                rn rnVar = fm8Var.Q2;
                if (rnVar != null) {
                    rnVar.d(fm8Var);
                    fm8Var.Q2 = null;
                }
                fm8Var.T2 = false;
                if (kl9Var.g != 0) {
                    fm8Var.T2 = true;
                    pn pnVar3 = new pn(2, fm8Var.g2, kl9Var.g);
                    fm8Var.S2 = pnVar3;
                    pnVar3.b(fm8Var);
                } else if (kl9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(fm8Var.g2).r.get(kl9Var.f)) != null) {
                    fm8Var.R2.X(null, null, mz5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = gl9.a();
                    mz5 b = mz5.b(document3);
                    zArr = zArr2;
                    f = 0.0f;
                    imageReceiver2.c0(b, a, null, null, null, 0);
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().J(0, false, true);
                    }
                    fm8Var.i0.setReaction(kl9Var);
                    if (fm8Var.h1) {
                        TL_stories.StoryItem storyItem2 = em8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = em8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            storyViews.reactions_count++;
                            nl9.b(null, storyItem3.sent_reaction, storyViews);
                            fm8Var.c1(true);
                        }
                    }
                    if (kl9Var.g != 0 && (pnVar = fm8Var.i0.f) != null) {
                        rn a2 = rn.a(pnVar, false, true);
                        fm8Var.Q2 = a2;
                        a2.f(fm8Var);
                    }
                    fm8Var.w1.i0(fm8Var.f1, em8Var.a, kl9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    fm8Var.getLocationInWindow(iArr2);
                    fm8Var.a3 = iArr[0] - iArr2[0];
                    fm8Var.b3 = iArr[1] - iArr2[1];
                    fm8Var.c3 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    fm8Var.Z2 = f;
                    fm8Var.invalidate();
                    rob robVar3 = fm8Var.i0;
                    robVar3.setAllowDrawReaction(false);
                    imageReceiver = robVar3.e;
                    if (kl9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) c57.e0(aee.w0).r.get(kl9Var.f)) != null) {
                        imageReceiver.c0(mz5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.L(0);
                    }
                    ofFloat.addUpdateListener(new gm(ll8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(ll8Var, zArr, robVar3, (byte) 10));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    fm8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                f = 0.0f;
                fm8Var.i0.setReaction(kl9Var);
                if (fm8Var.h1) {
                }
                if (kl9Var.g != 0) {
                    rn a22 = rn.a(pnVar, false, true);
                    fm8Var.Q2 = a22;
                    a22.f(fm8Var);
                }
                fm8Var.w1.i0(fm8Var.f1, em8Var.a, kl9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                fm8Var.getLocationInWindow(iArr22);
                fm8Var.a3 = iArr3[0] - iArr22[0];
                fm8Var.b3 = iArr3[1] - iArr22[1];
                fm8Var.c3 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                fm8Var.Z2 = f;
                fm8Var.invalidate();
                rob robVar32 = fm8Var.i0;
                robVar32.setAllowDrawReaction(false);
                imageReceiver = robVar32.e;
                if (kl9Var.g == 0) {
                    imageReceiver.c0(mz5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver.L(0);
                }
                ofFloat2.addUpdateListener(new gm(ll8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(ll8Var, zArr, robVar32, (byte) 10));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                fm8Var.Q0(false);
                break;
            case 10:
                aob aobVar = (aob) this.d;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.b;
                ege egeVar = (ege) this.c;
                for (int i8 = 0; i8 < aobVar.i.size(); i8++) {
                    hh7 hh7Var = (hh7) aobVar.i.get(i8);
                    if (hh7Var != null && (storyItem = hh7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        egeVar.a(document2);
                        break;
                    }
                }
                egeVar.a(null);
                break;
            case 11:
                am8 am8Var = (am8) this.d;
                ta3 ta3Var = (ta3) this.b;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.c;
                fm8 fm8Var2 = am8Var.x;
                dl.P(fm8Var2.getContext(), null, ta3Var, new ek8((Object) am8Var, (Object) storyItem5, (Object) ta3Var, (byte) (c == true ? 1 : 0)));
                am8 am8Var2 = fm8Var2.X0;
                if (am8Var2 != null) {
                    am8Var2.a();
                    break;
                }
                break;
            case 12:
                nm8 nm8Var = (nm8) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error3 == null) {
                    nm8Var.q1 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull P0 = wp7.w1(nm8Var.a).P0(nm8Var.o1);
                    if (P0 != null) {
                        P0.exported_invite = nm8Var.q1;
                    }
                    nm8Var.n1.setLink(nm8Var.q1.link);
                }
                nm8Var.p1 = false;
                break;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                qp8 qp8Var = (qp8) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.E4.e0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                an.r(qp8Var);
                an.i3(qp8Var, 800L);
                break;
            case 14:
                PhotoViewer photoViewer2 = (PhotoViewer) this.d;
                oz5 oz5Var = (oz5) this.b;
                String str2 = (String) this.c;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                oz5Var.a();
                if (str2.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = (byte) 2;
                    photoViewer2.z4 = str2;
                    break;
                }
                break;
            case 15:
                PhotoViewer photoViewer3 = (PhotoViewer) this.d;
                boolean[] zArr3 = (boolean[]) this.b;
                kq8 kq8Var = (kq8) this.c;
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
                    kq8Var.run();
                    break;
                }
                break;
            case 16:
                js8 js8Var = (js8) this.d;
                js8 js8Var2 = (js8) this.b;
                int[] iArr4 = (int[]) this.c;
                PhotoViewer photoViewer4 = js8Var.d;
                if (photoViewer4.H != null && js8Var2 == photoViewer4.H8) {
                    photoViewer4.H8 = null;
                    photoViewer4.A8 = iArr4[5];
                    photoViewer4.s8 = iArr4[4];
                    photoViewer4.t8 = iArr4[7];
                    float f2 = photoViewer4.q8 / 8;
                    PhotoViewer photoViewer5 = js8Var.d;
                    photoViewer4.B8 = (long) ((f2 * photoViewer5.s8) / 1000.0f);
                    boolean z = photoViewer5.u8;
                    PhotoViewer photoViewer6 = js8Var.d;
                    if (z) {
                        photoViewer6.l8 = iArr4[8];
                        photoViewer6.T2();
                        if (js8Var.d.i8 > js8Var.d.j8 - 1) {
                            PhotoViewer photoViewer7 = js8Var.d;
                            photoViewer7.i8 = photoViewer7.j8 - 1;
                        }
                        PhotoViewer photoViewer8 = js8Var.d;
                        if (!photoViewer8.L4) {
                            xhe xheVar = photoViewer8.n1;
                            boolean z2 = photoViewer8.j8 > 1;
                            PhotoViewer photoViewer9 = js8Var.d;
                            xheVar.a(Math.min(photoViewer9.o8, js8Var.d.p8), z2, photoViewer9.r);
                        }
                        if (z31.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(js8Var.d.j8);
                            sb.append(" w = ");
                            sb.append(js8Var.d.m8);
                            sb.append(" h = ");
                            sb.append(js8Var.d.n8);
                            sb.append(" r = ");
                            w50.q(js8Var.d.l8, sb);
                        }
                        js8Var.d.Y7.invalidate();
                    } else {
                        if (!photoViewer6.L4) {
                            photoViewer6.n1.a(Math.min(photoViewer6.o8, js8Var.d.p8), false, photoViewer6.r);
                        }
                        js8Var.d.j8 = 0;
                    }
                    js8Var.d.Q2();
                    js8Var.d.K2();
                    break;
                }
                break;
            case 17:
                pw pwVar = (pw) this.d;
                String str3 = (String) this.b;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.c;
                hs8 hs8Var = (hs8) pwVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + hs8Var.x).put("platform", "DESKTOP"))).put("videoId", hs8Var.x).toString().getBytes("UTF-8"));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr5 = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr5);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = p4h.c(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (hs8Var.L == 0) {
                                    hs8Var.s = optString;
                                    break;
                                } else {
                                    hs8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr5, 0, read);
                        }
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
                break;
            case 18:
                qv8 qv8Var = (qv8) this.d;
                yke ykeVar = (yke) this.b;
                lie lieVar = (lie) this.c;
                bx4 bx4Var = qv8Var.c;
                bx4Var.getClass();
                ykeVar.t0(new ale(lieVar, bx4Var));
                break;
            case 19:
                fy8 fy8Var = (fy8) this.d;
                qx1 qx1Var = (qx1) this.b;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.c;
                hh7 hh7Var2 = fy8Var.L;
                byte[] bArr6 = pollAnswer.option;
                if (hh7Var2 != null && (message = hh7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    hh7.E0(message);
                    fx1Var = new fx1();
                    fx1Var.a = hh7Var2;
                    fx1Var.b = -1;
                    fx1Var.c = -1;
                    fx1Var.h = true;
                    fx1Var.e = bArr6;
                    fx1Var.f();
                }
                qx1Var.tc(hh7Var2, fx1Var);
                fy8Var.b(false);
                break;
            case 20:
                sy8 sy8Var = (sy8) this.d;
                ry8 ry8Var = (ry8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (sy8Var.isShowing()) {
                    sy8Var.t1.remove(ry8Var);
                    if (tLObject3 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject3;
                        wp7.w1(sy8Var.a).q4(tL_messages_votesList.users, false);
                        ry8Var.b.addAll(tL_messages_votesList.votes);
                        ry8Var.c = tL_messages_votesList.next_offset;
                        sy8Var.z0(null);
                        sy8Var.l1.X(true);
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
                    w51.e0(tL_error4);
                    break;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolTrue)) {
                    uwb.v(null, 2131743328, w51.b0(premiumPreviewFragment), null);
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
                    TLRPC.User user = (TLRPC.User) arrayList.get(i9);
                    if (!hashSet.contains(Long.valueOf(user.id))) {
                        TLRPC.ChatFull chatFull = profileActivity.y2;
                        if (chatFull.participants == null) {
                            chatFull.participants = new TLRPC.TL_chatParticipants();
                        }
                        if (xg2.T(profileActivity.I2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new TLRPC.TL_peerUser();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = user.id;
                            channelParticipant.date = profileActivity.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = user.id;
                            profileActivity.y2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                            tL_chatParticipant.user_id = user.id;
                            tL_chatParticipant.inviter_id = aee.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.y2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.y2.participants_count++;
                        profileActivity.getMessagesController().p4(user, false, false);
                    }
                }
                profileActivity.w4(true, false);
                break;
            case 23:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                String str4 = (String) this.b;
                String str5 = (String) this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (an.g(str4)) {
                    w51.b0(profileActivity2).i(str5).j();
                    break;
                }
                break;
            case 24:
                ProfileActivity profileActivity3 = (ProfileActivity) this.d;
                jt1 jt1Var = (jt1) this.b;
                qx1 qx1Var2 = (qx1) this.c;
                RectF rectF3 = ProfileActivity.o7;
                rb2 rb2Var = jt1Var.e;
                ViewGroup viewGroup = (ViewGroup) qx1Var2.fragmentView;
                RectF rectF4 = tne.h;
                tne.c(rb2Var, viewGroup, rectF4);
                profileActivity3.y6 = rectF4.left;
                profileActivity3.j2();
                break;
            case 25:
                w51.D((ti1) this.d, (TLRPC.User) this.b, ((TLRPC.Chat) this.c).title).j();
                break;
            case 26:
                vxa vxaVar = (vxa) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                e eVar = (e) this.c;
                vxaVar.M = -1;
                if (tL_error5 != null) {
                    w51.b0(eVar).g0(tL_error5, false);
                    break;
                }
                break;
            case 27:
                la9 la9Var = (la9) this.d;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.b;
                q85 q85Var = (q85) this.c;
                if (!la9Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    q85Var.d(false, true);
                    la9Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                q85Var.i(savedStarGift, true, la9Var.d);
                la9Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                ndd nddVar = new ndd();
                nddVar.stargift = la9Var.e.h(savedStarGift);
                nddVar.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(la9Var.b).sendRequest(nddVar, null);
                break;
            case 28:
                la9 la9Var2 = (la9) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.b;
                w66 w66Var = (w66) this.c;
                vxa vxaVar2 = la9Var2.a;
                vxaVar2.e.k(la9Var2.e.d, savedStarGift2);
                w66Var.v();
                vxaVar2.r();
                TL_stars.TL_starGiftCollection c2 = vxaVar2.e.c(la9Var2.e.d);
                if (c2 != null) {
                    w51.b0(vxaVar2.a).R(savedStarGift2.gift.getDocument(), an.X2(oo6.a0(null, null, 2131749914, hdb.s1(savedStarGift2.gift), c2.title))).j();
                    break;
                }
                break;
            default:
                gc9 gc9Var = (gc9) this.d;
                gc9Var.Y = new ac9((e) this.b, (TL_wallet.card) this.c, objArr2 == true ? 1 : 0);
                gc9Var.dismiss();
                break;
        }
    }

    public /* synthetic */ h98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
