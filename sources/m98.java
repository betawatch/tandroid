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
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_account_verifyPhone;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.tlgen.TLMethod_payments_sendPaymentForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class m98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m98(rm8 rm8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 12;
        this.d = rm8Var;
        this.b = tL_error;
        this.c = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:253:0x07f8, code lost:
    
        if (r10 != 2) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0802, code lost:
    
        if (r10 == 3) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0808, code lost:
    
        if (r1.Q == 2) goto L231;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0865 A[LOOP:4: B:276:0x0860->B:278:0x0865, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x086f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x081c  */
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
        rn rnVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        lx1 lx1Var = null;
        char c = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                ((o98) this.d).o0((TLObject) this.c, (TLRPC.TL_error) this.b);
                break;
            case 1:
                wg8 wg8Var = (wg8) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                wg8Var.I1();
                if (tL_error == null) {
                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg8Var.getParentActivity());
                    alertDialog$Builder.a.X = uo6.a0("RestoreEmailSent", null, 2131745641, tL_auth_passwordRecovery.email_pattern);
                    alertDialog$Builder.a.V = uo6.M0(2131745639, null);
                    alertDialog$Builder.j(uo6.M0(2131747396, null), new tu6(wg8Var, tL_auth_passwordRecovery, (byte) 19));
                    Dialog showDialog = wg8Var.showDialog(alertDialog$Builder.a);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    wg8Var.X1(uo6.M0(R.string.AppName, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    wg8Var.X1(uo6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
            case 2:
                ((at4) this.d).h0(((TLRPC.TL_error) this.b).text, (String) this.c);
                break;
            case 3:
                mg8 mg8Var = (mg8) this.d;
                byte[] bArr = (byte[]) this.b;
                String str = (String) this.c;
                SecureRandom secureRandom = Utilities.b;
                wg8 wg8Var2 = mg8Var.e;
                secureRandom.setSeed(wg8Var2.N.secure_random);
                TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings = new TLMethod_account_updatePasswordSettings();
                TL_account.Password password = wg8Var2.N;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    tLMethod_account_updatePasswordSettings.password = e9a.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                }
                tLMethod_account_updatePasswordSettings.new_settings = new TL_account.passwordInputSettings();
                byte[] r1 = wg8.r1();
                wg8Var2.g1 = r1;
                wg8Var2.f1 = Utilities.g(Utilities.o(32L, r1));
                TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = wg8Var2.N.new_secure_algo;
                if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                    TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                    byte[] m = Utilities.m(cn.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                    wg8Var2.i1 = m;
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(m, 0, bArr2, 0, 32);
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(wg8Var2.i1, 32, bArr3, 0, 16);
                    byte[] bArr4 = wg8Var2.g1;
                    Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
                    tLMethod_account_updatePasswordSettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                    TL_account.passwordInputSettings passwordinputsettings = tLMethod_account_updatePasswordSettings.new_settings;
                    TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
                    tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
                    tL_secureSecretSettings.secure_secret = wg8Var2.g1;
                    tL_secureSecretSettings.secure_secret_id = wg8Var2.f1;
                    passwordinputsettings.flags |= 4;
                }
                i = ((e) wg8Var2).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_updatePasswordSettings, new jg8(mg8Var, objArr == true ? 1 : 0));
                break;
            case 4:
                sg8 sg8Var = (sg8) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLMethod_account_verifyPhone tLMethod_account_verifyPhone = (TLMethod_account_verifyPhone) this.c;
                int i5 = sg8Var.P;
                wg8 wg8Var3 = sg8Var.U;
                wg8Var3.I1();
                sg8Var.N = false;
                if (tL_error2 == null) {
                    sg8Var.r();
                    sg8Var.q();
                    wg8Var3.F1.c(wg8Var3.I, (String) wg8Var3.w1.get("phone"), null, null, null, null, null, null, null, null, new mf8(wg8Var3, (byte) 6), null);
                    break;
                } else {
                    sg8Var.O = tL_error2.text;
                    if (i5 == 3) {
                        int i6 = sg8Var.Q;
                        i2 = 4;
                        if (i6 != 4) {
                        }
                        sg8Var.p();
                        if (i5 == 2) {
                            cn.C3(true);
                            v28.e().a(sg8Var, v28.p4);
                        } else if (i5 == 3) {
                            cn.B3(true);
                            v28.e().a(sg8Var, v28.q4);
                        }
                        sg8Var.M = true;
                        if (i5 != 3) {
                            i4 = ((e) wg8Var3).currentAccount;
                            el.c0(i4, tL_error2, wg8Var3, tLMethod_account_verifyPhone, new Object[0]);
                        }
                        wg8Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                            i3 = 0;
                            while (true) {
                                editTextBoldCursorArr = sg8Var.d;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    editTextBoldCursorArr[0].requestFocus();
                                    break;
                                } else {
                                    editTextBoldCursorArr[i3].setText("");
                                    i3++;
                                }
                            }
                        } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            sg8Var.c(true);
                            wg8Var3.V1(null, 0, true);
                            break;
                        }
                    } else {
                        i2 = 4;
                    }
                    if (i5 == 2) {
                        int i7 = sg8Var.Q;
                        if (i7 != i2) {
                        }
                        sg8Var.p();
                        if (i5 == 2) {
                        }
                        sg8Var.M = true;
                        if (i5 != 3) {
                        }
                        wg8Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        i3 = 0;
                        while (true) {
                            editTextBoldCursorArr = sg8Var.d;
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
                    sg8Var.M = true;
                    if (i5 != 3) {
                    }
                    wg8Var3.Y1(true, false);
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    i3 = 0;
                    while (true) {
                        editTextBoldCursorArr = sg8Var.d;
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
                t18 t18Var = (t18) this.c;
                pVar.getClass();
                pVar.I0 = tL_payments_validatedRequestedInfo;
                t18Var.run();
                pVar.R0(false);
                pVar.V0(true, false);
                break;
            case 6:
                ((p) this.d).H0((TLRPC.TL_error) this.b, (TLMethod) this.c);
                break;
            case 7:
                ((p) this.d).C0((TLRPC.TL_error) this.b, (TLMethod_payments_sendPaymentForm) this.c);
                break;
            case 8:
                ((p) this.d).t0((TL_account.Password) this.b, (byte[]) this.c);
                break;
            case 9:
                pl8 pl8Var = (pl8) this.d;
                pl9 pl9Var = (pl9) this.b;
                View view = (View) this.c;
                jm8 jm8Var = pl8Var.a;
                jm8Var.Y2 = true;
                im8 im8Var = jm8Var.s1;
                ImageReceiver imageReceiver2 = jm8Var.P2;
                boolean[] zArr2 = {false};
                yob yobVar = jm8Var.i0;
                yobVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new qm(yobVar, (byte) 2)).setDuration(150L).start();
                int M = cn.M(8.0f);
                yob yobVar2 = new yob(jm8Var.getContext(), jm8Var.b1);
                jm8Var.i0 = yobVar2;
                yobVar2.setPadding(M, M, M, M);
                jm8Var.h0.addView(jm8Var.i0, eff.e(40, 40, 3));
                rn rnVar2 = jm8Var.S2;
                if (rnVar2 != null) {
                    rnVar2.o(jm8Var);
                    jm8Var.S2 = null;
                }
                tn tnVar = jm8Var.Q2;
                if (tnVar != null) {
                    tnVar.d(jm8Var);
                    jm8Var.Q2 = null;
                }
                jm8Var.T2 = false;
                if (pl9Var.g != 0) {
                    jm8Var.T2 = true;
                    rn rnVar3 = new rn(2, jm8Var.g2, pl9Var.g);
                    jm8Var.S2 = rnVar3;
                    rnVar3.b(jm8Var);
                } else if (pl9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(jm8Var.g2).r.get(pl9Var.f)) != null) {
                    jm8Var.R2.X(null, null, tz5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = ll9.a();
                    tz5 b = tz5.b(document3);
                    zArr = zArr2;
                    f = 0.0f;
                    imageReceiver2.c0(b, a, null, null, null, 0);
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().J(0, false, true);
                    }
                    jm8Var.i0.setReaction(pl9Var);
                    if (jm8Var.h1) {
                        TL_stories.StoryItem storyItem2 = im8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = im8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            storyViews.reactions_count++;
                            sl9.b(null, storyItem3.sent_reaction, storyViews);
                            jm8Var.c1(true);
                        }
                    }
                    if (pl9Var.g != 0 && (rnVar = jm8Var.i0.f) != null) {
                        tn a2 = tn.a(rnVar, false, true);
                        jm8Var.Q2 = a2;
                        a2.f(jm8Var);
                    }
                    jm8Var.w1.i0(jm8Var.f1, im8Var.a, pl9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    jm8Var.getLocationInWindow(iArr2);
                    jm8Var.a3 = iArr[0] - iArr2[0];
                    jm8Var.b3 = iArr[1] - iArr2[1];
                    jm8Var.c3 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    jm8Var.Z2 = f;
                    jm8Var.invalidate();
                    yob yobVar3 = jm8Var.i0;
                    yobVar3.setAllowDrawReaction(false);
                    imageReceiver = yobVar3.e;
                    if (pl9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) i57.e0(yuc.w0).r.get(pl9Var.f)) != null) {
                        imageReceiver.c0(tz5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.L(0);
                    }
                    ofFloat.addUpdateListener(new im(pl8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(pl8Var, zArr, yobVar3, (byte) 10));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    jm8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                f = 0.0f;
                jm8Var.i0.setReaction(pl9Var);
                if (jm8Var.h1) {
                }
                if (pl9Var.g != 0) {
                    tn a22 = tn.a(rnVar, false, true);
                    jm8Var.Q2 = a22;
                    a22.f(jm8Var);
                }
                jm8Var.w1.i0(jm8Var.f1, im8Var.a, pl9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                jm8Var.getLocationInWindow(iArr22);
                jm8Var.a3 = iArr3[0] - iArr22[0];
                jm8Var.b3 = iArr3[1] - iArr22[1];
                jm8Var.c3 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                jm8Var.Z2 = f;
                jm8Var.invalidate();
                yob yobVar32 = jm8Var.i0;
                yobVar32.setAllowDrawReaction(false);
                imageReceiver = yobVar32.e;
                if (pl9Var.g == 0) {
                    imageReceiver.c0(tz5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver.L(0);
                }
                ofFloat2.addUpdateListener(new im(pl8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(pl8Var, zArr, yobVar32, (byte) 10));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                jm8Var.Q0(false);
                break;
            case 10:
                hob hobVar = (hob) this.d;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.b;
                cxc cxcVar = (cxc) this.c;
                for (int i8 = 0; i8 < hobVar.i.size(); i8++) {
                    qh7 qh7Var = (qh7) hobVar.i.get(i8);
                    if (qh7Var != null && (storyItem = qh7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        cxcVar.a(document2);
                        break;
                    }
                }
                cxcVar.a(null);
                break;
            case 11:
                em8 em8Var = (em8) this.d;
                ab3 ab3Var = (ab3) this.b;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.c;
                jm8 jm8Var2 = em8Var.x;
                el.P(jm8Var2.getContext(), null, ab3Var, new jk8((Object) em8Var, (Object) storyItem5, (Object) ab3Var, (byte) (c == true ? 1 : 0)));
                em8 em8Var2 = jm8Var2.X0;
                if (em8Var2 != null) {
                    em8Var2.a();
                    break;
                }
                break;
            case 12:
                rm8 rm8Var = (rm8) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error3 == null) {
                    rm8Var.q1 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull P0 = cq7.w1(rm8Var.a).P0(rm8Var.o1);
                    if (P0 != null) {
                        P0.exported_invite = rm8Var.q1;
                    }
                    rm8Var.n1.setLink(rm8Var.q1.link);
                }
                rm8Var.p1 = false;
                break;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                vp8 vp8Var = (vp8) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.E4.e0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                cn.r(vp8Var);
                cn.h3(vp8Var, 800L);
                break;
            case 14:
                PhotoViewer photoViewer2 = (PhotoViewer) this.d;
                vz5 vz5Var = (vz5) this.b;
                String str2 = (String) this.c;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                vz5Var.a();
                if (str2.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = (byte) 2;
                    photoViewer2.z4 = str2;
                    break;
                }
                break;
            case 15:
                PhotoViewer photoViewer3 = (PhotoViewer) this.d;
                boolean[] zArr3 = (boolean[]) this.b;
                pq8 pq8Var = (pq8) this.c;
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
                    pq8Var.run();
                    break;
                }
                break;
            case 16:
                ns8 ns8Var = (ns8) this.d;
                ns8 ns8Var2 = (ns8) this.b;
                int[] iArr4 = (int[]) this.c;
                PhotoViewer photoViewer4 = ns8Var.d;
                if (photoViewer4.H != null && ns8Var2 == photoViewer4.H8) {
                    photoViewer4.H8 = null;
                    photoViewer4.A8 = iArr4[5];
                    photoViewer4.s8 = iArr4[4];
                    photoViewer4.t8 = iArr4[7];
                    float f2 = photoViewer4.q8 / 8;
                    PhotoViewer photoViewer5 = ns8Var.d;
                    photoViewer4.B8 = (long) ((f2 * photoViewer5.s8) / 1000.0f);
                    boolean z = photoViewer5.u8;
                    PhotoViewer photoViewer6 = ns8Var.d;
                    if (z) {
                        photoViewer6.l8 = iArr4[8];
                        photoViewer6.T2();
                        if (ns8Var.d.i8 > ns8Var.d.j8 - 1) {
                            PhotoViewer photoViewer7 = ns8Var.d;
                            photoViewer7.i8 = photoViewer7.j8 - 1;
                        }
                        PhotoViewer photoViewer8 = ns8Var.d;
                        if (!photoViewer8.L4) {
                            vyc vycVar = photoViewer8.n1;
                            boolean z2 = photoViewer8.j8 > 1;
                            PhotoViewer photoViewer9 = ns8Var.d;
                            vycVar.a(Math.min(photoViewer9.o8, ns8Var.d.p8), z2, photoViewer9.r);
                        }
                        if (e41.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(ns8Var.d.j8);
                            sb.append(" w = ");
                            sb.append(ns8Var.d.m8);
                            sb.append(" h = ");
                            sb.append(ns8Var.d.n8);
                            sb.append(" r = ");
                            y50.q(ns8Var.d.l8, sb);
                        }
                        ns8Var.d.Y7.invalidate();
                    } else {
                        if (!photoViewer6.L4) {
                            photoViewer6.n1.a(Math.min(photoViewer6.o8, ns8Var.d.p8), false, photoViewer6.r);
                        }
                        ns8Var.d.j8 = 0;
                    }
                    ns8Var.d.Q2();
                    ns8Var.d.K2();
                    break;
                }
                break;
            case 17:
                rw rwVar = (rw) this.d;
                String str3 = (String) this.b;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.c;
                ls8 ls8Var = (ls8) rwVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + ls8Var.x).put("platform", "DESKTOP"))).put("videoId", ls8Var.x).toString().getBytes("UTF-8"));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr5 = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr5);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = new JSONObject(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (ls8Var.L == 0) {
                                    ls8Var.s = optString;
                                    break;
                                } else {
                                    ls8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr5, 0, read);
                        }
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
                break;
            case 18:
                vv8 vv8Var = (vv8) this.d;
                w1d w1dVar = (w1d) this.b;
                jzc jzcVar = (jzc) this.c;
                gx4 gx4Var = vv8Var.c;
                gx4Var.getClass();
                w1dVar.k0(new y1d(jzcVar, gx4Var));
                break;
            case 19:
                ky8 ky8Var = (ky8) this.d;
                wx1 wx1Var = (wx1) this.b;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.c;
                qh7 qh7Var2 = ky8Var.L;
                byte[] bArr6 = pollAnswer.option;
                if (qh7Var2 != null && (message = qh7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    qh7.E0(message);
                    lx1Var = new lx1();
                    lx1Var.a = qh7Var2;
                    lx1Var.b = -1;
                    lx1Var.c = -1;
                    lx1Var.h = true;
                    lx1Var.e = bArr6;
                    lx1Var.f();
                }
                wx1Var.qc(qh7Var2, lx1Var);
                ky8Var.b(false);
                break;
            case 20:
                xy8 xy8Var = (xy8) this.d;
                wy8 wy8Var = (wy8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (xy8Var.isShowing()) {
                    xy8Var.t1.remove(wy8Var);
                    if (tLObject3 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject3;
                        cq7.w1(xy8Var.a).p4(tL_messages_votesList.users, false);
                        wy8Var.b.addAll(tL_messages_votesList.votes);
                        wy8Var.c = tL_messages_votesList.next_offset;
                        xy8Var.z0(null);
                        xy8Var.l1.X(true);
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
                    b61.e0(tL_error4);
                    break;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolTrue)) {
                    bxb.v(null, 2131743328, b61.b0(premiumPreviewFragment), null);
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
                        if (fh2.T(profileActivity.I2)) {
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
                            tL_chatParticipant.inviter_id = yuc.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.y2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.y2.participants_count++;
                        profileActivity.getMessagesController().o4(user, false, false);
                    }
                }
                profileActivity.w4(true, false);
                break;
            case 23:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                String str4 = (String) this.b;
                String str5 = (String) this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (cn.g(str4)) {
                    b61.b0(profileActivity2).i(str5).j();
                    break;
                }
                break;
            case 24:
                ProfileActivity profileActivity3 = (ProfileActivity) this.d;
                ot1 ot1Var = (ot1) this.b;
                wx1 wx1Var2 = (wx1) this.c;
                RectF rectF3 = ProfileActivity.o7;
                yb2 yb2Var = ot1Var.e;
                ViewGroup viewGroup = (ViewGroup) wx1Var2.fragmentView;
                RectF rectF4 = r4d.h;
                r4d.c(yb2Var, viewGroup, rectF4);
                profileActivity3.y6 = rectF4.left;
                profileActivity3.j2();
                break;
            case 25:
                b61.D((yi1) this.d, (TLRPC.User) this.b, ((TLRPC.Chat) this.c).title).j();
                break;
            case 26:
                dya dyaVar = (dya) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                e eVar = (e) this.c;
                dyaVar.M = -1;
                if (tL_error5 != null) {
                    b61.b0(eVar).g0(tL_error5, false);
                    break;
                }
                break;
            case 27:
                pa9 pa9Var = (pa9) this.d;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.b;
                u85 u85Var = (u85) this.c;
                if (!pa9Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    u85Var.d(false, true);
                    pa9Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                u85Var.i(savedStarGift, true, pa9Var.d);
                pa9Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                tLMethod_payments_saveStarGift.stargift = pa9Var.e.h(savedStarGift);
                tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(pa9Var.b).sendRequest(tLMethod_payments_saveStarGift, null);
                break;
            case 28:
                pa9 pa9Var2 = (pa9) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.b;
                d76 d76Var = (d76) this.c;
                dya dyaVar2 = pa9Var2.a;
                dyaVar2.e.k(pa9Var2.e.d, savedStarGift2);
                d76Var.v();
                dyaVar2.r();
                TL_stars.TL_starGiftCollection c2 = dyaVar2.e.c(pa9Var2.e.d);
                if (c2 != null) {
                    b61.b0(dyaVar2.a).R(savedStarGift2.gift.getDocument(), cn.W2(uo6.a0(null, null, 2131749914, ndb.s1(savedStarGift2.gift), c2.title))).j();
                    break;
                }
                break;
            default:
                kc9 kc9Var = (kc9) this.d;
                kc9Var.Y = new ec9((e) this.b, (TL_wallet.card) this.c, objArr2 == true ? 1 : 0);
                kc9Var.dismiss();
                break;
        }
    }

    public /* synthetic */ m98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
