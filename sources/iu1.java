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
import java.util.Collections;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iu1 implements ac2 {
    public final /* synthetic */ wu1 a;

    public iu1(wu1 wu1Var) {
        this.a = wu1Var;
    }

    @Override // ac2
    public final void A(hc2 hc2Var) {
        z77 messageObject;
        if (hc2Var == null || (messageObject = hc2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int j1 = messageObject.j1();
        wu1 wu1Var = this.a;
        if (wu1Var.Gc == j1 && wu1Var.Hc == 7) {
            return;
        }
        h4c n1 = wu1Var.getMessagesController().n1(z77.E0(messageObject.k));
        sbe sbeVar = new sbe();
        sbeVar.peer = n1;
        sbeVar.id = j1;
        t11 t11Var = wu1Var.Kc;
        if (t11Var != null) {
            t11Var.a(true);
            wu1Var.Kc = null;
        }
        int[] iArr = new int[1];
        uq1 uq1Var = new uq1(wu1Var, j1, hc2Var, (byte) 2);
        uq1Var.b = new xi1(wu1Var, iArr, (byte) 15);
        wu1Var.Kc = uq1Var;
        uq1Var.d();
        iArr[0] = wu1Var.getConnectionsManager().sendRequestTyped(sbeVar, new mc((byte) 0), new bn1(wu1Var, uq1Var, iArr, hc2Var, messageObject, (byte) 2));
    }

    @Override // ac2
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
        fac facVar;
        int i;
        int i2;
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject == null || (facVar = messageObject.k) == null) {
            return;
        }
        byte b = wr0Var.a;
        byte b2 = 1;
        wu1 wu1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    wu1Var.f6(hc2Var, true, false, hc2Var.getLastTouchX(), hc2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        wu1Var.k2.k(messageObject.g2(), true);
                        return;
                    }
                    return;
                }
            }
            if (facVar.suggested_post != null) {
                i = ((e) wu1Var).currentAccount;
                boolean A = gd2.A(i, wu1Var.e, 24);
                if (A) {
                    i2 = ((e) wu1Var).currentAccount;
                    gd2.A(i2, wu1Var.e, 5);
                }
                gi giVar = new gi((Object) this, (Object) facVar, A, (Object) messageObject, (byte) 6);
                b1d b1dVar = facVar.suggested_post;
                wu1Var.z5(giVar, wk.m(b1dVar != null ? b1dVar.price : null), !A);
                return;
            }
            return;
        }
        long n = nth.n(facVar.from_id);
        x0 x0Var = new x0(this, facVar, (byte) 29);
        Pattern pattern = sk.a;
        Activity parentActivity = wu1Var.getParentActivity();
        byte b3 = 0;
        gf gfVar = new gf(0, null, parentActivity);
        String M0 = rf6.M0(2131743800, null);
        bf bfVar = gfVar.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.a0(null, null, 2131743799, gg7.w1(zhf.w0).E1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        bwe.X(editText, ave.A6, null);
        editText.setHint(rf6.M0(2131743798, null));
        bwe.D(editText, ave.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(ave.R(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new lk(parentActivity)});
        editText.setPadding(rf6.a0 ? pm.M(24.0f) : 0, pm.M(8.0f), rf6.a0 ? 0 : pm.M(24.0f), pm.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        gfVar.n(frameLayout);
        gfVar.j(rf6.M0(2131751527, null), new n(x0Var, editText, b2));
        gfVar.g(rf6.M0(2131752532, null), null);
        bfVar.R = new ng(editText, b3);
        frameLayout.addView(editText, g2i.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        pm.i3(new b1(editText, (byte) 15), 100L);
        wu1Var.showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
        }
    }

    @Override // ac2
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
        if (hc2Var == null || document == null) {
            return;
        }
        wu1 wu1Var = this.a;
        if (wu1Var.getParentLayout() == null || !U1(hc2Var)) {
            return;
        }
        boolean X3 = z77.X3(document);
        hc2Var.setScrimBlockBounds(rectF);
        wx5 K = wx5.K(wu1Var, hc2Var);
        K.b(R.drawable.msg_download, rf6.M0(X3 ? 2131745440 : 2131745460, null), new qo1((Object) this, (Object) hc2Var, (Object) document, (byte) 4), false);
        K.p = new yt1(hc2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // ac2
    public final boolean B0(long j) {
        lqb P0;
        wu1 wu1Var = this.a;
        iqb iqbVar = wu1Var.e;
        if (iqbVar == null || gd2.V(iqbVar)) {
            return false;
        }
        gg7 messagesController = wu1Var.getMessagesController();
        long j2 = wu1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        iqb O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        bm6 bm6Var = (bm6) messagesController.v1.f(j2);
        if (bm6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                ksb ksbVar = P0.participants.participants.get(i);
                if (ksbVar.user_id == j) {
                    return ksbVar instanceof osb;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) bm6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // ac2
    public final void D(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.w6(true);
        wu1 wu1Var = this.a;
        wu1Var.getMessagesStorage().e2(z77.E0(messageObject.k), messageObject.k);
        wu1Var.getMessagesController().o4.j(messageObject, true, false);
        e(hc2Var, true, false, true);
    }

    @Override // ac2
    public final void E0(hc2 hc2Var, boolean z) {
        e(hc2Var, z, true, false);
    }

    @Override // ac2
    public final void E1() {
        wue wueVar;
        wu1 wu1Var = this.a;
        if (wu1Var.q1 == null || wu1Var.getParentActivity() == null) {
            return;
        }
        Context context = wu1Var.q1.getContext();
        wueVar = ((e) wu1Var).resourceProvider;
        lh5.V0(context, wu1Var, wueVar, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // ac2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(hc2 hc2Var) {
        z77 messageObject;
        fhc fhcVar;
        int i;
        long j;
        u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (z77) arrayList.get(0);
                z77 z77Var = messageObject;
                fhcVar = z77Var.k.replies;
                if (fhcVar == null) {
                    i = fhcVar.read_max_id;
                    j = fhcVar.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                wu1 wu1Var = this.a;
                wu1Var.Aa(wu1Var.e.id, z77Var, z77Var.j1(), j2, i2, 0, null);
            }
        }
        messageObject = hc2Var.getMessageObject();
        z77 z77Var2 = messageObject;
        fhcVar = z77Var2.k.replies;
        if (fhcVar == null) {
        }
        int i22 = i;
        long j22 = j;
        wu1 wu1Var2 = this.a;
        wu1Var2.Aa(wu1Var2.e.id, z77Var2, z77Var2.j1(), j22, i22, 0, null);
    }

    @Override // ac2
    public final boolean F1(pn pnVar) {
        q6c o1;
        int i;
        wu1 wu1Var = this.a;
        if (!wu1Var.getMessagesController().R3() && pnVar != null && !pnVar.standard) {
            long documentId = pnVar.getDocumentId();
            TLRPC.Document document = pnVar.document;
            if (document == null) {
                i = ((e) wu1Var).currentAccount;
                document = en.e(i, documentId);
            }
            if (document != null && (o1 = z77.o1(document)) != null) {
                cw6.e0(zhf.w0).o0(o1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(o1);
                l04 l04Var = new l04(wu1Var, wu1Var.getParentActivity(), wu1Var.Na, arrayList);
                e04 e04Var = l04Var.o1;
                e04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(e04Var);
                e04Var.r = imageReceiver;
                if (e04Var.d) {
                    imageReceiver.H();
                }
                e04Var.s = true;
                e04Var.w.f(true, 1.0f);
                e04Var.r.X(tq5.c(document), "140_140", tq5.d(le4.y(document.thumbs, 90, false, null, false), document), "140_140", lr3.d(document.thumbs, ave.g6, 0.2f, true), 0L, null, null, 0);
                e04Var.r.k0(7);
                ImageReceiver imageReceiver2 = e04Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = e04Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.n0(e04Var);
                boolean g8 = wu1Var.g8();
                l04Var.j0 = g8;
                l04Var.h = g8;
                wu1Var.showDialog(l04Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (nth.n(r5) != r8.q6) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    @Override // ac2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
        Integer num;
        String str;
        ihc ihcVar;
        String str2;
        byte[] bArr;
        ihc ihcVar2;
        byte[] bArr2;
        fac facVar;
        String str3;
        long j;
        boolean z2;
        iqb O0;
        fac facVar2;
        ihc ihcVar3;
        ihc ihcVar4;
        iqb O02;
        ihc ihcVar5;
        z77 z77Var;
        ihc ihcVar6;
        ihc ihcVar7;
        fac facVar3;
        e0d e0dVar;
        a aVar;
        boolean c = c();
        wu1 wu1Var = this.a;
        if (!c && !z) {
            aVar = ((e) wu1Var).actionBar;
            if ((aVar.D() || wu1Var.m8()) && !wu1Var.D9.y(hc2Var.getMessageObject())) {
                wu1Var.cb(hc2Var, f, f2, !hc2Var.Q2(f));
                return;
            }
            return;
        }
        if (iif.B(wu1Var.f)) {
            Z0(hc2Var);
            return;
        }
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.s4() && (e0dVar = (facVar3 = messageObject.k).replyStory) != null) {
                if (e0dVar instanceof g0d) {
                    os2.v(null, 2131744020, j41.b0(wu1Var), R.raw.story_bomb1, 36);
                    return;
                }
                e0dVar.dialogId = nth.n(facVar3.reply_to.peer);
                e0dVar.messageId = messageObject.j1();
                e0dVar.messageType = 3;
                h9b.b(e0dVar, wu1Var.f);
                wu1Var.getOrCreateStoryViewer().J(wu1Var.getParentActivity(), e0dVar, b9b.a(wu1Var.E0));
                return;
            }
            fac facVar4 = messageObject.k;
            if (facVar4 == null || (ihcVar7 = facVar4.reply_to) == null || (ihcVar7.flags & 2048) == 0) {
                if (facVar4 != null && (ihcVar2 = facVar4.reply_to) != null && (bArr2 = ihcVar2.poll_option) != null) {
                    num = null;
                    str2 = null;
                    bArr = bArr2;
                } else if (facVar4 == null || (ihcVar = facVar4.reply_to) == null || !ihcVar.quote) {
                    num = null;
                    str = null;
                } else {
                    String str4 = ihcVar.quote_text;
                    r9 = (ihcVar.flags & 1024) != 0 ? ihcVar.quote_offset : -1;
                    num = null;
                    str2 = str4;
                    bArr = 0;
                }
                long j2 = wu1Var.q6;
                facVar = messageObject.k;
                if (facVar == null && (ihcVar6 = facVar.reply_to) != null) {
                    bnc bncVar = ihcVar6.reply_to_peer_id;
                    if (bncVar == null) {
                        str3 = str2;
                        jfc jfcVar = ihcVar6.reply_from;
                        if (jfcVar != null) {
                            bnc bncVar2 = jfcVar.from_id;
                            if (bncVar2 != null) {
                                if (!(bncVar2 instanceof wnc)) {
                                    j2 = nth.n(bncVar2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                bnc bncVar3 = jfcVar.saved_from_peer;
                                if (bncVar3 != null) {
                                    j2 = nth.n(bncVar3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(bncVar instanceof wnc)) {
                            long n = nth.n(bncVar);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            O0 = j >= 0 ? wu1Var.getMessagesController().O0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == wu1Var.q6 || O0 == null || gd2.t0(O0) || (!O0.left && !O0.kicked)) {
                                    if (((j == wu1Var.q6 && (!gd2.c0(wu1Var.e) || !z3)) || j == Long.MAX_VALUE) && (wu1Var.k4 != 3 || ((z77Var = messageObject.C) != null && z77Var.X1() == wu1Var.b()))) {
                                        int i2 = wu1Var.k4;
                                        if (i2 == 2 || i2 == 1) {
                                            wu1Var.w9.I(i);
                                            wu1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            wu1Var.q8 = bArr;
                                        } else if (num != null) {
                                            wu1Var.p8 = num;
                                        } else {
                                            fac facVar5 = messageObject.k;
                                            if (facVar5 != null && (ihcVar5 = facVar5.reply_to) != null && ihcVar5.quote) {
                                                wu1Var.m8 = true;
                                                wu1Var.o8 = ihcVar5.quote_text;
                                                wu1Var.r8 = r9;
                                                wu1Var.l8 = true;
                                            }
                                        }
                                        ua7 ua7Var = new ua7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!wu1Var.H0.R) {
                                            ua7Var.run();
                                            return;
                                        }
                                        wu1Var.K3 = false;
                                        wu1Var.Xb(false, true, false);
                                        wu1Var.Id(wu1Var.getMediaDataController().f0(), wu1Var.getMediaDataController().i1, wu1Var.getMediaDataController().l0());
                                        pm.i3(ua7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.N1 != null) {
                                        t11 t11Var = wu1Var.Kc;
                                        if (t11Var != null) {
                                            t11Var.a(false);
                                            wu1Var.Kc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        final fv fvVar = new fv(this, messageObject, hc2Var, (byte) 1);
                                        wu1Var.Kc = fvVar;
                                        int j1 = messageObject.j1();
                                        ArrayList arrayList = launchActivity.h0;
                                        if (j < 0 && (O02 = gg7.w1(launchActivity.S).O0(Long.valueOf(-j))) != null && gd2.c0(O02)) {
                                            fvVar.d();
                                            final byte b = 0;
                                            launchActivity.m0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: h46
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b2 = b;
                                                    fv fvVar2 = fvVar;
                                                    switch (b2) {
                                                        case 0:
                                                            String str5 = LaunchActivity.I1;
                                                            fvVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.I1;
                                                            fvVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, j1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        fvVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            iqb O03 = gg7.w1(launchActivity.S).O0(Long.valueOf(j3));
                                            if (O03 != null && O03.forum) {
                                                final byte b2 = 1;
                                                launchActivity.m0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: h46
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b22 = b2;
                                                        fv fvVar2 = fvVar;
                                                        switch (b22) {
                                                            case 0:
                                                                String str52 = LaunchActivity.I1;
                                                                fvVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.I1;
                                                                fvVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, j1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) c50.g(1, arrayList) : null;
                                        if (eVar == null || gg7.w1(launchActivity.S).C(bundle, eVar, null, null)) {
                                            pm.h3(new c46(launchActivity, bundle, bArr3, i, num2, str5, i3, j, fvVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            facVar2 = messageObject.k;
                            if (facVar2 != null || (ihcVar4 = facVar2.reply_to) == null || TextUtils.isEmpty(ihcVar4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.f6()) {
                                fac facVar6 = messageObject.k;
                                j41.b0(wu1Var).Q(R.raw.error, 36, rf6.M0((facVar6 == null && (ihcVar3 = facVar6.reply_to) != null && ihcVar3.quote) ? (O0 == null || !O0.megagroup) ? gd2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !gd2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                wu1Var.td(messageObject, true);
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
                    facVar2 = messageObject.k;
                    if (facVar2 != null) {
                    }
                    fac facVar62 = messageObject.k;
                    j41.b0(wu1Var).Q(R.raw.error, 36, rf6.M0((facVar62 == null && (ihcVar3 = facVar62.reply_to) != null && ihcVar3.quote) ? (O0 == null || !O0.megagroup) ? gd2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !gd2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
                }
                str3 = str2;
                j = j2;
                z2 = false;
                if (j >= 0) {
                }
                if (j != Long.MAX_VALUE) {
                }
                facVar2 = messageObject.k;
                if (facVar2 != null) {
                }
                fac facVar622 = messageObject.k;
                j41.b0(wu1Var).Q(R.raw.error, 36, rf6.M0((facVar622 == null && (ihcVar3 = facVar622.reply_to) != null && ihcVar3.quote) ? (O0 == null || !O0.megagroup) ? gd2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !gd2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
            }
            num = Integer.valueOf(ihcVar7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = wu1Var.q6;
            facVar = messageObject.k;
            if (facVar == null) {
            }
            str3 = str2;
            j = j22;
            z2 = false;
            if (j >= 0) {
            }
            if (j != Long.MAX_VALUE) {
            }
            facVar2 = messageObject.k;
            if (facVar2 != null) {
            }
            fac facVar6222 = messageObject.k;
            j41.b0(wu1Var).Q(R.raw.error, 36, rf6.M0((facVar6222 == null && (ihcVar3 = facVar6222.reply_to) != null && ihcVar3.quote) ? (O0 == null || !O0.megagroup) ? gd2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !gd2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
        }
    }

    @Override // ac2
    public final boolean H() {
        SparseArray[] sparseArrayArr = this.a.t6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // ac2
    public final boolean H1(hc2 hc2Var, final s8d s8dVar) {
        char c;
        int i;
        ud0 b;
        int i2;
        as1 as1Var;
        xq1 xq1Var;
        final byte b2 = 0;
        if (!f()) {
            return false;
        }
        wu1 wu1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (wu1Var.e == null || ((as1Var = wu1Var.h1) != null && as1Var.getVisibility() == 0) || ((xq1Var = wu1Var.X) != null && xq1Var.getVisibility() == 0)) ? 0 : 1;
        iqb iqbVar = wu1Var.e;
        ?? r4 = (iqbVar == null || !(wu1Var.w4 == 0 || wu1Var.B4) || (gd2.T(iqbVar) && !wu1Var.e.megagroup)) ? 0 : 1;
        zd0[] zd0VarArr = new zd0[r2 + 2 + r4];
        zd0VarArr[0] = zd0.d;
        zd0VarArr[1] = zd0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            zd0VarArr[2] = zd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            zd0VarArr[c] = zd0.r;
        }
        t8d c2 = wu1Var.getMessagesController().c2(s8dVar.id);
        if (c2 != null) {
            b = ud0.c(s8dVar, c2, zd0VarArr);
            if (!gk4.j(b)) {
                i2 = ((e) wu1Var).classGuid;
                b = ud0.b(s8dVar, i2, zd0VarArr);
            }
        } else {
            i = ((e) wu1Var).classGuid;
            b = ud0.b(s8dVar, i, zd0VarArr);
        }
        if (gk4.j(b)) {
            gk4.u().X((ViewGroup) wu1Var.fragmentView, wu1Var.Na, b, new cg((Object) this, (Object) hc2Var, (Object) s8dVar, (byte) 15));
            return true;
        }
        wx5 K = wx5.K(wu1Var, hc2Var);
        K.b(R.drawable.msg_openprofile, rf6.M0(2131747318, null), new Runnable(this) { // from class: zt1
            public final /* synthetic */ iu1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                s8d s8dVar2 = s8dVar;
                iu1 iu1Var = this.b;
                switch (b5) {
                    case 0:
                        iu1Var.k(s8dVar2, false);
                        break;
                    case 1:
                        iu1Var.b(s8dVar2);
                        break;
                    default:
                        iu1Var.a.Na(s8dVar2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, rf6.M0(2131745124, null), new qo1((Object) this, (Object) hc2Var, (Object) s8dVar, (byte) 5), false);
        K.l(R.drawable.msg_mention, rf6.M0(2131748215, null), new Runnable(this) { // from class: zt1
            public final /* synthetic */ iu1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                s8d s8dVar2 = s8dVar;
                iu1 iu1Var = this.b;
                switch (b5) {
                    case 0:
                        iu1Var.k(s8dVar2, false);
                        break;
                    case 1:
                        iu1Var.b(s8dVar2);
                        break;
                    default:
                        iu1Var.a.Na(s8dVar2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, rf6.M0(2131753712, null), new Runnable(this) { // from class: zt1
            public final /* synthetic */ iu1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                s8d s8dVar2 = s8dVar;
                iu1 iu1Var = this.b;
                switch (b5) {
                    case 0:
                        iu1Var.k(s8dVar2, false);
                        break;
                    case 1:
                        iu1Var.b(s8dVar2);
                        break;
                    default:
                        iu1Var.a.Na(s8dVar2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -pm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // ac2
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
        fo5 fo5Var;
        int i;
        int i2;
        fo5 fo5Var2;
        wu1 wu1Var = this.a;
        if (wu1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        fo5Var = ((e) wu1Var).parentLayout;
        if (fo5Var != null) {
            fo5Var2 = ((e) wu1Var).parentLayout;
            if (((ActionBarLayout) fo5Var2).w()) {
                return;
            }
        }
        Bundle bundle = new Bundle();
        boolean z2 = tLObject instanceof iqb;
        if (z2) {
            bundle.putLong("chat_id", ((iqb) tLObject).id);
        } else if (!(tLObject instanceof s8d)) {
            return;
        } else {
            bundle.putLong("user_id", ((s8d) tLObject).id);
        }
        if (!z || !z2) {
            if (gd2.V(z2 ? (iqb) tLObject : null)) {
                iqb iqbVar = (iqb) tLObject;
                i = ((e) wu1Var).currentAccount;
                long j = -iqbVar.id;
                long j2 = iqbVar.min ? 0L : iqbVar.access_hash;
                i2 = ((e) wu1Var).currentAccount;
                vc4 vc4Var = new vc4(j, j2, 0, "open_channel", null, "channel_rec", null, sc4.g(i2), Utilities.b.nextLong());
                String i3 = sc4.i(i);
                if (i3 != null) {
                    sc4.e.postRunnable(new oc4(i3, vc4Var, (byte) 0));
                }
            }
            wu1Var.presentFragment(new wu1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, wu1Var.getResourceProvider(), wu1Var.getParentActivity());
        bwe.h(ave.A8, wu1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(wu1Var.getParentActivity(), false, false);
        c8Var.k(rf6.M0(2131747343, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(ws7.p2);
        c8Var.setOnClickListener(new d81(this, (byte) 11));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(wu1Var.getParentActivity(), false, false);
        c8Var2.k(rf6.M0(2131746193, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(ws7.p2);
        c8Var2.setOnClickListener(new b0(this, (iqb) tLObject, hc2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        wu1 wu1Var2 = new wu1(bundle);
        wu1Var2.sa = true;
        wu1Var.presentFragmentAsPreviewWithMenu(wu1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        wu1Var.w5();
    }

    @Override // ac2
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
        tz1 tz1Var;
        wu1 wu1Var = this.a;
        if (!z && (tz1Var = wu1Var.g4) != null) {
            tz1Var.b(hc2Var.getMessageObject(), characterStyle instanceof hff ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof tq4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        wu1Var.t6(characterStyle, z, hc2Var.getMessageObject(), hc2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [ksb] */
    /* JADX WARN: Type inference failed for: r8v0, types: [iu1] */
    @Override // ac2
    public final void J1(hc2 hc2Var) {
        iqb iqbVar;
        ksb ksbVar;
        lqb P0;
        s8d currentUser = hc2Var.getCurrentUser();
        wu1 wu1Var = this.a;
        if (!pm.G1(wu1Var.getParentActivity()) || (iqbVar = wu1Var.e) == null || currentUser == null || gd2.V(iqbVar)) {
            return;
        }
        gg7 messagesController = wu1Var.getMessagesController();
        long j = wu1Var.e.id;
        long j2 = currentUser.id;
        bm6 bm6Var = (bm6) messagesController.v1.f(j);
        if (bm6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                ksbVar = P0.participants.participants.get(i);
                if (ksbVar.user_id == j2) {
                    break;
                }
            }
        }
        ksbVar = (TLObject) bm6Var.f(j2);
        d(hc2Var, ksbVar);
    }

    @Override // ac2
    public final boolean K() {
        wu1 wu1Var = this.a;
        return iif.B(wu1Var.f) || iif.D(wu1Var.f);
    }

    @Override // ac2
    public final void K1(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        wu1 wu1Var = this.a;
        wu1Var.A5 = messageObject;
        wu1Var.L7();
    }

    @Override // ac2
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        wu1 wu1Var = this.a;
        if (wu1Var.l8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (wu1Var.getParentActivity() != null) {
            if (wu1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                xr1 xr1Var = wu1Var.e0;
                z77 messageObject = hc2Var.getMessageObject();
                z77 messageObject2 = hc2Var.getMessageObject();
                tq1 tq1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                t11 t11Var = wu1Var.Kc;
                if (t11Var != null) {
                    t11Var.a(true);
                    wu1Var.Kc = null;
                }
                if (str == null || hc2Var.getMessageObject() == null) {
                    wu1Var.Kc = null;
                } else {
                    tq1Var = new tq1(wu1Var, hc2Var.getMessageObject().j1(), str, hc2Var, (byte) 1);
                    wu1Var.Kc = tq1Var;
                }
                xr1Var.v0(keyboardButtonProto, messageObject, messageObject2, tq1Var);
            }
        }
    }

    @Override // ac2
    public final mj8 L1() {
        return this.a.fb;
    }

    @Override // ac2
    public final int M() {
        return this.a.k4;
    }

    @Override // ac2
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
        ArrayList arrayList;
        int i2;
        TLRPC.Document document;
        int i3;
        apc apcVar;
        mfc mfcVar2;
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
        wue wueVar;
        wue wueVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        z77 messageObject = hc2Var.getMessageObject();
        mfc r1 = z77.r1(messageObject);
        if (mfcVar == null || messageObject == null || !(r1 instanceof hgc)) {
            return;
        }
        hgc hgcVar = (hgc) r1;
        tcd tcdVar = mfcVar.webpage;
        if (tcdVar != null) {
            s1(hc2Var, tcdVar, tcdVar.url, mfcVar.safe);
            return;
        }
        lyb lybVar = mfcVar.geo;
        int i9 = -1;
        boolean z = false;
        wu1 wu1Var = this.a;
        if (lybVar != null) {
            if (pm.L1(wu1Var)) {
                gu1 gu1Var = new gu1(3);
                wueVar2 = ((e) wu1Var).resourceProvider;
                gu1Var.setResourceProvider(wueVar2);
                thc thcVar = new thc();
                thcVar.local_id = -1;
                thcVar.peer_id = wu1Var.getMessagesController().C1(wu1Var.a());
                xfc xfcVar = new xfc();
                xfcVar.geo = mfcVar.geo;
                String str = mfcVar.address;
                if (str == null) {
                    str = (tocVar == null || (tL_textWithEntities = tocVar.text) == null) ? "" : tL_textWithEntities.text;
                }
                xfcVar.address = str;
                thcVar.media = xfcVar;
                gu1Var.Y0 = false;
                gu1Var.O0(new z77(zhf.w0, thcVar, false, false));
                wu1Var.presentFragment(gu1Var);
                return;
            }
            return;
        }
        if (z77.Z2(mfcVar.document)) {
            zw2.e().m(wu1Var.getParentActivity());
            zw2.e().l(new hu1(this, hgcVar, tocVar, hc2Var));
            zw2 e = zw2.e();
            TLRPC.Document document4 = mfcVar.document;
            int i10 = z77.T2(document4) ? 2 : 0;
            z77 messageObject2 = hc2Var.getMessageObject();
            wueVar = ((e) wu1Var).resourceProvider;
            e.j(document4, null, "", null, null, i10, false, messageObject2, wueVar, ws7.d3);
            return;
        }
        boolean z2 = true;
        if (z77.X3(mfcVar.document)) {
            z77 z77Var = MediaController.x().y0;
            if (MediaController.x().H(messageObject) && z77Var != null) {
                if (z77Var.m0 == (i == -3)) {
                    if (MediaController.x().G()) {
                        MediaController.x().Q(z77Var);
                        return;
                    } else {
                        MediaController.x().P(z77Var, true);
                        return;
                    }
                }
            }
            fac facVar = messageObject.k;
            thc V5 = wu1.V5(facVar);
            V5.media = mfcVar;
            V5.attachPath = sm8.c(i, facVar);
            ArrayList arrayList2 = new ArrayList();
            i8 = ((e) wu1Var).currentAccount;
            z77 z77Var2 = new z77(i8, V5, false, true);
            z77Var2.m0 = i == -3;
            arrayList2.add(z77Var2);
            if (MediaController.x().H(messageObject)) {
                MediaController.x().l(false, true, false, false);
            }
            MediaController.x().m0(arrayList2, z77Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = mfcVar.document;
        if (document5 != null && !z77.Y4(document5)) {
            i6 = ((e) wu1Var).currentAccount;
            TLRPC.Document document6 = mfcVar.document;
            pf4 pf4Var = new pf4(i6, messageObject, document6, sm8.c(i, messageObject.k));
            if (pf4Var.g) {
                le4.I(i6).g(document6);
                pf4Var.a();
                hc2Var.X();
                return;
            }
            if (!pf4Var.f) {
                le4.I(i6).a0(document6, messageObject, 2, 0);
                pf4Var.a();
                hc2Var.X();
                return;
            }
            fac facVar2 = messageObject.k;
            thc V52 = wu1.V5(facVar2);
            V52.media = mfcVar;
            V52.attachPath = sm8.c(i, facVar2);
            i7 = ((e) wu1Var).currentAccount;
            ps0 ps0Var = new ps0(i7, (fac) V52, z, z2, (byte) 4);
            if (!z77.y(mfcVar.document)) {
                try {
                    pm.v2(ps0Var, wu1Var.getParentActivity(), wu1Var.Na, false);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    wu1Var.L4(ps0Var);
                    return;
                }
            }
            PhotoViewer.q0().U1(null, wu1Var, wu1Var.Na);
            PhotoViewer q0 = PhotoViewer.q0();
            if (ps0Var.D != 0) {
                j = wu1Var.q6;
                j2 = wu1Var.i7;
                j3 = wu1Var.b();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            q0.m1(ps0Var, wu1Var, j, j2, j3, wu1Var.pb);
            return;
        }
        fac facVar3 = messageObject.k;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        mfc mfcVar3 = hgcVar.attached_media;
        if (mfcVar3 != null && mfcVar3.geo == null && ((document3 = mfcVar3.document) == null || z77.Y4(document3))) {
            i2 = mfcVar3 == mfcVar ? arrayList4.size() : -1;
            thc V53 = wu1.V5(facVar3);
            V53.media = mfcVar3;
            V53.attachPath = sm8.c(-2, facVar3);
            i5 = ((e) wu1Var).currentAccount;
            arrayList = arrayList4;
            arrayList.add(new ps0(i5, (fac) V53, z, z2, (byte) 1));
            arrayList3.add(-2);
        } else {
            arrayList = arrayList4;
            i2 = -1;
        }
        if (messageObject.L0 && (apcVar = hgcVar.results) != null && (mfcVar2 = apcVar.solution_media) != null && mfcVar2.geo == null && ((document2 = mfcVar2.document) == null || z77.Y4(document2))) {
            if (mfcVar2 == mfcVar) {
                i2 = arrayList.size();
            }
            thc V54 = wu1.V5(facVar3);
            V54.media = mfcVar2;
            V54.attachPath = sm8.c(-3, facVar3);
            apc apcVar2 = hgcVar.results;
            V54.message = apcVar2.solution;
            V54.entities = apcVar2.solution_entities;
            i4 = ((e) wu1Var).currentAccount;
            arrayList.add(new ps0(i4, (fac) V54, z, z2, (byte) 2));
            arrayList3.add(-3);
        }
        d0f.b(hgcVar.poll, wu1Var.getUserConfig().e());
        soc socVar = hgcVar.poll;
        ArrayList<toc> arrayList5 = socVar.shuffled_answers;
        if (arrayList5 == null) {
            arrayList5 = socVar.answers;
        }
        int i11 = 0;
        int i12 = i2;
        while (i11 < arrayList5.size()) {
            toc tocVar2 = arrayList5.get(i11);
            mfc mfcVar4 = tocVar2.media;
            if (mfcVar4 != null && mfcVar4.geo == null && ((document = mfcVar4.document) == null || z77.Y4(document))) {
                if (tocVar2.unshuffled_index == i) {
                    i12 = arrayList.size();
                }
                thc V55 = wu1.V5(facVar3);
                V55.media = mfcVar4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tocVar2.text;
                V55.message = tL_textWithEntities2.text;
                V55.entities = tL_textWithEntities2.entities;
                V55.attachPath = sm8.c(tocVar2.unshuffled_index, facVar3);
                i3 = ((e) wu1Var).currentAccount;
                arrayList.add(new ps0(i3, (fac) V55, z, z2, (byte) 3));
                arrayList3.add(Integer.valueOf(tocVar2.unshuffled_index));
            }
            i11++;
            i9 = -1;
        }
        if (i12 <= i9 || arrayList.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList3;
        PhotoViewer.q0().U1(null, wu1Var, wu1Var.Na);
        PhotoViewer.q0().o1(arrayList, i12, wu1Var.a(), 0L, 0L, wu1Var.qb);
    }

    @Override // ac2
    public final void M1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new qk2(str2, str, false), 0, spannableString.length(), 33);
        pm.g(spannableString);
        j41.b0(this.a).i(rf6.M0(2131751945, null)).j();
    }

    @Override // ac2
    public final void N(hc2 hc2Var) {
        z77 primaryMessageObject = hc2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ud(primaryMessageObject, false);
    }

    @Override // ac2
    public final void N0(hc2 hc2Var) {
        int i;
        int i2;
        mr1 mr1Var;
        z77 primaryMessageObject = hc2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.l3 = !primaryMessageObject.l3;
            primaryMessageObject.M1 = true;
            wu1 wu1Var = this.a;
            jr1 jr1Var = wu1Var.E0;
            if (jr1Var != null && (mr1Var = wu1Var.G0) != null && mr1Var.y < 0) {
                for (int childCount = jr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = wu1Var.E0.getChildAt(childCount);
                    wu1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && mmh.d(childAt)) {
                        i2 = wu1Var.r7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            wu1Var.ud(primaryMessageObject, false);
            wj5 wj5Var = wu1Var.T1;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            if (i < 0 || hc2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            wu1Var.G0.g1(i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // ac2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N1(long j) {
        lqb P0;
        wu1 wu1Var = this.a;
        iqb iqbVar = wu1Var.e;
        if (iqbVar != null && !gd2.V(iqbVar)) {
            gg7 messagesController = wu1Var.getMessagesController();
            long j2 = wu1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            bm6 bm6Var = (bm6) messagesController.v1.f(j2);
            if (bm6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    ksb ksbVar = P0.participants.participants.get(i);
                    if (ksbVar.user_id == j) {
                        if ((ksbVar instanceof msb) || (ksbVar instanceof osb)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) bm6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // ac2
    public final int O(hc2 hc2Var) {
        hm8 hm8Var;
        wu1 wu1Var = this.a;
        if (!wu1Var.Nd.f || (hm8Var = wu1Var.Wd) == null || hm8Var.n != hc2Var || hm8Var.a.getWidth() <= 0) {
            return 0;
        }
        return wu1Var.Wd.a.getHeight();
    }

    @Override // ac2
    public final void P(hc2 hc2Var) {
        jqb jqbVar;
        wu1 wu1Var = this.a;
        if (wu1Var.getParentActivity() != null) {
            if (wu1Var.Ga == null) {
                e77 e77Var = new e77(wu1Var.getParentActivity());
                wu1Var.Ga = e77Var;
                wu1Var.q1.addView(e77Var, g2i.e(-1, -1, 48));
            }
            e77 e77Var2 = wu1Var.Ga;
            HashMap hashMap = (HashMap) e77Var2.d;
            ArrayList arrayList = (ArrayList) e77Var2.e;
            arrayList.clear();
            int i = e77Var2.c;
            zhf h = zhf.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = cw6.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    v1d v1dVar = (v1d) obj;
                    long j2 = v1dVar.peer.user_id;
                    if (j2 != 0 && gg7.w1(i).b2(Long.valueOf(v1dVar.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = gg7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                qub qubVar = (qub) arrayList4.get(i3);
                if (qubVar instanceof evb) {
                    long j3 = qubVar.id;
                    if (j3 != j && !nth.B(j3)) {
                        if (nth.D(qubVar.id)) {
                            s8d b2 = gg7.w1(i).b2(Long.valueOf(qubVar.id));
                            if (b2 != null && !iif.v(b2) && !iif.z(b2) && !iif.C(b2.id)) {
                                int i4 = qubVar.folder_id;
                                long j4 = qubVar.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            iqb O0 = gg7.w1(i).O0(Long.valueOf(-qubVar.id));
                            if (O0 != null && !O0.forum && !gd2.r0(O0) && ((!O0.gigagroup || gd2.N(O0)) && (!gd2.T(O0) || O0.creator || (((jqbVar = O0.admin_rights) != null && jqbVar.post_messages) || O0.megagroup)))) {
                                int i5 = qubVar.folder_id;
                                long j5 = qubVar.id;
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
            String c = e77.c(hc2Var);
            if (c != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && nth.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                i69 i69Var = new i69(e77Var2, hc2Var, arrayList5, new e49(e77Var2, c, (byte) 13));
                i69Var.setBounds(0, 0, e77Var2.getMeasuredWidth(), e77Var2.getMeasuredHeight());
                i69Var.setCallback(e77Var2);
                if (hashMap.containsKey(c)) {
                    return;
                }
                hashMap.put(c, i69Var);
            }
        }
    }

    @Override // ac2
    public final void P0(hc2 hc2Var, float f, float f2) {
        this.a.f6(hc2Var, true, false, f, f2, false, false, false);
    }

    @Override // ac2
    public final void P1(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.o6();
        messageObject.M1 = true;
        hc2Var.P1();
        hc2Var.requestLayout();
        this.a.H0.M(messageObject, false, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x04fa, code lost:
    
        if (r11.paid_reactions_available == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0500, code lost:
    
        if (r2.isEmpty() != false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x053b, code lost:
    
        if (r5.f != null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0543, code lost:
    
        if (gd2.p0(r5.e) == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0549, code lost:
    
        if (r2.isEmpty() != false) goto L160;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0830 A[LOOP:2: B:227:0x082e->B:228:0x0830, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04ca  */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r9v22 */
    @Override // ac2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        j0f j0fVar;
        p1d p1dVar2;
        final int i;
        m1d m1dVar;
        wx5 wx5Var;
        boolean z;
        String str;
        final ?? r9;
        z77 z77Var;
        j0f j0fVar2;
        int i2;
        z77 z77Var2;
        boolean z2;
        zl1 zl1Var;
        boolean z3;
        j0f j0fVar3;
        boolean z4;
        boolean z5;
        z77 z77Var3;
        en0 en0Var;
        wu1 wu1Var;
        wx5 wx5Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z6;
        j0f j0fVar4;
        l0f l0fVar;
        z77 z77Var4;
        int size;
        int i3;
        ViewGroup viewGroup;
        boolean z7;
        s8d s8dVar;
        s8d s8dVar2;
        t8d t8dVar;
        lqb lqbVar;
        String str2;
        boolean z8;
        wx5 wx5Var3;
        final byte b;
        String str3;
        Calendar calendar;
        final wu1 wu1Var2 = this.a;
        if (wu1Var2.getParentActivity() != null && wu1Var2.getParentActivity() != null) {
            wj5 wj5Var = wu1Var2.Q1;
            if (wj5Var != null && wj5Var.c0) {
                wj5Var.f(true);
            }
            dt1 dt1Var = wu1Var2.U1;
            if (dt1Var != null && dt1Var.c0) {
                dt1Var.f(true);
            }
            z77 primaryMessageObject = hc2Var.getPrimaryMessageObject();
            mfc r1 = z77.r1(primaryMessageObject);
            if (primaryMessageObject != null && (r1 instanceof kgc)) {
                wu1Var2.A5 = primaryMessageObject;
                wu1Var2.B5 = null;
                final l0f l0fVar2 = new l0f(wu1Var2.getParentActivity(), wu1Var2.getResourceProvider());
                final int i4 = p1dVar.id;
                l0fVar2.O = hc2Var;
                l0fVar2.S = i4;
                z77 messageObject = hc2Var.getMessageObject();
                l0fVar2.K = messageObject;
                l0fVar2.L = messageObject != null && messageObject.c4();
                hc2 hc2Var2 = l0fVar2.O;
                j0f j0fVar5 = l0fVar2.c;
                if (hc2Var2 != null) {
                    l0fVar2.P = wu1Var2.Y9 - pm.M(4.0f);
                    l0fVar2.Q = hc2Var.h;
                    if (hc2Var.getParent() instanceof View) {
                        View view = (View) hc2Var.getParent();
                        l0fVar2.P = view.getY() + l0fVar2.P;
                        l0fVar2.Q = view.getY() + l0fVar2.Q;
                    }
                    int width = l0fVar2.O.getWidth();
                    int height = l0fVar2.O.getHeight();
                    l0fVar2.O.getHeight();
                    k0f k0fVar = new k0f(l0fVar2, l0fVar2.getContext(), zhf.w0, l0fVar2.O.getResourcesProvider(), i4, width, height);
                    l0fVar2.M = k0fVar;
                    l0fVar2.O.r0(k0fVar);
                    l0fVar2.M.s0(l0fVar2.O);
                    l0fVar2.M.setDelegate(new w6b(l0fVar2, (byte) 5));
                    k0f k0fVar2 = l0fVar2.M;
                    z77 z77Var5 = l0fVar2.K;
                    u77 currentMessagesGroup = l0fVar2.O.getCurrentMessagesGroup();
                    hc2 hc2Var3 = l0fVar2.O;
                    k0fVar2.P3(z77Var5, currentMessagesGroup, hc2Var3.I, hc2Var3.H, hc2Var3.J, false);
                    j0fVar5.addView(l0fVar2.M, new FrameLayout.LayoutParams(l0fVar2.O.getWidth(), height, 51));
                    rn8 rn8Var = new rn8(l0fVar2.getContext(), zhf.w0, l0fVar2.O.getResourcesProvider(), width, height, (byte) 1);
                    l0fVar2.N = rn8Var;
                    l0fVar2.O.u0(rn8Var);
                    l0fVar2.O.r0(l0fVar2.N);
                    l0fVar2.N.s0(l0fVar2.O);
                    l0fVar2.N.setDelegate(new fk7((byte) 29));
                    rn8 rn8Var2 = l0fVar2.N;
                    z77 z77Var6 = l0fVar2.K;
                    u77 currentMessagesGroup2 = l0fVar2.O.getCurrentMessagesGroup();
                    hc2 hc2Var4 = l0fVar2.O;
                    rn8Var2.P3(z77Var6, currentMessagesGroup2, hc2Var4.I, hc2Var4.H, hc2Var4.J, false);
                    j0fVar5.addView(l0fVar2.N, new FrameLayout.LayoutParams(l0fVar2.O.getWidth(), height, 51));
                }
                tr1 tr1Var = l0fVar2.e;
                tr1Var.bringToFront();
                j0f j0fVar6 = l0fVar2.d;
                j0fVar6.bringToFront();
                l0fVar2.h.bringToFront();
                tr1Var.u(false);
                wue wueVar = l0fVar2.a;
                wx5 I = wx5.I(j0fVar5, wueVar, null);
                kgc kgcVar = (kgc) z77.r1(l0fVar2.K);
                int i5 = 0;
                while (true) {
                    j0fVar = j0fVar5;
                    if (i5 >= kgcVar.todo.list.size()) {
                        p1dVar2 = null;
                        i = -1;
                        break;
                    }
                    if (kgcVar.todo.list.get(i5).id == i4) {
                        p1dVar2 = kgcVar.todo.list.get(i5);
                        i = i5;
                        break;
                    }
                    i5++;
                    j0fVar5 = j0fVar;
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= kgcVar.completions.size()) {
                        m1dVar = null;
                        break;
                    }
                    if (kgcVar.completions.get(i6).id == i4) {
                        m1dVar = kgcVar.completions.get(i6);
                        break;
                    }
                    i6++;
                }
                if (!l0fVar2.K.q()) {
                    wx5Var = I;
                    z = false;
                    str = null;
                } else if (m1dVar != null) {
                    long j = m1dVar.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        wx5Var3 = I;
                    } catch (Exception e) {
                        e = e;
                        wx5Var3 = I;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i10) ? rf6.a0(null, null, 2131743492, rf6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? rf6.a0(null, null, 2131743491, rf6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? rf6.a0(null, null, 2131743493, rf6.D0().p0().format(new Date(j)), rf6.D0().o0().format(new Date(j))) : rf6.a0(null, null, 2131743493, rf6.D0().B0().format(new Date(j)), rf6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        qe4.g(e, true);
                        str3 = "LOC_ERR";
                        wx5 wx5Var4 = wx5Var3;
                        wx5Var4.p(14, -1, str3);
                        wx5Var4.k();
                        str = null;
                        String M0 = rf6.M0(2131743463, null);
                        Runnable runnable = new Runnable() { // from class: g0f
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i4;
                                wu1 wu1Var3 = wu1Var2;
                                l0f l0fVar3 = l0fVar2;
                                switch (b2) {
                                    case 0:
                                        fn8 fn8Var = new fn8(wu1Var3);
                                        fn8Var.z0(z77.r1(l0fVar3.K), false, i11);
                                        fn8Var.i0 = new zs9(l0fVar3, wu1Var3, (byte) 18);
                                        wu1Var3.presentFragment(fn8Var);
                                        l0fVar3.b(false);
                                        break;
                                    case 1:
                                        if (wu1Var3.f8()) {
                                            Toast.makeText(l0fVar3.getContext(), rf6.M0(2131748099, null), 1).show();
                                        } else {
                                            k0f k0fVar3 = l0fVar3.M;
                                            k0fVar3.k4(k0fVar3.l2(i11), false);
                                        }
                                        l0fVar3.b(true);
                                        break;
                                    default:
                                        if (wu1Var3.f8()) {
                                            Toast.makeText(l0fVar3.getContext(), rf6.M0(2131748099, null), 1).show();
                                        } else {
                                            k0f k0fVar4 = l0fVar3.M;
                                            k0fVar4.k4(k0fVar4.l2(i11), false);
                                        }
                                        l0fVar3.b(true);
                                        break;
                                }
                            }
                        };
                        z = false;
                        wx5Var4.b(R.drawable.msg_cancel, M0, runnable, false);
                        wx5Var = wx5Var4;
                        if (p1dVar2 == null) {
                        }
                        if (l0fVar2.K.u(wu1Var2.e)) {
                        }
                        j0fVar2 = j0fVar;
                        i2 = 51;
                        wx5Var.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                        hn0 k = u3h.k(wueVar);
                        en0 en0Var2 = l0fVar2.J;
                        wx5Var.T(en0Var2, k, r9);
                        wx5Var.b0();
                        ViewGroup viewGroup2 = wx5Var.H;
                        l0fVar2.U = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        l0fVar2.U.setPivotY(0.0f);
                        j0fVar6.addView(l0fVar2.U, g2i.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        wu1Var2.Q6(z77Var, arrayList3, arrayList4, arrayList5);
                        zl1 zl1Var2 = new zl1(wu1Var2, (byte) 11);
                        z77Var2 = l0fVar2.K;
                        ArrayList arrayList6 = wu1Var2.getMediaDataController().n;
                        if (wu1Var2.B()) {
                        }
                        if (z77Var2.y3()) {
                        }
                        boolean z9 = z3;
                        if (!z2) {
                        }
                        if (wu1Var2.e == null) {
                        }
                        j0fVar3 = j0fVar6;
                        if (!z2) {
                        }
                        z4 = false;
                        s8d s8dVar3 = wu1Var2.f;
                        if (s8dVar3 == null) {
                        }
                        z5 = r2;
                        wx5 J = wx5.J(j0fVar2, wu1Var2.getResourceProvider(), null, !z2 || r2);
                        if (z5) {
                        }
                        z77Var4 = z77Var3;
                        size = arrayList3.size();
                        while (i3 < size) {
                        }
                        wx5Var2.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                        wx5Var2.T(en0Var, u3h.k(wueVar), false);
                        wx5Var2.b0();
                        ViewGroup viewGroup3 = wx5Var2.H;
                        l0fVar.W = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        l0fVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4 = j0fVar4;
                        viewGroup4.addView(l0fVar.W, g2i.e(-2, -2, 51));
                        viewGroup = l0fVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        l0fVar.e();
                        l0fVar.g0 = new xt1(this, (byte) 6);
                        l0fVar.show();
                        return z7;
                    }
                    wx5 wx5Var42 = wx5Var3;
                    wx5Var42.p(14, -1, str3);
                    wx5Var42.k();
                    str = null;
                    String M02 = rf6.M0(2131743463, null);
                    Runnable runnable2 = new Runnable() { // from class: g0f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            int i11 = i4;
                            wu1 wu1Var3 = wu1Var2;
                            l0f l0fVar3 = l0fVar2;
                            switch (b2) {
                                case 0:
                                    fn8 fn8Var = new fn8(wu1Var3);
                                    fn8Var.z0(z77.r1(l0fVar3.K), false, i11);
                                    fn8Var.i0 = new zs9(l0fVar3, wu1Var3, (byte) 18);
                                    wu1Var3.presentFragment(fn8Var);
                                    l0fVar3.b(false);
                                    break;
                                case 1:
                                    if (wu1Var3.f8()) {
                                        Toast.makeText(l0fVar3.getContext(), rf6.M0(2131748099, null), 1).show();
                                    } else {
                                        k0f k0fVar3 = l0fVar3.M;
                                        k0fVar3.k4(k0fVar3.l2(i11), false);
                                    }
                                    l0fVar3.b(true);
                                    break;
                                default:
                                    if (wu1Var3.f8()) {
                                        Toast.makeText(l0fVar3.getContext(), rf6.M0(2131748099, null), 1).show();
                                    } else {
                                        k0f k0fVar4 = l0fVar3.M;
                                        k0fVar4.k4(k0fVar4.l2(i11), false);
                                    }
                                    l0fVar3.b(true);
                                    break;
                            }
                        }
                    };
                    z = false;
                    wx5Var42.b(R.drawable.msg_cancel, M02, runnable2, false);
                    wx5Var = wx5Var42;
                } else {
                    wx5 wx5Var5 = I;
                    z = false;
                    str = null;
                    final byte b2 = 2;
                    wx5Var5.b(R.drawable.msg_select, rf6.M0(2131743500, null), new Runnable() { // from class: g0f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            int i11 = i4;
                            wu1 wu1Var3 = wu1Var2;
                            l0f l0fVar3 = l0fVar2;
                            switch (b22) {
                                case 0:
                                    fn8 fn8Var = new fn8(wu1Var3);
                                    fn8Var.z0(z77.r1(l0fVar3.K), false, i11);
                                    fn8Var.i0 = new zs9(l0fVar3, wu1Var3, (byte) 18);
                                    wu1Var3.presentFragment(fn8Var);
                                    l0fVar3.b(false);
                                    break;
                                case 1:
                                    if (wu1Var3.f8()) {
                                        Toast.makeText(l0fVar3.getContext(), rf6.M0(2131748099, null), 1).show();
                                    } else {
                                        k0f k0fVar3 = l0fVar3.M;
                                        k0fVar3.k4(k0fVar3.l2(i11), false);
                                    }
                                    l0fVar3.b(true);
                                    break;
                                default:
                                    if (wu1Var3.f8()) {
                                        Toast.makeText(l0fVar3.getContext(), rf6.M0(2131748099, null), 1).show();
                                    } else {
                                        k0f k0fVar4 = l0fVar3.M;
                                        k0fVar4.k4(k0fVar4.l2(i11), false);
                                    }
                                    l0fVar3.b(true);
                                    break;
                            }
                        }
                    }, false);
                    wx5Var = wx5Var5;
                }
                if (p1dVar2 == null) {
                    wx5Var.b(R.drawable.menu_reply, rf6.M0(2131743484, str), new w7b((Object) l0fVar2, (Object) wu1Var2, (Object) p1dVar2, (byte) 17), z);
                    if (z77.E0(l0fVar2.K.k) < 0) {
                        gg7 w1 = gg7.w1(l0fVar2.K.K1);
                        String q = nth.q(w1.f2(z77.E0(l0fVar2.K.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            StringBuilder sb2 = new StringBuilder("c/");
                            z77Var = primaryMessageObject;
                            sb2.append(-z77.E0(l0fVar2.K.k));
                            q = sb2.toString();
                        } else {
                            z77Var = primaryMessageObject;
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(l0fVar2.K.j1());
                        sb.append("?task=");
                        sb.append(p1dVar2.id);
                        String sb3 = sb.toString();
                        str2 = null;
                        z8 = false;
                        wx5Var.b(R.drawable.msg_link, rf6.M0(2131751685, null), new mwe((Object) l0fVar2, (Object) sb3, (byte) 5), false);
                    } else {
                        z77Var = primaryMessageObject;
                        str2 = null;
                        z8 = false;
                    }
                    wx5Var.b(R.drawable.msg_copy, rf6.M0(2131751690, str2), new mwe((Object) l0fVar2, (Object) p1dVar2, (byte) 6), z8);
                    r9 = z8;
                } else {
                    r9 = z;
                    z77Var = primaryMessageObject;
                }
                if (l0fVar2.K.u(wu1Var2.e)) {
                    wx5Var.b(R.drawable.msg_edit, rf6.M0(2131743487, null), new Runnable() { // from class: g0f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = r9;
                            int i11 = i;
                            wu1 wu1Var3 = wu1Var2;
                            l0f l0fVar3 = l0fVar2;
                            switch (b22) {
                                case 0:
                                    fn8 fn8Var = new fn8(wu1Var3);
                                    fn8Var.z0(z77.r1(l0fVar3.K), false, i11);
                                    fn8Var.i0 = new zs9(l0fVar3, wu1Var3, (byte) 18);
                                    wu1Var3.presentFragment(fn8Var);
                                    l0fVar3.b(false);
                                    break;
                                case 1:
                                    if (wu1Var3.f8()) {
                                        Toast.makeText(l0fVar3.getContext(), rf6.M0(2131748099, null), 1).show();
                                    } else {
                                        k0f k0fVar3 = l0fVar3.M;
                                        k0fVar3.k4(k0fVar3.l2(i11), false);
                                    }
                                    l0fVar3.b(true);
                                    break;
                                default:
                                    if (wu1Var3.f8()) {
                                        Toast.makeText(l0fVar3.getContext(), rf6.M0(2131748099, null), 1).show();
                                    } else {
                                        k0f k0fVar4 = l0fVar3.M;
                                        k0fVar4.k4(k0fVar4.l2(i11), false);
                                    }
                                    l0fVar3.b(true);
                                    break;
                            }
                        }
                    }, r9);
                    if (kgcVar.todo.list.size() > 1) {
                        String M03 = rf6.M0(2131743488, null);
                        j0fVar2 = j0fVar;
                        i2 = 51;
                        mga mgaVar = new mga((Object) l0fVar2, (Object) kgcVar, i4, (Object) wu1Var2, (byte) 16);
                        wu1Var2 = wu1Var2;
                        wx5Var.b(R.drawable.msg_delete, M03, mgaVar, r9);
                        wx5Var.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                        hn0 k2 = u3h.k(wueVar);
                        en0 en0Var22 = l0fVar2.J;
                        wx5Var.T(en0Var22, k2, r9);
                        wx5Var.b0();
                        ViewGroup viewGroup22 = wx5Var.H;
                        l0fVar2.U = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        l0fVar2.U.setPivotY(0.0f);
                        j0fVar6.addView(l0fVar2.U, g2i.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        wu1Var2.Q6(z77Var, arrayList32, arrayList42, arrayList52);
                        zl1 zl1Var22 = new zl1(wu1Var2, (byte) 11);
                        z77Var2 = l0fVar2.K;
                        ArrayList arrayList62 = wu1Var2.getMediaDataController().n;
                        z2 = wu1Var2.B() && !wu1Var2.f8() && wu1Var2.f == null && z77Var2.H2() && !((gd2.T(wu1Var2.e) && !wu1Var2.e.megagroup) || gd2.p0(wu1Var2.e) || arrayList62.isEmpty() || !z77Var2.k.reactions.can_see_list || z77Var2.y4());
                        if (z77Var2.y3()) {
                            zl1Var = zl1Var22;
                            lqb P0 = wu1Var2.getMessagesController().P0(-z77Var2.d1());
                            if (P0 != null) {
                                if (!wu1Var2.B()) {
                                    if (wu1Var2.k4 != 5) {
                                        if (!wu1Var2.f8()) {
                                            if (z77Var2.q4()) {
                                                if (P0.available_reactions instanceof btb) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            zl1Var = zl1Var22;
                            if (!z77Var2.y4() && wu1Var2.k4 != 5 && !wu1Var2.B() && !wu1Var2.f8() && z77Var2.q4()) {
                                if ((r11 = wu1Var2.y8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z92 = z3;
                        boolean z10 = (!z2 || wu1Var2.f8() || wu1Var2.e == null || !z77Var2.c4() || !z77Var2.D4() || z77Var2.m3() || z77Var2.B4() || z77Var2.A4() || z77Var2.k.media_unread || z77Var2.T4() || ConnectionsManager.getInstance(wu1Var2.getCurrentAccount()).getCurrentTime() - z77Var2.k.date >= wu1Var2.getMessagesController().r4.g1.f() || (!gd2.n0(wu1Var2.e) && gd2.T(wu1Var2.e)) || (lqbVar = wu1Var2.y8) == null || lqbVar.participants_count > wu1Var2.getMessagesController().r4.f1.f() || (z77Var2.k.action instanceof cbc) || wu1Var2.k4 == 3 || !z77Var2.z() || gd2.p0(wu1Var2.e)) ? false : true;
                        if (wu1Var2.e == null && !z77Var2.b4() && gd2.p0(wu1Var2.e) && gd2.A(wu1Var2.getCurrentAccount(), wu1Var2.e, 24)) {
                            j0fVar3 = j0fVar6;
                            long j2 = wu1Var2.e.linked_monoforum_id;
                            z77Var2.d1();
                        } else {
                            j0fVar3 = j0fVar6;
                        }
                        if (!z2 && wu1Var2.e == null && wu1Var2.h == null && (s8dVar = wu1Var2.f) != null && !iif.D(s8dVar) && !iif.B(wu1Var2.f) && !iif.u(wu1Var2.f)) {
                            s8dVar2 = wu1Var2.f;
                            if (!s8dVar2.bot && !iif.C(s8dVar2.id) && (((t8dVar = wu1Var2.z8) == null || !t8dVar.read_dates_private) && !wu1Var2.f8() && z77Var2.c4() && z77Var2.D4() && !z77Var2.m3() && !z77Var2.B4() && !z77Var2.A4() && !z77Var2.k.media_unread && !z77Var2.T4() && wu1Var2.getConnectionsManager().getCurrentTime() - z77Var2.k.date < wu1Var2.getMessagesController().r4.h1.f() && !(z77Var2.k.action instanceof cbc))) {
                                z4 = true;
                                s8d s8dVar32 = wu1Var2.f;
                                boolean z11 = ((s8dVar32 == null && (iif.B(s8dVar32) || iif.u(wu1Var2.f))) || wu1Var2.f8() || !z77Var2.l3() || (z77Var2.k.action instanceof cbc)) ? false : true;
                                z5 = z10;
                                wx5 J2 = wx5.J(j0fVar2, wu1Var2.getResourceProvider(), null, !z2 || z10);
                                if (z5) {
                                    g97 g97Var = new g97(l0fVar2.getContext(), wu1Var2.getCurrentAccount(), z77Var2, wu1Var2.e);
                                    FrameLayout frameLayout = new FrameLayout(l0fVar2.getContext());
                                    frameLayout.addView(g97Var, g2i.c(36.0f, -1));
                                    wx5 M = J2.M();
                                    c8 c8Var = new c8(0, l0fVar2.a, l0fVar2.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    z77Var3 = z77Var2;
                                    c8Var.k(rf6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(rf6.a0 ? 0 : pm.M(40.0f), 0, rf6.a0 ? pm.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(l0fVar2.getContext());
                                    LinearLayout linearLayout = new LinearLayout(l0fVar2.getContext());
                                    bwe.h(ave.A8, wueVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    rb9 a = g97Var.a();
                                    frameLayout2.addView(c8Var);
                                    linearLayout.addView(frameLayout2);
                                    linearLayout.addView(new l8(l0fVar2.getContext(), wueVar), g2i.o(-1, 8));
                                    frameLayout2.setOnClickListener(new nn8(J2, (byte) 1));
                                    arrayList2 = arrayList52;
                                    z6 = z92;
                                    en0Var = en0Var22;
                                    arrayList = arrayList42;
                                    j0fVar4 = j0fVar3;
                                    on8 on8Var = new on8(l0fVar2, g97Var, wu1Var2, a, linearLayout, J2, M, (byte) 1);
                                    l0fVar = l0fVar2;
                                    wu1Var = wu1Var2;
                                    wx5Var2 = J2;
                                    g97Var.setOnClickListener(on8Var);
                                    linearLayout.addView(a, g2i.o(-1, -2));
                                    M.q(linearLayout);
                                    wx5Var2.q(frameLayout);
                                    wx5Var2.k();
                                } else {
                                    z77Var3 = z77Var2;
                                    en0Var = en0Var22;
                                    wu1Var = wu1Var2;
                                    wx5Var2 = J2;
                                    arrayList = arrayList42;
                                    arrayList2 = arrayList52;
                                    z6 = z92;
                                    j0fVar4 = j0fVar3;
                                    l0fVar = l0fVar2;
                                    if (z4) {
                                        wx5Var2.r(new a97(l0fVar.getContext(), 0, z77Var3, new f0f(l0fVar, (byte) 0), l0fVar.a), g2i.o(-1, 36));
                                        wx5Var2.k();
                                    } else if (z11) {
                                        z77Var4 = z77Var3;
                                        wx5Var2.r(new a97(l0fVar.getContext(), 1, z77Var3, new f0f(l0fVar, (byte) 2), l0fVar.a), g2i.o(-1, 36));
                                        wx5Var2.k();
                                        size = arrayList32.size();
                                        for (i3 = 0; i3 < size; i3++) {
                                            wx5Var2.b(((Integer) arrayList32.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new i0f((Object) l0fVar, (Object) zl1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 0), false);
                                        }
                                        wx5Var2.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                                        wx5Var2.T(en0Var, u3h.k(wueVar), false);
                                        wx5Var2.b0();
                                        ViewGroup viewGroup32 = wx5Var2.H;
                                        l0fVar.W = viewGroup32;
                                        viewGroup32.setPivotX(0.0f);
                                        l0fVar.W.setPivotY(0.0f);
                                        ViewGroup viewGroup42 = j0fVar4;
                                        viewGroup42.addView(l0fVar.W, g2i.e(-2, -2, 51));
                                        viewGroup = l0fVar.W;
                                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new i9b((Object) l0fVar, (byte) 11));
                                            l0fVar.W.setOnTouchListener(new d7(l0fVar, (byte) 16));
                                        }
                                        if (z6) {
                                            z7 = true;
                                        } else {
                                            wu1 wu1Var3 = wu1Var;
                                            c99 c99Var = new c99((wu1Var.getUserConfig().e() > wu1Var.a() ? 1 : (wu1Var.getUserConfig().e() == wu1Var.a() ? 0 : -1)) == 0 ? 3 : 0, wu1Var.getCurrentAccount(), l0fVar.a, l0fVar.getContext(), wu1Var3);
                                            c99Var.a = true;
                                            c99Var.setPadding(pm.M(4.0f) + (rf6.a0 ? 0 : 24), pm.M(4.0f), pm.M(4.0f) + (rf6.a0 ? 24 : 0), pm.M(22.0f));
                                            c99Var.setDelegate(new r7g(l0fVar, wu1Var3, z77Var4, c99Var));
                                            l0fVar.T = c99Var;
                                            viewGroup42.addView(c99Var, g2i.e(-2, (int) ((c99Var.getTopOffset() / pm.p) + 52.0f + 22.0f), 51));
                                            z7 = true;
                                            c99Var.m(z77Var4, wu1Var3.y8, true);
                                            l0fVar.T.setTransitionProgress(1.0f);
                                        }
                                        l0fVar.e();
                                        l0fVar.g0 = new xt1(this, (byte) 6);
                                        l0fVar.show();
                                        return z7;
                                    }
                                }
                                z77Var4 = z77Var3;
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                wx5Var2.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                                wx5Var2.T(en0Var, u3h.k(wueVar), false);
                                wx5Var2.b0();
                                ViewGroup viewGroup322 = wx5Var2.H;
                                l0fVar.W = viewGroup322;
                                viewGroup322.setPivotX(0.0f);
                                l0fVar.W.setPivotY(0.0f);
                                ViewGroup viewGroup422 = j0fVar4;
                                viewGroup422.addView(l0fVar.W, g2i.e(-2, -2, 51));
                                viewGroup = l0fVar.W;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z6) {
                                }
                                l0fVar.e();
                                l0fVar.g0 = new xt1(this, (byte) 6);
                                l0fVar.show();
                                return z7;
                            }
                        }
                        z4 = false;
                        s8d s8dVar322 = wu1Var2.f;
                        if (s8dVar322 == null) {
                        }
                        z5 = z10;
                        wx5 J22 = wx5.J(j0fVar2, wu1Var2.getResourceProvider(), null, !z2 || z10);
                        if (z5) {
                        }
                        z77Var4 = z77Var3;
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        wx5Var2.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                        wx5Var2.T(en0Var, u3h.k(wueVar), false);
                        wx5Var2.b0();
                        ViewGroup viewGroup3222 = wx5Var2.H;
                        l0fVar.W = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        l0fVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4222 = j0fVar4;
                        viewGroup4222.addView(l0fVar.W, g2i.e(-2, -2, 51));
                        viewGroup = l0fVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        l0fVar.e();
                        l0fVar.g0 = new xt1(this, (byte) 6);
                        l0fVar.show();
                        return z7;
                    }
                }
                j0fVar2 = j0fVar;
                i2 = 51;
                wx5Var.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                hn0 k22 = u3h.k(wueVar);
                en0 en0Var222 = l0fVar2.J;
                wx5Var.T(en0Var222, k22, r9);
                wx5Var.b0();
                ViewGroup viewGroup222 = wx5Var.H;
                l0fVar2.U = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                l0fVar2.U.setPivotY(0.0f);
                j0fVar6.addView(l0fVar2.U, g2i.e(-2, -2, i2));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                wu1Var2.Q6(z77Var, arrayList322, arrayList422, arrayList522);
                zl1 zl1Var222 = new zl1(wu1Var2, (byte) 11);
                z77Var2 = l0fVar2.K;
                ArrayList arrayList622 = wu1Var2.getMediaDataController().n;
                if (wu1Var2.B()) {
                }
                if (z77Var2.y3()) {
                }
                boolean z922 = z3;
                if (!z2) {
                }
                if (wu1Var2.e == null) {
                }
                j0fVar3 = j0fVar6;
                if (!z2) {
                    s8dVar2 = wu1Var2.f;
                    if (!s8dVar2.bot) {
                        z4 = true;
                        s8d s8dVar3222 = wu1Var2.f;
                        if (s8dVar3222 == null) {
                        }
                        z5 = z10;
                        wx5 J222 = wx5.J(j0fVar2, wu1Var2.getResourceProvider(), null, !z2 || z10);
                        if (z5) {
                        }
                        z77Var4 = z77Var3;
                        size = arrayList322.size();
                        while (i3 < size) {
                        }
                        wx5Var2.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                        wx5Var2.T(en0Var, u3h.k(wueVar), false);
                        wx5Var2.b0();
                        ViewGroup viewGroup32222 = wx5Var2.H;
                        l0fVar.W = viewGroup32222;
                        viewGroup32222.setPivotX(0.0f);
                        l0fVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup42222 = j0fVar4;
                        viewGroup42222.addView(l0fVar.W, g2i.e(-2, -2, 51));
                        viewGroup = l0fVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        l0fVar.e();
                        l0fVar.g0 = new xt1(this, (byte) 6);
                        l0fVar.show();
                        return z7;
                    }
                }
                z4 = false;
                s8d s8dVar32222 = wu1Var2.f;
                if (s8dVar32222 == null) {
                }
                z5 = z10;
                wx5 J2222 = wx5.J(j0fVar2, wu1Var2.getResourceProvider(), null, !z2 || z10);
                if (z5) {
                }
                z77Var4 = z77Var3;
                size = arrayList322.size();
                while (i3 < size) {
                }
                wx5Var2.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                wx5Var2.T(en0Var, u3h.k(wueVar), false);
                wx5Var2.b0();
                ViewGroup viewGroup322222 = wx5Var2.H;
                l0fVar.W = viewGroup322222;
                viewGroup322222.setPivotX(0.0f);
                l0fVar.W.setPivotY(0.0f);
                ViewGroup viewGroup422222 = j0fVar4;
                viewGroup422222.addView(l0fVar.W, g2i.e(-2, -2, 51));
                viewGroup = l0fVar.W;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                l0fVar.e();
                l0fVar.g0 = new xt1(this, (byte) 6);
                l0fVar.show();
                return z7;
            }
        }
        return false;
    }

    @Override // ac2
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
        a aVar;
        wu1 wu1Var = this.a;
        aVar = ((e) wu1Var).actionBar;
        boolean z = true;
        if (aVar.D() || wu1Var.m8()) {
            wu1Var.cb(hc2Var, f, f2, true);
            return;
        }
        if (hc2Var != null && hc2Var.getMessageObject() != null && hc2Var.getMessageObject().E4()) {
            q1(hc2Var, 10);
            return;
        }
        if (!gd2.c0(wu1Var.e) && !wu1Var.u8()) {
            z = false;
        }
        k(s8dVar, z);
    }

    @Override // ac2
    public final fv1 R() {
        return this.a.ad;
    }

    @Override // ac2
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
        int i;
        int i2;
        tq5 c;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        wu1 wu1Var = this.a;
        if (!isEmpty) {
            j4h.u(wu1Var.getParentActivity(), "https://" + wu1Var.getMessagesController().S2 + "/nft/" + str);
            return;
        }
        i = ((e) wu1Var).currentAccount;
        sq8 sq8Var = new sq8(wu1Var, i, s8dVar, null, null, wu1Var.Na);
        hc2Var.getLocationOnScreen(new int[2]);
        sq8Var.p2 = hc2Var.getNameStatusX();
        sq8Var.q2 = hc2Var.getNameStatusY();
        sq8Var.t2 = hc2Var.getScaleX();
        sq8Var.r2 = hc2Var.getLeft();
        sq8Var.s2 = hc2Var.getTop();
        sq8Var.u2 = hc2Var;
        int f = iif.f(s8dVar);
        if (f < 7) {
            sq8Var.o2 = Integer.valueOf(wu1Var.getThemedColor(ave.l8[f]));
        } else {
            i2 = ((e) wu1Var).currentAccount;
            a01 a01Var = gg7.w1(i2).K3;
            wf7 g = a01Var != null ? a01Var.g(f) : null;
            sq8Var.o2 = g != null ? Integer.valueOf(g.f()) : null;
        }
        cn cnVar = hc2Var.cb;
        if (cnVar != null && (cnVar.f[0] instanceof en)) {
            sq8Var.t2 *= 0.95f;
            if (document != null) {
                wf0 wf0Var = new wf0(wu1Var.getParentActivity());
                ijb d = lr3.d(document.thumbs, ave.g6, 0.2f, false);
                TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    c = tq5.c(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d != null && z77.W2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    c = tq5.c(document);
                    str2 = "160_160";
                }
                tq5 tq5Var = c;
                String str3 = str2;
                wf0Var.setLayerNum(7);
                wf0Var.setRoundRadius(pm.M(4.0f));
                wf0Var.k(tq5Var, str3, tq5.d(y, document), "140_140", d, document);
                if (z77.P4(document)) {
                    Integer num = sq8Var.o2;
                    wf0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : wu1Var.getThemedColor(ave.p6), PorterDuff.Mode.SRC_IN));
                    sq8Var.w2 = z77.o1(document);
                } else {
                    sq8Var.w2 = z77.o1(document);
                }
                sq8Var.v2 = wf0Var;
                sq8Var.y2 = true;
            }
        }
        wu1Var.showDialog(sq8Var);
    }

    @Override // ac2
    public final boolean R1(z77 z77Var) {
        return !this.a.s.containsKey(z77Var);
    }

    @Override // ac2
    public final void S(z77 z77Var) {
        this.a.s.put(z77Var, Boolean.TRUE);
    }

    @Override // ac2
    public final String S0(hc2 hc2Var) {
        wu1 wu1Var;
        int i;
        if (hc2Var.getMessageObject() == null || (i = (wu1Var = this.a).Gc) == 0 || i != hc2Var.getMessageObject().j1() || wu1Var.Hc != 3) {
            return null;
        }
        return wu1Var.Jc;
    }

    @Override // ac2
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        wu1 wu1Var = this.a;
        wu1Var.getSendMessagesHelper().m0(true, hc2Var.getMessageObject(), keyboardInlineButton, null, null, wu1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x068d, code lost:
    
        if (r9.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0693, code lost:
    
        if (r7.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x06cd, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x06d5, code lost:
    
        if (gd2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x06db, code lost:
    
        if (r7.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09b3 A[LOOP:3: B:262:0x09b1->B:263:0x09b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a33  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0ac0  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0954  */
    @Override // ac2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U(hc2 hc2Var, toc tocVar) {
        sn8 sn8Var;
        toc tocVar2;
        sn8 sn8Var2;
        wu1 wu1Var;
        pn8 pn8Var;
        z77 z77Var;
        en0 en0Var;
        pn8 pn8Var2;
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        sn8 sn8Var3;
        ArrayList arrayList2;
        zl1 zl1Var;
        wu1 wu1Var2;
        z77 z77Var2;
        wx5 wx5Var;
        int size;
        int i;
        ViewGroup viewGroup;
        sn8 sn8Var4;
        boolean z4;
        s8d s8dVar;
        t8d t8dVar;
        lqb lqbVar;
        boolean z5;
        byte[] bArr;
        pn8 pn8Var3;
        uoc uocVar;
        boolean z6;
        sn8 sn8Var5;
        ArrayList arrayList3;
        byte[] bArr2;
        toc tocVar3;
        boolean z7;
        String str;
        ArrayList<uoc> arrayList4;
        pn8 pn8Var4;
        wu1 wu1Var3 = this.a;
        if (wu1Var3.getParentActivity() != null && wu1Var3.getParentActivity() != null) {
            wj5 wj5Var = wu1Var3.Q1;
            if (wj5Var != null && wj5Var.c0) {
                wj5Var.f(true);
            }
            dt1 dt1Var = wu1Var3.U1;
            if (dt1Var != null && dt1Var.c0) {
                dt1Var.f(true);
            }
            z77 primaryMessageObject = hc2Var.getPrimaryMessageObject();
            mfc r1 = z77.r1(primaryMessageObject);
            if (primaryMessageObject != null && (r1 instanceof hgc)) {
                wu1Var3.A5 = primaryMessageObject;
                wu1Var3.B5 = null;
                sn8 sn8Var6 = new sn8(wu1Var3.getParentActivity(), wu1Var3.getResourceProvider());
                byte[] bArr3 = tocVar.option;
                sn8Var6.P = hc2Var;
                sn8Var6.T = bArr3;
                z77 messageObject = hc2Var.getMessageObject();
                sn8Var6.L = messageObject;
                sn8Var6.M = messageObject != null && messageObject.c4();
                hc2 hc2Var2 = sn8Var6.P;
                byte b = 24;
                pn8 pn8Var5 = sn8Var6.d;
                if (hc2Var2 != null) {
                    sn8Var6.Q = wu1Var3.Y9 - pm.M(4.0f);
                    sn8Var6.R = hc2Var.h;
                    if (hc2Var.getParent() instanceof View) {
                        View view = (View) hc2Var.getParent();
                        sn8Var6.Q = view.getY() + sn8Var6.Q;
                        sn8Var6.R = view.getY() + sn8Var6.R;
                    }
                    int width = sn8Var6.P.getWidth();
                    int height = sn8Var6.P.getHeight();
                    sn8Var6.P.getHeight();
                    qn8 qn8Var = new qn8(sn8Var6, sn8Var6.getContext(), zhf.w0, sn8Var6.P.getResourcesProvider(), bArr3, width, height);
                    sn8Var = sn8Var6;
                    sn8Var.N = qn8Var;
                    sn8Var.P.r0(qn8Var);
                    sn8Var.N.s0(sn8Var.P);
                    sn8Var.N.setDelegate(new hsi((byte) 24));
                    qn8 qn8Var2 = sn8Var.N;
                    z77 z77Var3 = sn8Var.L;
                    u77 currentMessagesGroup = sn8Var.P.getCurrentMessagesGroup();
                    hc2 hc2Var3 = sn8Var.P;
                    qn8Var2.P3(z77Var3, currentMessagesGroup, hc2Var3.I, hc2Var3.H, hc2Var3.J, false);
                    qn8 qn8Var3 = sn8Var.N;
                    qn8Var3.k6 = bArr3;
                    pn8Var5.addView(qn8Var3, new FrameLayout.LayoutParams(sn8Var.P.getWidth(), height, 51));
                    rn8 rn8Var = new rn8(sn8Var.getContext(), zhf.w0, sn8Var.P.getResourcesProvider(), width, height, (byte) 0);
                    sn8Var.O = rn8Var;
                    sn8Var.P.u0(rn8Var);
                    sn8Var.P.r0(sn8Var.O);
                    sn8Var.O.s0(sn8Var.P);
                    sn8Var.O.setDelegate(new jri(b));
                    rn8 rn8Var2 = sn8Var.O;
                    z77 z77Var4 = sn8Var.L;
                    u77 currentMessagesGroup2 = sn8Var.P.getCurrentMessagesGroup();
                    hc2 hc2Var4 = sn8Var.P;
                    rn8Var2.P3(z77Var4, currentMessagesGroup2, hc2Var4.I, hc2Var4.H, hc2Var4.J, false);
                    pn8Var5.addView(sn8Var.O, new FrameLayout.LayoutParams(sn8Var.P.getWidth(), height, 51));
                } else {
                    sn8Var = sn8Var6;
                }
                tr1 tr1Var = sn8Var.f;
                tr1Var.bringToFront();
                pn8 pn8Var6 = sn8Var.e;
                pn8Var6.bringToFront();
                sn8Var.n.bringToFront();
                tr1Var.u(false);
                Activity activity = sn8Var.a;
                View view2 = new View(activity);
                wue wueVar = sn8Var.b;
                wx5 J = wx5.J(pn8Var5, wueVar, view2, true);
                hgc hgcVar = (hgc) z77.r1(sn8Var.L);
                sn8Var.Z = z77.k5(hgcVar);
                int i2 = 0;
                while (true) {
                    if (i2 >= hgcVar.poll.answers.size()) {
                        tocVar2 = null;
                        break;
                    }
                    if (Arrays.equals(hgcVar.poll.answers.get(i2).option, bArr3)) {
                        tocVar2 = hgcVar.poll.answers.get(i2);
                        break;
                    }
                    i2++;
                }
                en0 en0Var2 = sn8Var.K;
                if (tocVar2 != null) {
                    soc socVar = hgcVar.poll;
                    boolean z8 = (socVar.closed || socVar.revoting_disabled) ? false : true;
                    boolean z9 = socVar.multiple_choice;
                    ArrayList arrayList5 = new ArrayList();
                    apc apcVar = hgcVar.results;
                    if (apcVar == null || (arrayList4 = apcVar.results) == null) {
                        z5 = z9;
                        bArr = bArr3;
                        pn8Var3 = pn8Var5;
                        uocVar = null;
                        z6 = false;
                    } else {
                        int size2 = arrayList4.size();
                        z5 = z9;
                        int i3 = 0;
                        z6 = false;
                        uoc uocVar2 = null;
                        while (i3 < size2) {
                            uoc uocVar3 = arrayList4.get(i3);
                            int i4 = i3 + 1;
                            uoc uocVar4 = uocVar3;
                            ArrayList<uoc> arrayList6 = arrayList4;
                            boolean equals = Arrays.equals(uocVar4.option, bArr3);
                            if (equals) {
                                uocVar2 = uocVar4;
                            }
                            byte[] bArr4 = bArr3;
                            if (uocVar4.chosen) {
                                if (equals) {
                                    z6 = true;
                                }
                                ArrayList<toc> arrayList7 = hgcVar.poll.answers;
                                int size3 = arrayList7.size();
                                pn8Var4 = pn8Var5;
                                int i5 = 0;
                                while (i5 < size3) {
                                    toc tocVar4 = arrayList7.get(i5);
                                    int i6 = i5 + 1;
                                    ArrayList<toc> arrayList8 = arrayList7;
                                    toc tocVar5 = tocVar4;
                                    int i7 = size3;
                                    if (Arrays.equals(tocVar5.option, uocVar4.option)) {
                                        arrayList5.add(tocVar5);
                                    }
                                    size3 = i7;
                                    arrayList7 = arrayList8;
                                    i5 = i6;
                                }
                            } else {
                                pn8Var4 = pn8Var5;
                            }
                            arrayList4 = arrayList6;
                            i3 = i4;
                            bArr3 = bArr4;
                            pn8Var5 = pn8Var4;
                        }
                        bArr = bArr3;
                        pn8Var3 = pn8Var5;
                        uocVar = uocVar2;
                    }
                    if (uocVar == null || uocVar.voters <= 0 || !z77.A(hgcVar)) {
                        sn8Var5 = sn8Var;
                        arrayList3 = arrayList5;
                        z77Var = primaryMessageObject;
                        bArr2 = bArr;
                        pn8Var = pn8Var3;
                    } else {
                        ha9 ha9Var = new ha9(wu1Var3.getCurrentAccount(), wueVar, activity);
                        wx5 M = J.M();
                        M.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                        um0 k = u3h.k(wueVar);
                        View view3 = M.I;
                        arrayList3 = arrayList5;
                        byte b2 = 0;
                        if (view3 != null) {
                            cn0 c = en0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, rf6.M0(2131753710, null), new po1(J, b2), false);
                        M.k();
                        sn8Var5 = sn8Var;
                        z77Var = primaryMessageObject;
                        byte[] bArr5 = bArr;
                        pn8Var = pn8Var3;
                        View a = ha9Var.a(wu1Var3, z77.E0(sn8Var.L.k), sn8Var.L.j1(), bArr5, uocVar.voters, new i75((Object) sn8Var, (Object) wu1Var3, (byte) 23));
                        wu1Var3 = wu1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        ha9Var.setMinimumHeight(pm.M(48.0f));
                        ha9Var.setText(rf6.G(uocVar.voters, "PollVotesCount", new Object[0]));
                        ha9Var.a.d(uocVar.recent_voters, false);
                        ha9Var.setLayoutParams(g2i.o(-1, 48));
                        int i8 = ave.C5;
                        rq9 W = ave.W(ave.v0(null, i8, false), 12, 0);
                        xve M2 = bwe.M(i8);
                        ha9Var.setBackground(W);
                        bwe.j(ha9Var, W, null, M2, null);
                        ha9Var.setOnClickListener(new kx5(J, M, (byte) 26));
                        J.q(ha9Var);
                        J.k();
                    }
                    if (!z8) {
                        wu1Var = wu1Var3;
                        tocVar3 = tocVar2;
                        sn8Var2 = sn8Var5;
                    } else if (z6) {
                        CharSequence M0 = rf6.M0(2131743237, null);
                        toc tocVar6 = tocVar2;
                        sn8Var2 = sn8Var5;
                        Runnable mn8Var = new mn8(sn8Var2, z5, wu1Var3, arrayList3, tocVar6);
                        wu1Var = wu1Var3;
                        tocVar3 = tocVar6;
                        J.b(R.drawable.msg_unvote, M0, mn8Var, false);
                    } else {
                        wu1Var = wu1Var3;
                        tocVar3 = tocVar2;
                        sn8Var2 = sn8Var5;
                        if (w6i.a(sn8Var2.L) == 0) {
                            J.b(R.drawable.msg_select, rf6.M0(2131746687, null), new mn8(sn8Var2, z5, tocVar3, wu1Var, arrayList3), false);
                        }
                    }
                    byte b3 = 22;
                    if (wu1Var.U4()) {
                        J.b(R.drawable.menu_reply, rf6.M0(2131746701, null), new ky7(sn8Var2, wu1Var, tocVar3, b3), false);
                    }
                    if (z77.E0(sn8Var2.L.k) >= 0 || tocVar3.option == null) {
                        en0Var = en0Var2;
                        z7 = false;
                        str = null;
                    } else {
                        gg7 w1 = gg7.w1(sn8Var2.L.K1);
                        en0Var = en0Var2;
                        String q = nth.q(w1.f2(z77.E0(sn8Var2.L.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-z77.E0(sn8Var2.L.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(sn8Var2.L.j1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(tocVar3.option, 9)));
                        String sb2 = sb.toString();
                        str = null;
                        CharSequence M02 = rf6.M0(2131751685, null);
                        Runnable y78Var = new y78(sn8Var2, sb2, b3);
                        z7 = false;
                        J.b(R.drawable.msg_link, M02, y78Var, false);
                    }
                    J.b(R.drawable.msg_copy, rf6.M0(2131751690, str), new y78(sn8Var2, tocVar3, (byte) 23), z7);
                    bnc bncVar = tocVar3.added_by;
                    if (bncVar != null) {
                        long n = nth.n(bncVar);
                        long e = zhf.h(sn8Var2.L.K1).e();
                        wu1 wu1Var4 = wu1Var;
                        long currentTime = ConnectionsManager.getInstance(sn8Var2.L.K1).getCurrentTime();
                        long g = gg7.w1(sn8Var2.L.K1).r4.c0.g(TimeUnit.SECONDS) + tocVar3.date;
                        if (!z77.z3(sn8Var2.L.k)) {
                            soc socVar2 = hgcVar.poll;
                            if (!socVar2.closed && (socVar2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, rf6.M0(2131751521, null), new y78(sn8Var2, bArr2, (byte) 24), true);
                            }
                        }
                        J.k();
                        TLObject f2 = gg7.w1(sn8Var2.L.K1).f2(n);
                        SpannableStringBuilder W2 = pm.W2(rf6.V(null, null, 2131746712, nth.t(f2), rf6.x(tocVar3.date, true)));
                        wu1Var = wu1Var4;
                        ag6 ag6Var = new ag6((Object) sn8Var2, n, (Object) wu1Var, (byte) 25);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = ave.c6;
                        wue wueVar2 = J.d;
                        rq9 W3 = ave.W(ave.u0(i9, wueVar2), 0, 12);
                        xve M3 = bwe.M(i9);
                        frameLayout.setBackground(W3);
                        bwe.j(frameLayout, W3, null, M3, wueVar2);
                        wf0 wf0Var = new wf0(context);
                        wf0Var.setRoundRadius(pm.M(17.0f));
                        nd0 nd0Var = new nd0((wue) null);
                        nd0Var.n(f2);
                        wf0Var.g(f2, nd0Var);
                        frameLayout.addView(wf0Var, g2i.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        bwe.X(textView, ave.d5, wueVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(W2);
                        textView.setMaxWidth(pm.M(150.0f));
                        textView.setLineSpacing(pm.M(3.0f), 1.0f);
                        frameLayout.addView(textView, g2i.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new kx5(J, ag6Var, (byte) 1));
                        J.r(frameLayout, g2i.o(-1, -2));
                    }
                } else {
                    sn8Var2 = sn8Var;
                    wu1Var = wu1Var3;
                    pn8Var = pn8Var5;
                    z77Var = primaryMessageObject;
                    en0Var = en0Var2;
                }
                J.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                en0 en0Var3 = en0Var;
                J.T(en0Var3, u3h.k(wueVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.H;
                sn8Var2.V = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                sn8Var2.V.setPivotY(0.0f);
                pn8Var6.addView(sn8Var2.V, g2i.e(-2, -2, 51));
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                wu1Var.Q6(z77Var, arrayList9, arrayList10, arrayList11);
                zl1 zl1Var2 = new zl1(wu1Var, (byte) 11);
                z77 z77Var5 = sn8Var2.L;
                ArrayList arrayList12 = wu1Var.getMediaDataController().n;
                boolean z10 = (wu1Var.B() || wu1Var.f8() || wu1Var.f != null || !z77Var5.H2() || (gd2.T(wu1Var.e) && !wu1Var.e.megagroup) || gd2.p0(wu1Var.e) || arrayList12.isEmpty() || !z77Var5.k.reactions.can_see_list || z77Var5.y4()) ? false : true;
                if (z77Var5.y3()) {
                    pn8Var2 = pn8Var6;
                    lqb P0 = wu1Var.getMessagesController().P0(-z77Var5.d1());
                    if (P0 != null) {
                        if (!wu1Var.B()) {
                            if (wu1Var.k4 != 5) {
                                if (!wu1Var.f8()) {
                                    if (z77Var5.q4()) {
                                        if (P0.available_reactions instanceof btb) {
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    pn8Var2 = pn8Var6;
                    if (!z77Var5.y4() && wu1Var.k4 != 5 && !wu1Var.B() && !wu1Var.f8() && z77Var5.q4()) {
                        if ((r9 = wu1Var.y8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z11 = z;
                boolean z12 = (z10 || wu1Var.f8() || wu1Var.e == null || !z77Var5.c4() || !z77Var5.D4() || z77Var5.m3() || z77Var5.B4() || z77Var5.A4() || z77Var5.k.media_unread || z77Var5.T4() || ConnectionsManager.getInstance(wu1Var.getCurrentAccount()).getCurrentTime() - z77Var5.k.date >= wu1Var.getMessagesController().r4.g1.f() || (!gd2.n0(wu1Var.e) && gd2.T(wu1Var.e)) || (lqbVar = wu1Var.y8) == null || lqbVar.participants_count > wu1Var.getMessagesController().r4.f1.f() || (z77Var5.k.action instanceof cbc) || wu1Var.k4 == 3 || !z77Var5.z() || gd2.p0(wu1Var.e)) ? false : true;
                if (wu1Var.e == null || z77Var5.b4() || !gd2.p0(wu1Var.e) || !gd2.A(wu1Var.getCurrentAccount(), wu1Var.e, 24)) {
                    z2 = z11;
                } else {
                    z2 = z11;
                    long j = wu1Var.e.linked_monoforum_id;
                    z77Var5.d1();
                }
                if (!z10 && wu1Var.e == null && wu1Var.h == null && (s8dVar = wu1Var.f) != null && !iif.D(s8dVar) && !iif.B(wu1Var.f) && !iif.u(wu1Var.f)) {
                    s8d s8dVar2 = wu1Var.f;
                    if (!s8dVar2.bot && !iif.C(s8dVar2.id) && (((t8dVar = wu1Var.z8) == null || !t8dVar.read_dates_private) && !wu1Var.f8() && z77Var5.c4() && z77Var5.D4() && !z77Var5.m3() && !z77Var5.B4() && !z77Var5.A4() && !z77Var5.k.media_unread && !z77Var5.T4() && wu1Var.getConnectionsManager().getCurrentTime() - z77Var5.k.date < wu1Var.getMessagesController().r4.h1.f() && !(z77Var5.k.action instanceof cbc))) {
                        z3 = true;
                        s8d s8dVar3 = wu1Var.f;
                        boolean z13 = ((s8dVar3 == null && (iif.B(s8dVar3) || iif.u(wu1Var.f))) || wu1Var.f8() || !z77Var5.l3() || (z77Var5.k.action instanceof cbc)) ? false : true;
                        wx5 J2 = wx5.J(pn8Var, wu1Var.getResourceProvider(), null, !z10 || z12);
                        if (z12) {
                            arrayList = arrayList10;
                            sn8Var3 = sn8Var2;
                            arrayList2 = arrayList11;
                            zl1Var = zl1Var2;
                            wu1Var2 = wu1Var;
                            z77Var2 = z77Var5;
                            wx5Var = J2;
                            if (z3) {
                                wx5Var.r(new a97(sn8Var3.getContext(), 0, z77Var2, new kn8(sn8Var3, (byte) 1), sn8Var3.b), g2i.o(-1, 36));
                                wx5Var.k();
                            } else if (z13) {
                                wx5Var.r(new a97(sn8Var3.getContext(), 1, z77Var2, new kn8(sn8Var3, (byte) 2), sn8Var3.b), g2i.o(-1, 36));
                                wx5Var.k();
                            }
                        } else {
                            g97 g97Var = new g97(sn8Var2.getContext(), wu1Var.getCurrentAccount(), z77Var5, wu1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(sn8Var2.getContext());
                            frameLayout2.addView(g97Var, g2i.c(36.0f, -1));
                            wx5 M4 = J2.M();
                            c8 c8Var = new c8(0, sn8Var2.b, sn8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            c8Var.k(rf6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                            sn8 sn8Var7 = sn8Var2;
                            c8Var.getTextView().setPadding(rf6.a0 ? 0 : pm.M(40.0f), 0, rf6.a0 ? pm.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(sn8Var7.getContext());
                            z77Var2 = z77Var5;
                            LinearLayout linearLayout = new LinearLayout(sn8Var7.getContext());
                            bwe.h(ave.A8, wueVar, linearLayout);
                            linearLayout.setOrientation(1);
                            wu1 wu1Var5 = wu1Var;
                            rb9 a2 = g97Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new l8(sn8Var7.getContext(), wueVar), g2i.o(-1, 8));
                            frameLayout3.setOnClickListener(new nn8(J2, (byte) 0));
                            zl1Var = zl1Var2;
                            arrayList2 = arrayList11;
                            arrayList = arrayList10;
                            wu1Var2 = wu1Var5;
                            wx5Var = J2;
                            sn8Var3 = sn8Var7;
                            g97Var.setOnClickListener(new on8(sn8Var7, g97Var, wu1Var2, a2, linearLayout, J2, M4, (byte) 0));
                            linearLayout.addView(a2, g2i.o(-1, -2));
                            M4.q(linearLayout);
                            wx5Var.q(frameLayout2);
                            wx5Var.k();
                        }
                        size = arrayList9.size();
                        for (i = 0; i < size; i++) {
                            wx5Var.b(((Integer) arrayList9.get(i)).intValue(), (CharSequence) arrayList.get(i), new t85((Object) sn8Var3, (Object) zl1Var, ((Integer) arrayList2.get(i)).intValue(), (byte) 28), false);
                        }
                        wx5Var.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                        wx5Var.T(en0Var3, u3h.k(wueVar), false);
                        wx5Var.b0();
                        ViewGroup viewGroup3 = wx5Var.H;
                        sn8Var3.X = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        sn8Var3.X.setPivotY(0.0f);
                        ViewGroup viewGroup4 = pn8Var2;
                        viewGroup4.addView(sn8Var3.X, g2i.e(-2, -2, 51));
                        viewGroup = sn8Var3.X;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new kv7(sn8Var3, (byte) 21));
                            sn8Var3.X.setOnTouchListener(new d7(sn8Var3, (byte) 13));
                        }
                        if (z2) {
                            sn8Var4 = sn8Var3;
                            z4 = true;
                        } else {
                            wu1 wu1Var6 = wu1Var2;
                            c99 c99Var = new c99((wu1Var2.getUserConfig().e() > wu1Var2.a() ? 1 : (wu1Var2.getUserConfig().e() == wu1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, wu1Var2.getCurrentAccount(), sn8Var3.b, sn8Var3.getContext(), wu1Var6);
                            c99Var.a = true;
                            c99Var.setPadding(pm.M(4.0f) + (rf6.a0 ? 0 : 24), pm.M(4.0f), pm.M(4.0f) + (rf6.a0 ? 24 : 0), pm.M(22.0f));
                            sn8Var4 = sn8Var3;
                            z77 z77Var6 = z77Var2;
                            c99Var.setDelegate(new sca(sn8Var4, wu1Var6, z77Var6, c99Var, false, (byte) 15));
                            sn8Var4.U = c99Var;
                            viewGroup4.addView(c99Var, g2i.e(-2, (int) ((c99Var.getTopOffset() / pm.p) + 52.0f + 22.0f), 51));
                            lqb lqbVar2 = wu1Var6.y8;
                            z4 = true;
                            c99Var.m(z77Var6, lqbVar2, true);
                            sn8Var4.U.setTransitionProgress(1.0f);
                        }
                        sn8Var4.e();
                        sn8Var4.i0 = new xt1(this, (byte) 5);
                        sn8Var4.show();
                        return z4;
                    }
                }
                z3 = false;
                s8d s8dVar32 = wu1Var.f;
                if (s8dVar32 == null) {
                }
                wx5 J22 = wx5.J(pn8Var, wu1Var.getResourceProvider(), null, !z10 || z12);
                if (z12) {
                }
                size = arrayList9.size();
                while (i < size) {
                }
                wx5Var.W(ave.q1(0.06f, ave.u0(ave.y8, wueVar)));
                wx5Var.T(en0Var3, u3h.k(wueVar), false);
                wx5Var.b0();
                ViewGroup viewGroup32 = wx5Var.H;
                sn8Var3.X = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                sn8Var3.X.setPivotY(0.0f);
                ViewGroup viewGroup42 = pn8Var2;
                viewGroup42.addView(sn8Var3.X, g2i.e(-2, -2, 51));
                viewGroup = sn8Var3.X;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z2) {
                }
                sn8Var4.e();
                sn8Var4.i0 = new xt1(this, (byte) 5);
                sn8Var4.show();
                return z4;
            }
        }
        return false;
    }

    @Override // ac2
    public final void U0(hc2 hc2Var) {
        if (hc2Var.getMessageObject().M3()) {
            W0();
            return;
        }
        wu1 wu1Var = this.a;
        if (wu1Var.E3 || wu1Var.E0 == null || wu1Var.getParentActivity() == null || wu1Var.fragmentView == null) {
            return;
        }
        if (wu1Var.N2 == null) {
            int indexOfChild = wu1Var.q1.indexOfChild(wu1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            wj5 D4 = wu1Var.D4(250.0f, 3, indexOfChild + 1, false);
            wu1Var.N2 = D4;
            D4.v(rf6.M0(2131748971, null));
        }
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject != null) {
            s8d currentUser = hc2Var.getCurrentUser();
            float compactForwardHintTop = hc2Var.getCompactForwardHintTop();
            if (Float.isNaN(compactForwardHintTop)) {
                if (currentUser == null || currentUser.id != 0) {
                    compactForwardHintTop = pm.M(22.0f);
                    if (!messageObject.c4() && hc2Var.R9 && hc2Var.C9 != null) {
                        compactForwardHintTop += pm.M(20.0f);
                    }
                } else {
                    compactForwardHintTop = (hc2Var.getMeasuredHeight() - Math.max(0, hc2Var.getBottom() - ((View) hc2Var.getParent()).getMeasuredHeight())) - pm.M(50.0f);
                }
            }
            if (wu1Var.F7(hc2Var, compactForwardHintTop) > pm.M(80.0f)) {
                wu1Var.N2.z(wu1Var.E7(hc2Var, hc2Var.getForwardNameCenterX()), wu1Var.F7(hc2Var, compactForwardHintTop) - pm.M(4.0f), true);
            }
        }
    }

    @Override // ac2
    public final boolean U1(hc2 hc2Var) {
        z77 messageObject = hc2Var == null ? null : hc2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        wu1 wu1Var = this.a;
        return (wu1Var.k4 == 1 || wu1Var.i8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // ac2
    public final void W(int i) {
        int i2;
        SpannableStringBuilder X2;
        int i3;
        byte b = 2;
        byte b2 = 0;
        wu1 wu1Var = this.a;
        try {
            if (i == 0) {
                wu1Var.A5();
                rs1 rs1Var = wu1Var.S3;
                if (rs1Var != null) {
                    rs1Var.l(0L, 84, null, new xt1(this, b2));
                    wu1Var.S3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            byte b3 = 1;
            if (i == 1) {
                String x = rf6.x(wu1Var.getMessagesController().N3, true);
                if (wu1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) wu1Var).currentAccount;
                    X2 = pm.X2(rf6.G(k9f.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) wu1Var).currentAccount;
                    X2 = pm.X2(rf6.G(k9f.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                j41.b0(wu1Var).G(R.raw.transcribe, 6, X2).k(true);
                wu1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = rf6.x(wu1Var.getMessagesController().N3, true);
                j41 b0 = j41.b0(wu1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) pm.X2(rf6.G(wu1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? pm.S2(rf6.M0(2131743381, null), -1, 0, new xt1(this, b3), null) : wu1Var.getMessagesController().N3 <= 0 ? "" : pm.S2(rf6.a0(null, null, 2131743380, x2), -1, 0, new xt1(this, b), null));
                b0.getClass();
                j31 j31Var = new j31(b0.X(), b0.c);
                j31Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                j31Var.b.setText(append);
                j31Var.b.setSingleLine(false);
                j31Var.b.setMaxLines(6);
                b0.b(j31Var, 7000).k(true);
                dy0.H.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // ac2
    public final void W0() {
        wu1 wu1Var = this.a;
        wu1Var.o6();
        UndoView undoView = wu1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, wu1Var.q6, null);
    }

    @Override // ac2
    public final boolean X() {
        return this.a.k4 == 0;
    }

    @Override // ac2
    public final void X0(hc2 hc2Var) {
        wu1 wu1Var = this.a;
        if (!wu1Var.getMessagesController().l5()) {
            bf bfVar = new bf(3, null, wu1Var.getParentActivity());
            bfVar.r(200L);
            wu1Var.getMessagesController().T0(new se7(this, bfVar, hc2Var, (byte) 13));
        } else {
            if (hc2Var.getMessageObject() != null) {
                hc2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            hc2Var.e4();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ac2
    public final void X1(hc2 hc2Var, float f, float f2) {
        z77 messageObject = hc2Var.getMessageObject();
        int i = messageObject.D;
        wu1 wu1Var = this.a;
        if (i != 16) {
            wu1Var.f6(hc2Var, true, false, f, f2, messageObject.W3(), false, false);
            return;
        }
        gac gacVar = messageObject.k.action;
        int i2 = 0;
        if (!(gacVar instanceof gbc)) {
            s8d s8dVar = wu1Var.f;
            if (s8dVar != null) {
                boolean X4 = messageObject.X4();
                t8d t8dVar = wu1Var.z8;
                if (t8dVar != null && t8dVar.video_calls_available) {
                    i2 = 1;
                }
                pei.m(s8dVar, X4, i2, wu1Var.getParentActivity(), wu1Var.getMessagesController().c2(wu1Var.f.id), wu1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(wu1Var.a()));
        ArrayList<bnc> arrayList = ((gbc) gacVar).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            bnc bncVar = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(nth.n(bncVar)));
        }
        e2c e2cVar = new e2c();
        e2cVar.msg_id = messageObject.j1();
        bf bfVar = new bf(3, null, wu1Var.getParentActivity());
        wje wjeVar = new wje();
        wjeVar.call = e2cVar;
        wjeVar.limit = wu1Var.getMessagesController().r4.O3.f();
        bfVar.setOnCancelListener(new mu0(this, wu1Var.getConnectionsManager().sendRequest(wjeVar, new zo0((Object) this, (Object) bfVar, (Object) hashSet, (Object) e2cVar, (Object) messageObject, (byte) 5)), (byte) 2));
        bfVar.r(600L);
    }

    @Override // ac2
    public final CharacterStyle Y(hc2 hc2Var) {
        wu1 wu1Var;
        int i;
        if (hc2Var.getMessageObject() == null || (i = (wu1Var = this.a).Gc) == 0 || i != hc2Var.getMessageObject().j1() || wu1Var.Hc != 1) {
            return null;
        }
        return wu1Var.Ic;
    }

    @Override // ac2
    public final void Y0(hc2 hc2Var) {
        int i;
        bf2 bf2Var;
        u77 u77Var;
        int i2;
        wu1 wu1Var = this.a;
        e77 e77Var = wu1Var.Ga;
        if (e77Var != null) {
            HashMap hashMap = (HashMap) e77Var.d;
            i69 i69Var = (i69) hashMap.get(e77.c(hc2Var));
            c41 c41Var = null;
            z77 z77Var = i69Var != null ? i69Var.I : null;
            i69 i69Var2 = (i69) ((HashMap) wu1Var.Ga.d).get(e77.c(hc2Var));
            long j = (i69Var2 == null || (i2 = i69Var2.V) == -1) ? 0L : i69Var2.x[i2].d;
            if (z77Var != null && j != 0) {
                Activity parentActivity = wu1Var.getParentActivity();
                i = ((e) wu1Var).currentAccount;
                if (!sk.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (z77Var.h1() == 0 || (u77Var = (u77) wu1Var.U6.f(z77Var.h1())) == null) ? null : u77Var.d;
                    if (arrayList == null) {
                        arrayList = zo6.t(z77Var);
                    }
                    boolean z = j == zhf.h(zhf.w0).n;
                    long j2 = j;
                    bf2 bf2Var2 = new bf2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        bf2Var2.run();
                        bf2Var = null;
                    } else {
                        bf2Var = bf2Var2;
                    }
                    c41Var = j41.v(wu1Var.getParentActivity(), wu1Var, null, 1, j2, 1, wu1Var.getThemedColor(ave.oj), wu1Var.getThemedColor(ave.qj), 5000, false, bf2Var);
                    c41Var.k = true;
                    c41Var.k(c41Var.e instanceof n31);
                }
            }
            i69 i69Var3 = (i69) hashMap.get(e77.c(hc2Var));
            if (i69Var3 != null) {
                if (c41Var == null) {
                    i69Var3.V = -1;
                    i69Var3.d();
                    return;
                }
                h31 h31Var = c41Var.e;
                if (!(h31Var instanceof j31)) {
                    i69Var3.d();
                    return;
                }
                j31 j31Var = (j31) h31Var;
                i69Var3.a0 = j31Var;
                j31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = i69Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(i69Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (gd2.t0(r1) != false) goto L82;
     */
    @Override // ac2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(hc2 hc2Var) {
        fac facVar;
        ihc ihcVar;
        int i;
        jfc jfcVar;
        int i2;
        fac facVar2;
        int i3;
        bnc bncVar;
        u77 u77Var;
        int i4;
        wu1 wu1Var = this.a;
        if (wu1Var.getParentActivity() == null) {
            return;
        }
        z7f z7fVar = wu1Var.k2;
        boolean z = true;
        if (z7fVar != null && wu1Var.w4 == 0 && (hc2Var.r6 || hc2Var.s6)) {
            z7fVar.k(hc2Var.getMessageObject().g2(), true);
            return;
        }
        if (wu1Var.getMessagesController().B2()) {
            i4 = ((e) wu1Var).currentAccount;
            rzg.b(i4);
            return;
        }
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null) {
            xr1Var.W();
        }
        z77 messageObject = hc2Var.getMessageObject();
        int i5 = wu1Var.k4;
        if (i5 == 2) {
            wu1Var.w9.I(messageObject.j1());
            wu1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && wu1Var.h4 == 2) || !((!iif.B(wu1Var.f) && !iif.D(wu1Var.f)) || (jfcVar = messageObject.k.fwd_from) == null || jfcVar.saved_from_peer == null))) {
            if (iif.B(wu1Var.f) && (ihcVar = (facVar = messageObject.k).reply_to) != null && (i = ihcVar.reply_to_top_id) != 0) {
                wu1Var.Aa(ihcVar.reply_to_peer_id.channel_id, null, i, 0L, -1, facVar.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (wu1Var.k4 == 7 && wu1Var.h4 == 2) {
                wu1Var.Fa(messageObject);
                return;
            } else {
                wu1Var.Ga(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.h1() == 0 || (u77Var = (u77) wu1Var.U6.f(messageObject.h1())) == null) ? null : u77Var.d;
        if (arrayList == null) {
            arrayList = zo6.t(messageObject);
        }
        if (wu1Var.getMessagesController().p5()) {
            int i6 = messageObject.K1;
            if (!messageObject.E4() && (((facVar2 = messageObject.k) == null || !facVar2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long E0 = z77.E0(facVar2);
                iqb O0 = gg7.w1(i6).O0(Long.valueOf(-E0));
                if (O0 == null || !O0.noforwards) {
                    if (E0 >= 0 || !gd2.V(O0)) {
                        jfc jfcVar2 = messageObject.k.fwd_from;
                        if (jfcVar2 != null && (bncVar = jfcVar2.from_id) != null && (jfcVar2.flags & 4) != 0) {
                            long n = nth.n(bncVar);
                            iqb O02 = gg7.w1(i6).O0(Long.valueOf(-n));
                            if (n < 0) {
                                if (O02 != null) {
                                }
                                if (gd2.V(O02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    wu1Var.showDialog(new fu1(this, wu1Var.getParentActivity(), wu1Var, arrayList, gd2.T(wu1Var.e), z2, wu1Var.Na, z2, messageObject));
                    Activity parentActivity = wu1Var.getParentActivity();
                    i2 = ((e) wu1Var).classGuid;
                    pm.l3(parentActivity, i2);
                    wu1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        wu1Var.showDialog(new fu1(this, wu1Var.getParentActivity(), wu1Var, arrayList, gd2.T(wu1Var.e), z22, wu1Var.Na, z22, messageObject));
        Activity parentActivity2 = wu1Var.getParentActivity();
        i2 = ((e) wu1Var).classGuid;
        pm.l3(parentActivity2, i2);
        wu1Var.fragmentView.requestLayout();
    }

    @Override // ac2
    public final void Z1() {
        this.a.Y7();
    }

    public final void a(iqb iqbVar) {
        SpannableStringBuilder spannableStringBuilder;
        wu1 wu1Var = this.a;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null) {
            CharSequence fieldText = xr1Var.getFieldText();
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
            String K = gd2.K(false, iqbVar);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                wu1Var.e0.setFieldText(spannableStringBuilder);
                pm.i3(new xt1(this, (byte) 8), 200L);
            }
        }
    }

    @Override // ac2
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject != null) {
            int a = w6i.a(messageObject);
            boolean a2 = o3h.a(a, 7);
            wu1 wu1Var = this.a;
            if (a2) {
                j41.b0(wu1Var).Q(R.raw.e_hand_2, 36, w6i.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                wu1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                hc2Var.Y(true);
                return;
            }
            if (wu1Var.getParentActivity() != null) {
                if (wu1Var.G2 == null) {
                    int indexOfChild = wu1Var.q1.indexOfChild(wu1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    wj5 D4 = wu1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    wu1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<fc2> pollButtons = hc2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        fc2 fc2Var = pollButtons.get(i4);
                        float y = ((hc2Var.getY() + fc2Var.b) - pm.M(4.0f)) - wu1Var.Y9;
                        wu1Var.J2 = pm.M(13.3f) + fc2Var.a;
                        int h = vp1.h(6.0f, fc2Var.b, i3);
                        wu1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = wu1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        wu1Var.E0.C0(0, (int) f, null);
                        wu1Var.I2 = hc2Var;
                        return;
                    }
                }
                wu1Var.Hc(hc2Var, i, i2, i3);
            }
        }
    }

    @Override // ac2
    public final void a2(hc2 hc2Var) {
        wu1 wu1Var = this.a;
        wu1Var.gb.k(hc2Var, wu1Var, true);
        wu1Var.E0.P0(false);
    }

    public final void b(s8d s8dVar) {
        SpannableStringBuilder spannableStringBuilder;
        wu1 wu1Var = this.a;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null) {
            CharSequence fieldText = xr1Var.getFieldText();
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
            String p = iif.p(s8dVar);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(of4.r(iif.k(s8dVar, false), " "));
                spannableString.setSpan(new hff(String.valueOf(s8dVar.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            wu1Var.e0.setFieldText(spannableStringBuilder);
            pm.i3(new xt1(this, (byte) 7), 200L);
        }
    }

    @Override // ac2
    public final boolean b0() {
        boolean z;
        wu1 wu1Var = this.a;
        if (wu1Var.m8()) {
            return false;
        }
        z = ((e) wu1Var).inPreviewMode;
        return !z;
    }

    @Override // ac2
    public final boolean c() {
        a aVar;
        a aVar2;
        boolean z;
        wu1 wu1Var = this.a;
        aVar = ((e) wu1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) wu1Var).actionBar;
        if (aVar2.D() || wu1Var.m8()) {
            return false;
        }
        z = ((e) wu1Var).inPreviewMode;
        return !z;
    }

    @Override // ac2
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
        a aVar;
        z77 messageObject;
        if (iqbVar == null) {
            return;
        }
        wu1 wu1Var = this.a;
        aVar = ((e) wu1Var).actionBar;
        if (aVar.D() || wu1Var.m8()) {
            wu1Var.cb(hc2Var, f, f2, true);
            return;
        }
        if (z || !iqbVar.signature_profiles || (messageObject = hc2Var.getMessageObject()) == null || z77.E0(messageObject.k) == 1271266957) {
            g(hc2Var, iqbVar, i, z);
        } else {
            wu1Var.Pa(nth.n(messageObject.k.from_id));
        }
    }

    @Override // ac2
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
        e(hc2Var, z, true, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(hc2 hc2Var, TLObject tLObject) {
        iqb iqbVar;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        wue wueVar;
        s8d currentUser = hc2Var.getCurrentUser();
        wu1 wu1Var = this.a;
        wu1Var.getUserConfig().f();
        if (!pm.G1(wu1Var.getParentActivity()) || (iqbVar = wu1Var.e) == null || currentUser == null || gd2.V(iqbVar)) {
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
                z = channelParticipant.promoted_by == wu1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == wu1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = wu1Var.getParentActivity();
                i = ((e) wu1Var).currentAccount;
                long j = -wu1Var.e.id;
                wueVar = ((e) wu1Var).resourceProvider;
                sqe.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, wueVar);
            }
            if (!(tLObject instanceof ksb)) {
                if (gd2.T(wu1Var.e)) {
                    v2e v2eVar = new v2e();
                    wu1Var.getMessagesController();
                    v2eVar.channel = gg7.k1(wu1Var.e);
                    v2eVar.participant = wu1Var.getMessagesController().n1(currentUser.id);
                    wu1Var.getConnectionsManager().sendRequestTyped(v2eVar, new mc(b), new ye2((Object) this, (Object) hc2Var, (byte) 8));
                    return;
                }
                return;
            }
            if (tLObject instanceof osb) {
                z = false;
                b = 1;
            } else if (tLObject instanceof msb) {
                z = ((msb) tLObject).inviter_id == wu1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = ((ksb) tLObject).rank;
        }
        z3 = z;
        str2 = str;
        boolean z52 = z4;
        boolean z62 = b;
        Activity parentActivity2 = wu1Var.getParentActivity();
        i = ((e) wu1Var).currentAccount;
        long j2 = -wu1Var.e.id;
        wueVar = ((e) wu1Var).resourceProvider;
        sqe.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, wueVar);
    }

    @Override // ac2
    public final void d0(z77 z77Var) {
        if (z77.Z4(z77Var.k)) {
            this.a.Pb(z77Var, true);
        }
    }

    @Override // ac2
    public final void d1(hc2 hc2Var, float f, float f2) {
        i69 i69Var;
        e77 e77Var = this.a.Ga;
        if (e77Var == null || (i69Var = (i69) ((HashMap) e77Var.d).get(e77.c(hc2Var))) == null) {
            return;
        }
        f69[] f69VarArr = i69Var.x;
        RectF rectF = i69Var.r;
        if (i69Var.Q) {
            float f3 = (f - rectF.left) + i69Var.Y;
            float f4 = (f2 - rectF.top) + i69Var.Z;
            int b = (((float) (-pm.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : o3i.b((int) Math.floor((f3 - (pm.M(9.0f) - (pm.M(11.0f) / 2.0f))) / pm.M(53.0f)), 0, f69VarArr.length - 1);
            if (i69Var.V != b) {
                i69Var.a.performHapticFeedback(3, 1);
                i69Var.V = b;
                int i = 0;
                while (i < f69VarArr.length) {
                    f69 f69Var = f69VarArr[i];
                    boolean z = b == i;
                    if (f69Var.p != z) {
                        ValueAnimator valueAnimator = f69Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        f69Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f69Var.o, z ? 1.0f : 0.0f);
                        f69Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        f69Var.n.addUpdateListener(f69Var);
                        f69Var.n.setInterpolator(h69.a);
                        f69Var.n.start();
                    }
                    f69 f69Var2 = f69VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (f69Var2.m != z2) {
                        ValueAnimator valueAnimator2 = f69Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        f69Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f69Var2.l, z2 ? 1.0f : 0.0f);
                        f69Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        f69Var2.k.addUpdateListener(f69Var2);
                        f69Var2.k.setInterpolator(h69.a);
                        f69Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // ac2
    public final boolean d2(int i) {
        boolean z;
        fo5 fo5Var;
        fo5 fo5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        wu1 wu1Var = this.a;
        z = ((e) wu1Var).inPreviewMode;
        if (!z || !wu1Var.sa) {
            return !c();
        }
        fo5Var = ((e) wu1Var).parentLayout;
        if (fo5Var != null) {
            fo5Var2 = ((e) wu1Var).parentLayout;
            ((ActionBarLayout) fo5Var2).p();
        }
        return true;
    }

    public final void e(hc2 hc2Var, boolean z, boolean z2, boolean z3) {
        z77 primaryMessageObject;
        int i;
        int i2;
        mr1 mr1Var;
        if (hc2Var == null || (primaryMessageObject = hc2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        wu1 wu1Var = this.a;
        jr1 jr1Var = wu1Var.E0;
        if (jr1Var != null && (mr1Var = wu1Var.G0) != null && mr1Var.y < 0) {
            for (int childCount = jr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = wu1Var.E0.getChildAt(childCount);
                wu1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && mmh.d(childAt)) {
                    i2 = wu1Var.r7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && hc2Var.getCurrentMessagesGroup() == null) {
            mr1 mr1Var2 = wu1Var.G0;
            if (z3) {
                wu1Var.E0.getClass();
                mr1Var2.h1(RecyclerView.U(hc2Var), hc2Var.getTop() - ((int) wu1Var.Y9), false);
            } else {
                mr1Var2.g1(i, i2);
            }
        }
        wu1Var.g1 = z2;
        wu1Var.ud(primaryMessageObject, false);
        wu1Var.g1 = false;
    }

    @Override // ac2
    public final void e0(String str) {
        wu1 wu1Var = this.a;
        as1 as1Var = wu1Var.h1;
        if (as1Var == null || as1Var.getVisibility() != 0) {
            xq1 xq1Var = wu1Var.X;
            if ((xq1Var == null || xq1Var.getVisibility() != 0) && wu1Var.e0 != null && str != null && str.length() > 0) {
                wu1Var.e0.setFieldText("@" + str + " ");
                wu1Var.e0.v1();
            }
        }
    }

    @Override // ac2
    public final void e1(hc2 hc2Var) {
        hm8 hm8Var = this.a.Wd;
        if (hm8Var == null || hm8Var.n != hc2Var) {
            return;
        }
        hm8Var.x.getClass();
    }

    public final boolean f() {
        wu1 wu1Var = this.a;
        if (iif.D(wu1Var.f)) {
            return true;
        }
        iqb iqbVar = wu1Var.e;
        if (iqbVar != null) {
            return !gd2.T(iqbVar) || wu1Var.e.megagroup;
        }
        return false;
    }

    @Override // ac2
    public final void f0(hc2 hc2Var, int i) {
        boolean z = hc2Var.getMessageObject().k.media instanceof agc;
        wu1 wu1Var = this.a;
        if (z) {
            long j = -((agc) hc2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (wu1Var.q6 != j) {
                wu1Var.presentFragment(wu1.ra(j));
            } else {
                wu1Var.t1.e(false, false);
            }
        }
        if (hc2Var.getMessageObject().k.media instanceof bgc) {
            wu1Var.presentFragment(ProfileActivity.m3(((bgc) hc2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(hc2 hc2Var, iqb iqbVar, int i, boolean z) {
        int i2;
        uq1 uq1Var;
        uq1 uq1Var2;
        vc4 vc4Var;
        wu1 wu1Var = this.a;
        iqb iqbVar2 = wu1Var.e;
        if (iqbVar2 != null) {
            long j = iqbVar.id;
            long j2 = iqbVar2.id;
            if (j == j2) {
                fr1 fr1Var = wu1Var.t1;
                if (fr1Var != null && i == 0) {
                    fr1Var.e(false, false);
                    return;
                } else {
                    if (hc2Var.getMessageObject() != null) {
                        wu1Var.k(i, hc2Var.getMessageObject().j1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !wu1Var.u8()) {
                return;
            }
        } else {
            i2 = i;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", iqbVar.id);
        if (i2 != 0) {
            bundle.putInt("message_id", i2);
        }
        tz1 tz1Var = wu1Var.g4;
        if (tz1Var != null) {
            z77 messageObject = hc2Var.getMessageObject();
            jfc jfcVar = (messageObject == null || messageObject.j1() <= 0) ? null : messageObject.k.fwd_from;
            if (jfcVar != null) {
                bnc bncVar = jfcVar.from_id;
                if ((bncVar instanceof snc) && bncVar.channel_id == iqbVar.id) {
                    int currentAccount = tz1Var.r.getCurrentAccount();
                    String str = tz1Var.y;
                    long E0 = z77.E0(messageObject.k);
                    int j1 = messageObject.j1();
                    long j3 = iqbVar.id;
                    int i3 = jfcVar.channel_post;
                    int g = sc4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        vc4Var = null;
                    } else {
                        vc4Var = new vc4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        vc4Var.k = E0;
                        vc4Var.l = j1;
                    }
                    if (vc4Var != null) {
                        oj3 oj3Var = sc4.h;
                        ze zeVar = new ze(currentAccount, (Object) vc4Var, (byte) 25);
                        oj3Var.b = bundle;
                        oj3Var.c = zeVar;
                    }
                }
            }
        }
        if (z) {
            t11 t11Var = wu1Var.Kc;
            if (t11Var != null) {
                t11Var.a(true);
                wu1Var.Kc = null;
            }
            if (hc2Var != null && hc2Var.getMessageObject() != null) {
                uq1Var2 = new uq1(wu1Var, hc2Var.getMessageObject().j1(), hc2Var, (byte) 0);
                wu1Var.Kc = uq1Var2;
                if (wu1Var.getMessagesController().C(bundle, wu1Var, hc2Var.getMessageObject(), uq1Var2)) {
                    return;
                }
                wu1 wu1Var2 = new wu1(bundle);
                if (uq1Var2 == null || i2 == 0) {
                    wu1Var.presentFragment(wu1Var2);
                    return;
                }
                uq1 uq1Var3 = uq1Var2;
                pm.i3(new ua7((Object) this, (Object) uq1Var3, (Object) iqbVar, i2, (Object) wu1Var2, (byte) 9), 5000L);
                uq1Var3.d();
                return;
            }
            uq1Var = null;
            wu1Var.Kc = null;
        } else {
            uq1Var = null;
        }
        uq1Var2 = uq1Var;
        if (wu1Var.getMessagesController().C(bundle, wu1Var, hc2Var.getMessageObject(), uq1Var2)) {
        }
    }

    @Override // ac2
    public final boolean g1(hc2 hc2Var, final p1d p1dVar, final boolean z) {
        int i;
        int i2;
        boolean z3 = z77.z3(hc2Var.getMessageObject().k);
        wu1 wu1Var = this.a;
        if (z3) {
            fac facVar = hc2Var.getMessageObject().k;
            long n = nth.n(facVar != null ? facVar.from_id : null);
            j41 b0 = j41.b0(wu1Var);
            i2 = ((e) wu1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, pm.X2(rf6.a0(null, null, 2131743498, nth.k(i2, n)))).k(true);
            return false;
        }
        if (!hc2Var.getMessageObject().q()) {
            fac facVar2 = hc2Var.getMessageObject().k;
            long n2 = nth.n(facVar2 != null ? facVar2.from_id : null);
            j41 b02 = j41.b0(wu1Var);
            i = ((e) wu1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, pm.X2(rf6.a0(null, null, 2131743499, nth.k(i, n2)))).k(true);
            return false;
        }
        if (!wu1Var.getUserConfig().p()) {
            j41.b0(wu1Var).Q(R.raw.star_premium_2, 36, pm.S2(rf6.M0(2131743475, null), -1, 2, new xt1(this, (byte) 4), null)).k(true);
            return false;
        }
        final long M = gd2.M(wu1Var.e, wu1Var.y8, true);
        final hba sendMessagesHelper = wu1Var.getSendMessagesHelper();
        final z77 messageObject = hc2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(z77.E0(messageObject.k)), Integer.valueOf(messageObject.j1()), Integer.valueOf(p1dVar.id));
        sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
        xfe xfeVar = new xfe();
        xfeVar.completed = new ArrayList<>();
        xfeVar.incompleted = new ArrayList<>();
        xfeVar.msg_id = messageObject.j1();
        xfeVar.peer = sendMessagesHelper.getMessagesController().n1(z77.E0(messageObject.k));
        if (z) {
            xfeVar.completed.add(Integer.valueOf(p1dVar.id));
        } else {
            xfeVar.incompleted.add(Integer.valueOf(p1dVar.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(xfeVar, new RequestDelegate() { // from class: x8a
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                hba hbaVar = hba.this;
                final boolean z2 = z;
                if (jxbVar == null) {
                    final wi7 messagesStorage = hbaVar.getMessagesStorage();
                    z77 z77Var = messageObject;
                    final long E0 = z77.E0(z77Var.k);
                    final int j1 = z77Var.j1();
                    final int i3 = p1dVar.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    tq3 tq3Var = messagesStorage.a;
                    final long j = M;
                    tq3Var.b(new Runnable() { // from class: ai7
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
                            wi7 wi7Var = wi7.this;
                            long j2 = E0;
                            int i4 = j1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z4 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = wi7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        fac TLdeserialize = fac.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        kvd.b(TLdeserialize, byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        mfc mfcVar = TLdeserialize.media;
                                        if (mfcVar instanceof kgc) {
                                            z77.p6(wi7Var.currentAccount, j4, (kgc) mfcVar, i5, z4, i6);
                                            sQLitePreparedStatement = wi7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                z77.G5(TLdeserialize);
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
                                                    qe4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (wi7Var.w0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (wi7Var.w0(5, j2)) {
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
                                if (wi7Var.w0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = wi7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            qe4.g(e, true);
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
                                        fac TLdeserialize2 = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        kvd.b(TLdeserialize2, byteBufferValue, j3);
                                        byteBufferValue.reuse();
                                        mfc mfcVar2 = TLdeserialize2.media;
                                        if (mfcVar2 instanceof kgc) {
                                            z77.p6(wi7Var.currentAccount, j4, (kgc) mfcVar2, i5, z4, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = wi7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        qe4.g(e, true);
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
                    hbaVar.getMessagesController().d4((g8d) tLObject, false);
                }
                pm.h3(new f84(hbaVar, hash, z2, (byte) 4));
            }
        });
        return true;
    }

    @Override // ac2
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        long j;
        ViewGroup viewGroup;
        float f;
        int i;
        h2a h2aVar;
        wj5 wj5Var;
        tz1 tz1Var;
        boolean z;
        long j2;
        tz1 tz1Var2;
        if (z77Var.g5() || z77Var.t4()) {
            i2a i2aVar = this.a.Ia;
            if (i2aVar == null || i2aVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!z77Var.c4()) {
                            j41.b0(this.a).w(R.drawable.tooltip_sound, rf6.M0(2131742922, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ia = new i2a(this.a.getParentActivity());
                i2a i2aVar2 = this.a.Ia;
                ym1 Pb = !z77Var.c4() ? this.a.Pb(z77Var, true) : null;
                bf2 Ob = !z77Var.c4() ? this.a.Ob(z77Var) : null;
                Activity activity = i2aVar2.a;
                g2a g2aVar = i2aVar2.c;
                i2aVar2.c0 = Pb;
                i2aVar2.d0 = Ob;
                h2a h2aVar2 = i2aVar2.R;
                if (h2aVar2 != null) {
                    g2aVar.removeView(h2aVar2);
                    i2aVar2.R = null;
                }
                i2aVar2.S = hc2Var;
                z77 messageObject = hc2Var.getMessageObject();
                i2aVar2.Q = messageObject;
                i2aVar2.W = messageObject != null && messageObject.u4();
                hc2 hc2Var2 = i2aVar2.S;
                i2aVar2.P = hc2Var2 != null ? hc2Var2.getResourcesProvider() : null;
                byte b = 27;
                if (i2aVar2.S != null) {
                    i2aVar2.Y = 0.0f;
                    i2aVar2.Z = hc2Var.h;
                    if (hc2Var.getParent() instanceof View) {
                        View view = (View) hc2Var.getParent();
                        i2aVar2.Y = view.getY() + i2aVar2.Y;
                        i2aVar2.Z = view.getY() + i2aVar2.Z;
                    }
                    int width = i2aVar2.S.getWidth();
                    int height = i2aVar2.S.getHeight();
                    if (i2aVar2.W) {
                        height = Math.min(pm.M(360.0f), Math.min(width, pm.q.y));
                    }
                    i2aVar2.O = height - i2aVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / pm.p);
                    j = 0;
                    f = 0.0f;
                    int i2 = height;
                    viewGroup = g2aVar;
                    h2a h2aVar3 = new h2a(i2aVar2, i2aVar2.getContext(), zhf.w0, i2aVar2.S.getResourcesProvider(), width, i2);
                    i2aVar2.R = h2aVar3;
                    i2aVar2.S.u0(h2aVar3);
                    i2aVar2.R.s0(i2aVar2.S);
                    i2aVar2.R.setDelegate(new bj5(b));
                    h2a h2aVar4 = i2aVar2.R;
                    z77 z77Var2 = i2aVar2.Q;
                    u77 currentMessagesGroup = i2aVar2.S.getCurrentMessagesGroup();
                    hc2 hc2Var3 = i2aVar2.S;
                    h2aVar4.P3(z77Var2, currentMessagesGroup, hc2Var3.I, hc2Var3.H, false, false);
                    if (!i2aVar2.W) {
                        m60 m60Var = new m60();
                        i2aVar2.a0 = m60Var;
                        h2a h2aVar5 = i2aVar2.R;
                        m60Var.i = h2aVar5;
                        h2aVar5.ud = m60Var;
                        if (h2aVar5.getSeekBarWaveform() != null) {
                            y2a seekBarWaveform = i2aVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = i2aVar2.s;
                            hc2 hc2Var4 = seekBarWaveform.n;
                            if (hc2Var4 != null) {
                                hc2Var4.invalidate();
                            }
                        }
                    }
                    i2aVar2.L = false;
                    viewGroup.addView(i2aVar2.R, new FrameLayout.LayoutParams(i2aVar2.S.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = g2aVar;
                    f = 0.0f;
                    i = 360;
                }
                TextureView textureView = i2aVar2.T;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    i2aVar2.T = null;
                }
                if (i2aVar2.W) {
                    i2aVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    i2aVar2.T = textureView2;
                    viewGroup.addView(textureView2, 0, g2i.c(i, i));
                }
                bof bofVar = MediaController.x().m0;
                if (bofVar != null) {
                    bofVar.f0();
                }
                bof bofVar2 = i2aVar2.x;
                if (bofVar2 != null) {
                    bofVar2.f0();
                    i2aVar2.x.l0();
                    i2aVar2.x = null;
                }
                hc2 hc2Var5 = i2aVar2.S;
                if (hc2Var5 != null && hc2Var5.getMessageObject() != null) {
                    le4.I(i2aVar2.S.getMessageObject().K1);
                    File L = le4.L(i2aVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        le4.I(i2aVar2.S.getMessageObject().K1);
                        L = le4.P(i2aVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && i2aVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(i2aVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        i2aVar2.x = new bof();
                        qr9 h = i2aVar2.W ? qr9.h(i2aVar2.S.getMessageObject(), L) : null;
                        i2aVar2.X = h;
                        if (h != null) {
                            i2aVar2.x.A0(Collections.singletonList(h));
                        }
                        bof bofVar3 = i2aVar2.x;
                        bofVar3.N = new g88(i2aVar2, (byte) 22);
                        if (i2aVar2.a0 != null) {
                            bofVar3.O = new fx6(i2aVar2, b);
                        }
                        if (i2aVar2.W) {
                            bofVar3.z0(i2aVar2.T);
                        }
                        i2aVar2.x.i0(Uri.fromFile(L), "other");
                        i2aVar2.x.g0();
                        cv3 cv3Var = i2aVar2.I;
                        if (cv3Var != null) {
                            cv3Var.s = i2aVar2.x;
                            cv3Var.a();
                        }
                    }
                    wu1 wu1Var = this.a;
                    wu1Var.showDialog(wu1Var.Ia);
                    return false;
                }
                wj5 wj5Var2 = i2aVar2.y;
                if (wj5Var2 != null) {
                    viewGroup.removeView(wj5Var2);
                    i2aVar2.y = null;
                }
                z77 z77Var3 = i2aVar2.Q;
                boolean z2 = z77Var3 != null && z77Var3.c4();
                z77 z77Var4 = i2aVar2.Q;
                if (z77Var4 != null && z77.E0(z77Var4.k) != zhf.h(i2aVar2.Q.K1).e()) {
                    wj5 wj5Var3 = new wj5(activity, 3);
                    i2aVar2.y = wj5Var3;
                    wj5Var3.r(true);
                    if (z2) {
                        long E0 = z77.E0(i2aVar2.Q.k);
                        z77 z77Var5 = i2aVar2.Q;
                        String str = "";
                        if (E0 > j) {
                            s8d b2 = gg7.w1(z77Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = iif.k(b2, true);
                            }
                        } else {
                            iqb O0 = gg7.w1(z77Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        i2aVar2.y.v(pm.X2(rf6.a0(null, null, i2aVar2.W ? 2131743003 : 2131742923, str)));
                    } else {
                        i2aVar2.y.v(pm.X2(rf6.M0(i2aVar2.W ? 2131743004 : 2131742924, null)));
                    }
                    i2aVar2.y.s(12.0f);
                    i2aVar2.y.setPadding(pm.M((z2 || i2aVar2.S.I) ? f : 6.0f), 0, 0, 0);
                    boolean z3 = i2aVar2.W;
                    wj5 wj5Var4 = i2aVar2.y;
                    if (z3) {
                        wj5Var4.q(0.5f, f);
                        wj5Var = i2aVar2.y;
                        wj5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        wj5Var4.q(f, pm.M(34.0f));
                        wj5Var = i2aVar2.y;
                        wj5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    wj5Var.x(14.0f);
                    wj5 wj5Var5 = i2aVar2.y;
                    wj5Var5.h = wj5.a(wj5Var5.getText(), i2aVar2.y.getTextPaint());
                    boolean z4 = i2aVar2.W;
                    wj5 wj5Var6 = i2aVar2.y;
                    hc2 hc2Var6 = i2aVar2.S;
                    if (z4) {
                        viewGroup.addView(wj5Var6, g2i.d((int) ((hc2Var6.getWidth() / pm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((i2aVar2.S.getHeight() + i2aVar2.O) / pm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(wj5Var6, g2i.d((int) ((hc2Var6.getWidth() / pm.p) * 0.6f), 150.0f, 17, ((((i2aVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + i2aVar2.S.getBoundsLeft()) / pm.p) + 1.0f, ((-75.0f) - ((i2aVar2.S.getHeight() / pm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    i2aVar2.y.y();
                }
                TextView textView = i2aVar2.H;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    i2aVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                i2aVar2.H = textView2;
                textView2.setTextColor(-1);
                i2aVar2.H.setTypeface(pm.o());
                boolean o = ave.I.o();
                TextView textView3 = i2aVar2.H;
                if (o) {
                    textView3.setBackground(ave.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(ave.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                i2aVar2.H.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(6.0f));
                u8i.a(i2aVar2.H);
                i2aVar2.H.setText(rf6.M0(z2 ? 2131742928 : 2131742925, null));
                i2aVar2.H.setOnClickListener(new d2a(i2aVar2, (byte) 1));
                viewGroup.addView(i2aVar2.H, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (h2aVar = i2aVar2.R) != null && h2aVar.getMessageObject() != null && i2aVar2.R.getMessageObject().k != null) {
                    i2aVar2.R.getMessageObject().k.media_unread = false;
                    i2aVar2.R.invalidate();
                }
                wu1 wu1Var2 = this.a;
                wu1Var2.showDialog(wu1Var2.Ia);
                return false;
            }
        } else {
            if (z77.f5(z77Var.k) || z77Var.u4()) {
                if (hc2Var.T2()) {
                    float voiceHeaderTop = hc2Var.getVoiceHeaderTop() + hc2Var.getY();
                    wu1 wu1Var3 = this.a;
                    if (voiceHeaderTop >= wu1Var3.Y9) {
                        wu1Var3.ga = z77Var.j1();
                        this.a.ha = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(z77Var);
                if (!Q) {
                    this.a.ga = 0;
                }
                MediaController.x().q0(Q ? this.a.p6(z77Var, false) : null, false);
                if (Q && (tz1Var = this.a.g4) != null) {
                    tz1Var.a(z77Var, "open_media", sc4.f(z77Var), null, true);
                }
                return Q;
            }
            if (z77Var.W3()) {
                MediaController x = MediaController.x();
                ArrayList G = this.a.H0.G();
                wu1 wu1Var4 = this.a;
                long j3 = wu1Var4.i7;
                boolean z5 = !wu1Var4.H0.R;
                if (wu1Var4.B4) {
                    long b3 = wu1Var4.b();
                    z = z5;
                    j2 = b3;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean m0 = x.m0(G, z77Var, j3, z, null, j2);
                if (m0 && (tz1Var2 = this.a.g4) != null) {
                    tz1Var2.a(z77Var, "open_media", sc4.f(z77Var), null, true);
                }
                return m0;
            }
        }
        return false;
    }

    public final void h(hc2 hc2Var, s8d s8dVar) {
        if (s8dVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", s8dVar.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, hc2Var.getMessageObject(), null)) {
                eVar.presentFragment(new wu1(bundle));
            }
        }
    }

    @Override // ac2
    public final boolean h1() {
        wu1 wu1Var = this.a;
        return wu1Var.q1.getMeasuredWidth() > wu1Var.q1.getMeasuredHeight();
    }

    @Override // ac2, tl1
    public final boolean i() {
        return false;
    }

    @Override // ac2
    public final void i0(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        jfc jfcVar = messageObject.k.fwd_from;
        if (jfcVar == null || TextUtils.isEmpty(jfcVar.psa_type)) {
            return;
        }
        String N0 = rf6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = rf6.M0(2131746125, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        z77.d(spannableStringBuilder, false);
        u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
        wu1 wu1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((r77) arrayList.get(i)).l & 1) != 0) {
                    z77 z77Var = (z77) currentMessagesGroup.d.get(i);
                    if (z77Var != messageObject) {
                        int childCount = wu1Var.E0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = wu1Var.E0.getChildAt(i2);
                            if (childAt instanceof hc2) {
                                hc2 hc2Var2 = (hc2) childAt;
                                if (z77Var.U(hc2Var2.getMessageObject())) {
                                    hc2Var = hc2Var2;
                                }
                            }
                        }
                        messageObject = z77Var;
                    }
                } else {
                    i++;
                }
            }
        }
        wu1Var.Cc(messageObject, spannableStringBuilder, 1);
        hc2Var.d4(1, false, true);
    }

    @Override // ac2
    public final boolean i1(z77 z77Var) {
        nt1 nt1Var;
        wu1 wu1Var = this.a;
        if (wu1Var.Pb != 0 && z77Var.j1() == wu1Var.Pb && z77.E0(z77Var.k) == wu1Var.q6 && wu1Var.k4 == 0) {
            return true;
        }
        return (z77.E0(z77Var.k) == 1271266957 || ((nt1Var = wu1Var.H0) != null && nt1Var.R)) && wu1Var.k4 != 7;
    }

    @Override // ac2
    public final void i2() {
        wu1 wu1Var = this.a;
        if (!wu1Var.getUserConfig().p()) {
            j41.b0(wu1Var).Q(R.raw.star_premium_2, 36, pm.S2(rf6.H(',', "UnlockSimilarChannelsPremium", wu1Var.getMessagesController().r4.j2.f()), -1, 0, new xt1(this, (byte) 3), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", wu1Var.q6);
        bundle.putInt("start_from", 10);
        wu1Var.presentFragment(new jq6(bundle, wu1Var.t1.getSharedMediaPreloader()));
    }

    public final void j(iqb iqbVar) {
        if (iqbVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", iqbVar.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // ac2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j0(hc2 hc2Var, boolean z) {
        z77 messageObject;
        u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (z77) arrayList.get(0);
                if (messageObject != null) {
                    wu1 wu1Var = this.a;
                    boolean z2 = !wu1Var.zd && messageObject.j1() == wu1Var.yd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - wu1Var.Ad > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = hc2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // ac2
    public final boolean j1(hc2 hc2Var, int i) {
        wu1 wu1Var = this.a;
        return wu1Var.Gc != 0 && hc2Var.getMessageObject() != null && wu1Var.Gc == hc2Var.getMessageObject().j1() && wu1Var.Hc == i;
    }

    @Override // ac2
    public final bte j2() {
        return this.a.D9;
    }

    public final void k(s8d s8dVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (s8dVar != null) {
            long j = s8dVar.id;
            if (j != 489000) {
                q9d q9dVar = s8dVar.photo;
                int i4 = 0;
                if (q9dVar == null || (q9dVar instanceof s9d)) {
                    z = false;
                }
                wu1 wu1Var = this.a;
                s8d s8dVar2 = wu1Var.f;
                if (s8dVar2 != null && s8dVar2.id == j && wu1Var.k4 == 0 && wu1Var.t1 != null) {
                    i3 = ((e) wu1Var).currentAccount;
                    if (zs0.m0(i3, s8dVar.id) != null) {
                        wu1Var.t1.e(false, false);
                        return;
                    }
                } else if (s8dVar.bot) {
                    i = ((e) wu1Var).currentAccount;
                    zs0 m0 = zs0.m0(i, s8dVar.id);
                    if (m0 != null) {
                        wu1Var.presentFragment(m0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", s8dVar.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                s8d s8dVar3 = wu1Var.f;
                if (s8dVar3 != null && s8dVar3.id == s8dVar.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = wu1Var.getParentActivity();
                i2 = ((e) wu1Var).classGuid;
                pm.l3(parentActivity, i2);
                wu1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // ac2
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        wu1 wu1Var = this.a;
        if (wu1Var.l8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (wu1Var.getParentActivity() != null) {
            if (wu1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        wu1Var.za(null, tL_inlineButtonTypeUrl.url, true, hc2Var, hc2Var.getMessageObject());
                        try {
                            hc2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                sy0 sy0Var = new sy0(1, (wue) wu1Var.Na, (Context) wu1Var.getParentActivity(), false);
                sy0Var.D();
                sy0Var.R = str;
                sy0Var.S = false;
                sy0Var.T = true;
                CharSequence[] charSequenceArr = {rf6.M0(2131751690, null)};
                cj cjVar = new cj((Object) wu1Var, (Object) str, (byte) 3);
                sy0Var.O = charSequenceArr;
                sy0Var.N = cjVar;
                wu1Var.showDialog(sy0Var);
            }
        }
    }

    @Override // ac2
    public final void k2(hc2 hc2Var) {
        this.a.Wa(hc2Var);
    }

    @Override // ac2
    public final void m() {
        org.telegram.messenger.a.t();
        boolean z = n21.a;
        org.telegram.messenger.a.q();
        j4h.u(this.a.getParentActivity(), n21.g);
    }

    @Override // ac2
    public final void m0(hc2 hc2Var, int i, int i2) {
        z77 messageObject;
        uxb V0;
        String str;
        wu1 wu1Var = this.a;
        wj5 wj5Var = wu1Var.T1;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
        if (wu1Var.getParentActivity() == null || (messageObject = hc2Var.getMessageObject()) == null || (V0 = messageObject.V0()) == null || V0.country == null) {
            return;
        }
        try {
            str = new Locale("", V0.country).getDisplayCountry(rf6.D0().y);
        } catch (Exception e) {
            qe4.g(e, true);
            str = V0.country;
        }
        wj5 wj5Var2 = new wj5(wu1Var.getParentActivity(), 3);
        wj5Var2.r(true);
        wj5Var2.O = Layout.Alignment.ALIGN_NORMAL;
        wj5Var2.d = -1L;
        wj5Var2.a0 = true;
        wj5Var2.e = true;
        wj5Var2.s(12.0f);
        wu1Var.T1 = wj5Var2;
        wj5Var2.u0 = new xi1(this, wj5Var2, (byte) 23);
        wj5Var2.v(pm.X2(rf6.a0(null, null, 2131750771, str)));
        wu1Var.T1.l(wu1Var.P, null);
        wu1Var.q1.addView(wu1Var.T1, g2i.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        wu1Var.q1.post(new rq1((Object) this, (Object) hc2Var, i2, i, (byte) 2));
    }

    @Override // ac2
    public final void m1(hc2 hc2Var, boolean z) {
        e(hc2Var, z, false, false);
    }

    @Override // ac2
    public final void n1(w77 w77Var) {
        StaticLayout staticLayout = w77Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = w77Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new qk2(w77Var.O, charSequence, false), 0, spannableString.length(), 33);
        pm.g(spannableString);
        j41.b0(this.a).i(rf6.M0(2131751945, null)).j();
    }

    @Override // ac2
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
        this.a.v6(hc2Var, rqcVar, z, f, f2);
    }

    @Override // ac2
    public final void q(hc2 hc2Var) {
        wu1 wu1Var = this.a;
        wu1Var.getNotificationCenter().k(ws7.t3, Long.valueOf(wu1Var.q6), hc2Var);
    }

    @Override // ac2
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        z77 messageObject;
        fac facVar;
        trc trcVar;
        if (hc2Var != null && wjcVar != null) {
            wu1 wu1Var = this.a;
            if (wu1Var.getParentActivity() != null && (messageObject = hc2Var.getMessageObject()) != null && (facVar = messageObject.k) != null && messageObject.z2 != null && (trcVar = facVar.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    bo9 bo9Var = (bo9) arrayList2.get(i);
                    if (bo9Var instanceof oo9) {
                        arrayList.add(((oo9) bo9Var).w0);
                    } else if (bo9Var instanceof ap9) {
                        arrayList.add(((ap9) bo9Var).w0);
                    } else if (bo9Var instanceof go9) {
                        ArrayList arrayList3 = ((go9) bo9Var).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((vn9) obj).b);
                        }
                    } else if (bo9Var instanceof so9) {
                        ArrayList arrayList4 = ((so9) bo9Var).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((vn9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(wjcVar);
                if (indexOf >= 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.U1(null, wu1Var, null);
                    return q0.n1(null, null, null, null, null, null, null, indexOf, new vt1(wu1Var, arrayList), null, 0L, 0L, 0L, true, new ut1(trcVar, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // ac2
    public final void q1(hc2 hc2Var, int i) {
        int i2;
        int i3;
        mfc mfcVar;
        zcd zcdVar;
        e0d e0dVar;
        fac facVar;
        mfc mfcVar2;
        s8d s8dVar;
        String f;
        int i4;
        s8d s8dVar2;
        int i5;
        tcd tcdVar;
        agc agcVar;
        z77 messageObject = hc2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            t11 t11Var = this.a.Kc;
            if (t11Var != null) {
                t11Var.a(true);
            }
            this.a.Kc = hc2Var.getMessageObject() != null ? new eu1(this, hc2Var, (byte) 2) : null;
            wu1 wu1Var = this.a;
            final t11 t11Var2 = wu1Var.Kc;
            final Activity parentActivity = wu1Var.getParentActivity();
            final wue resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            t11Var2.d();
            t11Var2.b = new no0(atomicBoolean, (byte) 0);
            mfc mfcVar3 = messageObject.k.media;
            if (mfcVar3 instanceof bgc) {
                bgc bgcVar = (bgc) mfcVar3;
                agcVar = new agc();
                agcVar.prize_description = bgcVar.prize_description;
                agcVar.months = bgcVar.months;
                agcVar.quantity = bgcVar.winners_count + bgcVar.unclaimed_count;
                agcVar.only_new_subscribers = bgcVar.only_new_subscribers;
                agcVar.until_date = bgcVar.until_date;
                agcVar.stars = bgcVar.stars;
                agcVar.flags = bgcVar.flags;
            } else {
                agcVar = (agc) mfcVar3;
            }
            final agc agcVar2 = agcVar;
            final String b2 = x3h.b(messageObject);
            iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(-messageObject.d1()));
            final boolean z = O0 != null && gd2.V(O0);
            final long j = messageObject.k.date * 1000;
            fp0.e(messageObject, new yjf(atomicBoolean, t11Var2, z, b2, j, agcVar2, parentActivity, resourceProvider) { // from class: oo0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ t11 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ agc e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ wue g;

                {
                    this.e = agcVar2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // yjf
                public final void a(Object obj) {
                    eqd eqdVar = (eqd) obj;
                    if (this.a.get()) {
                        return;
                    }
                    this.b.b();
                    boolean z2 = eqdVar instanceof fqd;
                    boolean z3 = this.c;
                    String str = this.d;
                    agc agcVar3 = this.e;
                    Activity activity = this.f;
                    wue wueVar = this.g;
                    if (z2) {
                        x3h.d(z3, str, (fqd) eqdVar, agcVar3, activity, wueVar);
                    } else if (eqdVar instanceof gqd) {
                        x3h.e(z3, str, (gqd) eqdVar, agcVar3, activity, wueVar);
                    }
                }
            }, new ho0(atomicBoolean, t11Var2, (byte) 0));
            return;
        }
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = n21.a;
            org.telegram.messenger.a.q();
            j4h.u(this.a.getParentActivity(), n21.g);
            return;
        }
        if (i == 84) {
            this.a.Va(hc2Var);
            return;
        }
        if (i == 80) {
            wu1 wu1Var2 = this.a;
            eo eoVar = do8.K1;
            if (wu1Var2.getParentActivity() != null) {
                wu1Var2.showDialog(new do8(wu1Var2.getContext(), wu1Var2.getCurrentAccount(), messageObject, wu1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            mfc mfcVar4 = messageObject.k.media;
            if (mfcVar4 == null || (tcdVar = mfcVar4.webpage) == null || tcdVar.cached_page == null) {
                return;
            }
            tz1 tz1Var = this.a.g4;
            if (tz1Var != null) {
                String str = tcdVar.url;
                bd4 bd4Var = tz1Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(bd4Var.a) || uptimeMillis - bd4Var.b >= 1000) {
                    bd4Var.a = str;
                    bd4Var.b = uptimeMillis;
                    tz1Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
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
                s8dVar2 = gg7.w1(i5).b2(Long.valueOf(j2));
            } else {
                s8dVar2 = null;
            }
            wu1 wu1Var3 = this.a;
            mfc mfcVar5 = messageObject.k.media;
            String str2 = mfcVar5.phone_number;
            String str3 = mfcVar5.vcard;
            String str4 = mfcVar5.first_name;
            String str5 = mfcVar5.last_name;
            if (s8dVar2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", s8dVar2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                wu1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = pm.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                wu1Var3.showDialog(new vc8(wu1Var3, null, s8dVar2, null, file, oc8.i(str2, false), str4, str5, wu1Var3.Na));
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new wu1(dd8.i(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                s8dVar = gg7.w1(i4).b2(Long.valueOf(j3));
            } else {
                s8dVar = null;
            }
            if (s8dVar != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    f = messageObject.a2.toString();
                } else if (TextUtils.isEmpty(s8dVar.phone)) {
                    String str6 = z77.s1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? oc8.g().f(str6) : rf6.M0(2131747364, null);
                } else {
                    f = loa.m(new StringBuilder("+"), s8dVar.phone, oc8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", s8dVar.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new nu2(bundle2));
                return;
            }
            return;
        }
        if (i == 23 || i == 24) {
            boolean z3 = i == 24;
            fac facVar2 = messageObject.k;
            tcd tcdVar2 = (facVar2 == null || (mfcVar = facVar2.media) == null) ? null : mfcVar.webpage;
            if (tcdVar2 == null || tcdVar2.url == null) {
                return;
            }
            Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(tcdVar2.url);
            t11 t11Var3 = this.a.Kc;
            if (t11Var3 != null) {
                t11Var3.a(true);
            }
            this.a.Kc = hc2Var.getMessageObject() != null ? new eu1(this, hc2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (cw6.e0(i2).r0(group) == null) {
                    this.a.Kc.d();
                    fce fceVar = new fce();
                    c7c c7cVar = new c7c();
                    c7cVar.short_name = group;
                    fceVar.stickerset = c7cVar;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Kc.b = new ze((Object) this, ConnectionsManager.getInstance(i3).sendRequest(fceVar, new x91(this, z3, b)), (byte) 22);
                    return;
                }
            }
            j4h.t(this.a.getParentActivity(), Uri.parse(tcdVar2.url), true, true, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        if (messageObject.E4()) {
            this.a.ja(messageObject, false, false);
            if (messageObject.T0 != null) {
                t11 t11Var4 = this.a.Kc;
                if (t11Var4 != null) {
                    t11Var4.a(true);
                }
                this.a.Kc = hc2Var.getMessageObject() != null ? new eu1(this, hc2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                wu1 wu1Var4 = this.a;
                j4h.t(parentActivity2, parse, true, false, false, wu1Var4.Kc, null, false, wu1Var4.getMessagesController().r4.S2.f, false, false);
                return;
            }
            return;
        }
        tcd e2 = messageObject.e2();
        if (e2 == null && (facVar = messageObject.k) != null && (mfcVar2 = facVar.media) != null) {
            e2 = mfcVar2.webpage;
        }
        tcd tcdVar3 = e2;
        if (tcdVar3 != null) {
            if (tcdVar3.attributes != null) {
                for (int i6 = 0; i6 < tcdVar3.attributes.size(); i6++) {
                    if ((tcdVar3.attributes.get(i6) instanceof zcd) && (e0dVar = (zcdVar = (zcd) tcdVar3.attributes.get(i6)).storyItem) != null) {
                        e0dVar.dialogId = nth.n(zcdVar.peer);
                        zcdVar.storyItem.messageId = messageObject.j1();
                        zcdVar.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), zcdVar.storyItem, b9b.a(this.a.E0));
                        return;
                    }
                }
            }
            if (this.a.Ea(tcdVar3.url, hc2Var, null, messageObject.j1(), 2)) {
                return;
            }
            t11 t11Var5 = this.a.Kc;
            if (t11Var5 != null) {
                t11Var5.a(true);
            }
            this.a.Kc = hc2Var.getMessageObject() != null ? new eu1(this, hc2Var, b3) : null;
            j4h.t(this.a.getParentActivity(), Uri.parse(tcdVar3.url), true, true, false, this.a.Kc, null, false, true, false, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0671, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0737, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x077c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // ac2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
        tz1 tz1Var;
        int i;
        z77 z77Var;
        boolean z2;
        z77 z77Var2;
        long j;
        long j2;
        long j3;
        File file;
        boolean z3;
        iqb iqbVar;
        fac facVar;
        mfc mfcVar;
        tcd tcdVar;
        int i2;
        z77 messageObject = hc2Var.getMessageObject();
        int i3 = messageObject.D;
        fac facVar2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            mfc mfcVar2 = facVar2.media;
            e0d e0dVar = mfcVar2.storyItem;
            if (e0dVar == null || (e0dVar instanceof g0d)) {
                return;
            }
            e0dVar.dialogId = nth.n(mfcVar2.peer);
            e0dVar.messageId = messageObject.j1();
            e0dVar.messageType = 2;
            h9b.b(e0dVar, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, b9b.a(this.a.E0));
            return;
        }
        if (z77.Z4(facVar2)) {
            i2 = ((e) this.a).currentAccount;
            if (ls3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.A4()) {
            this.a.f6(hc2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.B4()) {
            return;
        }
        byte b = 0;
        if (z && (facVar = messageObject.k) != null && (mfcVar = facVar.media) != null && (tcdVar = mfcVar.webpage) != null && !TextUtils.isEmpty(tcdVar.url)) {
            String str = messageObject.k.media.webpage.url;
            pm.L0(str, false);
            if (this.a.Ea(str, hc2Var, null, messageObject.j1(), 2)) {
                return;
            }
            t11 t11Var = this.a.Kc;
            if (t11Var != null) {
                t11Var.a(true);
            }
            this.a.Kc = hc2Var.getMessageObject() != null ? new eu1(this, hc2Var, b) : null;
            j4h.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        byte b2 = 14;
        byte b3 = 3;
        if (messageObject.h3()) {
            au1 au1Var = new au1(this, messageObject, b);
            mfc s1 = z77.s1(messageObject.k);
            pfc pfcVar = (pfc) (pfc.class.isInstance(s1) ? (mfc) pfc.class.cast(s1) : null);
            if (pfcVar == null || !TextUtils.equals("🎲", pfcVar.emoticon)) {
                au1Var.run();
                return;
            }
            gg7 messagesController = this.a.getMessagesController();
            se7 se7Var = new se7(this, messageObject, au1Var, b2);
            kmd kmdVar = messagesController.u5;
            if (kmdVar != null) {
                se7Var.a(Boolean.valueOf(kmdVar instanceof lmd));
                return;
            }
            ArrayList arrayList = messagesController.t5;
            if (arrayList != null) {
                arrayList.add(se7Var);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.t5 = arrayList2;
            arrayList2.add(se7Var);
            messagesController.getConnectionsManager().sendRequestTyped(new e9e(b3), new mc(b), new mb7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.S2() && (!messageObject.R2() || (this.a.gb.e.containsKey(by3.p(z77.V(messageObject.I0()))) && this.a.f != null))) || messageObject.j4()) {
            this.a.tb(hc2Var);
            wu1 wu1Var = this.a;
            wu1Var.gb.k(hc2Var, wu1Var, true);
            this.a.E0.P0(false);
            return;
        }
        if (messageObject.C5()) {
            ym1 Pb = this.a.Pb(messageObject, false);
            bf2 Ob = this.a.Ob(messageObject);
            hc2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = zhf.w0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.i1 = new ez9(parentActivity, null);
                ju5 ju5Var = new ju5((byte) 23, parentActivity, d);
                d.d = ju5Var;
                ju5Var.setBackgroundDrawable(d.n0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new o2a(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, g2i.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new jx0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.N0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                t30 t30Var = new t30((byte) 7, parentActivity, d);
                d.J = t30Var;
                t30Var.setTitleColor(-1);
                d.J.setSubtitleColor(-1);
                d.J.setBackgroundColor(2130706432);
                d.J.setOccupyStatusBar(true);
                d.J.K(1090519039, false);
                d.J.L(-1, false);
                d.J.setBackButtonImage(R.drawable.ic_ab_back);
                d.J.setTitleRightMargin(pm.M(70.0f));
                d.e.addView(d.J, g2i.c(-2.0f, -1));
                d.J.setActionBarMenuOnItemClick(new po8(d, (byte) 18));
                wj5 wj5Var = new wj5(parentActivity, 1);
                d.r = wj5Var;
                wj5Var.p(1.0f, -26.0f);
                d.r.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                d.e.addView(d.r, g2i.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                a2a a2aVar = new a2a(d, parentActivity);
                d.n = a2aVar;
                d.e.addView(a2aVar, g2i.d(ws7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                je8 je8Var = new je8(d, (byte) 17);
                d.W = new b2a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.V = view2;
                view2.setBackgroundColor(2130706432);
                d.W.addView(d.V, g2i.e(-1, -1, ws7.D1));
                kpa kpaVar = new kpa(d.e.getContext());
                d.U = kpaVar;
                kpaVar.setTextColor(-1);
                d.U.setGravity(53);
                d.U.setTextSize(14);
                d.U.setImportantForAccessibility(2);
                d.W.addView(d.U, g2i.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                ti8 ti8Var = new ti8((byte) 7, parentActivity, d);
                d.T = ti8Var;
                kof kofVar = new kof(ti8Var);
                d.S = kofVar;
                kofVar.z = pm.M(2.0f);
                kof kofVar2 = d.S;
                kofVar2.k = 872415231;
                kofVar2.l = 872415231;
                kofVar2.m = -1;
                kofVar2.n = -1;
                kofVar2.A = 1509949439;
                kofVar2.j = je8Var;
                d.W.addView(d.T);
                d.e.addView(d.W, g2i.e(-1, 48, 80));
                qg8 qg8Var = new qg8(null, new j63(), (byte) 1);
                d.a0 = qg8Var;
                qg8Var.j0 = true;
                qg8Var.h0 = false;
                di8 di8Var = new di8(d.e.getContext());
                d.b0 = di8Var;
                di8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: w1a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new ci8(parentActivity, secretMediaViewer.c0, secretMediaViewer.a0, new dr0(secretMediaViewer, (byte) 3), new v1a());
                    }
                });
                d.b0.setVisibility(4);
                if (!d.y1) {
                    d.y1 = true;
                    d.b0.setLayerType(2, null);
                    d.b0.getCurrentView().setLayerType(2, null);
                    d.b0.getNextView().setLayerType(2, null);
                }
                ImageView imageView = new ImageView(parentActivity);
                d.X = imageView;
                imageView.setBackground(ave.I(pm.M(64.0f), 1711276032));
                vk8 vk8Var = new vk8(28);
                d.Y = vk8Var;
                vk8Var.setCallback(d.X);
                d.X.setImageDrawable(d.Y);
                d.X.setScaleType(ImageView.ScaleType.CENTER);
                d.X.setScaleX(0.6f);
                d.X.setScaleY(0.6f);
                d.X.setAlpha(0.0f);
                d.X.setPivotX(pm.M(32.0f));
                d.X.setPivotY(pm.M(32.0f));
                d.e.addView(d.X, g2i.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                pm.j2();
                imageReceiver.n0(d.e);
                imageReceiver.Y0 = true;
                lte m = d.a0.m(d.d.getContext());
                pm.F2(m);
                d.e.addView(m);
                d.a0.Q(d.e);
                d.a0.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.pb, Pb, Ob);
            return;
        }
        if (z77.T2(messageObject.I0()) && z77.o1(messageObject.I0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(z77.o1(messageObject.I0()));
            wu1 wu1Var2 = this.a;
            l04 l04Var = new l04(wu1Var2, wu1Var2.getParentActivity(), this.a.Na, arrayList3);
            boolean g8 = this.a.g8();
            l04Var.j0 = g8;
            l04Var.h = g8;
            this.a.showDialog(l04Var);
            return;
        }
        if (z77.n1(messageObject.k) != null) {
            l7b l7bVar = new l7b(this.a.getParentActivity(), this.a, z77.n1(messageObject.k), null, (this.a.h1.getVisibility() == 0 || !((iqbVar = this.a.e) == null || gd2.t(iqbVar))) ? null : this.a.e0, this.a.Na);
            boolean g82 = this.a.g8();
            l7bVar.j0 = g82;
            l7bVar.h = g82;
            this.a.showDialog(l7bVar);
            return;
        }
        if (z77.Z4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.o5()) || z77.H3(messageObject.k))) {
            if (messageObject.E4()) {
                if (z77.H3(messageObject.k) || z77.f4(messageObject.k)) {
                    byte b4 = 1;
                    this.a.ja(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        t11 t11Var2 = this.a.Kc;
                        if (t11Var2 != null) {
                            t11Var2.a(true);
                        }
                        this.a.Kc = hc2Var.getMessageObject() != null ? new eu1(this, hc2Var, b4) : null;
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        wu1 wu1Var3 = this.a;
                        j4h.t(parentActivity2, parse, true, false, false, wu1Var3.Kc, null, false, wu1Var3.getMessagesController().r4.S2.f, false, false);
                        return;
                    }
                    return;
                }
                if (z77.Z4(messageObject.k)) {
                    this.a.ja(messageObject, true, false);
                }
            }
            if (messageObject.P0() > 0.0d && messageObject.q2() > 0 && !messageObject.s3) {
                messageObject.c0 = (float) (messageObject.q2() / messageObject.P0());
            }
            if (!this.a.Ha(hc2Var, messageObject) || (tz1Var = this.a.g4) == null) {
                return;
            }
            tz1Var.a(messageObject, "open_media", sc4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Pb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    le4 fileLoader = this.a.getFileLoader();
                    fac facVar3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = le4.P(facVar3, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity3 = this.a.getParentActivity();
                    org.telegram.messenger.a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                this.a.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                this.a.L4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (pm.L1(this.a)) {
                boolean Q3 = messageObject.Q3();
                wu1 wu1Var4 = this.a;
                if (!Q3) {
                    vg6 vg6Var = new vg6(wu1Var4.h == null ? 3 : 0);
                    vg6Var.P0 = this.a;
                    vg6Var.O0(messageObject);
                    this.a.presentFragment(vg6Var);
                    return;
                }
                iqb iqbVar2 = wu1Var4.e;
                if (iqbVar2 != null && !gd2.n(iqbVar2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                vg6 vg6Var2 = new vg6(i4);
                vg6Var2.P0 = this.a;
                vg6Var2.O0(messageObject);
                this.a.presentFragment(vg6Var2);
                return;
            }
            return;
        }
        if (i6 != 9 && i6 != 0) {
            return;
        }
        if (messageObject.M0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                le4 fileLoader2 = this.a.getFileLoader();
                fac facVar4 = messageObject.k;
                fileLoader2.getClass();
                z3 = true;
                File P = le4.P(facVar4, false, true);
                if (P.exists()) {
                    file = P;
                }
            } else {
                z3 = true;
            }
            zue r = ave.r(file, messageObject.M0(), null, z3);
            wu1 wu1Var5 = this.a;
            if (r != null) {
                wu1Var5.presentFragment(new kxe(r));
                return;
            }
            wu1Var5.S4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer q0 = PhotoViewer.q0();
            wu1 wu1Var6 = this.a;
            q0.U1(null, wu1Var6, wu1Var6.Na);
            PhotoViewer q02 = PhotoViewer.q0();
            wu1 wu1Var7 = this.a;
            if (messageObject.D != 0) {
                j = wu1Var7.q6;
                j2 = wu1Var7.i7;
                j3 = wu1Var7.b();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            z77Var = messageObject;
            q02.m1(z77Var, wu1Var7, j, j2, j3, this.a.pb);
            z2 = true;
        } else {
            z77Var = messageObject;
            z2 = false;
        }
        Pattern pattern = ip6.a;
        String U0 = z77Var.U0();
        if (!"md".equalsIgnoreCase(U0) && !"mkd".equalsIgnoreCase(U0) && !"mdwn".equalsIgnoreCase(U0) && !"mkdn".equalsIgnoreCase(U0) && !"mdown".equalsIgnoreCase(U0) && !"markdown".equalsIgnoreCase(U0)) {
            String y1 = z77Var.y1();
            if (y1 != null) {
                String lowerCase = y1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!ip6.g(z77Var)) {
                z77Var2 = z77Var;
                if (z2) {
                    try {
                        pm.v2(z77Var2, this.a.getParentActivity(), this.a.Na, false);
                        return;
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        this.a.L4(z77Var2);
                        return;
                    }
                }
                return;
            }
        }
        z77Var2 = z77Var;
        wu1 wu1Var8 = this.a;
        if (wu1Var8.getParentActivity() != null) {
            bf bfVar = new bf(3, wu1Var8.Na, wu1Var8.getParentActivity());
            bfVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            bfVar.setOnCancelListener(new vo1(zArr, (byte) 0));
            bfVar.r(150L);
            new Thread(new wo1(wu1Var8, z77Var2, bfVar, zArr, (byte) 0)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // ac2
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
        e(hc2Var, z, false, z2);
    }

    @Override // ac2
    public final void s() {
        this.a.Vc();
    }

    @Override // ac2
    public final void s0() {
        hc2 hc2Var;
        z77 messageObject;
        tn l;
        wu1 wu1Var = this.a;
        if (wu1Var.E3 || oia.u0 || wu1Var.E0 == null || wu1Var.getParentActivity() == null || wu1Var.fragmentView == null) {
            return;
        }
        wj5 wj5Var = wu1Var.M2;
        if (wj5Var == null) {
            int indexOfChild = wu1Var.q1.indexOfChild(wu1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            wj5 D4 = wu1Var.D4(250.0f, 3, indexOfChild + 1, false);
            wu1Var.M2 = D4;
            D4.d = 10000L;
            D4.n(wu1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            wu1Var.M2.v(rf6.M0(2131753716, null));
        } else if (wj5Var.c0) {
            return;
        }
        int childCount = wu1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wu1Var.E0.getChildAt(i);
            if ((childAt instanceof hc2) && (messageObject = (hc2Var = (hc2) childAt).getMessageObject()) != null && z77.Z4(messageObject.k) && (l = hc2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !wu1Var.M2.c0) {
                ImageReceiver photoImage = hc2Var.getPhotoImage();
                float F7 = wu1Var.F7(hc2Var, photoImage.P0);
                float f = photoImage.R0;
                View view = (View) hc2Var.getParent();
                float F72 = wu1Var.F7(hc2Var, -hc2Var.getTop());
                if (F7 <= pm.M(80.0f)) {
                    continue;
                } else if ((F7 + f) - F72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    wu1Var.pc = hc2Var;
                    wj5 wj5Var2 = wu1Var.M2;
                    wj5Var2.u0 = new zn1(wu1Var, (byte) 11);
                    wj5Var2.z(wu1Var.E7(hc2Var, hc2Var.getNoSoundIconCenterX()), F7, true);
                    oia.E(true);
                    return;
                }
            }
        }
    }

    @Override // ac2
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !j4h.j(str, false, false)) ? z : true;
        wu1 wu1Var = this.a;
        tz1 tz1Var = wu1Var.g4;
        if (tz1Var != null) {
            tz1Var.b(hc2Var.getMessageObject(), str);
        }
        t11 t11Var = wu1Var.Kc;
        if (t11Var != null) {
            t11Var.a(true);
        }
        wu1Var.Kc = hc2Var.getMessageObject() == null ? null : new eu1(this, hc2Var, (byte) 6);
        if (z2 || j4h.g(parse, false, null)) {
            j4h.t(wu1Var.getParentActivity(), parse, true, true, false, wu1Var.Kc, null, false, true, false, false);
        } else {
            sk.o0(wu1Var, str, true, true, true, !z2, wu1Var.Kc, tcdVar, wu1Var.Na);
        }
    }

    @Override // ac2
    public final void t(hc2 hc2Var, gfc gfcVar) {
        uq1 uq1Var;
        int i;
        uh7 uh7Var;
        z77 messageObject = hc2Var.getMessageObject();
        byte b = 1;
        if (!(gfcVar instanceof ifc)) {
            fac facVar = messageObject.k;
            mfc mfcVar = facVar.media;
            if (mfcVar instanceof egc) {
                egc egcVar = (egc) mfcVar;
                ArrayList arrayList = new ArrayList();
                int i2 = -1;
                for (int i3 = 0; i3 < egcVar.extended_media.size(); i3++) {
                    gfc gfcVar2 = egcVar.extended_media.get(i3);
                    if (gfcVar2 instanceof hfc) {
                        hfc hfcVar = (hfc) gfcVar2;
                        if (hfcVar == gfcVar) {
                            i2 = arrayList.size();
                        }
                        thc V5 = wu1.V5(facVar);
                        if (!TextUtils.isEmpty(hfcVar.attachPath)) {
                            V5.attachPath = hfcVar.attachPath;
                        } else if (egcVar.extended_media.size() == 1) {
                            V5.attachPath = facVar.attachPath;
                        }
                        V5.media = hfcVar.media;
                        V5.noforwards = true;
                        arrayList.add(new z77(messageObject.K1, V5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer q0 = PhotoViewer.q0();
                wu1 wu1Var = this.a;
                q0.U1(null, wu1Var, wu1Var.Na);
                PhotoViewer.q0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.qb);
                return;
            }
            return;
        }
        wu1 wu1Var2 = this.a;
        t11 t11Var = wu1Var2.Kc;
        if (t11Var != null) {
            t11Var.a(true);
            wu1Var2.Kc = null;
        }
        if (hc2Var.getMessageObject() == null) {
            wu1Var2.Kc = null;
            uq1Var = null;
        } else {
            uq1Var = new uq1(wu1Var2, hc2Var.getMessageObject().j1(), hc2Var, b);
            wu1Var2.Kc = uq1Var;
        }
        i = ((e) this.a).currentAccount;
        l0b v = l0b.v(i, false);
        Objects.requireNonNull(uq1Var);
        ro1 ro1Var = new ro1(uq1Var, (byte) 11);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        wue F = l0b.F();
        if (messageObject == null || context == null) {
            uh7Var = null;
        } else {
            long E0 = z77.E0(messageObject.k);
            int j1 = messageObject.j1();
            i2c i2cVar = new i2c();
            i2cVar.peer = gg7.w1(v.a).n1(E0);
            i2cVar.msg_id = j1;
            ohe oheVar = new ohe();
            JSONObject u = cy0.u(F, false);
            if (u != null) {
                nub nubVar = new nub();
                oheVar.theme_params = nubVar;
                nubVar.data = u.toString();
            }
            oheVar.invoice = i2cVar;
            uh7Var = new uh7(v, ConnectionsManager.getInstance(v.a).sendRequest(oheVar, new gv0((Object) v, (Object) messageObject, (Object) i2cVar, (Object) ro1Var, (byte) 23)), (byte) 24);
        }
        if (uh7Var != null) {
            uq1Var.b = uh7Var;
            uq1Var.d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ac2
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        ud0 ud0Var;
        int i6;
        int i7;
        as1 as1Var;
        xq1 xq1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(gd2.K(false, iqbVar));
        wu1 wu1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || wu1Var.e == null || ((as1Var = wu1Var.h1) != null && as1Var.getVisibility() == 0) || ((xq1Var = wu1Var.X) != null && xq1Var.getVisibility() == 0)) ? 0 : 1;
        iqb iqbVar2 = wu1Var.e;
        int i9 = (iqbVar2 == null || !(wu1Var.w4 == 0 || wu1Var.B4) || (gd2.T(iqbVar2) && !wu1Var.e.megagroup)) ? 0 : 1;
        iqb iqbVar3 = wu1Var.e;
        int i10 = (iqbVar3 == null || iqbVar3.id != iqbVar.id || wu1Var.u8()) ? 1 : 0;
        zd0[] zd0VarArr = new zd0[i10 + 1 + i8 + i9];
        zd0VarArr[0] = zd0.d;
        if (i10 != 0) {
            zd0VarArr[1] = iqbVar.broadcast ? zd0.e : zd0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            zd0VarArr[i] = zd0.n;
            i++;
        }
        if (i9 != 0) {
            zd0VarArr[i] = zd0.r;
        }
        lqb P0 = wu1Var.getMessagesController().P0(iqbVar.id);
        if (P0 != null) {
            ud0Var = ud0.a(iqbVar, P0, zd0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) wu1Var).classGuid;
            tq5 m = tq5.m(zhf.w0, 0, iqbVar);
            tq5 m2 = tq5.m(zhf.w0, 1, iqbVar);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            wsb wsbVar = iqbVar.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            ud0Var = new ud0(m, m2, null, str2, null, null, wsbVar != null ? wsbVar.strippedBitmap : null, iqbVar, zd0VarArr, new td0(iqbVar, i2, ws7.V, (byte) 0));
        }
        if (gk4.j(ud0Var)) {
            gk4.u().X((ViewGroup) wu1Var.fragmentView, wu1Var.Na, ud0Var, new cg((Object) this, (Object) iqbVar, (Object) hc2Var, (byte) 16));
            return true;
        }
        wx5 K = wx5.K(wu1Var, hc2Var);
        K.b(R.drawable.msg_openprofile, rf6.M0(2131747318, str), new bu1(this, iqbVar, b), false);
        if (iqbVar.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747343;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747331;
        }
        K.l(i6, rf6.M0(i7, str), new qo1((Object) this, (Object) hc2Var, (Object) iqbVar, (byte) 6), i3);
        K.l(R.drawable.msg_mention, rf6.M0(2131748215, str), new bu1(this, iqbVar, (byte) 2), i4);
        K.l(R.drawable.msg_search, rf6.M0(2131753712, str), new bu1(this, iqbVar, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -pm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // ac2
    public final String u(long j) {
        bnc bncVar;
        String D0;
        wu1 wu1Var = this.a;
        if (!iif.w(wu1Var.f)) {
            iqb iqbVar = wu1Var.e;
            if (iqbVar != null && !gd2.V(iqbVar) && (D0 = wu1Var.getMessagesController().D0(wu1Var.e.id, j)) != null) {
                return D0;
            }
            fyb fybVar = wu1Var.v4;
            if (fybVar != null && (bncVar = fybVar.from_id) != null && (bncVar.user_id == j || bncVar.channel_id == j || bncVar.chat_id == j)) {
                return rf6.M0(2131743435, null);
            }
        }
        return null;
    }

    @Override // ac2
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
        fac facVar;
        if (hc2Var == null) {
            xw7Var.run();
            return;
        }
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject == null || ((messageObject.B4() && !messageObject.m3()) || (facVar = messageObject.k) == null || facVar.rich_message == null)) {
            xw7Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // ac2
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            wu1 wu1Var = this.a;
            px3.D0(wu1Var, z77Var, wu1Var.pb, str2, str3, str4, str, i, i2, -1, wu1Var.g8());
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override // ac2
    public final void v0(hc2 hc2Var, long j) {
        Bundle i = dd8.i(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(i, eVar, hc2Var.getMessageObject(), null)) {
            eVar.presentFragment(new wu1(i));
        }
    }

    @Override // ac2
    public final void w(hc2 hc2Var, float f, float f2) {
        wu1 wu1Var = this.a;
        wu1Var.f6(hc2Var, false, false, f, f2, true, false, false);
        wu1Var.E0.getClass();
        wu1Var.Xc(RecyclerView.U(hc2Var));
    }

    @Override // ac2
    public final boolean w0(hc2 hc2Var) {
        int i;
        z77 messageObject;
        fac facVar;
        if (hc2Var == null) {
            return false;
        }
        wu1 wu1Var = this.a;
        if (wu1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) wu1Var).currentAccount;
        if (!gg7.w1(i).I4() || (messageObject = hc2Var.getMessageObject()) == null || (facVar = messageObject.k) == null || facVar.rich_message == null) {
            return false;
        }
        if (!messageObject.M2 || facVar.translatedRichMessage == null) {
            return messageObject.u(wu1Var.e);
        }
        return false;
    }

    @Override // ac2
    public final void w1(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // ac2
    public final int x0() {
        wu1 wu1Var = this.a;
        jr1 jr1Var = wu1Var.E0;
        if (jr1Var == null) {
            return 0;
        }
        return (jr1Var.getMeasuredHeight() - wu1Var.E0.getPaddingBottom()) - ((int) wu1Var.Y9);
    }

    @Override // ac2
    public final boolean y1() {
        wu1 wu1Var = this.a;
        return wu1Var.q1.getKeyboardHeight() + wu1Var.Xa >= pm.M(20.0f);
    }
}
