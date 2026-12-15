// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qv1 implements sd2 {
    public final /* synthetic */ gw1 a;

    public qv1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // sd2
    public final boolean A1(ab7 ab7Var) {
        pu1 pu1Var;
        gw1 gw1Var = this.a;
        if (gw1Var.Ib != 0 && ab7Var.f1() == gw1Var.Ib && ab7.B0(ab7Var.k) == gw1Var.l6 && gw1Var.g4 == 0) {
            return true;
        }
        return (ab7.B0(ab7Var.k) == 1271266957 || ((pu1Var = gw1Var.D0) != null && pu1Var.O)) && gw1Var.g4 != 7;
    }

    @Override // sd2
    public final void B(yd2 yd2Var, float f, float f2) {
        gw1 gw1Var = this.a;
        gw1Var.X5(yd2Var, false, false, f, f2, true, false, false);
        gw1Var.A0.getClass();
        gw1Var.Ec(RecyclerView.T(yd2Var));
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        gw1 gw1Var = this.a;
        return gw1Var.xc != 0 && yd2Var.getMessageObject() != null && gw1Var.xc == yd2Var.getMessageObject().f1() && gw1Var.yc == i;
    }

    @Override // sd2
    public final gwb B2() {
        return this.a.w9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x066a, code lost:
    
        if (r0.exists() == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x072d, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L203;
     */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0773 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    @Override // sd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(yd2 yd2Var, float f, float f2, boolean z) {
        z02 z02Var;
        int i;
        ab7 ab7Var;
        boolean z2;
        ab7 ab7Var2;
        long j;
        long j2;
        long j3;
        File file;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        ab7 messageObject = yd2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = si3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.f1();
            storyItem.messageType = 2;
            rgb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, jgb.a(this.a.A0));
            return;
        }
        byte b = 1;
        if (ab7.N4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (kt3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.o4()) {
            this.a.X5(yd2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.p4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            bm.K0(str, false);
            if (this.a.qa(str, yd2Var, null, messageObject.f1(), 2)) {
                return;
            }
            u11 u11Var = this.a.Bc;
            if (u11Var != null) {
                u11Var.a(true);
            }
            this.a.Bc = yd2Var.getMessageObject() != null ? new jv1(this, yd2Var, b2) : null;
            v11.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Bc, null, false, true, false, false);
            return;
        }
        byte b3 = 12;
        if (messageObject.V2()) {
            av1 av1Var = new av1(this, messageObject, b2);
            TLRPC.MessageMedia o1 = ab7.o1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(o1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                av1Var.run();
                return;
            }
            lj7 messagesController = this.a.getMessagesController();
            rd rdVar = new rd(this, messageObject, av1Var, b3);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.q5;
            if (emojiGameInfo != null) {
                rdVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.p5;
            if (arrayList != null) {
                arrayList.add(rdVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.p5 = arrayList2;
            arrayList2.add(rdVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new tc(b2), new re7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.I2() && (!messageObject.H2() || (this.a.Za.e.containsKey(uy3.p(ab7.U(messageObject.F0()))) && this.a.f != null))) || messageObject.X3()) {
            this.a.fb(yd2Var);
            gw1 gw1Var = this.a;
            gw1Var.Za.k(yd2Var, gw1Var, true);
            this.a.A0.O0(false);
            return;
        }
        byte b4 = 6;
        if (messageObject.q5()) {
            nn1 Bb = this.a.Bb(messageObject, false);
            bh2 Ab = this.a.Ab(messageObject);
            yd2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = dlc.t0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new a4a(parentActivity, null);
                s86 s86Var = new s86((byte) 19, parentActivity, d);
                d.d = s86Var;
                s86Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new m7a(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, h3f.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new mx0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.K0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                e30 e30Var = new e30(b4, parentActivity, d);
                d.G = e30Var;
                e30Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.K(1090519039, false);
                d.G.L(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(bm.M(70.0f));
                d.e.addView(d.G, h3f.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new ow8(d, (byte) 12));
                um5 um5Var = new um5(parentActivity, 1);
                d.r = um5Var;
                um5Var.o(1.0f, -26.0f);
                d.r.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                d.e.addView(d.r, h3f.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                z6a z6aVar = new z6a(d, parentActivity);
                d.n = z6aVar;
                d.e.addView(z6aVar, h3f.d(rv7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                r89 r89Var = new r89(d, (byte) 8);
                d.T = new a7a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, h3f.e(-1, -1, rv7.D1));
                vva vvaVar = new vva(d.e.getContext());
                d.R = vvaVar;
                vvaVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, h3f.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                pz8 pz8Var = new pz8((byte) 4, parentActivity, d);
                d.Q = pz8Var;
                cqc cqcVar = new cqc(pz8Var);
                d.P = cqcVar;
                cqcVar.z = bm.M(2.0f);
                cqc cqcVar2 = d.P;
                cqcVar2.k = 872415231;
                cqcVar2.l = 872415231;
                cqcVar2.m = -1;
                cqcVar2.n = -1;
                cqcVar2.A = 1509949439;
                cqcVar2.j = r89Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, h3f.e(-1, 48, 80));
                ak8 ak8Var = new ak8(null, new s83(), (byte) 1);
                d.X = ak8Var;
                ak8Var.j0 = true;
                ak8Var.h0 = false;
                pl8 pl8Var = new pl8(d.e.getContext());
                d.Y = pl8Var;
                pl8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: v6a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new ol8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new yq0(secretMediaViewer, (byte) 3), new u6a());
                    }
                });
                d.Y.setVisibility(4);
                if (!d.v1) {
                    d.v1 = true;
                    d.Y.setLayerType(2, null);
                    d.Y.getCurrentView().setLayerType(2, null);
                    d.Y.getNextView().setLayerType(2, null);
                }
                ImageView imageView = new ImageView(parentActivity);
                d.U = imageView;
                imageView.setBackground(cyb.H(bm.M(64.0f), 1711276032));
                go8 go8Var = new go8(28);
                d.V = go8Var;
                go8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(bm.M(32.0f));
                d.U.setPivotY(bm.M(32.0f));
                d.e.addView(d.U, h3f.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                bm.i2();
                imageReceiver.p0(d.e);
                imageReceiver.V0 = true;
                qwb m = d.X.m(d.d.getContext());
                bm.E2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.ib, Bb, Ab);
            return;
        }
        if (ab7.J2(messageObject.F0()) && ab7.j1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(ab7.j1(messageObject.F0()));
            gw1 gw1Var2 = this.a;
            l14 l14Var = new l14(gw1Var2, gw1Var2.getParentActivity(), this.a.Ga, arrayList3);
            boolean U7 = this.a.U7();
            l14Var.g0 = U7;
            l14Var.h = U7;
            this.a.showDialog(l14Var);
            return;
        }
        if (ab7.k1(messageObject.k) != null) {
            peb pebVar = new peb(this.a.getParentActivity(), this.a, ab7.k1(messageObject.k), null, (this.a.d1.getVisibility() == 0 || !((chat = this.a.e) == null || bf2.t(chat))) ? null : this.a.a0, this.a.Ga);
            boolean U72 = this.a.U7();
            pebVar.g0 = U72;
            pebVar.h = U72;
            this.a.showDialog(pebVar);
            return;
        }
        if (ab7.N4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.c5()) || ab7.v3(messageObject.k))) {
            if (messageObject.s4()) {
                if (ab7.v3(messageObject.k) || ab7.T3(messageObject.k)) {
                    this.a.V9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        u11 u11Var2 = this.a.Bc;
                        if (u11Var2 != null) {
                            u11Var2.a(true);
                        }
                        this.a.Bc = yd2Var.getMessageObject() == null ? null : new jv1(this, yd2Var, b);
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        gw1 gw1Var3 = this.a;
                        v11.t(parentActivity2, parse, true, false, false, gw1Var3.Bc, null, false, gw1Var3.getMessagesController().n4.J2.f, false, false);
                        return;
                    }
                    return;
                }
                if (ab7.N4(messageObject.k)) {
                    this.a.V9(messageObject, true, false);
                }
            }
            if (messageObject.M0() > 0.0d && messageObject.h2() > 0 && !messageObject.k3) {
                messageObject.c0 = (float) (messageObject.h2() / messageObject.M0());
            }
            if (!this.a.ta(yd2Var, messageObject) || (z02Var = this.a.c4) == null) {
                return;
            }
            z02Var.a(messageObject, "open_media", de4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Bb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    wf4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = wf4.O(message3, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity3 = this.a.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                this.a.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception e) {
                bg4.g(e, true);
                this.a.E4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (bm.K1(this.a)) {
                boolean E3 = messageObject.E3();
                gw1 gw1Var4 = this.a;
                if (!E3) {
                    nj6 nj6Var = new nj6(gw1Var4.h != null ? 0 : 3);
                    nj6Var.M0 = this.a;
                    nj6Var.H0(messageObject);
                    this.a.presentFragment(nj6Var);
                    return;
                }
                TLRPC.Chat chat2 = gw1Var4.e;
                if (chat2 != null && !bf2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                nj6 nj6Var2 = new nj6(i4);
                nj6Var2.M0 = this.a;
                nj6Var2.H0(messageObject);
                this.a.presentFragment(nj6Var2);
                return;
            }
            return;
        }
        if (i6 != 9 && i6 != 0) {
            return;
        }
        if (messageObject.J0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                wf4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                File O = wf4.O(message4, false, true);
                if (O.exists()) {
                    file = O;
                }
            }
            byb r = cyb.r(file, messageObject.J0(), null, true);
            gw1 gw1Var5 = this.a;
            if (r != null) {
                gw1Var5.presentFragment(new w0c(r));
                return;
            }
            gw1Var5.N4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            gw1 gw1Var6 = this.a;
            r0.T1(null, gw1Var6, gw1Var6.Ga);
            PhotoViewer r02 = PhotoViewer.r0();
            gw1 gw1Var7 = this.a;
            if (messageObject.D != 0) {
                j = gw1Var7.l6;
                j2 = gw1Var7.d7;
                j3 = gw1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            ab7Var = messageObject;
            r02.l1(ab7Var, gw1Var7, j, j2, j3, this.a.ib);
            z2 = true;
        } else {
            ab7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = ur6.a;
        String R0 = ab7Var.R0();
        if (!"md".equalsIgnoreCase(R0) && !"mkd".equalsIgnoreCase(R0) && !"mdwn".equalsIgnoreCase(R0) && !"mkdn".equalsIgnoreCase(R0) && !"mdown".equalsIgnoreCase(R0) && !"markdown".equalsIgnoreCase(R0)) {
            String u1 = ab7Var.u1();
            if (u1 != null) {
                String lowerCase = u1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!ur6.g(ab7Var)) {
                ab7Var2 = ab7Var;
                if (z2) {
                    try {
                        bm.u2(ab7Var2, this.a.getParentActivity(), this.a.Ga, false);
                        return;
                    } catch (Exception e2) {
                        bg4.g(e2, true);
                        this.a.E4(ab7Var2);
                        return;
                    }
                }
                return;
            }
        }
        ab7Var2 = ab7Var;
        gw1 gw1Var8 = this.a;
        if (gw1Var8.getParentActivity() != null) {
            de deVar = new de(3, gw1Var8.Ga, gw1Var8.getParentActivity());
            deVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            deVar.setOnCancelListener(new jp1(zArr, (byte) 0));
            deVar.r(150L);
            new Thread(new bg7(gw1Var8, ab7Var2, deVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // sd2
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        st5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        gw1 gw1Var = this.a;
        if (!isEmpty) {
            v11.u(gw1Var.getParentActivity(), "https://" + gw1Var.getMessagesController().P2 + "/nft/" + str);
            return;
        }
        i = ((e) gw1Var).currentAccount;
        eu8 eu8Var = new eu8(gw1Var, i, user, null, null, gw1Var.Ga);
        yd2Var.getLocationOnScreen(new int[2]);
        eu8Var.m2 = yd2Var.getNameStatusX();
        eu8Var.n2 = yd2Var.getNameStatusY();
        eu8Var.q2 = yd2Var.getScaleX();
        eu8Var.o2 = yd2Var.getLeft();
        eu8Var.p2 = yd2Var.getTop();
        eu8Var.r2 = yd2Var;
        int f = rlc.f(user);
        if (f < 7) {
            eu8Var.l2 = Integer.valueOf(gw1Var.getThemedColor(cyb.l8[f]));
        } else {
            i2 = ((e) gw1Var).currentAccount;
            bj7 bj7Var = lj7.s1(i2).H3;
            aj7 d = bj7Var != null ? bj7Var.d(f) : null;
            eu8Var.l2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        om omVar = yd2Var.Ia;
        if (omVar != null && (omVar.f[0] instanceof qm)) {
            eu8Var.q2 *= 0.95f;
            if (document != null) {
                mf0 mf0Var = new mf0(gw1Var.getParentActivity());
                hqb d2 = ks3.d(document.thumbs, cyb.g6, 0.2f, false);
                TLRPC.PhotoSize x = wf4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = st5.b(document);
                    if (d2 != null) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && ab7.M2(document, false)) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    b = st5.b(document);
                    str2 = "160_160";
                }
                st5 st5Var = b;
                String str3 = str2;
                mf0Var.setLayerNum(7);
                mf0Var.setRoundRadius(bm.M(4.0f));
                mf0Var.k(st5Var, str3, st5.c(x, document), "140_140", d2, document);
                if (ab7.D4(document)) {
                    Integer num = eu8Var.l2;
                    mf0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : gw1Var.getThemedColor(cyb.p6), PorterDuff.Mode.SRC_IN));
                    eu8Var.t2 = ab7.j1(document);
                } else {
                    eu8Var.t2 = ab7.j1(document);
                }
                eu8Var.s2 = mf0Var;
                eu8Var.v2 = true;
            }
        }
        gw1Var.showDialog(eu8Var);
    }

    @Override // sd2
    public final void D0() {
        yd2 yd2Var;
        ab7 messageObject;
        fn m;
        gw1 gw1Var = this.a;
        if (gw1Var.A3 || goa.v0 || gw1Var.A0 == null || gw1Var.getParentActivity() == null || gw1Var.fragmentView == null) {
            return;
        }
        um5 um5Var = gw1Var.I2;
        if (um5Var == null) {
            int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            um5 w4 = gw1Var.w4(250.0f, 3, indexOfChild + 1, false);
            gw1Var.I2 = w4;
            w4.d = 10000L;
            w4.m(gw1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            gw1Var.I2.u(hi6.M0(2131753748, null));
        } else if (um5Var.W) {
            return;
        }
        int childCount = gw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gw1Var.A0.getChildAt(i);
            if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && ab7.N4(messageObject.k) && (m = yd2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !gw1Var.I2.W) {
                ImageReceiver photoImage = yd2Var.getPhotoImage();
                float t7 = gw1Var.t7(yd2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) yd2Var.getParent();
                float t72 = gw1Var.t7(yd2Var, -yd2Var.getTop());
                if (t7 <= bm.M(80.0f)) {
                    continue;
                } else if ((t7 + f) - t72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    gw1Var.ic = yd2Var;
                    um5 um5Var2 = gw1Var.I2;
                    um5Var2.r0 = new oo1(gw1Var, (byte) 10);
                    um5Var2.x(gw1Var.s7(yd2Var, yd2Var.getNoSoundIconCenterX()), t7, true);
                    goa.C(true);
                    return;
                }
            }
        }
    }

    @Override // sd2
    public final void D1(yd2 yd2Var, boolean z) {
        e(yd2Var, z, false, false);
    }

    @Override // sd2
    public final void E(yd2 yd2Var) {
        ab7 messageObject;
        if (yd2Var == null || (messageObject = yd2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int f1 = messageObject.f1();
        gw1 gw1Var = this.a;
        if (gw1Var.xc == f1 && gw1Var.yc == 7) {
            return;
        }
        TLRPC.InputPeer j1 = gw1Var.getMessagesController().j1(ab7.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = j1;
        getrichmessage.id = f1;
        u11 u11Var = gw1Var.Bc;
        if (u11Var != null) {
            u11Var.a(true);
            gw1Var.Bc = null;
        }
        int[] iArr = new int[1];
        lr1 lr1Var = new lr1(gw1Var, f1, yd2Var, (byte) 2);
        lr1Var.b = new hk1(gw1Var, iArr, (byte) 13);
        gw1Var.Bc = lr1Var;
        lr1Var.d();
        iArr[0] = gw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new tc((byte) 0), new xn1(gw1Var, lr1Var, iArr, yd2Var, messageObject, (byte) 2));
    }

    @Override // sd2
    public final void E1(xa7 xa7Var) {
        StaticLayout staticLayout = xa7Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = xa7Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new um2(xa7Var.L, charSequence, false), 0, spannableString.length(), 33);
        bm.g(spannableString);
        m41.b0(this.a).i(hi6.M0(2131751981, null)).j();
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
        this.a.Ia(yd2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x069a, code lost:
    
        if (r7.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x06a0, code lost:
    
        if (r4.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x06d9, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x06e1, code lost:
    
        if (bf2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x06e7, code lost:
    
        if (r4.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09c3 A[LOOP:3: B:262:0x09c1->B:263:0x09c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0acf  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0961  */
    @Override // sd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        dr8 dr8Var;
        TLRPC.PollAnswer pollAnswer2;
        dr8 dr8Var2;
        gw1 gw1Var;
        ar8 ar8Var;
        ab7 ab7Var;
        boolean z;
        tm0 tm0Var;
        boolean z2;
        boolean z3;
        dr8 dr8Var3;
        ab7 ab7Var2;
        s06 s06Var;
        gw1 gw1Var2;
        boolean z4;
        pm1 pm1Var;
        int i;
        int size;
        int i2;
        ViewGroup viewGroup;
        dr8 dr8Var4;
        boolean z5;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        boolean z6;
        byte[] bArr;
        ar8 ar8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z7;
        dr8 dr8Var5;
        ArrayList arrayList;
        byte[] bArr2;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll2;
        TLRPC.PollAnswer pollAnswer3;
        String str;
        boolean z8;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll3;
        String str2;
        boolean z9;
        ArrayList<TLRPC.PollAnswerVoters> arrayList2;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll4;
        gw1 gw1Var3 = this.a;
        if (gw1Var3.getParentActivity() != null && gw1Var3.getParentActivity() != null) {
            um5 um5Var = gw1Var3.M1;
            if (um5Var != null && um5Var.W) {
                um5Var.f(true);
            }
            fu1 fu1Var = gw1Var3.Q1;
            if (fu1Var != null && fu1Var.W) {
                fu1Var.f(true);
            }
            ab7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = ab7.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
                gw1Var3.v5 = primaryMessageObject;
                gw1Var3.w5 = null;
                dr8 dr8Var6 = new dr8(gw1Var3.getParentActivity(), gw1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                dr8Var6.M = yd2Var;
                dr8Var6.Q = bArr3;
                ab7 messageObject = yd2Var.getMessageObject();
                dr8Var6.I = messageObject;
                dr8Var6.J = messageObject != null && messageObject.Q3();
                yd2 yd2Var2 = dr8Var6.M;
                ar8 ar8Var3 = dr8Var6.d;
                if (yd2Var2 != null) {
                    dr8Var6.N = gw1Var3.R9 - bm.M(4.0f);
                    dr8Var6.O = yd2Var.h;
                    if (yd2Var.getParent() instanceof View) {
                        View view = (View) yd2Var.getParent();
                        dr8Var6.N = view.getY() + dr8Var6.N;
                        dr8Var6.O = view.getY() + dr8Var6.O;
                    }
                    int width = dr8Var6.M.getWidth();
                    int height = dr8Var6.M.getHeight();
                    dr8Var6.M.getHeight();
                    br8 br8Var = new br8(dr8Var6, dr8Var6.getContext(), dlc.t0, dr8Var6.M.getResourcesProvider(), bArr3, width, height);
                    dr8Var = dr8Var6;
                    dr8Var.K = br8Var;
                    dr8Var.M.r0(br8Var);
                    dr8Var.K.s0(dr8Var.M);
                    dr8Var.K.setDelegate(new yhf((byte) 23));
                    br8 br8Var2 = dr8Var.K;
                    ab7 ab7Var3 = dr8Var.I;
                    va7 currentMessagesGroup = dr8Var.M.getCurrentMessagesGroup();
                    yd2 yd2Var3 = dr8Var.M;
                    br8Var2.B3(ab7Var3, currentMessagesGroup, yd2Var3.F, yd2Var3.E, yd2Var3.G, false);
                    br8 br8Var3 = dr8Var.K;
                    br8Var3.h6 = bArr3;
                    ar8Var3.addView(br8Var3, new FrameLayout.LayoutParams(dr8Var.M.getWidth(), height, 51));
                    cr8 cr8Var = new cr8(dr8Var.getContext(), dlc.t0, dr8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    dr8Var.L = cr8Var;
                    dr8Var.M.t0(cr8Var);
                    dr8Var.M.r0(dr8Var.L);
                    dr8Var.L.s0(dr8Var.M);
                    dr8Var.L.setDelegate(new yef((byte) 23));
                    cr8 cr8Var2 = dr8Var.L;
                    ab7 ab7Var4 = dr8Var.I;
                    va7 currentMessagesGroup2 = dr8Var.M.getCurrentMessagesGroup();
                    yd2 yd2Var4 = dr8Var.M;
                    cr8Var2.B3(ab7Var4, currentMessagesGroup2, yd2Var4.F, yd2Var4.E, yd2Var4.G, false);
                    ar8Var3.addView(dr8Var.L, new FrameLayout.LayoutParams(dr8Var.M.getWidth(), height, 51));
                } else {
                    dr8Var = dr8Var6;
                }
                rs1 rs1Var = dr8Var.f;
                rs1Var.bringToFront();
                ar8 ar8Var4 = dr8Var.e;
                ar8Var4.bringToFront();
                dr8Var.n.bringToFront();
                rs1Var.w(false);
                Activity activity = dr8Var.a;
                View view2 = new View(activity);
                yxb yxbVar = dr8Var.b;
                s06 J = s06.J(ar8Var3, yxbVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll5 = (TLRPC.TL_messageMediaPoll) ab7.n1(dr8Var.I);
                dr8Var.W = ab7.Y4(tL_messageMediaPoll5);
                int i3 = 0;
                while (true) {
                    if (i3 >= tL_messageMediaPoll5.poll.answers.size()) {
                        pollAnswer2 = null;
                        break;
                    }
                    if (Arrays.equals(tL_messageMediaPoll5.poll.answers.get(i3).option, bArr3)) {
                        pollAnswer2 = tL_messageMediaPoll5.poll.answers.get(i3);
                        break;
                    }
                    i3++;
                }
                tm0 tm0Var2 = dr8Var.H;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll5.poll;
                    boolean z10 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z11 = poll.multiple_choice;
                    ArrayList arrayList3 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll5.results;
                    if (pollResults == null || (arrayList2 = pollResults.results) == null) {
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        z6 = z11;
                        bArr = bArr3;
                        ar8Var2 = ar8Var3;
                        pollAnswerVoters = null;
                        z7 = false;
                    } else {
                        int size2 = arrayList2.size();
                        z6 = z11;
                        int i4 = 0;
                        z7 = false;
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = null;
                        while (i4 < size2) {
                            TLRPC.PollAnswerVoters pollAnswerVoters3 = arrayList2.get(i4);
                            int i5 = i4 + 1;
                            TLRPC.PollAnswerVoters pollAnswerVoters4 = pollAnswerVoters3;
                            ar8 ar8Var5 = ar8Var3;
                            boolean equals = Arrays.equals(pollAnswerVoters4.option, bArr3);
                            if (equals) {
                                pollAnswerVoters2 = pollAnswerVoters4;
                            }
                            byte[] bArr4 = bArr3;
                            if (pollAnswerVoters4.chosen) {
                                if (equals) {
                                    z7 = true;
                                }
                                ArrayList<TLRPC.PollAnswer> arrayList4 = tL_messageMediaPoll5.poll.answers;
                                int size3 = arrayList4.size();
                                tL_messageMediaPoll4 = tL_messageMediaPoll5;
                                int i6 = 0;
                                while (i6 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    ArrayList<TLRPC.PollAnswer> arrayList5 = arrayList4;
                                    int i8 = size3;
                                    if (Arrays.equals(pollAnswer5.option, pollAnswerVoters4.option)) {
                                        arrayList3.add(pollAnswer5);
                                    }
                                    arrayList4 = arrayList5;
                                    i6 = i7;
                                    size3 = i8;
                                }
                            } else {
                                tL_messageMediaPoll4 = tL_messageMediaPoll5;
                            }
                            ar8Var3 = ar8Var5;
                            i4 = i5;
                            bArr3 = bArr4;
                            tL_messageMediaPoll5 = tL_messageMediaPoll4;
                        }
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        bArr = bArr3;
                        ar8Var2 = ar8Var3;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !ab7.A(tL_messageMediaPoll)) {
                        dr8Var5 = dr8Var;
                        arrayList = arrayList3;
                        ab7Var = primaryMessageObject;
                        ar8Var = ar8Var2;
                        bArr2 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                    } else {
                        se9 se9Var = new se9(gw1Var3.getCurrentAccount(), yxbVar, activity);
                        s06 M = J.M();
                        M.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                        jm0 k = q4e.k(yxbVar);
                        View view3 = M.I;
                        byte b = 0;
                        if (view3 != null) {
                            rm0 c = tm0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, hi6.M0(2131753742, null), new uo1(J, b), false);
                        M.k();
                        dr8Var5 = dr8Var;
                        ab7Var = primaryMessageObject;
                        arrayList = arrayList3;
                        ar8Var = ar8Var2;
                        byte[] bArr5 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        View a = se9Var.a(gw1Var3, ab7.B0(dr8Var.I.k), dr8Var.I.f1(), bArr5, pollAnswerVoters.voters, new l85(dr8Var, gw1Var3, (byte) 22));
                        gw1Var3 = gw1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        se9Var.setMinimumHeight(bm.M(48.0f));
                        se9Var.setText(hi6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        se9Var.a.d(pollAnswerVoters.recent_voters, false);
                        se9Var.setLayoutParams(h3f.o(-1, 48));
                        int i9 = cyb.C5;
                        wv9 V = cyb.V(cyb.v0(null, i9, false), 12, 0);
                        azb M2 = ezb.M(i9);
                        se9Var.setBackground(V);
                        ezb.j(se9Var, V, null, M2, null);
                        se9Var.setOnClickListener(new ey5(J, M, (byte) 27));
                        J.q(se9Var);
                        J.k();
                    }
                    if (!z10) {
                        dr8Var2 = dr8Var5;
                        gw1Var = gw1Var3;
                        pollAnswer3 = pollAnswer2;
                        str = null;
                        z8 = false;
                    } else if (z7) {
                        str = null;
                        CharSequence M0 = hi6.M0(2131743382, null);
                        dr8Var2 = dr8Var5;
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        Runnable xq8Var = new xq8(dr8Var2, z6, gw1Var3, arrayList, pollAnswer6);
                        gw1Var = gw1Var3;
                        pollAnswer3 = pollAnswer6;
                        z8 = false;
                        J.b(R.drawable.msg_unvote, M0, xq8Var, false);
                    } else {
                        dr8Var2 = dr8Var5;
                        gw1Var = gw1Var3;
                        pollAnswer3 = pollAnswer2;
                        ArrayList arrayList6 = arrayList;
                        str = null;
                        z8 = false;
                        if (hr8.a(dr8Var2.I) == 0) {
                            J.b(R.drawable.msg_select, hi6.M0(2131746798, null), new xq8(dr8Var2, z6, pollAnswer3, gw1Var, arrayList6), false);
                        }
                    }
                    if (gw1Var.M4()) {
                        J.b(R.drawable.menu_reply, hi6.M0(2131746812, str), new ua8((Object) dr8Var2, (Object) gw1Var, (Object) pollAnswer3, (byte) 12), z8);
                    }
                    if (ab7.B0(dr8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        str2 = null;
                        z9 = false;
                    } else {
                        lj7 s1 = lj7.s1(dr8Var2.I.K1);
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        String q = si3.q(s1.b2(ab7.B0(dr8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-ab7.B0(dr8Var2.I.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(dr8Var2.I.f1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        str2 = null;
                        z9 = false;
                        J.b(R.drawable.msg_link, hi6.M0(2131751721, null), new el8(dr8Var2, sb.toString(), (byte) 4), false);
                    }
                    J.b(R.drawable.msg_copy, hi6.M0(2131751726, str2), new el8(dr8Var2, pollAnswer3, (byte) 5), z9);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = si3.n(peer);
                        long e = dlc.h(dr8Var2.I.K1).e();
                        gw1 gw1Var4 = gw1Var;
                        long currentTime = ConnectionsManager.getInstance(dr8Var2.I.K1).getCurrentTime();
                        long g = lj7.s1(dr8Var2.I.K1).n4.X.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!ab7.n3(dr8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll3.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, hi6.M0(2131751557, null), new el8(dr8Var2, bArr2, (byte) 6), true);
                            }
                        }
                        J.k();
                        TLObject b2 = lj7.s1(dr8Var2.I.K1).b2(n);
                        SpannableStringBuilder U2 = bm.U2(hi6.V(null, null, 2131746823, si3.t(b2), hi6.x(pollAnswer3.date, true)));
                        gw1Var = gw1Var4;
                        hw6 hw6Var = new hw6((Object) dr8Var2, n, (Object) gw1Var, (byte) 23);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i10 = cyb.c6;
                        yxb yxbVar2 = J.d;
                        wv9 V2 = cyb.V(cyb.u0(i10, yxbVar2), 0, 12);
                        azb M3 = ezb.M(i10);
                        frameLayout.setBackground(V2);
                        ezb.j(frameLayout, V2, null, M3, yxbVar2);
                        mf0 mf0Var = new mf0(context);
                        mf0Var.setRoundRadius(bm.M(17.0f));
                        ad0 ad0Var = new ad0((yxb) null);
                        ad0Var.k(b2);
                        mf0Var.g(b2, ad0Var);
                        frameLayout.addView(mf0Var, h3f.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        ezb.X(textView, cyb.d5, yxbVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(U2);
                        textView.setMaxWidth(bm.M(150.0f));
                        textView.setLineSpacing(bm.M(3.0f), 1.0f);
                        frameLayout.addView(textView, h3f.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new ey5(J, hw6Var, (byte) 2));
                        J.r(frameLayout, h3f.o(-1, -2));
                    }
                } else {
                    dr8Var2 = dr8Var;
                    gw1Var = gw1Var3;
                    ar8Var = ar8Var3;
                    ab7Var = primaryMessageObject;
                }
                J.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                J.T(tm0Var2, q4e.k(yxbVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.H;
                dr8Var2.S = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                dr8Var2.S.setPivotY(0.0f);
                ar8Var4.addView(dr8Var2.S, h3f.e(-2, -2, 51));
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                gw1Var.H6(ab7Var, arrayList7, arrayList8, arrayList9);
                pm1 pm1Var2 = new pm1(gw1Var, (byte) 10);
                ab7 ab7Var5 = dr8Var2.I;
                ArrayList arrayList10 = gw1Var.getMediaDataController().n;
                boolean z12 = (gw1Var.z() || gw1Var.T7() || gw1Var.f != null || !ab7Var5.x2() || (bf2.T(gw1Var.e) && !gw1Var.e.megagroup) || bf2.p0(gw1Var.e) || arrayList10.isEmpty() || !ab7Var5.k.reactions.can_see_list || ab7Var5.m4()) ? false : true;
                if (ab7Var5.m3()) {
                    TLRPC.ChatFull N0 = gw1Var.getMessagesController().N0(-ab7Var5.a1());
                    if (N0 != null) {
                        if (!gw1Var.z()) {
                            if (gw1Var.g4 != 5) {
                                if (!gw1Var.T7()) {
                                    if (ab7Var5.e4()) {
                                        if (N0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    if (!ab7Var5.m4() && gw1Var.g4 != 5 && !gw1Var.z() && !gw1Var.T7() && ab7Var5.e4()) {
                        if ((r7 = gw1Var.s8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z13 = z;
                boolean z14 = (z12 || gw1Var.T7() || gw1Var.e == null || !ab7Var5.Q3() || !ab7Var5.r4() || ab7Var5.a3() || ab7Var5.p4() || ab7Var5.o4() || ab7Var5.k.media_unread || ab7Var5.H4() || ConnectionsManager.getInstance(gw1Var.getCurrentAccount()).getCurrentTime() - ab7Var5.k.date >= gw1Var.getMessagesController().n4.X0.f() || (!bf2.n0(gw1Var.e) && bf2.T(gw1Var.e)) || (chatFull = gw1Var.s8) == null || chatFull.participants_count > gw1Var.getMessagesController().n4.W0.f() || (ab7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || gw1Var.g4 == 3 || !ab7Var5.z() || bf2.p0(gw1Var.e)) ? false : true;
                if (gw1Var.e == null || ab7Var5.P3() || !bf2.p0(gw1Var.e) || !bf2.A(gw1Var.getCurrentAccount(), gw1Var.e, 24)) {
                    tm0Var = tm0Var2;
                } else {
                    tm0Var = tm0Var2;
                    long j = gw1Var.e.linked_monoforum_id;
                    ab7Var5.a1();
                }
                if (!z12 && gw1Var.e == null && gw1Var.h == null && (user = gw1Var.f) != null && !rlc.D(user) && !rlc.B(gw1Var.f) && !rlc.u(gw1Var.f)) {
                    TLRPC.User user2 = gw1Var.f;
                    if (!user2.bot && !rlc.C(user2.id) && (((userFull = gw1Var.t8) == null || !userFull.read_dates_private) && !gw1Var.T7() && ab7Var5.Q3() && ab7Var5.r4() && !ab7Var5.a3() && !ab7Var5.p4() && !ab7Var5.o4() && !ab7Var5.k.media_unread && !ab7Var5.H4() && gw1Var.getConnectionsManager().getCurrentTime() - ab7Var5.k.date < gw1Var.getMessagesController().n4.Y0.f() && !(ab7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = gw1Var.f;
                        boolean z15 = ((user3 == null && (rlc.B(user3) || rlc.u(gw1Var.f))) || gw1Var.T7() || !ab7Var5.Z2() || (ab7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        z3 = z14;
                        s06 J2 = s06.J(ar8Var, gw1Var.getResourceProvider(), null, !z12 || z14);
                        if (z3) {
                            dr8Var3 = dr8Var2;
                            ab7Var2 = ab7Var5;
                            s06Var = J2;
                            gw1Var2 = gw1Var;
                            z4 = z13;
                            pm1Var = pm1Var2;
                            i = 24;
                            if (z2) {
                                s06Var.r(new fc7(dr8Var3.getContext(), 0, ab7Var2, new vq8(dr8Var3, (byte) 1), dr8Var3.b), h3f.o(-1, 36));
                                s06Var.k();
                            } else if (z15) {
                                s06Var.r(new fc7(dr8Var3.getContext(), 1, ab7Var2, new vq8(dr8Var3, (byte) 2), dr8Var3.b), h3f.o(-1, 36));
                                s06Var.k();
                            }
                        } else {
                            lc7 lc7Var = new lc7(dr8Var2.getContext(), gw1Var.getCurrentAccount(), ab7Var5, gw1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(dr8Var2.getContext());
                            frameLayout2.addView(lc7Var, h3f.c(36.0f, -1));
                            s06 M4 = J2.M();
                            c8 c8Var = new c8(0, dr8Var2.b, dr8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            dr8 dr8Var7 = dr8Var2;
                            c8Var.k(hi6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                            ab7Var2 = ab7Var5;
                            c8Var.getTextView().setPadding(hi6.a0 ? 0 : bm.M(40.0f), 0, hi6.a0 ? bm.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(dr8Var7.getContext());
                            LinearLayout linearLayout = new LinearLayout(dr8Var7.getContext());
                            ezb.h(cyb.A8, yxbVar, linearLayout);
                            linearLayout.setOrientation(1);
                            gw1 gw1Var5 = gw1Var;
                            dg9 a2 = lc7Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            z4 = z13;
                            linearLayout.addView(new l8(dr8Var7.getContext(), yxbVar), h3f.o(-1, 8));
                            frameLayout3.setOnClickListener(new yq8(J2, (byte) 0));
                            pm1Var = pm1Var2;
                            i = 24;
                            zq8 zq8Var = new zq8(dr8Var7, lc7Var, gw1Var5, a2, linearLayout, J2, M4);
                            gw1Var2 = gw1Var5;
                            dr8Var3 = dr8Var7;
                            s06Var = J2;
                            lc7Var.setOnClickListener(zq8Var);
                            linearLayout.addView(a2, h3f.o(-1, -2));
                            M4.q(linearLayout);
                            s06Var.q(frameLayout2);
                            s06Var.k();
                        }
                        size = arrayList7.size();
                        for (i2 = 0; i2 < size; i2++) {
                            s06Var.b(((Integer) arrayList7.get(i2)).intValue(), (CharSequence) arrayList8.get(i2), new vc5(dr8Var3, pm1Var, ((Integer) arrayList9.get(i2)).intValue(), (byte) 29), false);
                        }
                        s06Var.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                        s06Var.T(tm0Var, q4e.k(yxbVar), false);
                        s06Var.b0();
                        ViewGroup viewGroup3 = s06Var.H;
                        dr8Var3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        dr8Var3.U.setPivotY(0.0f);
                        ar8Var4.addView(dr8Var3.U, h3f.e(-2, -2, 51));
                        viewGroup = dr8Var3.U;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new x78(dr8Var3, (byte) 11));
                            dr8Var3.U.setOnTouchListener(new c7(dr8Var3, (byte) 14));
                        }
                        if (z4) {
                            dr8Var4 = dr8Var3;
                            z5 = true;
                        } else {
                            dr8 dr8Var8 = dr8Var3;
                            gw1 gw1Var6 = gw1Var2;
                            jd9 jd9Var = new jd9((gw1Var2.getUserConfig().e() > gw1Var2.a() ? 1 : (gw1Var2.getUserConfig().e() == gw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, gw1Var2.getCurrentAccount(), dr8Var3.b, dr8Var3.getContext(), gw1Var6);
                            jd9Var.a = true;
                            jd9Var.setPadding(bm.M(4.0f) + (hi6.a0 ? 0 : i), bm.M(4.0f), bm.M(4.0f) + (hi6.a0 ? i : 0), bm.M(22.0f));
                            dr8Var4 = dr8Var8;
                            ab7 ab7Var6 = ab7Var2;
                            jd9Var.setDelegate(new zha(dr8Var4, gw1Var6, ab7Var6, jd9Var, (byte) 13));
                            dr8Var4.R = jd9Var;
                            ar8Var4.addView(jd9Var, h3f.e(-2, (int) ((jd9Var.getTopOffset() / bm.p) + 52.0f + 22.0f), 51));
                            TLRPC.ChatFull chatFull2 = gw1Var6.s8;
                            z5 = true;
                            jd9Var.m(ab7Var6, chatFull2, true);
                            dr8Var4.R.setTransitionProgress(1.0f);
                        }
                        dr8Var4.e();
                        dr8Var4.f0 = new zu1(this, (byte) 0);
                        dr8Var4.show();
                        return z5;
                    }
                }
                z2 = false;
                TLRPC.User user32 = gw1Var.f;
                if (user32 == null) {
                }
                z3 = z14;
                s06 J22 = s06.J(ar8Var, gw1Var.getResourceProvider(), null, !z12 || z14);
                if (z3) {
                }
                size = arrayList7.size();
                while (i2 < size) {
                }
                s06Var.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                s06Var.T(tm0Var, q4e.k(yxbVar), false);
                s06Var.b0();
                ViewGroup viewGroup32 = s06Var.H;
                dr8Var3.U = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                dr8Var3.U.setPivotY(0.0f);
                ar8Var4.addView(dr8Var3.U, h3f.e(-2, -2, 51));
                viewGroup = dr8Var3.U;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z4) {
                }
                dr8Var4.e();
                dr8Var4.f0 = new zu1(this, (byte) 0);
                dr8Var4.show();
                return z5;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x04f3, code lost:
    
        if (r11.paid_reactions_available == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x04f9, code lost:
    
        if (r2.isEmpty() != false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0534, code lost:
    
        if (r6.f != null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x053c, code lost:
    
        if (bf2.p0(r6.e) == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0542, code lost:
    
        if (r2.isEmpty() != false) goto L160;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x081b A[LOOP:2: B:227:0x0819->B:228:0x081b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04c3  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r11v42 */
    @Override // sd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        p3c p3cVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        ab7 ab7Var;
        boolean z;
        String str;
        final ?? r11;
        gw1 gw1Var;
        p3c p3cVar2;
        int i2;
        ab7 ab7Var2;
        boolean z2;
        p3c p3cVar3;
        boolean z3;
        boolean z4;
        boolean z5;
        tm0 tm0Var;
        ab7 ab7Var3;
        ArrayList arrayList;
        gw1 gw1Var2;
        ArrayList arrayList2;
        s06 s06Var;
        boolean z6;
        s3c s3cVar;
        pm1 pm1Var;
        int size;
        int i3;
        ViewGroup viewGroup;
        s3c s3cVar2;
        boolean z7;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        String str2;
        boolean z8;
        final byte b;
        String str3;
        Calendar calendar;
        int i4;
        int i5;
        final gw1 gw1Var3 = this.a;
        if (gw1Var3.getParentActivity() != null && gw1Var3.getParentActivity() != null) {
            um5 um5Var = gw1Var3.M1;
            if (um5Var != null && um5Var.W) {
                um5Var.f(true);
            }
            fu1 fu1Var = gw1Var3.Q1;
            if (fu1Var != null && fu1Var.W) {
                fu1Var.f(true);
            }
            ab7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = ab7.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaToDo)) {
                gw1Var3.v5 = primaryMessageObject;
                gw1Var3.w5 = null;
                final s3c s3cVar3 = new s3c(gw1Var3.getParentActivity(), gw1Var3.getResourceProvider());
                final int i6 = todoItem.id;
                s3cVar3.L = yd2Var;
                s3cVar3.P = i6;
                ab7 messageObject = yd2Var.getMessageObject();
                s3cVar3.H = messageObject;
                s3cVar3.I = messageObject != null && messageObject.Q3();
                yd2 yd2Var2 = s3cVar3.L;
                p3c p3cVar4 = s3cVar3.c;
                if (yd2Var2 != null) {
                    s3cVar3.M = gw1Var3.R9 - bm.M(4.0f);
                    s3cVar3.N = yd2Var.h;
                    if (yd2Var.getParent() instanceof View) {
                        View view = (View) yd2Var.getParent();
                        s3cVar3.M = view.getY() + s3cVar3.M;
                        s3cVar3.N = view.getY() + s3cVar3.N;
                    }
                    int width = s3cVar3.L.getWidth();
                    int height = s3cVar3.L.getHeight();
                    s3cVar3.L.getHeight();
                    q3c q3cVar = new q3c(s3cVar3, s3cVar3.getContext(), dlc.t0, s3cVar3.L.getResourcesProvider(), i6, width, height);
                    s3cVar3.J = q3cVar;
                    s3cVar3.L.r0(q3cVar);
                    s3cVar3.J.s0(s3cVar3.L);
                    s3cVar3.J.setDelegate(new r3c(s3cVar3));
                    q3c q3cVar2 = s3cVar3.J;
                    ab7 ab7Var4 = s3cVar3.H;
                    va7 currentMessagesGroup = s3cVar3.L.getCurrentMessagesGroup();
                    yd2 yd2Var3 = s3cVar3.L;
                    q3cVar2.B3(ab7Var4, currentMessagesGroup, yd2Var3.F, yd2Var3.E, yd2Var3.G, false);
                    p3cVar4.addView(s3cVar3.J, new FrameLayout.LayoutParams(s3cVar3.L.getWidth(), height, 51));
                    cr8 cr8Var = new cr8(s3cVar3.getContext(), dlc.t0, s3cVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    s3cVar3.K = cr8Var;
                    s3cVar3.L.t0(cr8Var);
                    s3cVar3.L.r0(s3cVar3.K);
                    s3cVar3.K.s0(s3cVar3.L);
                    s3cVar3.K.setDelegate(new utf((byte) 27));
                    cr8 cr8Var2 = s3cVar3.K;
                    ab7 ab7Var5 = s3cVar3.H;
                    va7 currentMessagesGroup2 = s3cVar3.L.getCurrentMessagesGroup();
                    yd2 yd2Var4 = s3cVar3.L;
                    cr8Var2.B3(ab7Var5, currentMessagesGroup2, yd2Var4.F, yd2Var4.E, yd2Var4.G, false);
                    p3cVar4.addView(s3cVar3.K, new FrameLayout.LayoutParams(s3cVar3.L.getWidth(), height, 51));
                }
                rs1 rs1Var = s3cVar3.e;
                rs1Var.bringToFront();
                p3c p3cVar5 = s3cVar3.d;
                p3cVar5.bringToFront();
                s3cVar3.h.bringToFront();
                rs1Var.w(false);
                yxb yxbVar = s3cVar3.a;
                s06 I = s06.I(p3cVar4, yxbVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) ab7.n1(s3cVar3.H);
                int i7 = 0;
                while (true) {
                    p3cVar = p3cVar4;
                    if (i7 >= tL_messageMediaToDo.todo.list.size()) {
                        todoItem2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i7).id == i6) {
                        todoItem2 = tL_messageMediaToDo.todo.list.get(i7);
                        i = i7;
                        break;
                    }
                    i7++;
                    p3cVar4 = p3cVar;
                }
                int i8 = 0;
                while (true) {
                    if (i8 >= tL_messageMediaToDo.completions.size()) {
                        todoCompletion = null;
                        break;
                    }
                    if (tL_messageMediaToDo.completions.get(i8).id == i6) {
                        todoCompletion = tL_messageMediaToDo.completions.get(i8);
                        break;
                    }
                    i8++;
                }
                if (!s3cVar3.H.q()) {
                    ab7Var = primaryMessageObject;
                    z = false;
                    str = null;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        i4 = calendar.get(6);
                        i5 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        ab7Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        ab7Var = primaryMessageObject;
                    }
                    try {
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i4 && i5 == i10) ? hi6.a0(null, null, 2131743637, hi6.D0().o0().format(new Date(j))) : (i9 + 1 == i4 && i5 == i10) ? hi6.a0(null, null, 2131743636, hi6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? hi6.a0(null, null, 2131743638, hi6.D0().p0().format(new Date(j)), hi6.D0().o0().format(new Date(j))) : hi6.a0(null, null, 2131743638, hi6.D0().B0().format(new Date(j)), hi6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        bg4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, hi6.M0(2131743608, null), new Runnable() { // from class: m3c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i6;
                                gw1 gw1Var4 = gw1Var3;
                                s3c s3cVar4 = s3cVar3;
                                switch (b2) {
                                    case 0:
                                        qq8 qq8Var = new qq8(gw1Var4);
                                        qq8Var.t0(ab7.n1(s3cVar4.H), false, i11);
                                        qq8Var.f0 = new x0a(s3cVar4, gw1Var4, (byte) 16);
                                        gw1Var4.presentFragment(qq8Var);
                                        s3cVar4.b(false);
                                        break;
                                    case 1:
                                        if (gw1Var4.T7()) {
                                            Toast.makeText(s3cVar4.getContext(), hi6.M0(2131748211, null), 1).show();
                                        } else {
                                            q3c q3cVar3 = s3cVar4.J;
                                            q3cVar3.U3(q3cVar3.e2(i11), false);
                                        }
                                        s3cVar4.b(true);
                                        break;
                                    default:
                                        if (gw1Var4.T7()) {
                                            Toast.makeText(s3cVar4.getContext(), hi6.M0(2131748211, null), 1).show();
                                        } else {
                                            q3c q3cVar4 = s3cVar4.J;
                                            q3cVar4.U3(q3cVar4.e2(i11), false);
                                        }
                                        s3cVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        byte b2 = 10;
                        if (todoItem2 == null) {
                        }
                        if (s3cVar3.H.u(gw1Var3.e)) {
                        }
                        gw1Var = gw1Var3;
                        p3cVar2 = p3cVar;
                        i2 = 51;
                        I.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                        xm0 k = q4e.k(yxbVar);
                        tm0 tm0Var2 = s3cVar3.G;
                        I.T(tm0Var2, k, r11);
                        I.b0();
                        ViewGroup viewGroup2 = I.H;
                        s3cVar3.R = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        s3cVar3.R.setPivotY(0.0f);
                        p3cVar5.addView(s3cVar3.R, h3f.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        gw1Var.H6(ab7Var, arrayList3, arrayList4, arrayList5);
                        pm1 pm1Var2 = new pm1(gw1Var, b2);
                        ab7Var2 = s3cVar3.H;
                        ArrayList arrayList6 = gw1Var.getMediaDataController().n;
                        if (gw1Var.z()) {
                        }
                        if (ab7Var2.m3()) {
                        }
                        boolean z9 = z3;
                        if (!z2) {
                        }
                        if (gw1Var.e != null) {
                        }
                        if (!z2) {
                        }
                        z4 = false;
                        TLRPC.User user3 = gw1Var.f;
                        if (user3 == null) {
                        }
                        z5 = r2;
                        s06 J = s06.J(p3cVar2, gw1Var.getResourceProvider(), null, !z2 || r2);
                        if (z5) {
                        }
                        size = arrayList3.size();
                        while (i3 < size) {
                        }
                        s06Var.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                        s06Var.T(tm0Var, q4e.k(yxbVar), false);
                        s06Var.b0();
                        ViewGroup viewGroup3 = s06Var.H;
                        s3cVar.T = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        s3cVar.T.setPivotY(0.0f);
                        ViewGroup viewGroup4 = p3cVar3;
                        viewGroup4.addView(s3cVar.T, h3f.e(-2, -2, 51));
                        viewGroup = s3cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        s3cVar2.e();
                        s3cVar2.d0 = new zu1(this, (byte) 5);
                        s3cVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, hi6.M0(2131743608, null), new Runnable() { // from class: m3c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b;
                            int i11 = i6;
                            gw1 gw1Var4 = gw1Var3;
                            s3c s3cVar4 = s3cVar3;
                            switch (b22) {
                                case 0:
                                    qq8 qq8Var = new qq8(gw1Var4);
                                    qq8Var.t0(ab7.n1(s3cVar4.H), false, i11);
                                    qq8Var.f0 = new x0a(s3cVar4, gw1Var4, (byte) 16);
                                    gw1Var4.presentFragment(qq8Var);
                                    s3cVar4.b(false);
                                    break;
                                case 1:
                                    if (gw1Var4.T7()) {
                                        Toast.makeText(s3cVar4.getContext(), hi6.M0(2131748211, null), 1).show();
                                    } else {
                                        q3c q3cVar3 = s3cVar4.J;
                                        q3cVar3.U3(q3cVar3.e2(i11), false);
                                    }
                                    s3cVar4.b(true);
                                    break;
                                default:
                                    if (gw1Var4.T7()) {
                                        Toast.makeText(s3cVar4.getContext(), hi6.M0(2131748211, null), 1).show();
                                    } else {
                                        q3c q3cVar4 = s3cVar4.J;
                                        q3cVar4.U3(q3cVar4.e2(i11), false);
                                    }
                                    s3cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    ab7Var = primaryMessageObject;
                    z = false;
                    str = null;
                    final byte b3 = 2;
                    I.b(R.drawable.msg_select, hi6.M0(2131743645, null), new Runnable() { // from class: m3c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            int i11 = i6;
                            gw1 gw1Var4 = gw1Var3;
                            s3c s3cVar4 = s3cVar3;
                            switch (b22) {
                                case 0:
                                    qq8 qq8Var = new qq8(gw1Var4);
                                    qq8Var.t0(ab7.n1(s3cVar4.H), false, i11);
                                    qq8Var.f0 = new x0a(s3cVar4, gw1Var4, (byte) 16);
                                    gw1Var4.presentFragment(qq8Var);
                                    s3cVar4.b(false);
                                    break;
                                case 1:
                                    if (gw1Var4.T7()) {
                                        Toast.makeText(s3cVar4.getContext(), hi6.M0(2131748211, null), 1).show();
                                    } else {
                                        q3c q3cVar3 = s3cVar4.J;
                                        q3cVar3.U3(q3cVar3.e2(i11), false);
                                    }
                                    s3cVar4.b(true);
                                    break;
                                default:
                                    if (gw1Var4.T7()) {
                                        Toast.makeText(s3cVar4.getContext(), hi6.M0(2131748211, null), 1).show();
                                    } else {
                                        q3c q3cVar4 = s3cVar4.J;
                                        q3cVar4.U3(q3cVar4.e2(i11), false);
                                    }
                                    s3cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                byte b22 = 10;
                if (todoItem2 == null) {
                    I.b(R.drawable.menu_reply, hi6.M0(2131743629, str), new fub(s3cVar3, gw1Var3, todoItem2, (byte) 6), z);
                    if (ab7.B0(s3cVar3.H.k) < 0) {
                        lj7 s1 = lj7.s1(s3cVar3.H.K1);
                        String q = si3.q(s1.b2(ab7.B0(s3cVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-ab7.B0(s3cVar3.H.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(s3cVar3.H.f1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, hi6.M0(2131751721, null), new gsb((Object) s3cVar3, (Object) sb2, (byte) 9), false);
                    } else {
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, hi6.M0(2131751726, str2), new gsb(s3cVar3, todoItem2, b22), z8);
                    r11 = z8;
                } else {
                    r11 = z;
                }
                if (s3cVar3.H.u(gw1Var3.e)) {
                    I.b(R.drawable.msg_edit, hi6.M0(2131743632, null), new Runnable() { // from class: m3c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = r11;
                            int i11 = i;
                            gw1 gw1Var4 = gw1Var3;
                            s3c s3cVar4 = s3cVar3;
                            switch (b222) {
                                case 0:
                                    qq8 qq8Var = new qq8(gw1Var4);
                                    qq8Var.t0(ab7.n1(s3cVar4.H), false, i11);
                                    qq8Var.f0 = new x0a(s3cVar4, gw1Var4, (byte) 16);
                                    gw1Var4.presentFragment(qq8Var);
                                    s3cVar4.b(false);
                                    break;
                                case 1:
                                    if (gw1Var4.T7()) {
                                        Toast.makeText(s3cVar4.getContext(), hi6.M0(2131748211, null), 1).show();
                                    } else {
                                        q3c q3cVar3 = s3cVar4.J;
                                        q3cVar3.U3(q3cVar3.e2(i11), false);
                                    }
                                    s3cVar4.b(true);
                                    break;
                                default:
                                    if (gw1Var4.T7()) {
                                        Toast.makeText(s3cVar4.getContext(), hi6.M0(2131748211, null), 1).show();
                                    } else {
                                        q3c q3cVar4 = s3cVar4.J;
                                        q3cVar4.U3(q3cVar4.e2(i11), false);
                                    }
                                    s3cVar4.b(true);
                                    break;
                            }
                        }
                    }, r11);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        gw1Var = gw1Var3;
                        p3cVar2 = p3cVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, hi6.M0(2131743633, null), new pla((Object) s3cVar3, (Object) tL_messageMediaToDo, i6, (Object) gw1Var, (byte) 15), r11);
                        I.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                        xm0 k2 = q4e.k(yxbVar);
                        tm0 tm0Var22 = s3cVar3.G;
                        I.T(tm0Var22, k2, r11);
                        I.b0();
                        ViewGroup viewGroup22 = I.H;
                        s3cVar3.R = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        s3cVar3.R.setPivotY(0.0f);
                        p3cVar5.addView(s3cVar3.R, h3f.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        gw1Var.H6(ab7Var, arrayList32, arrayList42, arrayList52);
                        pm1 pm1Var22 = new pm1(gw1Var, b22);
                        ab7Var2 = s3cVar3.H;
                        ArrayList arrayList62 = gw1Var.getMediaDataController().n;
                        z2 = gw1Var.z() && !gw1Var.T7() && gw1Var.f == null && ab7Var2.x2() && !((bf2.T(gw1Var.e) && !gw1Var.e.megagroup) || bf2.p0(gw1Var.e) || arrayList62.isEmpty() || !ab7Var2.k.reactions.can_see_list || ab7Var2.m4());
                        if (ab7Var2.m3()) {
                            p3cVar3 = p3cVar5;
                            TLRPC.ChatFull N0 = gw1Var.getMessagesController().N0(-ab7Var2.a1());
                            if (N0 != null) {
                                if (!gw1Var.z()) {
                                    if (gw1Var.g4 != 5) {
                                        if (!gw1Var.T7()) {
                                            if (ab7Var2.e4()) {
                                                if (N0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            p3cVar3 = p3cVar5;
                            if (!ab7Var2.m4() && gw1Var.g4 != 5 && !gw1Var.z() && !gw1Var.T7() && ab7Var2.e4()) {
                                if ((r11 = gw1Var.s8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z92 = z3;
                        boolean z10 = (!z2 || gw1Var.T7() || gw1Var.e == null || !ab7Var2.Q3() || !ab7Var2.r4() || ab7Var2.a3() || ab7Var2.p4() || ab7Var2.o4() || ab7Var2.k.media_unread || ab7Var2.H4() || ConnectionsManager.getInstance(gw1Var.getCurrentAccount()).getCurrentTime() - ab7Var2.k.date >= gw1Var.getMessagesController().n4.X0.f() || (!bf2.n0(gw1Var.e) && bf2.T(gw1Var.e)) || (chatFull = gw1Var.s8) == null || chatFull.participants_count > gw1Var.getMessagesController().n4.W0.f() || (ab7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || gw1Var.g4 == 3 || !ab7Var2.z() || bf2.p0(gw1Var.e)) ? false : true;
                        if (gw1Var.e != null && !ab7Var2.P3() && bf2.p0(gw1Var.e) && bf2.A(gw1Var.getCurrentAccount(), gw1Var.e, 24)) {
                            long j2 = gw1Var.e.linked_monoforum_id;
                            ab7Var2.a1();
                        }
                        if (!z2 && gw1Var.e == null && gw1Var.h == null && (user = gw1Var.f) != null && !rlc.D(user) && !rlc.B(gw1Var.f) && !rlc.u(gw1Var.f)) {
                            user2 = gw1Var.f;
                            if (!user2.bot && !rlc.C(user2.id) && (((userFull = gw1Var.t8) == null || !userFull.read_dates_private) && !gw1Var.T7() && ab7Var2.Q3() && ab7Var2.r4() && !ab7Var2.a3() && !ab7Var2.p4() && !ab7Var2.o4() && !ab7Var2.k.media_unread && !ab7Var2.H4() && gw1Var.getConnectionsManager().getCurrentTime() - ab7Var2.k.date < gw1Var.getMessagesController().n4.Y0.f() && !(ab7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z4 = true;
                                TLRPC.User user32 = gw1Var.f;
                                boolean z11 = ((user32 == null && (rlc.B(user32) || rlc.u(gw1Var.f))) || gw1Var.T7() || !ab7Var2.Z2() || (ab7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                z5 = z10;
                                s06 J2 = s06.J(p3cVar2, gw1Var.getResourceProvider(), null, !z2 || z10);
                                if (z5) {
                                    lc7 lc7Var = new lc7(s3cVar3.getContext(), gw1Var.getCurrentAccount(), ab7Var2, gw1Var.e);
                                    FrameLayout frameLayout = new FrameLayout(s3cVar3.getContext());
                                    frameLayout.addView(lc7Var, h3f.c(36.0f, -1));
                                    s06 M = J2.M();
                                    c8 c8Var = new c8(0, s3cVar3.a, s3cVar3.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    ab7Var3 = ab7Var2;
                                    c8Var.k(hi6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(hi6.a0 ? 0 : bm.M(40.0f), 0, hi6.a0 ? bm.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(s3cVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(s3cVar3.getContext());
                                    ezb.h(cyb.A8, yxbVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    gw1Var2 = gw1Var;
                                    dg9 a = lc7Var.a();
                                    frameLayout2.addView(c8Var);
                                    linearLayout.addView(frameLayout2);
                                    z6 = z92;
                                    linearLayout.addView(new l8(s3cVar3.getContext(), yxbVar), h3f.o(-1, 8));
                                    frameLayout2.setOnClickListener(new yq8(J2, (byte) 1));
                                    arrayList2 = arrayList52;
                                    arrayList = arrayList42;
                                    tm0Var = tm0Var22;
                                    o3c o3cVar = new o3c(s3cVar3, lc7Var, gw1Var2, a, linearLayout, J2, M);
                                    s06Var = J2;
                                    s3cVar = s3cVar3;
                                    lc7Var.setOnClickListener(o3cVar);
                                    linearLayout.addView(a, h3f.o(-1, -2));
                                    M.q(linearLayout);
                                    s06Var.q(frameLayout);
                                    s06Var.k();
                                    pm1Var = pm1Var22;
                                } else {
                                    boolean z12 = z11;
                                    tm0Var = tm0Var22;
                                    ab7Var3 = ab7Var2;
                                    arrayList = arrayList42;
                                    gw1Var2 = gw1Var;
                                    arrayList2 = arrayList52;
                                    s06Var = J2;
                                    z6 = z92;
                                    s3cVar = s3cVar3;
                                    pm1Var = pm1Var22;
                                    if (z4) {
                                        s06Var.r(new fc7(s3cVar.getContext(), 0, ab7Var3, new l3c(s3cVar, (byte) 0), s3cVar.a), h3f.o(-1, 36));
                                        s06Var.k();
                                    } else if (z12) {
                                        s06Var.r(new fc7(s3cVar.getContext(), 1, ab7Var3, new l3c(s3cVar, (byte) 2), s3cVar.a), h3f.o(-1, 36));
                                        s06Var.k();
                                    }
                                }
                                size = arrayList32.size();
                                for (i3 = 0; i3 < size; i3++) {
                                    s06Var.b(((Integer) arrayList32.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new k2c((Object) s3cVar, (Object) pm1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 1), false);
                                }
                                s06Var.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                                s06Var.T(tm0Var, q4e.k(yxbVar), false);
                                s06Var.b0();
                                ViewGroup viewGroup32 = s06Var.H;
                                s3cVar.T = viewGroup32;
                                viewGroup32.setPivotX(0.0f);
                                s3cVar.T.setPivotY(0.0f);
                                ViewGroup viewGroup42 = p3cVar3;
                                viewGroup42.addView(s3cVar.T, h3f.e(-2, -2, 51));
                                viewGroup = s3cVar.T;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new d3c(s3cVar, (byte) 1));
                                    s3cVar.T.setOnTouchListener(new c7(s3cVar, (byte) 17));
                                }
                                if (z6) {
                                    gw1 gw1Var4 = gw1Var2;
                                    jd9 jd9Var = new jd9((gw1Var2.getUserConfig().e() > gw1Var2.a() ? 1 : (gw1Var2.getUserConfig().e() == gw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, gw1Var2.getCurrentAccount(), s3cVar.a, s3cVar.getContext(), gw1Var4);
                                    jd9Var.a = true;
                                    jd9Var.setPadding(bm.M(4.0f) + (hi6.a0 ? 0 : 24), bm.M(4.0f), bm.M(4.0f) + (hi6.a0 ? 24 : 0), bm.M(22.0f));
                                    s3cVar2 = s3cVar;
                                    ab7 ab7Var6 = ab7Var3;
                                    jd9Var.setDelegate(new zha(s3cVar2, gw1Var4, ab7Var6, jd9Var, (byte) 17));
                                    s3cVar2.Q = jd9Var;
                                    viewGroup42.addView(jd9Var, h3f.e(-2, (int) ((jd9Var.getTopOffset() / bm.p) + 52.0f + 22.0f), 51));
                                    z7 = true;
                                    jd9Var.m(ab7Var6, gw1Var4.s8, true);
                                    s3cVar2.Q.setTransitionProgress(1.0f);
                                } else {
                                    s3cVar2 = s3cVar;
                                    z7 = true;
                                }
                                s3cVar2.e();
                                s3cVar2.d0 = new zu1(this, (byte) 5);
                                s3cVar2.show();
                                return z7;
                            }
                        }
                        z4 = false;
                        TLRPC.User user322 = gw1Var.f;
                        if (user322 == null) {
                        }
                        z5 = z10;
                        s06 J22 = s06.J(p3cVar2, gw1Var.getResourceProvider(), null, !z2 || z10);
                        if (z5) {
                        }
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        s06Var.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                        s06Var.T(tm0Var, q4e.k(yxbVar), false);
                        s06Var.b0();
                        ViewGroup viewGroup322 = s06Var.H;
                        s3cVar.T = viewGroup322;
                        viewGroup322.setPivotX(0.0f);
                        s3cVar.T.setPivotY(0.0f);
                        ViewGroup viewGroup422 = p3cVar3;
                        viewGroup422.addView(s3cVar.T, h3f.e(-2, -2, 51));
                        viewGroup = s3cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        s3cVar2.e();
                        s3cVar2.d0 = new zu1(this, (byte) 5);
                        s3cVar2.show();
                        return z7;
                    }
                }
                gw1Var = gw1Var3;
                p3cVar2 = p3cVar;
                i2 = 51;
                I.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                xm0 k22 = q4e.k(yxbVar);
                tm0 tm0Var222 = s3cVar3.G;
                I.T(tm0Var222, k22, r11);
                I.b0();
                ViewGroup viewGroup222 = I.H;
                s3cVar3.R = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                s3cVar3.R.setPivotY(0.0f);
                p3cVar5.addView(s3cVar3.R, h3f.e(-2, -2, i2));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                gw1Var.H6(ab7Var, arrayList322, arrayList422, arrayList522);
                pm1 pm1Var222 = new pm1(gw1Var, b22);
                ab7Var2 = s3cVar3.H;
                ArrayList arrayList622 = gw1Var.getMediaDataController().n;
                if (gw1Var.z()) {
                }
                if (ab7Var2.m3()) {
                }
                boolean z922 = z3;
                if (!z2) {
                }
                if (gw1Var.e != null) {
                    long j22 = gw1Var.e.linked_monoforum_id;
                    ab7Var2.a1();
                }
                if (!z2) {
                    user2 = gw1Var.f;
                    if (!user2.bot) {
                        z4 = true;
                        TLRPC.User user3222 = gw1Var.f;
                        if (user3222 == null) {
                        }
                        z5 = z10;
                        s06 J222 = s06.J(p3cVar2, gw1Var.getResourceProvider(), null, !z2 || z10);
                        if (z5) {
                        }
                        size = arrayList322.size();
                        while (i3 < size) {
                        }
                        s06Var.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                        s06Var.T(tm0Var, q4e.k(yxbVar), false);
                        s06Var.b0();
                        ViewGroup viewGroup3222 = s06Var.H;
                        s3cVar.T = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        s3cVar.T.setPivotY(0.0f);
                        ViewGroup viewGroup4222 = p3cVar3;
                        viewGroup4222.addView(s3cVar.T, h3f.e(-2, -2, 51));
                        viewGroup = s3cVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        s3cVar2.e();
                        s3cVar2.d0 = new zu1(this, (byte) 5);
                        s3cVar2.show();
                        return z7;
                    }
                }
                z4 = false;
                TLRPC.User user32222 = gw1Var.f;
                if (user32222 == null) {
                }
                z5 = z10;
                s06 J2222 = s06.J(p3cVar2, gw1Var.getResourceProvider(), null, !z2 || z10);
                if (z5) {
                }
                size = arrayList322.size();
                while (i3 < size) {
                }
                s06Var.W(cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar)));
                s06Var.T(tm0Var, q4e.k(yxbVar), false);
                s06Var.b0();
                ViewGroup viewGroup32222 = s06Var.H;
                s3cVar.T = viewGroup32222;
                viewGroup32222.setPivotX(0.0f);
                s3cVar.T.setPivotY(0.0f);
                ViewGroup viewGroup42222 = p3cVar3;
                viewGroup42222.addView(s3cVar.T, h3f.e(-2, -2, 51));
                viewGroup = s3cVar.T;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                s3cVar2.e();
                s3cVar2.d0 = new zu1(this, (byte) 5);
                s3cVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // sd2
    public final void G0(yd2 yd2Var, long j) {
        Bundle k = d37.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, yd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new gw1(k));
        }
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.User user;
        String f;
        int i4;
        TLRPC.User user2;
        int i5;
        TLRPC.WebPage webPage;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        ab7 messageObject = yd2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            u11 u11Var = this.a.Bc;
            if (u11Var != null) {
                u11Var.a(true);
            }
            this.a.Bc = yd2Var.getMessageObject() != null ? new jv1(this, yd2Var, (byte) 2) : null;
            gw1 gw1Var = this.a;
            final u11 u11Var2 = gw1Var.Bc;
            final Activity parentActivity = gw1Var.getParentActivity();
            final yxb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            u11Var2.d();
            u11Var2.b = new do0(atomicBoolean, (byte) 0);
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia3;
                tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                tL_messageMediaGiveaway.flags = tL_messageMediaGiveawayResults.flags;
            } else {
                tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia3;
            }
            final TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
            final String b2 = ho0.b(messageObject);
            TLRPC.Chat M0 = lj7.s1(dlc.t0).M0(Long.valueOf(-messageObject.a1()));
            final boolean z = M0 != null && bf2.V(M0);
            final long j = messageObject.k.date * 1000;
            xo0.e(messageObject, new xmc(atomicBoolean, u11Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: eo0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ u11 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ yxb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // xmc
                public final void a(Object obj) {
                    TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                    if (this.a.get()) {
                        return;
                    }
                    this.b.b();
                    boolean z2 = payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo;
                    boolean z3 = this.c;
                    String str = this.d;
                    TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                    Activity activity = this.f;
                    yxb yxbVar = this.g;
                    if (z2) {
                        ho0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, yxbVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        ho0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, yxbVar);
                    }
                }
            }, new wn0(atomicBoolean, u11Var2, (byte) 0));
            return;
        }
        if (i == 21) {
            a.t();
            boolean z2 = o21.a;
            a.q();
            v11.u(this.a.getParentActivity(), o21.g);
            return;
        }
        if (i == 84) {
            this.a.Ha(yd2Var);
            return;
        }
        if (i == 80) {
            gw1 gw1Var2 = this.a;
            pn pnVar = pr8.H1;
            if (gw1Var2.getParentActivity() != null) {
                gw1Var2.showDialog(new pr8(gw1Var2.getContext(), gw1Var2.getCurrentAccount(), messageObject, gw1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            z02 z02Var = this.a.c4;
            if (z02Var != null) {
                String str = webPage.url;
                le4 le4Var = z02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(le4Var.a) || uptimeMillis - le4Var.b >= 1000) {
                    le4Var.a = str;
                    le4Var.b = uptimeMillis;
                    z02Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(messageObject) == null) {
                this.a.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        byte b3 = 5;
        if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = lj7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            gw1 gw1Var3 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (user2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                gw1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File i1 = bm.i1();
                    i1.mkdirs();
                    file = new File(i1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                gw1Var3.showDialog(new hg8(gw1Var3, null, user2, null, file, vf8.i(str2, false), str4, str5, gw1Var3.Ga));
                return;
            } catch (Exception e) {
                bg4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new gw1(d37.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = lj7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    f = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = ab7.o1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? vf8.g().f(str6) : hi6.M0(2131747474, null);
                } else {
                    f = j4c.k(new StringBuilder("+"), user.phone, vf8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new tw2(bundle2));
                return;
            }
            return;
        }
        if (i == 23 || i == 24) {
            boolean z3 = i == 24;
            TLRPC.Message message2 = messageObject.k;
            TLRPC.WebPage webPage2 = (message2 == null || (messageMedia = message2.media) == null) ? null : messageMedia.webpage;
            if (webPage2 == null || webPage2.url == null) {
                return;
            }
            Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(webPage2.url);
            u11 u11Var3 = this.a.Bc;
            if (u11Var3 != null) {
                u11Var3.a(true);
            }
            this.a.Bc = yd2Var.getMessageObject() != null ? new jv1(this, yd2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (py6.d0(i2).q0(group) == null) {
                    this.a.Bc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Bc.b = new be((Object) this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new fa1(b, this, z3)), (byte) 22);
                    return;
                }
            }
            v11.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.Bc, null, false, true, false, false);
            return;
        }
        if (messageObject.s4()) {
            this.a.V9(messageObject, false, false);
            if (messageObject.T0 != null) {
                u11 u11Var4 = this.a.Bc;
                if (u11Var4 != null) {
                    u11Var4.a(true);
                }
                this.a.Bc = yd2Var.getMessageObject() != null ? new jv1(this, yd2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                gw1 gw1Var4 = this.a;
                v11.t(parentActivity2, parse, true, false, false, gw1Var4.Bc, null, false, gw1Var4.getMessagesController().n4.J2.f, false, false);
                return;
            }
            return;
        }
        TLRPC.WebPage X1 = messageObject.X1();
        if (X1 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
            X1 = messageMedia2.webpage;
        }
        TLRPC.WebPage webPage3 = X1;
        if (webPage3 != null) {
            if (webPage3.attributes != null) {
                for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                    if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                        storyItem.dialogId = si3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, jgb.a(this.a.A0));
                        return;
                    }
                }
            }
            if (this.a.qa(webPage3.url, yd2Var, null, messageObject.f1(), 2)) {
                return;
            }
            u11 u11Var5 = this.a.Bc;
            if (u11Var5 != null) {
                u11Var5.a(true);
            }
            this.a.Bc = yd2Var.getMessageObject() != null ? new jv1(this, yd2Var, b3) : null;
            v11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Bc, null, false, true, false, false);
        }
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        int i;
        ab7 messageObject;
        TLRPC.Message message;
        if (yd2Var == null) {
            return false;
        }
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) gw1Var).currentAccount;
        if (!lj7.s1(i).E4() || (messageObject = yd2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(gw1Var.e);
        }
        return false;
    }

    @Override // sd2
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
        e(yd2Var, z, false, z2);
    }

    @Override // sd2
    public final int I0() {
        gw1 gw1Var = this.a;
        es1 es1Var = gw1Var.A0;
        if (es1Var == null) {
            return 0;
        }
        return (es1Var.getMeasuredHeight() - gw1Var.A0.getPaddingBottom()) - ((int) gw1Var.R9);
    }

    @Override // sd2
    public final void I1(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            gw1 gw1Var = this.a;
            jy3.D0(gw1Var, ab7Var, gw1Var.ib, str2, str3, str4, str, i, i2, -1, gw1Var.U7());
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    @Override // sd2
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        if (yd2Var == null || document == null) {
            return;
        }
        gw1 gw1Var = this.a;
        if (gw1Var.getParentLayout() == null || !k2(yd2Var)) {
            return;
        }
        boolean L3 = ab7.L3(document);
        yd2Var.setScrimBlockBounds(rectF);
        s06 K = s06.K(gw1Var, yd2Var);
        K.b(R.drawable.msg_download, hi6.M0(L3 ? 2131745551 : 2131745571, null), new ip1(this, yd2Var, document, (byte) 3), false);
        K.p = new bv1(yd2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !v11.j(str, false, false)) ? z : true;
        gw1 gw1Var = this.a;
        z02 z02Var = gw1Var.c4;
        if (z02Var != null) {
            z02Var.b(yd2Var.getMessageObject(), str);
        }
        u11 u11Var = gw1Var.Bc;
        if (u11Var != null) {
            u11Var.a(true);
        }
        gw1Var.Bc = yd2Var.getMessageObject() == null ? null : new mv1(this, yd2Var);
        if (z2 || v11.g(parse, false, null)) {
            v11.t(gw1Var.getParentActivity(), parse, true, true, false, gw1Var.Bc, null, false, true, false, false);
        } else {
            dk.o0(gw1Var, str, true, true, true, !z2, gw1Var.Bc, webPage, gw1Var.Ga);
        }
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
        ab7 messageObject = yd2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.k6(true);
        gw1 gw1Var = this.a;
        gw1Var.getMessagesStorage().c2(ab7.B0(messageObject.k), messageObject.k);
        gw1Var.getMessagesController().l4.h(messageObject, true, false);
        e(yd2Var, true, false, true);
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
        ab7 messageObject = yd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // sd2
    public final boolean M1() {
        gw1 gw1Var = this.a;
        return gw1Var.m1.getKeyboardHeight() + gw1Var.Qa >= bm.M(20.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (si3.n(r5) != r8.l6) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    @Override // sd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
        Integer num;
        String str;
        TLRPC.MessageReplyHeader messageReplyHeader;
        String str2;
        byte[] bArr;
        TLRPC.MessageReplyHeader messageReplyHeader2;
        byte[] bArr2;
        TLRPC.Message message;
        String str3;
        long j;
        boolean z2;
        TLRPC.Chat M0;
        TLRPC.Message message2;
        TLRPC.MessageReplyHeader messageReplyHeader3;
        TLRPC.MessageReplyHeader messageReplyHeader4;
        TLRPC.Chat M02;
        TLRPC.MessageReplyHeader messageReplyHeader5;
        ab7 ab7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        org.telegram.ui.ActionBar.a aVar;
        boolean b = b();
        gw1 gw1Var = this.a;
        if (!b && !z) {
            aVar = ((e) gw1Var).actionBar;
            if ((aVar.C() || gw1Var.Y7()) && !gw1Var.w9.y(yd2Var.getMessageObject())) {
                gw1Var.Oa(yd2Var, f, f2, !yd2Var.E2(f));
                return;
            }
            return;
        }
        if (rlc.B(gw1Var.f)) {
            s1(yd2Var);
            return;
        }
        ab7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.g4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    zu2.u(null, 2131744163, m41.b0(gw1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = si3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.f1();
                storyItem.messageType = 3;
                rgb.b(storyItem, gw1Var.f);
                gw1Var.getOrCreateStoryViewer().J(gw1Var.getParentActivity(), storyItem, jgb.a(gw1Var.A0));
                return;
            }
            TLRPC.Message message4 = messageObject.k;
            if (message4 == null || (messageReplyHeader7 = message4.reply_to) == null || (messageReplyHeader7.flags & 2048) == 0) {
                if (message4 != null && (messageReplyHeader2 = message4.reply_to) != null && (bArr2 = messageReplyHeader2.poll_option) != null) {
                    num = null;
                    str2 = null;
                    bArr = bArr2;
                } else if (message4 == null || (messageReplyHeader = message4.reply_to) == null || !messageReplyHeader.quote) {
                    num = null;
                    str = null;
                } else {
                    String str4 = messageReplyHeader.quote_text;
                    r9 = (messageReplyHeader.flags & 1024) != 0 ? messageReplyHeader.quote_offset : -1;
                    num = null;
                    str2 = str4;
                    bArr = 0;
                }
                long j2 = gw1Var.l6;
                message = messageObject.k;
                if (message == null && (messageReplyHeader6 = message.reply_to) != null) {
                    TLRPC.Peer peer = messageReplyHeader6.reply_to_peer_id;
                    if (peer == null) {
                        str3 = str2;
                        TLRPC.MessageFwdHeader messageFwdHeader = messageReplyHeader6.reply_from;
                        if (messageFwdHeader != null) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 != null) {
                                if (!(peer2 instanceof TLRPC.TL_peerUser)) {
                                    j2 = si3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = si3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = si3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? gw1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == gw1Var.l6 || M0 == null || bf2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == gw1Var.l6 && (!bf2.c0(gw1Var.e) || !z3)) || j == Long.MAX_VALUE) && (gw1Var.g4 != 3 || ((ab7Var = messageObject.C) != null && ab7Var.Q1() == gw1Var.c()))) {
                                        int i2 = gw1Var.g4;
                                        if (i2 == 2 || i2 == 1) {
                                            gw1Var.p9.r(i);
                                            gw1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            gw1Var.k8 = bArr;
                                        } else if (num != null) {
                                            gw1Var.j8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                gw1Var.g8 = true;
                                                gw1Var.i8 = messageReplyHeader5.quote_text;
                                                gw1Var.l8 = r9;
                                                gw1Var.f8 = true;
                                            }
                                        }
                                        ae7 ae7Var = new ae7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!gw1Var.D0.O) {
                                            ae7Var.run();
                                            return;
                                        }
                                        gw1Var.G3 = false;
                                        gw1Var.Ib(false, true, false);
                                        gw1Var.od(gw1Var.getMediaDataController().e0(), gw1Var.getMediaDataController().f1, gw1Var.getMediaDataController().k0());
                                        bm.g3(ae7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.I1 != null) {
                                        u11 u11Var = gw1Var.Bc;
                                        if (u11Var != null) {
                                            u11Var.a(false);
                                            gw1Var.Bc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.I1;
                                        final su suVar = new su(this, messageObject, yd2Var);
                                        gw1Var.Bc = suVar;
                                        int f1 = messageObject.f1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (M02 = lj7.s1(launchActivity.P).M0(Long.valueOf(-j))) != null && bf2.c0(M02)) {
                                            suVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: e76
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    su suVar2 = suVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.D1;
                                                            suVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.D1;
                                                            suVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, f1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        suVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = lj7.s1(launchActivity.P).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: e76
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        su suVar2 = suVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.D1;
                                                                suVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.D1;
                                                                suVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, f1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) o40.h(1, arrayList) : null;
                                        if (eVar == null || lj7.s1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            bm.f3(new p66(launchActivity, bundle, bArr3, i, num2, str5, i3, j, suVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.T5()) {
                                TLRPC.Message message6 = messageObject.k;
                                m41.b0(gw1Var).Q(R.raw.error, 36, hi6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? bf2.T(M0) ? 2131746074 : 2131746075 : 2131746073 : (M0 == null && M0.megagroup) ? 2131745896 : !bf2.T(M0) ? 2131745897 : 2131745898, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                gw1Var.Zc(messageObject, true);
                                return;
                            }
                        }
                        str3 = str2;
                    }
                    z2 = false;
                    if (j >= 0) {
                    }
                    if (j != Long.MAX_VALUE) {
                    }
                    message2 = messageObject.k;
                    if (message2 != null) {
                    }
                    TLRPC.Message message62 = messageObject.k;
                    m41.b0(gw1Var).Q(R.raw.error, 36, hi6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? bf2.T(M0) ? 2131746074 : 2131746075 : 2131746073 : (M0 == null && M0.megagroup) ? 2131745896 : !bf2.T(M0) ? 2131745897 : 2131745898, null)).k(true);
                }
                str3 = str2;
                j = j2;
                z2 = false;
                if (j >= 0) {
                }
                if (j != Long.MAX_VALUE) {
                }
                message2 = messageObject.k;
                if (message2 != null) {
                }
                TLRPC.Message message622 = messageObject.k;
                m41.b0(gw1Var).Q(R.raw.error, 36, hi6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? bf2.T(M0) ? 2131746074 : 2131746075 : 2131746073 : (M0 == null && M0.megagroup) ? 2131745896 : !bf2.T(M0) ? 2131745897 : 2131745898, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = gw1Var.l6;
            message = messageObject.k;
            if (message == null) {
            }
            str3 = str2;
            j = j22;
            z2 = false;
            if (j >= 0) {
            }
            if (j != Long.MAX_VALUE) {
            }
            message2 = messageObject.k;
            if (message2 != null) {
            }
            TLRPC.Message message6222 = messageObject.k;
            m41.b0(gw1Var).Q(R.raw.error, 36, hi6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? bf2.T(M0) ? 2131746074 : 2131746075 : 2131746073 : (M0 == null && M0.megagroup) ? 2131745896 : !bf2.T(M0) ? 2131745897 : 2131745898, null)).k(true);
        }
    }

    @Override // sd2
    public final boolean N0(long j) {
        TLRPC.ChatFull N0;
        gw1 gw1Var = this.a;
        TLRPC.Chat chat = gw1Var.e;
        if (chat == null || bf2.V(chat)) {
            return false;
        }
        lj7 messagesController = gw1Var.getMessagesController();
        long j2 = gw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        to6 to6Var = (to6) messagesController.s1.f(j2);
        if (to6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) to6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // sd2
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        ab7 messageObject = yd2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = rr0Var.a;
        byte b2 = 4;
        gw1 gw1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    gw1Var.X5(yd2Var, true, false, yd2Var.getLastTouchX(), yd2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        gw1Var.g2.k(messageObject.Z1(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) gw1Var).currentAccount;
                boolean A = bf2.A(i, gw1Var.e, 24);
                if (A) {
                    i2 = ((e) gw1Var).currentAccount;
                    bf2.A(i2, gw1Var.e, 5);
                }
                fh fhVar = new fh((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                gw1Var.r5(fhVar, ik.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = si3.n(message.from_id);
        m8d m8dVar = new m8d(this, message, (byte) 1);
        Pattern pattern = dk.a;
        Activity parentActivity = gw1Var.getParentActivity();
        byte b3 = 0;
        ie ieVar = new ie(0, null, parentActivity);
        String M0 = hi6.M0(2131743943, null);
        de deVar = ieVar.a;
        deVar.S = M0;
        deVar.U = bm.V2(hi6.a0(null, null, 2131743942, lj7.s1(dlc.t0).A1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        ezb.X(editText, cyb.A6, null);
        editText.setHint(hi6.M0(2131743941, null));
        ezb.D(editText, cyb.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(cyb.Q(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new uj(parentActivity)});
        editText.setPadding(hi6.a0 ? bm.M(24.0f) : 0, bm.M(8.0f), hi6.a0 ? 0 : bm.M(24.0f), bm.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        ieVar.n(frameLayout);
        ieVar.j(hi6.M0(2131751563, null), new o(m8dVar, editText, b2));
        ieVar.g(hi6.M0(2131752564, null), null);
        deVar.O = new rf(editText, b3);
        frameLayout.addView(editText, h3f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        bm.g3(new c1(editText, (byte) 13), 100L);
        gw1Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            ezb.X(textView, cyb.k7, null);
        }
    }

    @Override // sd2
    public final boolean P() {
        SparseArray[] sparseArrayArr = this.a.o6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // sd2
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        z02 z02Var;
        gw1 gw1Var = this.a;
        if (!z && (z02Var = gw1Var.c4) != null) {
            z02Var.b(yd2Var.getMessageObject(), characterStyle instanceof nic ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof ks4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        gw1Var.l6(characterStyle, z, yd2Var.getMessageObject(), yd2Var);
    }

    @Override // sd2
    public final void Q0(yd2 yd2Var, boolean z) {
        e(yd2Var, z, true, false);
    }

    @Override // sd2
    public final void Q1() {
        yxb yxbVar;
        gw1 gw1Var = this.a;
        if (gw1Var.m1 == null || gw1Var.getParentActivity() == null) {
            return;
        }
        Context context = gw1Var.m1.getContext();
        yxbVar = ((e) gw1Var).resourceProvider;
        gk5.U0(context, gw1Var, yxbVar, null);
    }

    @Override // sd2
    public final boolean R() {
        gw1 gw1Var = this.a;
        return rlc.B(gw1Var.f) || rlc.D(gw1Var.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // sd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(yd2 yd2Var) {
        ab7 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        va7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (ab7) arrayList.get(0);
                ab7 ab7Var = messageObject;
                messageReplies = ab7Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                gw1 gw1Var = this.a;
                gw1Var.ma(gw1Var.e.id, ab7Var, ab7Var.f1(), j2, i2, 0, null);
            }
        }
        messageObject = yd2Var.getMessageObject();
        ab7 ab7Var2 = messageObject;
        messageReplies = ab7Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        gw1 gw1Var2 = this.a;
        gw1Var2.ma(gw1Var2.e.id, ab7Var2, ab7Var2.f1(), j22, i22, 0, null);
    }

    @Override // sd2
    public final boolean S1(bn bnVar) {
        TLRPC.InputStickerSet j1;
        int i;
        gw1 gw1Var = this.a;
        if (!gw1Var.getMessagesController().N3() && bnVar != null && !bnVar.standard) {
            long documentId = bnVar.getDocumentId();
            TLRPC.Document document = bnVar.document;
            if (document == null) {
                i = ((e) gw1Var).currentAccount;
                document = qm.e(i, documentId);
            }
            if (document != null && (j1 = ab7.j1(document)) != null) {
                py6.d0(dlc.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                l14 l14Var = new l14(gw1Var, gw1Var.getParentActivity(), gw1Var.Ga, arrayList);
                d14 d14Var = l14Var.l1;
                d14Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(d14Var);
                d14Var.w = imageReceiver;
                if (d14Var.d) {
                    imageReceiver.I();
                }
                d14Var.x = true;
                d14Var.y.e(true, 1.0f);
                d14Var.w.Z(st5.b(document), "140_140", st5.c(wf4.x(document.thumbs, 90, false, null, false), document), "140_140", ks3.d(document.thumbs, cyb.g6, 0.2f, true), 0L, null, null, 0);
                d14Var.w.m0(7);
                ImageReceiver imageReceiver2 = d14Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = d14Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(d14Var);
                boolean U7 = gw1Var.U7();
                l14Var.g0 = U7;
                l14Var.h = U7;
                gw1Var.showDialog(l14Var);
                return true;
            }
        }
        return false;
    }

    @Override // sd2
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
        fr5 fr5Var;
        int i;
        int i2;
        fr5 fr5Var2;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        fr5Var = ((e) gw1Var).parentLayout;
        if (fr5Var != null) {
            fr5Var2 = ((e) gw1Var).parentLayout;
            if (((ActionBarLayout) fr5Var2).v()) {
                return;
            }
        }
        Bundle bundle = new Bundle();
        boolean z2 = tLObject instanceof TLRPC.Chat;
        if (z2) {
            bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
        } else if (!(tLObject instanceof TLRPC.User)) {
            return;
        } else {
            bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
        }
        byte b = 0;
        if (!z || !z2) {
            if (bf2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) gw1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) gw1Var).currentAccount;
                ge4 ge4Var = new ge4(j, j2, 0, "open_channel", null, "channel_rec", null, de4.g(i2), Utilities.b.nextLong());
                String i3 = de4.i(i);
                if (i3 != null) {
                    de4.e.postRunnable(new wd4(i3, ge4Var, b));
                }
            }
            gw1Var.presentFragment(new gw1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, gw1Var.getResourceProvider(), gw1Var.getParentActivity());
        ezb.h(cyb.A8, gw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(gw1Var.getParentActivity(), false, false);
        c8Var.k(hi6.M0(2131747453, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(rv7.p2);
        c8Var.setOnClickListener(new x81(this, (byte) 10));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(gw1Var.getParentActivity(), false, false);
        c8Var2.k(hi6.M0(2131746304, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(rv7.p2);
        c8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, yd2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        gw1 gw1Var2 = new gw1(bundle);
        gw1Var2.la = true;
        gw1Var.presentFragmentAsPreviewWithMenu(gw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        gw1Var.o5();
    }

    @Override // sd2
    public final int W() {
        return this.a.g4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [qv1] */
    @Override // sd2
    public final void W1(yd2 yd2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = yd2Var.getCurrentUser();
        gw1 gw1Var = this.a;
        if (!bm.F1(gw1Var.getParentActivity()) || (chat = gw1Var.e) == null || currentUser == null || bf2.V(chat)) {
            return;
        }
        lj7 messagesController = gw1Var.getMessagesController();
        long j = gw1Var.e.id;
        long j2 = currentUser.id;
        to6 to6Var = (to6) messagesController.s1.f(j);
        if (to6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) to6Var.f(j2);
        d(yd2Var, chatParticipant);
    }

    @Override // sd2
    public final void X(yd2 yd2Var) {
        ab7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ad(primaryMessageObject, false);
    }

    @Override // sd2
    public final boolean X0(yd2 yd2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean n3 = ab7.n3(yd2Var.getMessageObject().k);
        gw1 gw1Var = this.a;
        if (n3) {
            TLRPC.Message message = yd2Var.getMessageObject().k;
            long n = si3.n(message != null ? message.from_id : null);
            m41 b0 = m41.b0(gw1Var);
            i2 = ((e) gw1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, bm.V2(hi6.a0(null, null, 2131743643, si3.k(i2, n)))).k(true);
            return false;
        }
        if (!yd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = yd2Var.getMessageObject().k;
            long n2 = si3.n(message2 != null ? message2.from_id : null);
            m41 b02 = m41.b0(gw1Var);
            i = ((e) gw1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, bm.V2(hi6.a0(null, null, 2131743644, si3.k(i, n2)))).k(true);
            return false;
        }
        if (!gw1Var.getUserConfig().p()) {
            m41.b0(gw1Var).Q(R.raw.star_premium_2, 36, bm.Q2(hi6.M0(2131743620, null), -1, 2, new zu1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = bf2.M(gw1Var.e, gw1Var.s8, true);
        final qga sendMessagesHelper = gw1Var.getSendMessagesHelper();
        final ab7 messageObject = yd2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(ab7.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(ab7.B0(messageObject.k));
        if (z) {
            tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() { // from class: bga
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                qga qgaVar = qga.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final zl7 messagesStorage = qgaVar.getMessagesStorage();
                    ab7 ab7Var = messageObject;
                    final long B0 = ab7.B0(ab7Var.k);
                    final int f1 = ab7Var.f1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    sr3 sr3Var = messagesStorage.a;
                    final long j = M;
                    sr3Var.b(new Runnable() { // from class: el7
                        /* JADX WARN: Removed duplicated region for block: B:104:0x01a7  */
                        /* JADX WARN: Removed duplicated region for block: B:106:0x01ac  */
                        /* JADX WARN: Removed duplicated region for block: B:31:0x01a0 A[ORIG_RETURN, RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x0168  */
                        /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:66:0x018b  */
                        /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x0197  */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x019c  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            SQLitePreparedStatement sQLitePreparedStatement;
                            SQLiteCursor sQLiteCursor;
                            SQLitePreparedStatement sQLitePreparedStatement2;
                            SQLitePreparedStatement sQLitePreparedStatement3;
                            SQLiteCursor sQLiteCursor2;
                            SQLiteCursor queryFinalized;
                            NativeByteBuffer byteBufferValue;
                            NativeByteBuffer byteBufferValue2;
                            zl7 zl7Var = zl7.this;
                            long j2 = B0;
                            int i4 = f1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = zl7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            ab7.d6(zl7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = zl7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                ab7.u5(TLdeserialize);
                                                TLdeserialize.serializeToStream(nativeByteBuffer);
                                                sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                                                sQLitePreparedStatement.bindInteger(2, i4);
                                                sQLitePreparedStatement.bindLong(3, j2);
                                                sQLitePreparedStatement.step();
                                                sQLitePreparedStatement.dispose();
                                                nativeByteBuffer.reuse();
                                            } catch (Exception e2) {
                                                e = e2;
                                                sQLitePreparedStatement2 = sQLitePreparedStatement;
                                                sQLiteCursor = null;
                                                try {
                                                    bg4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (zl7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (zl7Var.u0(5, j2)) {
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    sQLiteCursor3 = sQLiteCursor;
                                                    sQLitePreparedStatement = sQLitePreparedStatement2;
                                                    if (sQLiteCursor3 != null) {
                                                        sQLiteCursor3.dispose();
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                        sQLitePreparedStatement.dispose();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                if (sQLiteCursor3 != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        sQLiteCursor = null;
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        sQLiteCursor = null;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement2 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteCursor3 = sQLiteCursor;
                                    sQLitePreparedStatement = null;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                sQLiteCursor = null;
                                sQLitePreparedStatement2 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLitePreparedStatement = null;
                            }
                            sQLitePreparedStatement3 = null;
                            try {
                                if (zl7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = zl7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                            try {
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor3 = queryFinalized;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor3 = queryFinalized;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            bg4.g(e, true);
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement3 == null) {
                                            }
                                            sQLitePreparedStatement3.dispose();
                                        } catch (Throwable th6) {
                                            th = th6;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement3 != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor2 = sQLiteCursor;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLiteCursor2 = sQLiteCursor;
                                    }
                                    if (queryFinalized.next() && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize2.readAttachPath(byteBufferValue, j3);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                            ab7.d6(zl7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = zl7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                                try {
                                                    executeFast.requery();
                                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(TLdeserialize2.getObjectSize());
                                                    TLdeserialize2.serializeToStream(nativeByteBuffer2);
                                                    executeFast.bindByteBuffer(1, nativeByteBuffer2);
                                                    executeFast.bindInteger(2, i4);
                                                    executeFast.bindLong(3, j2);
                                                    executeFast.step();
                                                    executeFast.dispose();
                                                    try {
                                                        nativeByteBuffer2.reuse();
                                                        sQLitePreparedStatement3 = null;
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 == null) {
                                                            return;
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        sQLitePreparedStatement3 = null;
                                                        bg4.g(e, true);
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 == null) {
                                                            return;
                                                        }
                                                        sQLitePreparedStatement3.dispose();
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        sQLitePreparedStatement3 = null;
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 != null) {
                                                            sQLitePreparedStatement3.dispose();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Exception e9) {
                                                    e = e9;
                                                    sQLitePreparedStatement3 = executeFast;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    sQLitePreparedStatement3 = executeFast;
                                                }
                                            } catch (Exception e10) {
                                                e = e10;
                                            }
                                            sQLitePreparedStatement3.dispose();
                                        }
                                    }
                                    sQLiteCursor3 = queryFinalized;
                                    if (sQLiteCursor3 != null) {
                                    }
                                    if (sQLitePreparedStatement3 == null) {
                                    }
                                    sQLitePreparedStatement3.dispose();
                                }
                            } catch (Throwable th10) {
                                th = th10;
                            }
                        }
                    });
                    qgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                bm.f3(new r94((Object) qgaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    @Override // sd2
    public final void X1(yd2 yd2Var) {
        ab7 messageObject = yd2Var.getMessageObject();
        gw1 gw1Var = this.a;
        gw1Var.v5 = messageObject;
        gw1Var.z7();
    }

    @Override // sd2
    public final int Y(yd2 yd2Var) {
        rp8 rp8Var;
        gw1 gw1Var = this.a;
        if (!gw1Var.Ed.f || (rp8Var = gw1Var.Nd) == null || rp8Var.n != yd2Var || rp8Var.a.getWidth() <= 0) {
            return 0;
        }
        return gw1Var.Nd.a.getHeight();
    }

    @Override // sd2
    public final xm8 Y1() {
        return this.a.Ya;
    }

    @Override // sd2
    public final void Z(yd2 yd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() != null) {
            if (gw1Var.za == null) {
                la9 la9Var = new la9(gw1Var.getParentActivity());
                gw1Var.za = la9Var;
                gw1Var.m1.addView(la9Var, h3f.e(-1, -1, 48));
            }
            la9 la9Var2 = gw1Var.za;
            HashMap hashMap = la9Var2.a;
            ArrayList arrayList = la9Var2.c;
            arrayList.clear();
            int i = la9Var2.d;
            dlc h = dlc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = py6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && lj7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = lj7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !si3.B(j3)) {
                        if (si3.D(dialog.id)) {
                            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !rlc.v(X1) && !rlc.z(X1) && !rlc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !bf2.r0(M0) && ((!M0.gigagroup || bf2.N(M0)) && (!bf2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                                int i5 = dialog.folder_id;
                                long j5 = dialog.id;
                                if (i5 == 1) {
                                    arrayList3.add(Long.valueOf(j5));
                                } else {
                                    arrayList.add(Long.valueOf(j5));
                                }
                            }
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
            String b = la9.b(yd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && si3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                ka9 ka9Var = new ka9(la9Var2, yd2Var, arrayList5, new wz8((Object) la9Var2, (Object) b, (byte) 24));
                ka9Var.setBounds(0, 0, la9Var2.getMeasuredWidth(), la9Var2.getMeasuredHeight());
                ka9Var.setCallback(la9Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, ka9Var);
            }
        }
    }

    @Override // sd2
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        gw1 gw1Var = this.a;
        if (gw1Var.X7()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) frb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (gw1Var.getParentActivity() != null) {
            if (gw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ws1 ws1Var = gw1Var.a0;
                ab7 messageObject = yd2Var.getMessageObject();
                ab7 messageObject2 = yd2Var.getMessageObject();
                kr1 kr1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                u11 u11Var = gw1Var.Bc;
                if (u11Var != null) {
                    u11Var.a(true);
                    gw1Var.Bc = null;
                }
                if (str == null || yd2Var.getMessageObject() == null) {
                    gw1Var.Bc = null;
                } else {
                    kr1Var = new kr1(gw1Var, yd2Var.getMessageObject().f1(), str, yd2Var, (byte) 1);
                    gw1Var.Bc = kr1Var;
                }
                ws1Var.u0(keyboardButtonProto, messageObject, messageObject2, kr1Var);
            }
        }
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        gw1 gw1Var = this.a;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            CharSequence fieldText = ws1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String K = bf2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                gw1Var.a0.setFieldText(spannableStringBuilder);
                bm.g3(new zu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // sd2
    public final qw1 a0() {
        return this.a.Rc;
    }

    @Override // sd2
    public final void a1(yd2 yd2Var) {
        int i;
        int i2;
        hs1 hs1Var;
        ab7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.d3 = !primaryMessageObject.d3;
            primaryMessageObject.M1 = true;
            gw1 gw1Var = this.a;
            es1 es1Var = gw1Var.A0;
            if (es1Var != null && (hs1Var = gw1Var.C0) != null && hs1Var.y < 0) {
                for (int childCount = es1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = gw1Var.A0.getChildAt(childCount);
                    gw1Var.A0.getClass();
                    i = RecyclerView.T(childAt);
                    if (i >= 0 && b7e.d(childAt)) {
                        i2 = gw1Var.g7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            gw1Var.ad(primaryMessageObject, false);
            um5 um5Var = gw1Var.P1;
            if (um5Var != null) {
                um5Var.f(true);
            }
            if (i < 0 || yd2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            gw1Var.C0.g1(i, i2);
        }
    }

    @Override // sd2
    public final void a2(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new um2(str2, str, false), 0, spannableString.length(), 33);
        bm.g(spannableString);
        m41.b0(this.a).i(hi6.M0(2131751981, null)).j();
    }

    @Override // sd2
    public final boolean b() {
        org.telegram.ui.ActionBar.a aVar;
        org.telegram.ui.ActionBar.a aVar2;
        boolean z;
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) gw1Var).actionBar;
        if (aVar2.C() || gw1Var.Y7()) {
            return false;
        }
        z = ((e) gw1Var).inPreviewMode;
        return !z;
    }

    @Override // sd2
    public final void b0(ab7 ab7Var) {
        this.a.s.put(ab7Var, Boolean.TRUE);
    }

    @Override // sd2
    public final void b1(yd2 yd2Var, float f, float f2) {
        this.a.X5(yd2Var, true, false, f, f2, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // sd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b2(long j) {
        TLRPC.ChatFull N0;
        gw1 gw1Var = this.a;
        TLRPC.Chat chat = gw1Var.e;
        if (chat != null && !bf2.V(chat)) {
            lj7 messagesController = gw1Var.getMessagesController();
            long j2 = gw1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            to6 to6Var = (to6) messagesController.s1.f(j2);
            if (to6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) to6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        gw1 gw1Var = this.a;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            CharSequence fieldText = ws1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String p = rlc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(io4.o(rlc.k(user, false), " "));
                spannableString.setSpan(new nic(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            gw1Var.a0.setFieldText(spannableStringBuilder);
            bm.g3(new zu1(this, (byte) 7), 200L);
        }
    }

    @Override // sd2
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        lr1 lr1Var;
        int i;
        ji7 ji7Var;
        ab7 messageObject = yd2Var.getMessageObject();
        byte b = 1;
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview)) {
            TLRPC.Message message = messageObject.k;
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                ArrayList arrayList = new ArrayList();
                int i2 = -1;
                for (int i3 = 0; i3 < tL_messageMediaPaidMedia.extended_media.size(); i3++) {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia = (TLRPC.TL_messageExtendedMedia) messageExtendedMedia2;
                        if (tL_messageExtendedMedia == messageExtendedMedia) {
                            i2 = arrayList.size();
                        }
                        TLRPC.TL_message N5 = gw1.N5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            N5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            N5.attachPath = message.attachPath;
                        }
                        N5.media = tL_messageExtendedMedia.media;
                        N5.noforwards = true;
                        arrayList.add(new ab7(messageObject.K1, N5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                gw1 gw1Var = this.a;
                r0.T1(null, gw1Var, gw1Var.Ga);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.jb);
                return;
            }
            return;
        }
        gw1 gw1Var2 = this.a;
        u11 u11Var = gw1Var2.Bc;
        if (u11Var != null) {
            u11Var.a(true);
            gw1Var2.Bc = null;
        }
        if (yd2Var.getMessageObject() == null) {
            gw1Var2.Bc = null;
            lr1Var = null;
        } else {
            lr1Var = new lr1(gw1Var2, yd2Var.getMessageObject().f1(), yd2Var, b);
            gw1Var2.Bc = lr1Var;
        }
        i = ((e) this.a).currentAccount;
        d7b v = d7b.v(i, false);
        Objects.requireNonNull(lr1Var);
        hp1 hp1Var = new hp1(lr1Var, (byte) 10);
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        yxb F = d7b.F();
        if (messageObject == null || context == null) {
            ji7Var = null;
        } else {
            long B0 = ab7.B0(messageObject.k);
            int f1 = messageObject.f1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = lj7.s1(v.a).j1(B0);
            tL_inputInvoiceMessage.msg_id = f1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = fy0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            ji7Var = new ji7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new jv0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) hp1Var, (byte) 24)), (byte) 24);
        }
        if (ji7Var != null) {
            lr1Var.b = ji7Var;
            lr1Var.d();
        }
    }

    @Override // sd2
    public final void c2(yd2 yd2Var, hc8 hc8Var) {
        TLRPC.Message message;
        if (yd2Var == null) {
            hc8Var.run();
            return;
        }
        ab7 messageObject = yd2Var.getMessageObject();
        if (messageObject == null || ((messageObject.p4() && !messageObject.a3()) || (message = messageObject.k) == null || message.rich_message == null)) {
            hc8Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(yd2 yd2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        yxb yxbVar;
        TLRPC.User currentUser = yd2Var.getCurrentUser();
        gw1 gw1Var = this.a;
        gw1Var.getUserConfig().f();
        if (!bm.F1(gw1Var.getParentActivity()) || (chat = gw1Var.e) == null || currentUser == null || bf2.V(chat)) {
            return;
        }
        boolean z4 = true;
        byte b = 0;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                z = false;
                b = 1;
            } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                z = channelParticipant.promoted_by == gw1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = channelParticipant.rank;
        } else {
            if (tLObject instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) tLObject).channelParticipant;
                if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                    z2 = false;
                    b = 1;
                } else if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                    z2 = channelParticipant2.promoted_by == gw1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).currentAccount;
                long j = -gw1Var.e.id;
                yxbVar = ((e) gw1Var).resourceProvider;
                ttb.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, yxbVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (bf2.T(gw1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    gw1Var.getMessagesController();
                    tL_channels_getParticipant.channel = lj7.i1(gw1Var.e);
                    tL_channels_getParticipant.participant = gw1Var.getMessagesController().j1(currentUser.id);
                    gw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new tc(b), new xg2((Object) this, (Object) yd2Var, (byte) 6));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == gw1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = ((TLRPC.ChatParticipant) tLObject).rank;
        }
        z3 = z;
        str2 = str;
        boolean z52 = z4;
        boolean z62 = b;
        Activity parentActivity2 = gw1Var.getParentActivity();
        i = ((e) gw1Var).currentAccount;
        long j2 = -gw1Var.e.id;
        yxbVar = ((e) gw1Var).resourceProvider;
        ttb.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, yxbVar);
    }

    @Override // sd2
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
        org.telegram.ui.ActionBar.a aVar;
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        boolean z = true;
        if (aVar.C() || gw1Var.Y7()) {
            gw1Var.Oa(yd2Var, f, f2, true);
            return;
        }
        if (yd2Var != null && yd2Var.getMessageObject() != null && yd2Var.getMessageObject().s4()) {
            G1(yd2Var, 10);
            return;
        }
        if (!bf2.c0(gw1Var.e) && !gw1Var.g8()) {
            z = false;
        }
        j(user, z);
    }

    @Override // sd2
    public final void d2(yd2 yd2Var) {
        ab7 messageObject = yd2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.c6();
        messageObject.M1 = true;
        yd2Var.I1();
        yd2Var.requestLayout();
        this.a.D0.M(messageObject, false, false);
    }

    public final void e(yd2 yd2Var, boolean z, boolean z2, boolean z3) {
        ab7 primaryMessageObject;
        int i;
        int i2;
        hs1 hs1Var;
        if (yd2Var == null || (primaryMessageObject = yd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        gw1 gw1Var = this.a;
        es1 es1Var = gw1Var.A0;
        if (es1Var != null && (hs1Var = gw1Var.C0) != null && hs1Var.y < 0) {
            for (int childCount = es1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = gw1Var.A0.getChildAt(childCount);
                gw1Var.A0.getClass();
                i = RecyclerView.T(childAt);
                if (i >= 0 && b7e.d(childAt)) {
                    i2 = gw1Var.g7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && yd2Var.getCurrentMessagesGroup() == null) {
            hs1 hs1Var2 = gw1Var.C0;
            if (z3) {
                gw1Var.A0.getClass();
                hs1Var2.h1(RecyclerView.T(yd2Var), yd2Var.getTop() - ((int) gw1Var.R9), false);
            } else {
                hs1Var2.g1(i, i2);
            }
        }
        gw1Var.c1 = z2;
        gw1Var.ad(primaryMessageObject, false);
        gw1Var.c1 = false;
    }

    @Override // sd2
    public final void e0(int i) {
        int i2;
        SpannableStringBuilder V2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        gw1 gw1Var = this.a;
        try {
            if (i == 0) {
                gw1Var.s5();
                st1 st1Var = gw1Var.O3;
                if (st1Var != null) {
                    st1Var.l(0L, 84, null, new zu1(this, b3));
                    gw1Var.O3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = hi6.x(gw1Var.getMessagesController().K3, true);
                if (gw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) gw1Var).currentAccount;
                    V2 = bm.V2(hi6.G(adc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) gw1Var).currentAccount;
                    V2 = bm.V2(hi6.G(adc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                m41.b0(gw1Var).G(R.raw.transcribe, 6, V2).k(true);
                gw1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = hi6.x(gw1Var.getMessagesController().K3, true);
                m41 b0 = m41.b0(gw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) bm.V2(hi6.G(gw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? bm.Q2(hi6.M0(2131743526, null), -1, 0, new zu1(this, b2), null) : gw1Var.getMessagesController().K3 <= 0 ? "" : bm.Q2(hi6.a0(null, null, 2131743525, x2), -1, 0, new zu1(this, b), null));
                b0.getClass();
                l31 l31Var = new l31(b0.X(), b0.c);
                l31Var.g(R.raw.transcribe, 36, 36, new String[0]);
                if (append != null) {
                    String charSequence = append.toString();
                    int i4 = 0;
                    for (int indexOf = charSequence.indexOf(10); indexOf >= 0 && indexOf < append.length(); indexOf = charSequence.indexOf(10, indexOf + 1)) {
                        if (i4 >= 6) {
                            append.replace(indexOf, indexOf + 1, (CharSequence) " ");
                        }
                        i4++;
                    }
                }
                l31Var.b.setText(append);
                l31Var.b.setSingleLine(false);
                l31Var.b.setMaxLines(6);
                b0.b(l31Var, 7000).k(true);
                gy0.E.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        gw1 gw1Var;
        int i;
        if (yd2Var.getMessageObject() == null || (i = (gw1Var = this.a).xc) == 0 || i != yd2Var.getMessageObject().f1() || gw1Var.yc != 3) {
            return null;
        }
        return gw1Var.Ac;
    }

    public final boolean f() {
        gw1 gw1Var = this.a;
        if (rlc.D(gw1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = gw1Var.e;
        if (chat != null) {
            return !bf2.T(chat) || gw1Var.e.megagroup;
        }
        return false;
    }

    @Override // sd2
    public final boolean f0() {
        return this.a.g4 == 0;
    }

    @Override // sd2
    public final void f1(yd2 yd2Var) {
        float M;
        if (yd2Var.getMessageObject().A3()) {
            k1();
            return;
        }
        gw1 gw1Var = this.a;
        if (gw1Var.A3 || gw1Var.A0 == null || gw1Var.getParentActivity() == null || gw1Var.fragmentView == null) {
            return;
        }
        if (gw1Var.J2 == null) {
            int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            um5 w4 = gw1Var.w4(250.0f, 3, indexOfChild + 1, false);
            gw1Var.J2 = w4;
            w4.u(hi6.M0(2131749050, null));
        }
        ab7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = yd2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = bm.M(22.0f);
                M = (messageObject.Q3() || !yd2Var.B9 || yd2Var.m9 == null) ? M2 : bm.M(20.0f) + M2;
            } else {
                M = (yd2Var.getMeasuredHeight() - Math.max(0, yd2Var.getBottom() - ((View) yd2Var.getParent()).getMeasuredHeight())) - bm.M(50.0f);
            }
            if (gw1Var.t7(yd2Var, M) > bm.M(80.0f)) {
                gw1Var.J2.x(gw1Var.s7(yd2Var, yd2Var.getForwardNameCenterX()), gw1Var.t7(yd2Var, M) - bm.M(4.0f), true);
            }
        }
    }

    @Override // sd2
    public final boolean f2(ab7 ab7Var) {
        return !this.a.s.containsKey(ab7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(yd2 yd2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        lr1 lr1Var;
        lr1 lr1Var2;
        ge4 ge4Var;
        gw1 gw1Var = this.a;
        TLRPC.Chat chat2 = gw1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                yr1 yr1Var = gw1Var.p1;
                if (yr1Var != null && i == 0) {
                    yr1Var.e(false, false);
                    return;
                } else {
                    if (yd2Var.getMessageObject() != null) {
                        gw1Var.k(i, yd2Var.getMessageObject().f1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !gw1Var.g8()) {
                return;
            }
        } else {
            i2 = i;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i2 != 0) {
            bundle.putInt("message_id", i2);
        }
        z02 z02Var = gw1Var.c4;
        if (z02Var != null) {
            ab7 messageObject = yd2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.f1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = z02Var.r.getCurrentAccount();
                    String str = z02Var.y;
                    long B0 = ab7.B0(messageObject.k);
                    int f1 = messageObject.f1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = de4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        ge4Var = null;
                    } else {
                        ge4Var = new ge4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        ge4Var.k = B0;
                        ge4Var.l = f1;
                    }
                    if (ge4Var != null) {
                        vj2 vj2Var = de4.g;
                        be beVar = new be(currentAccount, (Object) ge4Var, (byte) 25);
                        vj2Var.b = bundle;
                        vj2Var.c = beVar;
                    }
                }
            }
        }
        if (z) {
            u11 u11Var = gw1Var.Bc;
            if (u11Var != null) {
                u11Var.a(true);
                gw1Var.Bc = null;
            }
            if (yd2Var != null && yd2Var.getMessageObject() != null) {
                lr1Var2 = new lr1(gw1Var, yd2Var.getMessageObject().f1(), yd2Var, (byte) 0);
                gw1Var.Bc = lr1Var2;
                if (gw1Var.getMessagesController().C(bundle, gw1Var, yd2Var.getMessageObject(), lr1Var2)) {
                    return;
                }
                gw1 gw1Var2 = new gw1(bundle);
                if (lr1Var2 == null || i2 == 0) {
                    gw1Var.presentFragment(gw1Var2);
                    return;
                }
                lr1 lr1Var3 = lr1Var2;
                bm.g3(new ae7((Object) this, (Object) lr1Var3, (Object) chat, i2, (Object) gw1Var2, (byte) 9), 5000L);
                lr1Var3.d();
                return;
            }
            lr1Var = null;
            gw1Var.Bc = null;
        } else {
            lr1Var = null;
        }
        lr1Var2 = lr1Var;
        if (gw1Var.getMessagesController().C(bundle, gw1Var, yd2Var.getMessageObject(), lr1Var2)) {
        }
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        gw1 gw1Var;
        int i;
        if (yd2Var.getMessageObject() == null || (i = (gw1Var = this.a).xc) == 0 || i != yd2Var.getMessageObject().f1() || gw1Var.yc != 1) {
            return null;
        }
        return gw1Var.zc;
    }

    public final void h(yd2 yd2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, yd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new gw1(bundle));
            }
        }
    }

    @Override // sd2
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        ab7 messageObject;
        if (chat == null) {
            return;
        }
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        if (aVar.C() || gw1Var.Y7()) {
            gw1Var.Oa(yd2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = yd2Var.getMessageObject()) == null || ab7.B0(messageObject.k) == 1271266957) {
            g(yd2Var, chat, i, z);
        } else {
            gw1Var.Ba(si3.n(messageObject.k.from_id));
        }
    }

    public final void i(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // sd2
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        gw1 gw1Var = this.a;
        gw1Var.getSendMessagesHelper().m0(true, yd2Var.getMessageObject(), keyboardInlineButton, null, null, gw1Var);
    }

    public final void j(TLRPC.User user, boolean z) {
        int i;
        int i2;
        int i3;
        if (user != null) {
            long j = user.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                gw1 gw1Var = this.a;
                TLRPC.User user2 = gw1Var.f;
                if (user2 != null && user2.id == j && gw1Var.g4 == 0 && gw1Var.p1 != null) {
                    i3 = ((e) gw1Var).currentAccount;
                    if (zs0.g0(i3, user.id) != null) {
                        gw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) gw1Var).currentAccount;
                    zs0 g0 = zs0.g0(i, user.id);
                    if (g0 != null) {
                        gw1Var.presentFragment(g0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = gw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.J3(i4);
                Activity parentActivity = gw1Var.getParentActivity();
                i2 = ((e) gw1Var).classGuid;
                bm.j3(parentActivity, i2);
                gw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        ab7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (yd2Var != null && pageBlock != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.getParentActivity() != null && (messageObject = yd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    ys9 ys9Var = (ys9) arrayList2.get(i);
                    if (ys9Var instanceof lt9) {
                        arrayList.add(((lt9) ys9Var).t0);
                    } else if (ys9Var instanceof xt9) {
                        arrayList.add(((xt9) ys9Var).t0);
                    } else if (ys9Var instanceof dt9) {
                        ArrayList arrayList3 = ((dt9) ys9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((ss9) obj).b);
                        }
                    } else if (ys9Var instanceof pt9) {
                        ArrayList arrayList4 = ((pt9) ys9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((ss9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, gw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new xu1(gw1Var, arrayList), null, 0L, 0L, 0L, true, new wu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // sd2
    public final boolean j2(yd2 yd2Var, final TLRPC.User user) {
        char c;
        int i;
        hd0 b;
        int i2;
        at1 at1Var;
        zs1 zs1Var;
        final byte b2 = 0;
        if (!f()) {
            return false;
        }
        gw1 gw1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (gw1Var.e == null || ((at1Var = gw1Var.d1) != null && at1Var.getVisibility() == 0) || ((zs1Var = gw1Var.T) != null && zs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = gw1Var.e;
        ?? r4 = (chat == null || !(gw1Var.s4 == 0 || gw1Var.x4) || (bf2.T(chat) && !gw1Var.e.megagroup)) ? 0 : 1;
        nd0[] nd0VarArr = new nd0[r2 + 2 + r4];
        nd0VarArr[0] = nd0.d;
        nd0VarArr[1] = nd0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            nd0VarArr[2] = nd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            nd0VarArr[c] = nd0.r;
        }
        TLRPC.UserFull Y1 = gw1Var.getMessagesController().Y1(user.id);
        if (Y1 != null) {
            b = hd0.c(user, Y1, nd0VarArr);
            if (!vl4.k(b)) {
                i2 = ((e) gw1Var).classGuid;
                b = hd0.b(user, i2, nd0VarArr);
            }
        } else {
            i = ((e) gw1Var).classGuid;
            b = hd0.b(user, i, nd0VarArr);
        }
        if (vl4.k(b)) {
            vl4.t().J((ViewGroup) gw1Var.fragmentView, gw1Var.Ga, b, new cf((Object) this, (Object) yd2Var, (Object) user, (byte) 15));
            return true;
        }
        s06 K = s06.K(gw1Var, yd2Var);
        K.b(R.drawable.msg_openprofile, hi6.M0(2131747428, null), new Runnable(this) { // from class: ev1
            public final /* synthetic */ qv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b5) {
                    case 0:
                        qv1Var.j(user2, false);
                        break;
                    case 1:
                        qv1Var.c(user2);
                        break;
                    default:
                        qv1Var.a.za(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, hi6.M0(2131745235, null), new ip1(this, yd2Var, user, (byte) 4), false);
        K.l(R.drawable.msg_mention, hi6.M0(2131748327, null), new Runnable(this) { // from class: ev1
            public final /* synthetic */ qv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b5) {
                    case 0:
                        qv1Var.j(user2, false);
                        break;
                    case 1:
                        qv1Var.c(user2);
                        break;
                    default:
                        qv1Var.a.za(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, hi6.M0(2131753744, null), new Runnable(this) { // from class: ev1
            public final /* synthetic */ qv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b5) {
                    case 0:
                        qv1Var.j(user2, false);
                        break;
                    case 1:
                        qv1Var.c(user2);
                        break;
                    default:
                        qv1Var.a.za(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // sd2
    public final boolean k0() {
        boolean z;
        gw1 gw1Var = this.a;
        if (gw1Var.Y7()) {
            return false;
        }
        z = ((e) gw1Var).inPreviewMode;
        return !z;
    }

    @Override // sd2
    public final void k1() {
        gw1 gw1Var = this.a;
        gw1Var.h6();
        UndoView undoView = gw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, gw1Var.l6, null);
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        ab7 messageObject = yd2Var == null ? null : yd2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        gw1 gw1Var = this.a;
        return (gw1Var.g4 == 1 || gw1Var.W7() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // sd2
    public final void l0(ab7 ab7Var) {
        if (ab7.N4(ab7Var.k)) {
            this.a.Bb(ab7Var, true);
        }
    }

    @Override // sd2
    public final boolean m() {
        return false;
    }

    @Override // sd2
    public final void n0(String str) {
        gw1 gw1Var = this.a;
        at1 at1Var = gw1Var.d1;
        if (at1Var == null || at1Var.getVisibility() != 0) {
            zs1 zs1Var = gw1Var.T;
            if ((zs1Var == null || zs1Var.getVisibility() != 0) && gw1Var.a0 != null && str != null && str.length() > 0) {
                gw1Var.a0.setFieldText("@" + str + " ");
                gw1Var.a0.n1();
            }
        }
    }

    @Override // sd2
    public final void n1(yd2 yd2Var) {
        gw1 gw1Var = this.a;
        if (!gw1Var.getMessagesController().h5()) {
            de deVar = new de(3, null, gw1Var.getParentActivity());
            deVar.r(200L);
            gw1Var.getMessagesController().R0(new rd(this, deVar, yd2Var, (byte) 11));
        } else {
            if (yd2Var.getMessageObject() != null) {
                yd2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            yd2Var.P3();
        }
    }

    @Override // sd2
    public final void o0(yd2 yd2Var, int i) {
        boolean z = yd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        gw1 gw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) yd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (gw1Var.l6 != j) {
                gw1Var.presentFragment(gw1.da(j));
            } else {
                gw1Var.p1.e(false, false);
            }
        }
        if (yd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            gw1Var.presentFragment(ProfileActivity.b3(((TLRPC.TL_messageMediaGiveawayResults) yd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // sd2
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.n6(yd2Var, reactionCount, z, f, f2);
    }

    @Override // sd2
    public final void p1(yd2 yd2Var) {
        int i;
        bh2 bh2Var;
        va7 va7Var;
        int i2;
        gw1 gw1Var = this.a;
        la9 la9Var = gw1Var.za;
        if (la9Var != null) {
            HashMap hashMap = la9Var.a;
            ka9 ka9Var = (ka9) hashMap.get(la9.b(yd2Var));
            e41 e41Var = null;
            ab7 ab7Var = ka9Var != null ? ka9Var.F : null;
            ka9 ka9Var2 = (ka9) gw1Var.za.a.get(la9.b(yd2Var));
            long j = (ka9Var2 == null || (i2 = ka9Var2.S) == -1) ? 0L : ka9Var2.x[i2].d;
            if (ab7Var != null && j != 0) {
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).currentAccount;
                if (!dk.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (ab7Var.d1() == 0 || (va7Var = (va7) gw1Var.P6.f(ab7Var.d1())) == null) ? null : va7Var.d;
                    if (arrayList == null) {
                        arrayList = io4.t(ab7Var);
                    }
                    boolean z = j == dlc.h(dlc.t0).n;
                    long j2 = j;
                    bh2 bh2Var2 = new bh2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        bh2Var2.run();
                        bh2Var = null;
                    } else {
                        bh2Var = bh2Var2;
                    }
                    e41Var = m41.v(gw1Var.getParentActivity(), gw1Var, null, 1, j2, 1, gw1Var.getThemedColor(cyb.oj), gw1Var.getThemedColor(cyb.qj), 5000, false, bh2Var);
                    e41Var.k = true;
                    e41Var.k(e41Var.e instanceof p31);
                }
            }
            ka9 ka9Var3 = (ka9) hashMap.get(la9.b(yd2Var));
            if (ka9Var3 != null) {
                if (e41Var == null) {
                    ka9Var3.S = -1;
                    ka9Var3.d();
                    return;
                }
                i31 i31Var = e41Var.e;
                if (!(i31Var instanceof l31)) {
                    ka9Var3.d();
                    return;
                }
                l31 l31Var = (l31) i31Var;
                ka9Var3.X = l31Var;
                l31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = ka9Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(ka9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // sd2
    public final void q() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(this.a.getParentActivity(), o21.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sd2
    public final void q2(yd2 yd2Var, float f, float f2) {
        ab7 messageObject = yd2Var.getMessageObject();
        int i = messageObject.D;
        gw1 gw1Var = this.a;
        if (i != 16) {
            gw1Var.X5(yd2Var, true, false, f, f2, messageObject.K3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = gw1Var.f;
            if (user != null) {
                boolean L4 = messageObject.L4();
                TLRPC.UserFull userFull = gw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                hvc.m(user, L4, i2, gw1Var.getParentActivity(), gw1Var.getMessagesController().Y1(gw1Var.f.id), gw1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(gw1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(si3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
        de deVar = new de(3, null, gw1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = gw1Var.getMessagesController().n4.F3.f();
        deVar.setOnCancelListener(new pu0(this, gw1Var.getConnectionsManager().sendRequest(getgroupcall, new ro0((Object) this, (Object) deVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        deVar.r(600L);
    }

    @Override // sd2
    public final void r(yd2 yd2Var) {
        gw1 gw1Var = this.a;
        gw1Var.getNotificationCenter().k(rv7.q3, Long.valueOf(gw1Var.l6), yd2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (bf2.t0(r1) != false) goto L82;
     */
    @Override // sd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1(yd2 yd2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        va7 va7Var;
        int i4;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() == null) {
            return;
        }
        rbc rbcVar = gw1Var.g2;
        boolean z = true;
        if (rbcVar != null && gw1Var.s4 == 0 && (yd2Var.o6 || yd2Var.p6)) {
            rbcVar.k(yd2Var.getMessageObject().Z1(), true);
            return;
        }
        if (gw1Var.getMessagesController().x2()) {
            i4 = ((e) gw1Var).currentAccount;
            i5.b(i4);
            return;
        }
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            ws1Var.V();
        }
        ab7 messageObject = yd2Var.getMessageObject();
        int i5 = gw1Var.g4;
        if (i5 == 2) {
            gw1Var.p9.r(messageObject.f1());
            gw1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && gw1Var.d4 == 2) || !((!rlc.B(gw1Var.f) && !rlc.D(gw1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (rlc.B(gw1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                gw1Var.ma(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (gw1Var.g4 == 7 && gw1Var.d4 == 2) {
                gw1Var.ra(messageObject);
                return;
            } else {
                gw1Var.sa(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.d1() == 0 || (va7Var = (va7) gw1Var.P6.f(messageObject.d1())) == null) ? null : va7Var.d;
        if (arrayList == null) {
            arrayList = io4.t(messageObject);
        }
        if (gw1Var.getMessagesController().l5()) {
            int i6 = messageObject.K1;
            if (!messageObject.s4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = ab7.B0(message2);
                TLRPC.Chat M0 = lj7.s1(i6).M0(Long.valueOf(-B0));
                if (M0 == null || !M0.noforwards) {
                    if (B0 >= 0 || !bf2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = si3.n(peer);
                            TLRPC.Chat M02 = lj7.s1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (bf2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    gw1Var.showDialog(new kv1(this, gw1Var.getParentActivity(), gw1Var, arrayList, bf2.T(gw1Var.e), z2, gw1Var.Ga, z2, messageObject));
                    Activity parentActivity = gw1Var.getParentActivity();
                    i2 = ((e) gw1Var).classGuid;
                    bm.j3(parentActivity, i2);
                    gw1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        gw1Var.showDialog(new kv1(this, gw1Var.getParentActivity(), gw1Var, arrayList, bf2.T(gw1Var.e), z22, gw1Var.Ga, z22, messageObject));
        Activity parentActivity2 = gw1Var.getParentActivity();
        i2 = ((e) gw1Var).classGuid;
        bm.j3(parentActivity2, i2);
        gw1Var.fragmentView.requestLayout();
    }

    @Override // sd2
    public final void s2() {
        this.a.M7();
    }

    @Override // sd2
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        int i4;
        TLRPC.Document document3;
        int i5;
        int i6;
        int i7;
        long j;
        long j2;
        long j3;
        int i8;
        yxb yxbVar;
        yxb yxbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ab7 messageObject = yd2Var.getMessageObject();
        TLRPC.MessageMedia n1 = ab7.n1(messageObject);
        if (messageMedia == null || messageObject == null || !(n1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            J1(yd2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        gw1 gw1Var = this.a;
        if (geoPoint != null) {
            if (bm.K1(gw1Var)) {
                nv1 nv1Var = new nv1(3);
                yxbVar2 = ((e) gw1Var).resourceProvider;
                nv1Var.setResourceProvider(yxbVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = gw1Var.getMessagesController().y1(gw1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                nv1Var.V0 = false;
                nv1Var.H0(new ab7(dlc.t0, tL_message, false, false));
                gw1Var.presentFragment(nv1Var);
                return;
            }
            return;
        }
        if (ab7.P2(messageMedia.document)) {
            iz2.e().m(gw1Var.getParentActivity());
            iz2.e().l(new ov1(this, tL_messageMediaPoll, pollAnswer, yd2Var));
            iz2 e = iz2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = ab7.J2(document4) ? 2 : 0;
            ab7 messageObject2 = yd2Var.getMessageObject();
            yxbVar = ((e) gw1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, yxbVar, rv7.d3);
            return;
        }
        if (ab7.L3(messageMedia.document)) {
            ab7 ab7Var = MediaController.y().v0;
            if (MediaController.y().H(messageObject) && ab7Var != null) {
                if (ab7Var.m0 == (i == -3)) {
                    if (MediaController.y().G()) {
                        MediaController.y().Q(ab7Var);
                        return;
                    } else {
                        MediaController.y().P(ab7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message N5 = gw1.N5(message);
            N5.media = messageMedia;
            N5.attachPath = cq8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) gw1Var).currentAccount;
            ab7 ab7Var2 = new ab7(i8, N5, false, true);
            ab7Var2.m0 = i == -3;
            arrayList.add(ab7Var2);
            if (MediaController.y().H(messageObject)) {
                MediaController.y().l(false, true, false, false);
            }
            MediaController.y().m0(arrayList, ab7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !ab7.M4(document5)) {
            i6 = ((e) gw1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            yg4 yg4Var = new yg4(i6, messageObject, document6, cq8.c(i, messageObject.k));
            if (yg4Var.g) {
                wf4.H(i6).g(document6);
                yg4Var.a();
                yd2Var.Y();
                return;
            }
            if (!yg4Var.f) {
                wf4.H(i6).Z(document6, messageObject, 2, 0);
                yg4Var.a();
                yd2Var.Y();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message N52 = gw1.N5(message2);
            N52.media = messageMedia;
            N52.attachPath = cq8.c(i, message2);
            i7 = ((e) gw1Var).currentAccount;
            pv1 pv1Var = new pv1(i7, N52, false, true);
            if (!ab7.y(messageMedia.document)) {
                try {
                    bm.u2(pv1Var, gw1Var.getParentActivity(), gw1Var.Ga, false);
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    gw1Var.E4(pv1Var);
                    return;
                }
            }
            PhotoViewer.r0().T1(null, gw1Var, gw1Var.Ga);
            PhotoViewer r0 = PhotoViewer.r0();
            if (pv1Var.D != 0) {
                j = gw1Var.l6;
                j2 = gw1Var.d7;
                j3 = gw1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.l1(pv1Var, gw1Var, j, j2, j3, gw1Var.ib);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || ab7.M4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message N53 = gw1.N5(message3);
            N53.media = messageMedia3;
            N53.attachPath = cq8.c(-2, message3);
            i5 = ((e) gw1Var).currentAccount;
            arrayList3.add(new gv1(i5, N53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || ab7.M4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message N54 = gw1.N5(message3);
            N54.media = messageMedia2;
            N54.attachPath = cq8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            N54.message = pollResults2.solution;
            N54.entities = pollResults2.solution_entities;
            i4 = ((e) gw1Var).currentAccount;
            arrayList3.add(new hv1(i4, N54, false, true));
            arrayList2.add(-3);
        }
        j3c.b(tL_messageMediaPoll.poll, gw1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || ab7.M4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message N55 = gw1.N5(message3);
                N55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                N55.message = tL_textWithEntities2.text;
                N55.entities = tL_textWithEntities2.entities;
                N55.attachPath = cq8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) gw1Var).currentAccount;
                arrayList3.add(new iv1(i3, N55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().T1(null, gw1Var, gw1Var.Ga);
        PhotoViewer.r0().n1(arrayList3, i10, gw1Var.a(), 0L, 0L, gw1Var.jb);
    }

    @Override // sd2
    public final void t0(yd2 yd2Var) {
        ab7 messageObject = yd2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = hi6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = hi6.M0(2131746236, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        ab7.d(spannableStringBuilder, false);
        va7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
        gw1 gw1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((sa7) arrayList.get(i)).l & 1) != 0) {
                    ab7 ab7Var = (ab7) currentMessagesGroup.d.get(i);
                    if (ab7Var != messageObject) {
                        int childCount = gw1Var.A0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = gw1Var.A0.getChildAt(i2);
                            if (childAt instanceof yd2) {
                                yd2 yd2Var2 = (yd2) childAt;
                                if (ab7Var.T(yd2Var2.getMessageObject())) {
                                    yd2Var = yd2Var2;
                                }
                            }
                        }
                        messageObject = ab7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        gw1Var.kc(messageObject, spannableStringBuilder, 1);
        yd2Var.O3(1, false, true);
    }

    @Override // sd2
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        ab7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null) {
            int a = hr8.a(messageObject);
            boolean a2 = j4e.a(a, 7);
            gw1 gw1Var = this.a;
            if (a2) {
                m41.b0(gw1Var).Q(R.raw.e_hand_2, 36, hr8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                gw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                yd2Var.Z(true);
                return;
            }
            if (gw1Var.getParentActivity() != null) {
                if (gw1Var.C2 == null) {
                    int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    um5 w4 = gw1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    gw1Var.C2 = w4;
                    w4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<xd2> pollButtons = yd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        xd2 xd2Var = pollButtons.get(i4);
                        float y = ((yd2Var.getY() + xd2Var.b) - bm.M(4.0f)) - gw1Var.R9;
                        gw1Var.F2 = bm.M(13.3f) + xd2Var.a;
                        int k = ds1.k(6.0f, xd2Var.b, i3);
                        gw1Var.G2 = k;
                        if (y > 0.0f) {
                            i2 = gw1Var.F2;
                            i3 = k;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        gw1Var.A0.B0(0, (int) f, null);
                        gw1Var.E2 = yd2Var;
                        return;
                    }
                }
                gw1Var.pc(yd2Var, i, i2, i3);
            }
        }
    }

    @Override // sd2
    public final void t2(yd2 yd2Var) {
        gw1 gw1Var = this.a;
        gw1Var.Za.k(yd2Var, gw1Var, true);
        gw1Var.A0.O0(false);
    }

    @Override // sd2
    public final void u() {
        this.a.Cc();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // sd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u0(yd2 yd2Var, boolean z) {
        ab7 messageObject;
        va7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (ab7) arrayList.get(0);
                if (messageObject != null) {
                    gw1 gw1Var = this.a;
                    boolean z2 = !gw1Var.qd && messageObject.f1() == gw1Var.pd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - gw1Var.rd > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = yd2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // sd2
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
        e(yd2Var, z, true, z2);
    }

    @Override // sd2
    public final void w1(yd2 yd2Var, float f, float f2) {
        ka9 ka9Var;
        la9 la9Var = this.a.za;
        if (la9Var == null || (ka9Var = (ka9) la9Var.a.get(la9.b(yd2Var))) == null) {
            return;
        }
        ha9[] ha9VarArr = ka9Var.x;
        RectF rectF = ka9Var.r;
        if (ka9Var.N) {
            float f3 = (f - rectF.left) + ka9Var.V;
            float f4 = (f2 - rectF.top) + ka9Var.W;
            int b = (((float) (-bm.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : m4f.b((int) Math.floor((f3 - (bm.M(9.0f) - (bm.M(11.0f) / 2.0f))) / bm.M(53.0f)), 0, ha9VarArr.length - 1);
            if (ka9Var.S != b) {
                ka9Var.a.performHapticFeedback(3, 1);
                ka9Var.S = b;
                int i = 0;
                while (i < ha9VarArr.length) {
                    ha9 ha9Var = ha9VarArr[i];
                    boolean z = b == i;
                    if (ha9Var.p != z) {
                        ValueAnimator valueAnimator = ha9Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ha9Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(ha9Var.o, z ? 1.0f : 0.0f);
                        ha9Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        ha9Var.n.addUpdateListener(ha9Var);
                        ha9Var.n.setInterpolator(ja9.a);
                        ha9Var.n.start();
                    }
                    ha9 ha9Var2 = ha9VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (ha9Var2.m != z2) {
                        ValueAnimator valueAnimator2 = ha9Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ha9Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ha9Var2.l, z2 ? 1.0f : 0.0f);
                        ha9Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        ha9Var2.k.addUpdateListener(ha9Var2);
                        ha9Var2.k.setInterpolator(ja9.a);
                        ha9Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // sd2
    public final boolean w2(int i) {
        boolean z;
        fr5 fr5Var;
        fr5 fr5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        gw1 gw1Var = this.a;
        z = ((e) gw1Var).inPreviewMode;
        if (!z || !gw1Var.la) {
            return !b();
        }
        fr5Var = ((e) gw1Var).parentLayout;
        if (fr5Var != null) {
            fr5Var2 = ((e) gw1Var).parentLayout;
            ((ActionBarLayout) fr5Var2).o();
        }
        return true;
    }

    @Override // sd2
    public final String x(long j) {
        TLRPC.Peer peer;
        String C0;
        gw1 gw1Var = this.a;
        if (!rlc.w(gw1Var.f)) {
            TLRPC.Chat chat = gw1Var.e;
            if (chat != null && !bf2.V(chat) && (C0 = gw1Var.getMessagesController().C0(gw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = gw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return hi6.M0(2131743580, null);
            }
        }
        return null;
    }

    @Override // sd2
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        gw1 gw1Var = this.a;
        if (gw1Var.X7()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) frb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) frb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (gw1Var.getParentActivity() != null) {
            if (gw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || frb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        gw1Var.la(null, tL_inlineButtonTypeUrl.url, true, yd2Var, yd2Var.getMessageObject());
                        try {
                            yd2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                vy0 vy0Var = new vy0(1, (yxb) gw1Var.Ga, (Context) gw1Var.getParentActivity(), false);
                vy0Var.G();
                vy0Var.O = str;
                vy0Var.P = false;
                vy0Var.Q = true;
                CharSequence[] charSequenceArr = {hi6.M0(2131751726, null)};
                ii iiVar = new ii((Object) gw1Var, (Object) str, (byte) 3);
                vy0Var.L = charSequenceArr;
                vy0Var.K = iiVar;
                gw1Var.showDialog(vy0Var);
            }
        }
    }

    @Override // sd2
    public final void y0(yd2 yd2Var, int i, int i2) {
        ab7 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        gw1 gw1Var = this.a;
        um5 um5Var = gw1Var.P1;
        if (um5Var != null) {
            um5Var.f(true);
        }
        if (gw1Var.getParentActivity() == null || (messageObject = yd2Var.getMessageObject()) == null || (S0 = messageObject.S0()) == null || S0.country == null) {
            return;
        }
        try {
            str = new Locale("", S0.country).getDisplayCountry(hi6.D0().y);
        } catch (Exception e) {
            bg4.g(e, true);
            str = S0.country;
        }
        um5 um5Var2 = new um5(gw1Var.getParentActivity(), 3);
        um5Var2.q(true);
        um5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        um5Var2.d = -1L;
        um5Var2.U = true;
        um5Var2.e = true;
        um5Var2.r(12.0f);
        gw1Var.P1 = um5Var2;
        um5Var2.r0 = new hk1(this, um5Var2, (byte) 21);
        um5Var2.u(bm.V2(hi6.a0(null, null, 2131750807, str)));
        gw1Var.P1.l(gw1Var.L);
        gw1Var.m1.addView(gw1Var.P1, h3f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        gw1Var.m1.post(new ir1((Object) this, (Object) yd2Var, i2, i, (byte) 2));
    }

    @Override // sd2
    public final void y1(yd2 yd2Var) {
        rp8 rp8Var = this.a.Nd;
        if (rp8Var == null || rp8Var.n != yd2Var) {
            return;
        }
        rp8Var.x.getClass();
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, ab7 ab7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        f7a f7aVar;
        um5 um5Var;
        z02 z02Var;
        boolean z;
        long j2;
        z02 z02Var2;
        if (ab7Var.U4() || ab7Var.h4()) {
            g7a g7aVar = this.a.Ba;
            if (g7aVar == null || g7aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!ab7Var.Q3()) {
                            m41.b0(this.a).w(R.drawable.tooltip_sound, hi6.M0(2131743068, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ba = new g7a(this.a.getParentActivity());
                g7a g7aVar2 = this.a.Ba;
                nn1 Bb = !ab7Var.Q3() ? this.a.Bb(ab7Var, true) : null;
                bh2 Ab = !ab7Var.Q3() ? this.a.Ab(ab7Var) : null;
                Activity activity = g7aVar2.a;
                e7a e7aVar = g7aVar2.c;
                g7aVar2.Y = Bb;
                g7aVar2.Z = Ab;
                f7a f7aVar2 = g7aVar2.O;
                if (f7aVar2 != null) {
                    e7aVar.removeView(f7aVar2);
                    g7aVar2.O = null;
                }
                g7aVar2.P = yd2Var;
                ab7 messageObject = yd2Var.getMessageObject();
                g7aVar2.N = messageObject;
                g7aVar2.T = messageObject != null && messageObject.i4();
                yd2 yd2Var2 = g7aVar2.P;
                g7aVar2.M = yd2Var2 != null ? yd2Var2.getResourcesProvider() : null;
                if (g7aVar2.P != null) {
                    g7aVar2.U = 0.0f;
                    g7aVar2.V = yd2Var.h;
                    if (yd2Var.getParent() instanceof View) {
                        View view = (View) yd2Var.getParent();
                        g7aVar2.U = view.getY() + g7aVar2.U;
                        g7aVar2.V = view.getY() + g7aVar2.V;
                    }
                    int width = g7aVar2.P.getWidth();
                    int height = g7aVar2.P.getHeight();
                    if (g7aVar2.T) {
                        height = Math.min(bm.M(360.0f), Math.min(width, bm.q.y));
                    }
                    g7aVar2.L = height - g7aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / bm.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = e7aVar;
                    f7a f7aVar3 = new f7a(g7aVar2, g7aVar2.getContext(), dlc.t0, g7aVar2.P.getResourcesProvider(), width, i2);
                    g7aVar2.O = f7aVar3;
                    g7aVar2.P.t0(f7aVar3);
                    g7aVar2.O.s0(g7aVar2.P);
                    g7aVar2.O.setDelegate(new utf((byte) 25));
                    f7a f7aVar4 = g7aVar2.O;
                    ab7 ab7Var2 = g7aVar2.N;
                    va7 currentMessagesGroup = g7aVar2.P.getCurrentMessagesGroup();
                    yd2 yd2Var3 = g7aVar2.P;
                    f7aVar4.B3(ab7Var2, currentMessagesGroup, yd2Var3.F, yd2Var3.E, false, false);
                    if (!g7aVar2.T) {
                        x50 x50Var = new x50();
                        g7aVar2.W = x50Var;
                        f7a f7aVar5 = g7aVar2.O;
                        x50Var.i = f7aVar5;
                        f7aVar5.Qc = x50Var;
                        if (f7aVar5.getSeekBarWaveform() != null) {
                            v7a seekBarWaveform = g7aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = g7aVar2.s;
                            yd2 yd2Var4 = seekBarWaveform.n;
                            if (yd2Var4 != null) {
                                yd2Var4.invalidate();
                            }
                        }
                    }
                    g7aVar2.I = false;
                    viewGroup.addView(g7aVar2.O, new FrameLayout.LayoutParams(g7aVar2.P.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = e7aVar;
                    i = 360;
                }
                TextureView textureView = g7aVar2.Q;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    g7aVar2.Q = null;
                }
                if (g7aVar2.T) {
                    g7aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    g7aVar2.Q = textureView2;
                    viewGroup.addView(textureView2, 0, h3f.c(i, i));
                }
                tpc tpcVar = MediaController.y().j0;
                if (tpcVar != null) {
                    tpcVar.f0();
                }
                tpc tpcVar2 = g7aVar2.x;
                if (tpcVar2 != null) {
                    tpcVar2.f0();
                    g7aVar2.x.l0();
                    g7aVar2.x = null;
                }
                yd2 yd2Var5 = g7aVar2.P;
                if (yd2Var5 != null && yd2Var5.getMessageObject() != null) {
                    wf4.H(g7aVar2.P.getMessageObject().K1);
                    File K = wf4.K(g7aVar2.P.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        wf4.H(g7aVar2.P.getMessageObject().K1);
                        K = wf4.O(g7aVar2.P.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && g7aVar2.P.getMessageObject().k.attachPath != null) {
                        K = new File(g7aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        tpc tpcVar3 = new tpc();
                        g7aVar2.x = tpcVar3;
                        tpcVar3.K = new iv8(g7aVar2, (byte) 12);
                        if (g7aVar2.W != null) {
                            tpcVar3.L = new kx8((Object) g7aVar2, (byte) 14);
                        }
                        if (g7aVar2.T) {
                            tpcVar3.z0(g7aVar2.Q);
                        }
                        g7aVar2.x.i0(Uri.fromFile(K), "other");
                        g7aVar2.x.g0();
                        cw3 cw3Var = g7aVar2.F;
                        if (cw3Var != null) {
                            cw3Var.s = g7aVar2.x;
                            cw3Var.a();
                        }
                    }
                    gw1 gw1Var = this.a;
                    gw1Var.showDialog(gw1Var.Ba);
                    return false;
                }
                um5 um5Var2 = g7aVar2.y;
                if (um5Var2 != null) {
                    viewGroup.removeView(um5Var2);
                    g7aVar2.y = null;
                }
                ab7 ab7Var3 = g7aVar2.N;
                boolean z2 = ab7Var3 != null && ab7Var3.Q3();
                ab7 ab7Var4 = g7aVar2.N;
                if (ab7Var4 != null && ab7.B0(ab7Var4.k) != dlc.h(g7aVar2.N.K1).e()) {
                    um5 um5Var3 = new um5(activity, 3);
                    g7aVar2.y = um5Var3;
                    um5Var3.q(true);
                    if (z2) {
                        long B0 = ab7.B0(g7aVar2.N.k);
                        ab7 ab7Var5 = g7aVar2.N;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User X1 = lj7.s1(ab7Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = rlc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = lj7.s1(ab7Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        g7aVar2.y.u(bm.V2(hi6.a0(null, null, g7aVar2.T ? 2131743148 : 2131743069, str)));
                    } else {
                        g7aVar2.y.u(bm.V2(hi6.M0(g7aVar2.T ? 2131743149 : 2131743070, null)));
                    }
                    g7aVar2.y.r(12.0f);
                    g7aVar2.y.setPadding(bm.M((z2 || g7aVar2.P.F) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = g7aVar2.T;
                    um5 um5Var4 = g7aVar2.y;
                    if (z3) {
                        um5Var4.p(0.5f, 0.0f);
                        um5Var = g7aVar2.y;
                        um5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        um5Var4.p(0.0f, bm.M(34.0f));
                        um5Var = g7aVar2.y;
                        um5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    um5Var.v(14.0f);
                    um5 um5Var5 = g7aVar2.y;
                    um5Var5.h = um5.a(um5Var5.getText(), g7aVar2.y.getTextPaint());
                    boolean z4 = g7aVar2.T;
                    um5 um5Var6 = g7aVar2.y;
                    yd2 yd2Var6 = g7aVar2.P;
                    if (z4) {
                        viewGroup.addView(um5Var6, h3f.d((int) ((yd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((g7aVar2.P.getHeight() + g7aVar2.L) / bm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(um5Var6, h3f.d((int) ((yd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, ((((g7aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + g7aVar2.P.getBoundsLeft()) / bm.p) + 1.0f, ((-75.0f) - ((g7aVar2.P.getHeight() / bm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    g7aVar2.y.w();
                }
                TextView textView = g7aVar2.E;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    g7aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                g7aVar2.E = textView2;
                textView2.setTextColor(-1);
                g7aVar2.E.setTypeface(bm.o());
                boolean o = cyb.I.o();
                TextView textView3 = g7aVar2.E;
                if (o) {
                    textView3.setBackground(cyb.g0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(cyb.g0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                g7aVar2.E.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(6.0f));
                r9f.a(g7aVar2.E);
                g7aVar2.E.setText(hi6.M0(z2 ? 2131743074 : 2131743071, null));
                g7aVar2.E.setOnClickListener(new c7a(g7aVar2, (byte) 1));
                viewGroup.addView(g7aVar2.E, h3f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (f7aVar = g7aVar2.O) != null && f7aVar.getMessageObject() != null && g7aVar2.O.getMessageObject().k != null) {
                    g7aVar2.O.getMessageObject().k.media_unread = false;
                    g7aVar2.O.invalidate();
                }
                gw1 gw1Var2 = this.a;
                gw1Var2.showDialog(gw1Var2.Ba);
                return false;
            }
        } else {
            if (ab7.T4(ab7Var.k) || ab7Var.i4()) {
                if (yd2Var.H2()) {
                    float voiceHeaderTop = yd2Var.getVoiceHeaderTop() + yd2Var.getY();
                    gw1 gw1Var3 = this.a;
                    if (voiceHeaderTop >= gw1Var3.R9) {
                        gw1Var3.Z9 = ab7Var.f1();
                        this.a.aa = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.y().Q(ab7Var);
                if (!Q) {
                    this.a.Z9 = 0;
                }
                MediaController.y().q0(Q ? this.a.i6(ab7Var, false) : null, false);
                if (Q && (z02Var = this.a.c4) != null) {
                    z02Var.a(ab7Var, "open_media", de4.f(ab7Var), null, true);
                }
                return Q;
            }
            if (ab7Var.K3()) {
                MediaController y = MediaController.y();
                ArrayList G = this.a.D0.G();
                gw1 gw1Var4 = this.a;
                long j3 = gw1Var4.d7;
                boolean z5 = !gw1Var4.D0.O;
                if (gw1Var4.x4) {
                    long c = gw1Var4.c();
                    z = z5;
                    j2 = c;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean m0 = y.m0(G, ab7Var, j3, z, null, j2);
                if (m0 && (z02Var2 = this.a.c4) != null) {
                    z02Var2.a(ab7Var, "open_media", de4.f(ab7Var), null, true);
                }
                return m0;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sd2
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        hd0 hd0Var;
        int i6;
        int i7;
        at1 at1Var;
        zs1 zs1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(bf2.K(chat, false));
        gw1 gw1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || gw1Var.e == null || ((at1Var = gw1Var.d1) != null && at1Var.getVisibility() == 0) || ((zs1Var = gw1Var.T) != null && zs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = gw1Var.e;
        int i9 = (chat2 == null || !(gw1Var.s4 == 0 || gw1Var.x4) || (bf2.T(chat2) && !gw1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = gw1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || gw1Var.g8()) ? 1 : 0;
        nd0[] nd0VarArr = new nd0[i10 + 1 + i8 + i9];
        nd0VarArr[0] = nd0.d;
        if (i10 != 0) {
            nd0VarArr[1] = chat.broadcast ? nd0.e : nd0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            nd0VarArr[i] = nd0.n;
            i++;
        }
        if (i9 != 0) {
            nd0VarArr[i] = nd0.r;
        }
        TLRPC.ChatFull N0 = gw1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            hd0Var = hd0.a(chat, N0, nd0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) gw1Var).classGuid;
            st5 m = st5.m(dlc.t0, 0, chat);
            st5 m2 = st5.m(dlc.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            hd0Var = new hd0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, nd0VarArr, new gd0(i2, rv7.V, chat));
        }
        if (vl4.k(hd0Var)) {
            vl4.t().J((ViewGroup) gw1Var.fragmentView, gw1Var.Ga, hd0Var, new cf((Object) this, (Object) chat, (Object) yd2Var, (byte) 16));
            return true;
        }
        s06 K = s06.K(gw1Var, yd2Var);
        K.b(R.drawable.msg_openprofile, hi6.M0(2131747428, str), new cv1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747453;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747441;
        }
        K.l(i6, hi6.M0(i7, str), new ip1(this, yd2Var, chat, (byte) 5), i3);
        K.l(R.drawable.msg_mention, hi6.M0(2131748327, str), new cv1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, hi6.M0(2131753744, str), new cv1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // sd2
    public final boolean z1() {
        gw1 gw1Var = this.a;
        return gw1Var.m1.getMeasuredWidth() > gw1Var.m1.getMeasuredHeight();
    }

    @Override // sd2
    public final void z2() {
        gw1 gw1Var = this.a;
        if (!gw1Var.getUserConfig().p()) {
            m41.b0(gw1Var).Q(R.raw.star_premium_2, 36, bm.Q2(hi6.H(',', "UnlockSimilarChannelsPremium", gw1Var.getMessagesController().n4.a2.f()), -1, 0, new zu1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", gw1Var.l6);
        bundle.putInt("start_from", 10);
        gw1Var.presentFragment(new ws6(bundle, gw1Var.p1.getSharedMediaPreloader()));
    }
}
