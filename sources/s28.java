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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class s28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s28(bh8 bh8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 15;
        this.b = bh8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x0747, code lost:
    
        if (r6 != 2) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0752, code lost:
    
        if (r6 == 3) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0758, code lost:
    
        if (r1.Q == r13) goto L216;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07b5 A[LOOP:4: B:260:0x07b0->B:262:0x07b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x07bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x076c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        EditTextBoldCursor[] editTextBoldCursorArr;
        int i5;
        lsb lsbVar;
        boolean[] zArr;
        ImageReceiver imageReceiver;
        lsb lsbVar2;
        cn cnVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        r8 = null;
        r8 = null;
        pv1 pv1Var = null;
        switch (this.a) {
            case 0:
                boolean[] zArr2 = (boolean[]) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                k08 k08Var = (k08) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    Runnable runnable = runnableArr[0];
                    if (runnable != null) {
                        runnable.run();
                    }
                    k08Var.a(0L);
                    break;
                }
                break;
            case 1:
                boolean[] zArr3 = (boolean[]) this.b;
                e21 e21Var = (e21) this.c;
                ze zeVar = (ze) this.d;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    e21Var.c(false);
                    zeVar.dismiss();
                    break;
                }
                break;
            case 2:
                m1b m1bVar = (m1b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                String str = (String) this.d;
                e T = LaunchActivity.T();
                v41 v41Var = m1bVar != null ? (v41) m1bVar.run() : null;
                if (v41Var == null) {
                    v41Var = T != null ? v41.b0(T) : v41.Y();
                }
                TLRPC.Document document3 = starGift.getDocument();
                o41 q = document3 != null ? v41Var.q(document3, str) : v41Var.Q(R.raw.contact_check, 36, str);
                q.u = true;
                q.j();
                break;
            case 3:
                ((h48) this.b).p0((TLObject) this.d, (TLRPC.TL_error) this.c);
                break;
            case 4:
                mb8 mb8Var = (mb8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                mb8Var.I1();
                if (tL_error == null) {
                    k8d k8dVar = (k8d) tLObject;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mb8Var.getParentActivity());
                    alertDialog$Builder.a.X = fj6.a0("RestoreEmailSent", null, 2131745608, k8dVar.email_pattern);
                    alertDialog$Builder.a.V = fj6.M0(2131745606, null);
                    alertDialog$Builder.j(fj6.M0(2131747363, null), new ao6(mb8Var, k8dVar, (byte) 21));
                    Dialog showDialog = mb8Var.showDialog(alertDialog$Builder.a);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(tL_error.text).intValue();
                    mb8Var.X1(fj6.M0(R.string.AppName, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    mb8Var.X1(fj6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
            case 5:
                ((kf4) this.b).Q(((TLRPC.TL_error) this.c).text, (String) this.d);
                break;
            case 6:
                db8 db8Var = (db8) this.b;
                byte[] bArr = (byte[]) this.c;
                String str2 = (String) this.d;
                SecureRandom secureRandom = Utilities.b;
                mb8 mb8Var2 = db8Var.e;
                secureRandom.setSeed(mb8Var2.N.secure_random);
                dqd dqdVar = new dqd();
                j6d j6dVar = mb8Var2.N;
                nkc nkcVar = j6dVar.current_algo;
                if (nkcVar instanceof okc) {
                    dqdVar.password = i0i.d(bArr, j6dVar.srp_id, j6dVar.srp_B, (okc) nkcVar);
                }
                dqdVar.new_settings = new k6d();
                byte[] r1 = mb8.r1();
                mb8Var2.g1 = r1;
                mb8Var2.f1 = Utilities.g(Utilities.o(32L, r1, 0));
                mpc mpcVar = mb8Var2.N.new_secure_algo;
                if (mpcVar instanceof npc) {
                    npc npcVar = (npc) mpcVar;
                    byte[] m = Utilities.m(nm.k1(str2), npcVar.salt);
                    mb8Var2.i1 = m;
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(m, 0, bArr2, 0, 32);
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(mb8Var2.i1, 32, bArr3, 0, 16);
                    byte[] bArr4 = mb8Var2.g1;
                    Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
                    dqdVar.new_settings.new_secure_settings = new wpc();
                    k6d k6dVar = dqdVar.new_settings;
                    wpc wpcVar = k6dVar.new_secure_settings;
                    wpcVar.secure_algo = npcVar;
                    wpcVar.secure_secret = mb8Var2.g1;
                    wpcVar.secure_secret_id = mb8Var2.f1;
                    k6dVar.flags |= 4;
                }
                i = ((e) mb8Var2).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(dqdVar, new ab8(db8Var, null == true ? 1 : 0));
                break;
            case 7:
                ib8 ib8Var = (ib8) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                oqd oqdVar = (oqd) this.d;
                int i6 = ib8Var.P;
                mb8 mb8Var3 = ib8Var.U;
                mb8Var3.I1();
                ib8Var.N = false;
                if (tL_error2 == null) {
                    ib8Var.s();
                    ib8Var.r();
                    mb8Var3.F1.p(mb8Var3.I, (String) mb8Var3.w1.get("phone"), null, null, null, null, null, null, null, null, new ea8(mb8Var3, (byte) 6), null);
                    break;
                } else {
                    ib8Var.O = tL_error2.text;
                    if (i6 == 3) {
                        int i7 = ib8Var.Q;
                        i2 = 4;
                        i3 = 2;
                        if (i7 != 4) {
                        }
                        ib8Var.q();
                        if (i6 == i3) {
                            nm.D3(true);
                            ex7.e().a(ib8Var, ex7.p4);
                        } else if (i6 == 3) {
                            nm.C3(true);
                            ex7.e().a(ib8Var, ex7.q4);
                        }
                        ib8Var.M = true;
                        if (i6 != 3) {
                            i5 = ((e) mb8Var3).currentAccount;
                            qk.c0(i5, tL_error2, mb8Var3, oqdVar, new Object[0]);
                        }
                        mb8Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                            i4 = 0;
                            while (true) {
                                editTextBoldCursorArr = ib8Var.d;
                                if (i4 >= editTextBoldCursorArr.length) {
                                    editTextBoldCursorArr[0].requestFocus();
                                    break;
                                } else {
                                    editTextBoldCursorArr[i4].setText("");
                                    i4++;
                                }
                            }
                        } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            ib8Var.c(true);
                            mb8Var3.V1(null, 0, true);
                            break;
                        }
                    } else {
                        i2 = 4;
                        i3 = 2;
                    }
                    if (i6 == i3) {
                        int i8 = ib8Var.Q;
                        if (i8 != i2) {
                        }
                        ib8Var.q();
                        if (i6 == i3) {
                        }
                        ib8Var.M = true;
                        if (i6 != 3) {
                        }
                        mb8Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        i4 = 0;
                        while (true) {
                            editTextBoldCursorArr = ib8Var.d;
                            if (i4 >= editTextBoldCursorArr.length) {
                            }
                            editTextBoldCursorArr[i4].setText("");
                            i4++;
                        }
                    }
                    if (i6 == i2) {
                        break;
                    }
                    if (i6 == i3) {
                    }
                    ib8Var.M = true;
                    if (i6 != 3) {
                    }
                    mb8Var3.Y1(true, false);
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    i4 = 0;
                    while (true) {
                        editTextBoldCursorArr = ib8Var.d;
                        if (i4 >= editTextBoldCursorArr.length) {
                        }
                        editTextBoldCursorArr[i4].setText("");
                        i4++;
                    }
                }
                break;
            case 8:
                m mVar = (m) this.b;
                gjd gjdVar = (gjd) this.c;
                lv7 lv7Var = (lv7) this.d;
                mVar.getClass();
                mVar.I0 = gjdVar;
                lv7Var.run();
                mVar.R0(false);
                mVar.V0(true, false);
                break;
            case 9:
                ((m) this.b).H0((TLRPC.TL_error) this.c, (TLMethod) this.d);
                break;
            case 10:
                ((m) this.b).C0((TLRPC.TL_error) this.c, (t9e) this.d);
                break;
            case 11:
                ((m) this.b).u0((j6d) this.c, (byte[]) this.d);
                break;
            case 12:
                zf8 zf8Var = (zf8) this.b;
                af9 af9Var = (af9) this.c;
                View view = (View) this.d;
                tg8 tg8Var = zf8Var.a;
                tg8Var.Y2 = true;
                sg8 sg8Var = tg8Var.s1;
                ImageReceiver imageReceiver2 = tg8Var.P2;
                boolean[] zArr4 = {false};
                bgb bgbVar = tg8Var.i0;
                bgbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new bm(bgbVar, (byte) 2)).setDuration(150L).start();
                int M = nm.M(8.0f);
                bgb bgbVar2 = new bgb(tg8Var.getContext(), tg8Var.b1);
                tg8Var.i0 = bgbVar2;
                bgbVar2.setPadding(M, M, M, M);
                tg8Var.h0.addView(tg8Var.i0, euh.e(40, 40, 3));
                cn cnVar2 = tg8Var.S2;
                if (cnVar2 != null) {
                    cnVar2.o(tg8Var);
                    tg8Var.S2 = null;
                }
                en enVar = tg8Var.Q2;
                if (enVar != null) {
                    enVar.d(tg8Var);
                    tg8Var.Q2 = null;
                }
                tg8Var.T2 = false;
                if (af9Var.g != 0) {
                    tg8Var.T2 = true;
                    cn cnVar3 = new cn(2, tg8Var.g2, af9Var.g);
                    tg8Var.S2 = cnVar3;
                    cnVar3.b(tg8Var);
                } else if (af9Var.f != null && (lsbVar = (lsb) zz6.e0(tg8Var.g2).r.get(af9Var.f)) != null) {
                    tg8Var.R2.W(null, null, au5.b(lsbVar.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document4 = lsbVar.around_animation;
                    String a = we9.a();
                    au5 b = au5.b(document4);
                    zArr = zArr4;
                    imageReceiver2.b0(b, a, null, null, null, 0);
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().J(0, false, true);
                    }
                    tg8Var.i0.setReaction(af9Var);
                    if (tg8Var.h1) {
                        TL_stories.StoryItem storyItem2 = sg8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new wuc();
                            }
                            TL_stories.StoryItem storyItem3 = sg8Var.a;
                            vuc vucVar = storyItem3.views;
                            vucVar.reactions_count++;
                            df9.b(null, storyItem3.sent_reaction, vucVar);
                            tg8Var.c1(true);
                        }
                    }
                    if (af9Var.g != 0 && (cnVar = tg8Var.i0.f) != null) {
                        en a2 = en.a(cnVar, false, true);
                        tg8Var.Q2 = a2;
                        a2.f(tg8Var);
                    }
                    tg8Var.w1.i0(tg8Var.f1, sg8Var.a, af9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    tg8Var.getLocationInWindow(iArr2);
                    tg8Var.a3 = iArr[0] - iArr2[0];
                    tg8Var.b3 = iArr[1] - iArr2[1];
                    tg8Var.c3 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    tg8Var.Z2 = 0.0f;
                    tg8Var.invalidate();
                    bgb bgbVar3 = tg8Var.i0;
                    bgbVar3.setAllowDrawReaction(false);
                    imageReceiver = bgbVar3.e;
                    if (af9Var.g == 0 && (lsbVar2 = (lsb) zz6.e0(t9f.w0).r.get(af9Var.f)) != null) {
                        imageReceiver.b0(au5.b(lsbVar2.center_icon), "40_40_nolimit", null, "tgs", lsbVar2, 1);
                        imageReceiver.L(0);
                    }
                    ofFloat.addUpdateListener(new tl(zf8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new i8(zf8Var, zArr, bgbVar3, (byte) 11));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    tg8Var.Q0(false);
                    break;
                }
                zArr = zArr4;
                tg8Var.i0.setReaction(af9Var);
                if (tg8Var.h1) {
                }
                if (af9Var.g != 0) {
                    en a22 = en.a(cnVar, false, true);
                    tg8Var.Q2 = a22;
                    a22.f(tg8Var);
                }
                tg8Var.w1.i0(tg8Var.f1, sg8Var.a, af9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                tg8Var.getLocationInWindow(iArr22);
                tg8Var.a3 = iArr3[0] - iArr22[0];
                tg8Var.b3 = iArr3[1] - iArr22[1];
                tg8Var.c3 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                tg8Var.Z2 = 0.0f;
                tg8Var.invalidate();
                bgb bgbVar32 = tg8Var.i0;
                bgbVar32.setAllowDrawReaction(false);
                imageReceiver = bgbVar32.e;
                if (af9Var.g == 0) {
                    imageReceiver.b0(au5.b(lsbVar2.center_icon), "40_40_nolimit", null, "tgs", lsbVar2, 1);
                    imageReceiver.L(0);
                }
                ofFloat2.addUpdateListener(new tl(zf8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new i8(zf8Var, zArr, bgbVar32, (byte) 11));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                tg8Var.Q0(false);
                break;
            case 13:
                jfb jfbVar = (jfb) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                ubf ubfVar = (ubf) this.d;
                for (int i9 = 0; i9 < jfbVar.i.size(); i9++) {
                    dc7 dc7Var = (dc7) jfbVar.i.get(i9);
                    if (dc7Var != null && (storyItem = dc7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        ubfVar.a(document2);
                        break;
                    }
                }
                ubfVar.a(null);
                break;
            case 14:
                og8 og8Var = (og8) this.b;
                y73 y73Var = (y73) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                tg8 tg8Var2 = og8Var.x;
                qk.P(tg8Var2.getContext(), null, y73Var, new ue8((Object) og8Var, (Object) storyItem5, (Object) y73Var, (byte) (1 == true ? 1 : 0)));
                og8 og8Var2 = tg8Var2.X0;
                if (og8Var2 != null) {
                    og8Var2.a();
                    break;
                }
                break;
            case 15:
                bh8 bh8Var = (bh8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error3 == null) {
                    bh8Var.q1 = (o2c) tLObject2;
                    dxb P0 = mk7.w1(bh8Var.a).P0(bh8Var.o1);
                    if (P0 != null) {
                        P0.exported_invite = bh8Var.q1;
                    }
                    bh8Var.n1.setLink(bh8Var.q1.link);
                }
                bh8Var.p1 = false;
                break;
            case 16:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                zj8 zj8Var = (zj8) this.d;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.E4.d0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                nm.r(zj8Var);
                nm.i3(zj8Var, 800L);
                break;
            case 17:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                cu5 cu5Var = (cu5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                cu5Var.a();
                if (str3.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = (byte) 2;
                    photoViewer2.z4 = str3;
                    break;
                }
                break;
            case 18:
                PhotoViewer photoViewer3 = (PhotoViewer) this.c;
                boolean[] zArr5 = (boolean[]) this.b;
                tk8 tk8Var = (tk8) this.d;
                Drawable[] drawableArr3 = PhotoViewer.m9;
                if (!zArr5[0]) {
                    ImageView imageView = photoViewer3.A3;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SurfaceView surfaceView = photoViewer3.G2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    zArr5[0] = true;
                    tk8Var.run();
                    break;
                }
                break;
            case 19:
                rm8 rm8Var = (rm8) this.b;
                rm8 rm8Var2 = (rm8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = rm8Var.d;
                if (photoViewer4.H != null && rm8Var2 == photoViewer4.L8) {
                    photoViewer4.L8 = null;
                    photoViewer4.E8 = iArr4[5];
                    photoViewer4.w8 = iArr4[4];
                    photoViewer4.x8 = iArr4[7];
                    float f = photoViewer4.u8 / 8;
                    PhotoViewer photoViewer5 = rm8Var.d;
                    photoViewer4.F8 = (long) ((f * photoViewer5.w8) / 1000.0f);
                    boolean z = photoViewer5.y8;
                    PhotoViewer photoViewer6 = rm8Var.d;
                    if (z) {
                        photoViewer6.p8 = iArr4[8];
                        photoViewer6.U2();
                        if (rm8Var.d.m8 > rm8Var.d.n8 - 1) {
                            PhotoViewer photoViewer7 = rm8Var.d;
                            photoViewer7.m8 = photoViewer7.n8 - 1;
                        }
                        PhotoViewer photoViewer8 = rm8Var.d;
                        if (!photoViewer8.L4) {
                            sdf sdfVar = photoViewer8.n1;
                            boolean z2 = photoViewer8.n8 > 1;
                            PhotoViewer photoViewer9 = rm8Var.d;
                            sdfVar.a(Math.min(photoViewer9.s8, rm8Var.d.t8), z2, photoViewer9.r);
                        }
                        if (z21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(rm8Var.d.n8);
                            sb.append(" w = ");
                            sb.append(rm8Var.d.q8);
                            sb.append(" h = ");
                            sb.append(rm8Var.d.r8);
                            sb.append(" r = ");
                            h50.q(rm8Var.d.p8, sb);
                        }
                        rm8Var.d.c8.invalidate();
                    } else {
                        if (!photoViewer6.L4) {
                            photoViewer6.n1.a(Math.min(photoViewer6.s8, rm8Var.d.t8), false, photoViewer6.r);
                        }
                        rm8Var.d.n8 = 0;
                    }
                    rm8Var.d.R2();
                    rm8Var.d.L2();
                    break;
                }
                break;
            case 20:
                bw bwVar = (bw) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                pm8 pm8Var = (pm8) bwVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + pm8Var.x).put("platform", "DESKTOP"))).put("videoId", pm8Var.x).toString().getBytes("UTF-8"));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr5 = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr5);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = j0i.c(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (pm8Var.L == 0) {
                                    pm8Var.s = optString;
                                    break;
                                } else {
                                    pm8Var.f(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr5, 0, read);
                        }
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
                break;
            case 21:
                yp8 yp8Var = (yp8) this.b;
                wgf wgfVar = (wgf) this.c;
                hef hefVar = (hef) this.d;
                et4 et4Var = yp8Var.c;
                et4Var.getClass();
                wgfVar.A0(new ygf(hefVar, et4Var));
                break;
            case 22:
                ns8 ns8Var = (ns8) this.b;
                yv1 yv1Var = (yv1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                dc7 dc7Var2 = ns8Var.L;
                byte[] bArr6 = pollAnswer.option;
                if (dc7Var2 != null && (message = dc7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    dc7.E0(message);
                    pv1Var = new pv1();
                    pv1Var.a = dc7Var2;
                    pv1Var.b = -1;
                    pv1Var.c = -1;
                    pv1Var.h = true;
                    pv1Var.e = bArr6;
                    pv1Var.f();
                }
                yv1Var.vc(dc7Var2, pv1Var);
                ns8Var.b(false);
                break;
            case 23:
                at8 at8Var = (at8) this.b;
                zs8 zs8Var = (zs8) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (at8Var.isShowing()) {
                    at8Var.t1.remove(zs8Var);
                    if (tLObject3 != null) {
                        dhd dhdVar = (dhd) tLObject3;
                        mk7.w1(at8Var.a).o4(dhdVar.users, false);
                        zs8Var.b.addAll(dhdVar.votes);
                        zs8Var.c = dhdVar.next_offset;
                        at8Var.z0(null);
                        at8Var.l1.X(true);
                        break;
                    }
                }
                break;
            case 24:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error4 != null) {
                    v41.e0(tL_error4);
                    break;
                } else if (!mob.d(psb.b, tLObject4)) {
                    mob.w(null, 2131743294, v41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 25:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF = ProfileActivity.o7;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    k2d k2dVar = (k2d) arrayList.get(i10);
                    if (!hashSet.contains(Long.valueOf(k2dVar.id))) {
                        dxb dxbVar = profileActivity.y2;
                        if (dxbVar.participants == null) {
                            dxbVar.participants = new uyb();
                        }
                        if (qe2.T(profileActivity.I2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new llc();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = k2dVar.id;
                            channelParticipant.date = profileActivity.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = k2dVar.id;
                            profileActivity.y2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                            tL_chatParticipant.user_id = k2dVar.id;
                            tL_chatParticipant.inviter_id = t9f.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.y2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.y2.participants_count++;
                        profileActivity.getMessagesController().n4(k2dVar, false, false);
                    }
                }
                profileActivity.w4(true, false);
                break;
            case 26:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                RectF rectF2 = ProfileActivity.o7;
                if (nm.g(str5)) {
                    v41.b0(profileActivity2).i(str6).j();
                    break;
                }
                break;
            case 27:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                zr1 zr1Var = (zr1) this.c;
                yv1 yv1Var2 = (yv1) this.d;
                RectF rectF3 = ProfileActivity.o7;
                s92 s92Var = zr1Var.e;
                ViewGroup viewGroup = (ViewGroup) yv1Var2.fragmentView;
                RectF rectF4 = tjf.h;
                tjf.c(s92Var, viewGroup, rectF4);
                profileActivity3.y6 = rectF4.left;
                profileActivity3.j2();
                break;
            case 28:
                v41.D((kh1) this.b, (k2d) this.c, ((bxb) this.d).title).j();
                break;
            default:
                eqa eqaVar = (eqa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                eqaVar.M = -1;
                if (tL_error5 != null) {
                    v41.b0(eVar).g0(tL_error5, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ s28(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ s28(PhotoViewer photoViewer, boolean[] zArr, tk8 tk8Var) {
        this.a = (byte) 18;
        this.c = photoViewer;
        this.b = zArr;
        this.d = tk8Var;
    }
}
