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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jv1 implements vc2 {
    public final /* synthetic */ zv1 a;

    public jv1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // vc2
    public final void A(bd2 bd2Var) {
        s67 messageObject;
        if (bd2Var == null || (messageObject = bd2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int e1 = messageObject.e1();
        zv1 zv1Var = this.a;
        if (zv1Var.oc == e1 && zv1Var.pc == 7) {
            return;
        }
        TLRPC.InputPeer k1 = zv1Var.getMessagesController().k1(s67.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = k1;
        getrichmessage.id = e1;
        l11 l11Var = zv1Var.sc;
        if (l11Var != null) {
            l11Var.a(true);
            zv1Var.sc = null;
        }
        int[] iArr = new int[1];
        dr1 dr1Var = new dr1(zv1Var, e1, bd2Var, (byte) 2);
        dr1Var.b = new vj1(zv1Var, iArr, (byte) 15);
        zv1Var.sc = dr1Var;
        dr1Var.d();
        iArr[0] = zv1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new lc((byte) 0), new pn1(zv1Var, dr1Var, iArr, bd2Var, messageObject, (byte) 2));
    }

    @Override // vc2
    public final void A0(bd2 bd2Var, boolean z) {
        f(bd2Var, z, true, false);
    }

    @Override // vc2
    public final boolean A1(hn hnVar) {
        TLRPC.InputStickerSet i1;
        int i;
        zv1 zv1Var = this.a;
        if (!zv1Var.getMessagesController().N3() && hnVar != null && !hnVar.standard) {
            long documentId = hnVar.getDocumentId();
            TLRPC.Document document = hnVar.document;
            if (document == null) {
                i = ((e) zv1Var).currentAccount;
                document = wm.e(i, documentId);
            }
            if (document != null && (i1 = s67.i1(document)) != null) {
                iu6.d0(aec.t0).n0(i1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(i1);
                qz3 qz3Var = new qz3(zv1Var, zv1Var.getParentActivity(), zv1Var.Ca, arrayList);
                iz3 iz3Var = qz3Var.p1;
                iz3Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(iz3Var);
                iz3Var.w = imageReceiver;
                if (iz3Var.d) {
                    imageReceiver.I();
                }
                iz3Var.x = true;
                iz3Var.y.e(true, 1.0f);
                iz3Var.w.Z(ep5.b(document), "140_140", ep5.c(ad4.w(document.thumbs, 90, false, null, false), document), "140_140", sq3.d(document.thumbs, brb.m6, 0.2f, true), 0L, null, null, 0);
                iz3Var.w.m0(7);
                ImageReceiver imageReceiver2 = iz3Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = iz3Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(iz3Var);
                boolean Y7 = zv1Var.Y7();
                qz3Var.i0 = Y7;
                qz3Var.n = Y7;
                zv1Var.showDialog(qz3Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // vc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(bd2 bd2Var) {
        s67 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (s67) arrayList.get(0);
                s67 s67Var = messageObject;
                messageReplies = s67Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                zv1 zv1Var = this.a;
                zv1Var.qa(zv1Var.e.id, s67Var, s67Var.e1(), j2, i2, 0, null);
            }
        }
        messageObject = bd2Var.getMessageObject();
        s67 s67Var2 = messageObject;
        messageReplies = s67Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        zv1 zv1Var2 = this.a;
        zv1Var2.qa(zv1Var2.e.id, s67Var2, s67Var2.e1(), j22, i22, 0, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x04fe, code lost:
    
        if (r1.paid_reactions_available == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0504, code lost:
    
        if (r2.isEmpty() != false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x053e, code lost:
    
        if (r4.f != null) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0546, code lost:
    
        if (de2.p0(r4.e) == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x054c, code lost:
    
        if (r2.isEmpty() != false) goto L163;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x06d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x082a A[LOOP:2: B:230:0x0828->B:231:0x082a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x048b  */
    /* JADX WARN: Type inference failed for: r9v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, byte] */
    @Override // vc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        iwb iwbVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        iwb iwbVar2;
        s67 s67Var;
        String str;
        final boolean z;
        iwb iwbVar3;
        int i2;
        s67 s67Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        lm0 lm0Var;
        boolean z6;
        ArrayList arrayList;
        ArrayList arrayList2;
        bw5 bw5Var;
        s67 s67Var3;
        lm0 lm0Var2;
        lwb lwbVar;
        zv1 zv1Var;
        gm1 gm1Var;
        int size;
        int i3;
        ViewGroup viewGroup;
        int i4;
        lwb lwbVar2;
        boolean z7;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        String str2;
        final byte b;
        String str3;
        int i5;
        int i6;
        Calendar calendar;
        int i7;
        int i8;
        int i9;
        final zv1 zv1Var2 = this.a;
        if (zv1Var2.getParentActivity() != null && zv1Var2.getParentActivity() != null) {
            ei5 ei5Var = zv1Var2.M1;
            if (ei5Var != null && ei5Var.W) {
                ei5Var.f(true);
            }
            yt1 yt1Var = zv1Var2.Q1;
            if (yt1Var != null && yt1Var.W) {
                yt1Var.f(true);
            }
            s67 primaryMessageObject = bd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia m1 = s67.m1(primaryMessageObject);
            if (primaryMessageObject != null && (m1 instanceof TLRPC.TL_messageMediaToDo)) {
                zv1Var2.v5 = primaryMessageObject;
                zv1Var2.w5 = null;
                final lwb lwbVar3 = new lwb(zv1Var2.getParentActivity(), zv1Var2.getResourceProvider());
                final int i10 = todoItem.id;
                lwbVar3.L = bd2Var;
                lwbVar3.P = i10;
                s67 messageObject = bd2Var.getMessageObject();
                lwbVar3.H = messageObject;
                lwbVar3.I = messageObject != null && messageObject.O3();
                bd2 bd2Var2 = lwbVar3.L;
                byte b2 = 27;
                iwb iwbVar4 = lwbVar3.c;
                if (bd2Var2 != null) {
                    lwbVar3.M = zv1Var2.Q9 - hm.L(4.0f);
                    lwbVar3.N = bd2Var.n;
                    if (bd2Var.getParent() instanceof View) {
                        View view = (View) bd2Var.getParent();
                        lwbVar3.M = view.getY() + lwbVar3.M;
                        lwbVar3.N = view.getY() + lwbVar3.N;
                    }
                    int width = lwbVar3.L.getWidth();
                    int height = lwbVar3.L.getHeight();
                    lwbVar3.L.getHeight();
                    iwbVar = iwbVar4;
                    jwb jwbVar = new jwb(lwbVar3, lwbVar3.getContext(), aec.t0, lwbVar3.L.getResourcesProvider(), i10, width, height);
                    lwbVar3.J = jwbVar;
                    lwbVar3.L.s0(jwbVar);
                    lwbVar3.J.t0(lwbVar3.L);
                    lwbVar3.J.setDelegate(new kwb(lwbVar3));
                    jwb jwbVar2 = lwbVar3.J;
                    s67 s67Var4 = lwbVar3.H;
                    n67 currentMessagesGroup = lwbVar3.L.getCurrentMessagesGroup();
                    bd2 bd2Var3 = lwbVar3.L;
                    jwbVar2.z3(s67Var4, currentMessagesGroup, bd2Var3.G, bd2Var3.F, bd2Var3.H, false);
                    iwbVar.addView(lwbVar3.J, new FrameLayout.LayoutParams(lwbVar3.L.getWidth(), height, 51));
                    uk8 uk8Var = new uk8(lwbVar3.getContext(), aec.t0, lwbVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    lwbVar3.K = uk8Var;
                    lwbVar3.L.u0(uk8Var);
                    lwbVar3.L.s0(lwbVar3.K);
                    lwbVar3.K.t0(lwbVar3.L);
                    lwbVar3.K.setDelegate(new dmf(b2));
                    uk8 uk8Var2 = lwbVar3.K;
                    s67 s67Var5 = lwbVar3.H;
                    n67 currentMessagesGroup2 = lwbVar3.L.getCurrentMessagesGroup();
                    bd2 bd2Var4 = lwbVar3.L;
                    uk8Var2.z3(s67Var5, currentMessagesGroup2, bd2Var4.G, bd2Var4.F, bd2Var4.H, false);
                    iwbVar.addView(lwbVar3.K, new FrameLayout.LayoutParams(lwbVar3.L.getWidth(), height, 51));
                } else {
                    iwbVar = iwbVar4;
                }
                is1 is1Var = lwbVar3.e;
                is1Var.bringToFront();
                iwb iwbVar5 = lwbVar3.d;
                iwbVar5.bringToFront();
                lwbVar3.h.bringToFront();
                is1Var.x(false);
                wqb wqbVar = lwbVar3.a;
                bw5 G = bw5.G(iwbVar, wqbVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) s67.m1(lwbVar3.H);
                int i11 = 0;
                while (true) {
                    if (i11 >= tL_messageMediaToDo.todo.list.size()) {
                        todoItem2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i11).id == i10) {
                        todoItem2 = tL_messageMediaToDo.todo.list.get(i11);
                        i = i11;
                        break;
                    }
                    i11++;
                }
                int i12 = 0;
                while (true) {
                    if (i12 >= tL_messageMediaToDo.completions.size()) {
                        todoCompletion = null;
                        break;
                    }
                    if (tL_messageMediaToDo.completions.get(i12).id == i10) {
                        todoCompletion = tL_messageMediaToDo.completions.get(i12);
                        break;
                    }
                    i12++;
                }
                if (!lwbVar3.H.q()) {
                    iwbVar2 = iwbVar;
                    s67Var = primaryMessageObject;
                    str = null;
                    z = 0;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        iwbVar2 = iwbVar;
                    } catch (Exception e) {
                        e = e;
                        iwbVar2 = iwbVar;
                    }
                    try {
                        i7 = calendar.get(6);
                        i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        i9 = calendar.get(6);
                        s67Var = primaryMessageObject;
                    } catch (Exception e2) {
                        e = e2;
                        s67Var = primaryMessageObject;
                        b = 1;
                        fd4.g(e, true);
                        str3 = "LOC_ERR";
                        i5 = 14;
                        i6 = -1;
                        G.o(i5, i6, str3);
                        G.j();
                        str = null;
                        z = 0;
                        G.b(R.drawable.msg_cancel, nd6.M0(2131743673, null), new Runnable() { // from class: fwb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                int i13 = i10;
                                zv1 zv1Var3 = zv1Var2;
                                lwb lwbVar4 = lwbVar3;
                                switch (b3) {
                                    case 0:
                                        ik8 ik8Var = new ik8(zv1Var3);
                                        ik8Var.s0(s67.m1(lwbVar4.H), false, i13);
                                        ik8Var.f0 = new sz9(lwbVar4, zv1Var3, (byte) 13);
                                        zv1Var3.presentFragment(ik8Var);
                                        lwbVar4.b(false);
                                        break;
                                    case 1:
                                        if (zv1Var3.X7()) {
                                            Toast.makeText(lwbVar4.getContext(), nd6.M0(2131748215, null), 1).show();
                                        } else {
                                            jwb jwbVar3 = lwbVar4.J;
                                            jwbVar3.P3(jwbVar3.e2(i13), false);
                                        }
                                        lwbVar4.b(true);
                                        break;
                                    default:
                                        if (zv1Var3.X7()) {
                                            Toast.makeText(lwbVar4.getContext(), nd6.M0(2131748215, null), 1).show();
                                        } else {
                                            jwb jwbVar4 = lwbVar4.J;
                                            jwbVar4.P3(jwbVar4.e2(i13), false);
                                        }
                                        lwbVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        if (todoItem2 != null) {
                        }
                        if (lwbVar3.H.u(zv1Var2.e)) {
                        }
                        iwbVar3 = iwbVar2;
                        i2 = 51;
                        G.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                        om0 k = swd.k(wqbVar);
                        lm0 lm0Var3 = lwbVar3.G;
                        G.R(lm0Var3, k, z);
                        G.Z();
                        ViewGroup viewGroup2 = G.A;
                        lwbVar3.R = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        lwbVar3.R.setPivotY(0.0f);
                        iwbVar5.addView(lwbVar3.R, dve.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        zv1Var2.I6(s67Var, arrayList3, arrayList4, arrayList5);
                        gm1 gm1Var2 = new gm1(zv1Var2, (byte) 10);
                        s67Var2 = lwbVar3.H;
                        ArrayList arrayList6 = zv1Var2.getMediaDataController().n;
                        if (zv1Var2.x()) {
                        }
                        if (s67Var2.k3()) {
                        }
                        if (!z2) {
                        }
                        if (zv1Var2.e == null) {
                        }
                        z5 = z3;
                        lm0Var = lm0Var3;
                        if (!z2) {
                        }
                        z6 = false;
                        TLRPC.User user3 = zv1Var2.f;
                        if (user3 == null) {
                        }
                        boolean z8 = z6;
                        bw5 H = bw5.H(iwbVar3, zv1Var2.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList3.size();
                        while (i3 < size) {
                        }
                        bw5Var.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                        bw5Var.R(lm0Var2, swd.k(wqbVar), false);
                        bw5Var.Z();
                        ViewGroup viewGroup3 = bw5Var.A;
                        lwbVar.T = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        lwbVar.T.setPivotY(0.0f);
                        iwbVar5.addView(lwbVar.T, dve.e(-2, -2, 51));
                        viewGroup = lwbVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z5) {
                        }
                        lwbVar2.e();
                        lwbVar2.d0 = new su1(this, (byte) 5);
                        lwbVar2.show();
                        return z7;
                    }
                    try {
                        int i13 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i13) ? nd6.a0(null, null, 2131743702, nd6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i13) ? nd6.a0(null, null, 2131743701, nd6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? nd6.a0(null, null, 2131743703, nd6.D0().p0().format(new Date(j)), nd6.D0().o0().format(new Date(j))) : nd6.a0(null, null, 2131743703, nd6.D0().B0().format(new Date(j)), nd6.D0().o0().format(new Date(j)));
                        i5 = 14;
                        i6 = -1;
                        b = 1;
                    } catch (Exception e3) {
                        e = e3;
                        b = 1;
                        fd4.g(e, true);
                        str3 = "LOC_ERR";
                        i5 = 14;
                        i6 = -1;
                        G.o(i5, i6, str3);
                        G.j();
                        str = null;
                        z = 0;
                        G.b(R.drawable.msg_cancel, nd6.M0(2131743673, null), new Runnable() { // from class: fwb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                int i132 = i10;
                                zv1 zv1Var3 = zv1Var2;
                                lwb lwbVar4 = lwbVar3;
                                switch (b3) {
                                    case 0:
                                        ik8 ik8Var = new ik8(zv1Var3);
                                        ik8Var.s0(s67.m1(lwbVar4.H), false, i132);
                                        ik8Var.f0 = new sz9(lwbVar4, zv1Var3, (byte) 13);
                                        zv1Var3.presentFragment(ik8Var);
                                        lwbVar4.b(false);
                                        break;
                                    case 1:
                                        if (zv1Var3.X7()) {
                                            Toast.makeText(lwbVar4.getContext(), nd6.M0(2131748215, null), 1).show();
                                        } else {
                                            jwb jwbVar3 = lwbVar4.J;
                                            jwbVar3.P3(jwbVar3.e2(i132), false);
                                        }
                                        lwbVar4.b(true);
                                        break;
                                    default:
                                        if (zv1Var3.X7()) {
                                            Toast.makeText(lwbVar4.getContext(), nd6.M0(2131748215, null), 1).show();
                                        } else {
                                            jwb jwbVar4 = lwbVar4.J;
                                            jwbVar4.P3(jwbVar4.e2(i132), false);
                                        }
                                        lwbVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        if (todoItem2 != null) {
                        }
                        if (lwbVar3.H.u(zv1Var2.e)) {
                        }
                        iwbVar3 = iwbVar2;
                        i2 = 51;
                        G.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                        om0 k2 = swd.k(wqbVar);
                        lm0 lm0Var32 = lwbVar3.G;
                        G.R(lm0Var32, k2, z);
                        G.Z();
                        ViewGroup viewGroup22 = G.A;
                        lwbVar3.R = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        lwbVar3.R.setPivotY(0.0f);
                        iwbVar5.addView(lwbVar3.R, dve.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        zv1Var2.I6(s67Var, arrayList32, arrayList42, arrayList52);
                        gm1 gm1Var22 = new gm1(zv1Var2, (byte) 10);
                        s67Var2 = lwbVar3.H;
                        ArrayList arrayList62 = zv1Var2.getMediaDataController().n;
                        if (zv1Var2.x()) {
                        }
                        if (s67Var2.k3()) {
                        }
                        if (!z2) {
                        }
                        if (zv1Var2.e == null) {
                        }
                        z5 = z3;
                        lm0Var = lm0Var32;
                        if (!z2) {
                        }
                        z6 = false;
                        TLRPC.User user32 = zv1Var2.f;
                        if (user32 == null) {
                        }
                        boolean z82 = z6;
                        bw5 H2 = bw5.H(iwbVar3, zv1Var2.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        bw5Var.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                        bw5Var.R(lm0Var2, swd.k(wqbVar), false);
                        bw5Var.Z();
                        ViewGroup viewGroup32 = bw5Var.A;
                        lwbVar.T = viewGroup32;
                        viewGroup32.setPivotX(0.0f);
                        lwbVar.T.setPivotY(0.0f);
                        iwbVar5.addView(lwbVar.T, dve.e(-2, -2, 51));
                        viewGroup = lwbVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z5) {
                        }
                        lwbVar2.e();
                        lwbVar2.d0 = new su1(this, (byte) 5);
                        lwbVar2.show();
                        return z7;
                    }
                    G.o(i5, i6, str3);
                    G.j();
                    str = null;
                    z = 0;
                    G.b(R.drawable.msg_cancel, nd6.M0(2131743673, null), new Runnable() { // from class: fwb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            int i132 = i10;
                            zv1 zv1Var3 = zv1Var2;
                            lwb lwbVar4 = lwbVar3;
                            switch (b3) {
                                case 0:
                                    ik8 ik8Var = new ik8(zv1Var3);
                                    ik8Var.s0(s67.m1(lwbVar4.H), false, i132);
                                    ik8Var.f0 = new sz9(lwbVar4, zv1Var3, (byte) 13);
                                    zv1Var3.presentFragment(ik8Var);
                                    lwbVar4.b(false);
                                    break;
                                case 1:
                                    if (zv1Var3.X7()) {
                                        Toast.makeText(lwbVar4.getContext(), nd6.M0(2131748215, null), 1).show();
                                    } else {
                                        jwb jwbVar3 = lwbVar4.J;
                                        jwbVar3.P3(jwbVar3.e2(i132), false);
                                    }
                                    lwbVar4.b(true);
                                    break;
                                default:
                                    if (zv1Var3.X7()) {
                                        Toast.makeText(lwbVar4.getContext(), nd6.M0(2131748215, null), 1).show();
                                    } else {
                                        jwb jwbVar4 = lwbVar4.J;
                                        jwbVar4.P3(jwbVar4.e2(i132), false);
                                    }
                                    lwbVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    iwbVar2 = iwbVar;
                    s67Var = primaryMessageObject;
                    str = null;
                    z = 0;
                    final byte b3 = 2;
                    G.b(R.drawable.msg_select, nd6.M0(2131743710, null), new Runnable() { // from class: fwb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            int i132 = i10;
                            zv1 zv1Var3 = zv1Var2;
                            lwb lwbVar4 = lwbVar3;
                            switch (b32) {
                                case 0:
                                    ik8 ik8Var = new ik8(zv1Var3);
                                    ik8Var.s0(s67.m1(lwbVar4.H), false, i132);
                                    ik8Var.f0 = new sz9(lwbVar4, zv1Var3, (byte) 13);
                                    zv1Var3.presentFragment(ik8Var);
                                    lwbVar4.b(false);
                                    break;
                                case 1:
                                    if (zv1Var3.X7()) {
                                        Toast.makeText(lwbVar4.getContext(), nd6.M0(2131748215, null), 1).show();
                                    } else {
                                        jwb jwbVar3 = lwbVar4.J;
                                        jwbVar3.P3(jwbVar3.e2(i132), false);
                                    }
                                    lwbVar4.b(true);
                                    break;
                                default:
                                    if (zv1Var3.X7()) {
                                        Toast.makeText(lwbVar4.getContext(), nd6.M0(2131748215, null), 1).show();
                                    } else {
                                        jwb jwbVar4 = lwbVar4.J;
                                        jwbVar4.P3(jwbVar4.e2(i132), false);
                                    }
                                    lwbVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                if (todoItem2 != null) {
                    G.b(R.drawable.menu_reply, nd6.M0(2131743694, str), new kza(lwbVar3, zv1Var2, todoItem2, (byte) 25), z);
                    if (s67.B0(lwbVar3.H.k) < 0) {
                        ye7 t1 = ye7.t1(lwbVar3.H.K1);
                        String q = fh3.q(t1.c2(s67.B0(lwbVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(t1.N2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-s67.B0(lwbVar3.H.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(lwbVar3.H.e1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z = 0;
                        G.b(R.drawable.msg_link, nd6.M0(2131751695, null), new wbb((Object) lwbVar3, (Object) sb2, (byte) 14), false);
                    } else {
                        str2 = null;
                        z = 0;
                    }
                    G.b(R.drawable.msg_copy, nd6.M0(2131751700, str2), new wbb((Object) lwbVar3, (Object) todoItem2, (byte) 15), z);
                }
                if (lwbVar3.H.u(zv1Var2.e)) {
                    G.b(R.drawable.msg_edit, nd6.M0(2131743697, null), new Runnable() { // from class: fwb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = z;
                            int i132 = i;
                            zv1 zv1Var3 = zv1Var2;
                            lwb lwbVar4 = lwbVar3;
                            switch (b32) {
                                case 0:
                                    ik8 ik8Var = new ik8(zv1Var3);
                                    ik8Var.s0(s67.m1(lwbVar4.H), false, i132);
                                    ik8Var.f0 = new sz9(lwbVar4, zv1Var3, (byte) 13);
                                    zv1Var3.presentFragment(ik8Var);
                                    lwbVar4.b(false);
                                    break;
                                case 1:
                                    if (zv1Var3.X7()) {
                                        Toast.makeText(lwbVar4.getContext(), nd6.M0(2131748215, null), 1).show();
                                    } else {
                                        jwb jwbVar3 = lwbVar4.J;
                                        jwbVar3.P3(jwbVar3.e2(i132), false);
                                    }
                                    lwbVar4.b(true);
                                    break;
                                default:
                                    if (zv1Var3.X7()) {
                                        Toast.makeText(lwbVar4.getContext(), nd6.M0(2131748215, null), 1).show();
                                    } else {
                                        jwb jwbVar4 = lwbVar4.J;
                                        jwbVar4.P3(jwbVar4.e2(i132), false);
                                    }
                                    lwbVar4.b(true);
                                    break;
                            }
                        }
                    }, z);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        String M0 = nd6.M0(2131743698, null);
                        iwbVar3 = iwbVar2;
                        i2 = 51;
                        yha yhaVar = new yha((Object) lwbVar3, (Object) tL_messageMediaToDo, i10, (Object) zv1Var2, (byte) 12);
                        zv1Var2 = zv1Var2;
                        G.b(R.drawable.msg_delete, M0, yhaVar, z);
                        G.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                        om0 k22 = swd.k(wqbVar);
                        lm0 lm0Var322 = lwbVar3.G;
                        G.R(lm0Var322, k22, z);
                        G.Z();
                        ViewGroup viewGroup222 = G.A;
                        lwbVar3.R = viewGroup222;
                        viewGroup222.setPivotX(0.0f);
                        lwbVar3.R.setPivotY(0.0f);
                        iwbVar5.addView(lwbVar3.R, dve.e(-2, -2, i2));
                        ArrayList arrayList322 = new ArrayList();
                        ArrayList arrayList422 = new ArrayList();
                        ArrayList arrayList522 = new ArrayList();
                        zv1Var2.I6(s67Var, arrayList322, arrayList422, arrayList522);
                        gm1 gm1Var222 = new gm1(zv1Var2, (byte) 10);
                        s67Var2 = lwbVar3.H;
                        ArrayList arrayList622 = zv1Var2.getMediaDataController().n;
                        z2 = zv1Var2.x() && !zv1Var2.X7() && zv1Var2.f == null && s67Var2.w2() && !((de2.T(zv1Var2.e) && !zv1Var2.e.megagroup) || de2.p0(zv1Var2.e) || arrayList622.isEmpty() || !s67Var2.k.reactions.can_see_list || s67Var2.k4());
                        if (s67Var2.k3()) {
                            if (!s67Var2.k4() && zv1Var2.g4 != 5 && !zv1Var2.x() && !zv1Var2.X7() && s67Var2.c4()) {
                                if ((r1 = zv1Var2.r8) != null) {
                                }
                            }
                            z3 = false;
                        } else {
                            TLRPC.ChatFull O0 = zv1Var2.getMessagesController().O0(-s67Var2.Z0());
                            if (O0 != null) {
                                if (zv1Var2.x()) {
                                    if (zv1Var2.g4 == 5) {
                                        if (zv1Var2.X7()) {
                                            if (!s67Var2.c4()) {
                                                if (O0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        }
                        z4 = (!z2 || zv1Var2.X7() || zv1Var2.e == null || !s67Var2.O3() || !s67Var2.p4() || s67Var2.Y2() || s67Var2.n4() || s67Var2.m4() || s67Var2.k.media_unread || s67Var2.E4() || ConnectionsManager.getInstance(zv1Var2.getCurrentAccount()).getCurrentTime() - s67Var2.k.date >= zv1Var2.getMessagesController().m4.W0.f() || (!de2.n0(zv1Var2.e) && de2.T(zv1Var2.e)) || (chatFull = zv1Var2.r8) == null || chatFull.participants_count > zv1Var2.getMessagesController().m4.V0.f() || (s67Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || zv1Var2.g4 == 3 || !s67Var2.z() || de2.p0(zv1Var2.e)) ? false : true;
                        if (zv1Var2.e == null && !s67Var2.N3() && de2.p0(zv1Var2.e)) {
                            z5 = z3;
                            if (de2.A(zv1Var2.getCurrentAccount(), zv1Var2.e, 24)) {
                                lm0Var = lm0Var322;
                                long j2 = zv1Var2.e.linked_monoforum_id;
                                s67Var2.Z0();
                                if (!z2 && zv1Var2.e == null && zv1Var2.h == null && (user = zv1Var2.f) != null && !nec.D(user) && !nec.B(zv1Var2.f) && !nec.u(zv1Var2.f)) {
                                    user2 = zv1Var2.f;
                                    if (!user2.bot && !nec.C(user2.id) && (((userFull = zv1Var2.s8) == null || !userFull.read_dates_private) && !zv1Var2.X7() && s67Var2.O3() && s67Var2.p4() && !s67Var2.Y2() && !s67Var2.n4() && !s67Var2.m4() && !s67Var2.k.media_unread && !s67Var2.E4() && zv1Var2.getConnectionsManager().getCurrentTime() - s67Var2.k.date < zv1Var2.getMessagesController().m4.X0.f() && !(s67Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                        z6 = true;
                                        TLRPC.User user322 = zv1Var2.f;
                                        boolean z9 = ((user322 == null && (nec.B(user322) || nec.u(zv1Var2.f))) || zv1Var2.X7() || !s67Var2.X2() || (s67Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                        boolean z822 = z6;
                                        bw5 H22 = bw5.H(iwbVar3, zv1Var2.getResourceProvider(), null, !z2 || z4);
                                        if (z4) {
                                            b87 b87Var = new b87(lwbVar3.getContext(), zv1Var2.getCurrentAccount(), s67Var2, zv1Var2.e);
                                            FrameLayout frameLayout = new FrameLayout(lwbVar3.getContext());
                                            frameLayout.addView(b87Var, dve.c(36.0f, -1));
                                            s67Var3 = s67Var2;
                                            bw5 K = H22.K();
                                            a8 a8Var = new a8(0, lwbVar3.a, lwbVar3.getContext(), true, false);
                                            a8Var.setItemHeight(44);
                                            a8Var.j(nd6.M0(2131753717, null), R.drawable.msg_arrow_back, null);
                                            a8Var.getTextView().setPadding(nd6.a0 ? 0 : hm.L(40.0f), 0, nd6.a0 ? hm.L(40.0f) : 0, 0);
                                            FrameLayout frameLayout2 = new FrameLayout(lwbVar3.getContext());
                                            LinearLayout linearLayout = new LinearLayout(lwbVar3.getContext());
                                            asb.h(brb.G8, wqbVar, linearLayout);
                                            linearLayout.setOrientation(1);
                                            u99 a = b87Var.a();
                                            frameLayout2.addView(a8Var);
                                            linearLayout.addView(frameLayout2);
                                            lm0Var2 = lm0Var;
                                            linearLayout.addView(new j8(lwbVar3.getContext(), wqbVar), dve.o(-1, 8));
                                            frameLayout2.setOnClickListener(new qk8(H22, (byte) 1));
                                            arrayList = arrayList422;
                                            arrayList2 = arrayList522;
                                            zv1Var = zv1Var2;
                                            hwb hwbVar = new hwb(lwbVar3, b87Var, zv1Var, a, linearLayout, H22, K);
                                            bw5Var = H22;
                                            lwbVar = lwbVar3;
                                            b87Var.setOnClickListener(hwbVar);
                                            linearLayout.addView(a, dve.o(-1, -2));
                                            K.p(linearLayout);
                                            bw5Var.p(frameLayout);
                                            bw5Var.j();
                                            gm1Var = gm1Var222;
                                        } else {
                                            arrayList = arrayList422;
                                            arrayList2 = arrayList522;
                                            bw5Var = H22;
                                            s67Var3 = s67Var2;
                                            lm0Var2 = lm0Var;
                                            lwbVar = lwbVar3;
                                            zv1Var = zv1Var2;
                                            gm1Var = gm1Var222;
                                            boolean z10 = z9;
                                            if (z822) {
                                                bw5Var.q(new v77(lwbVar.getContext(), 0, s67Var3, new ewb(lwbVar, (byte) 0), lwbVar.a), dve.o(-1, 36));
                                                bw5Var.j();
                                            } else if (z10) {
                                                bw5Var.q(new v77(lwbVar.getContext(), 1, s67Var3, new ewb(lwbVar, (byte) 2), lwbVar.a), dve.o(-1, 36));
                                                bw5Var.j();
                                            }
                                        }
                                        size = arrayList322.size();
                                        for (i3 = 0; i3 < size; i3++) {
                                            bw5Var.b(((Integer) arrayList322.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new p59((Object) lwbVar, (Object) gm1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 27), false);
                                        }
                                        bw5Var.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                                        bw5Var.R(lm0Var2, swd.k(wqbVar), false);
                                        bw5Var.Z();
                                        ViewGroup viewGroup322 = bw5Var.A;
                                        lwbVar.T = viewGroup322;
                                        viewGroup322.setPivotX(0.0f);
                                        lwbVar.T.setPivotY(0.0f);
                                        iwbVar5.addView(lwbVar.T, dve.e(-2, -2, 51));
                                        viewGroup = lwbVar.T;
                                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                            i4 = 3;
                                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new lrb(lwbVar, (byte) 3));
                                            lwbVar.T.setOnTouchListener(new a7(lwbVar, (byte) 17));
                                        } else {
                                            i4 = 3;
                                        }
                                        if (z5) {
                                            zv1 zv1Var3 = zv1Var;
                                            x69 x69Var = new x69((zv1Var.getUserConfig().e() > zv1Var.a() ? 1 : (zv1Var.getUserConfig().e() == zv1Var.a() ? 0 : -1)) == 0 ? i4 : 0, zv1Var.getCurrentAccount(), lwbVar.a, lwbVar.getContext(), zv1Var3);
                                            x69Var.a = true;
                                            x69Var.setPadding(hm.L(4.0f) + (nd6.a0 ? 0 : 24), hm.L(4.0f), hm.L(4.0f) + (nd6.a0 ? 24 : 0), hm.L(22.0f));
                                            lwbVar2 = lwbVar;
                                            s67 s67Var6 = s67Var3;
                                            x69Var.setDelegate(new t1d(lwbVar2, zv1Var3, s67Var6, x69Var, false, (byte) 16));
                                            lwbVar2.Q = x69Var;
                                            iwbVar5.addView(x69Var, dve.e(-2, (int) ((x69Var.getTopOffset() / hm.p) + 52.0f + 22.0f), 51));
                                            z7 = true;
                                            x69Var.m(s67Var6, zv1Var3.r8, true);
                                            lwbVar2.Q.setTransitionProgress(1.0f);
                                        } else {
                                            lwbVar2 = lwbVar;
                                            z7 = true;
                                        }
                                        lwbVar2.e();
                                        lwbVar2.d0 = new su1(this, (byte) 5);
                                        lwbVar2.show();
                                        return z7;
                                    }
                                }
                                z6 = false;
                                TLRPC.User user3222 = zv1Var2.f;
                                if (user3222 == null) {
                                }
                                boolean z8222 = z6;
                                bw5 H222 = bw5.H(iwbVar3, zv1Var2.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                }
                                size = arrayList322.size();
                                while (i3 < size) {
                                }
                                bw5Var.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                                bw5Var.R(lm0Var2, swd.k(wqbVar), false);
                                bw5Var.Z();
                                ViewGroup viewGroup3222 = bw5Var.A;
                                lwbVar.T = viewGroup3222;
                                viewGroup3222.setPivotX(0.0f);
                                lwbVar.T.setPivotY(0.0f);
                                iwbVar5.addView(lwbVar.T, dve.e(-2, -2, 51));
                                viewGroup = lwbVar.T;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z5) {
                                }
                                lwbVar2.e();
                                lwbVar2.d0 = new su1(this, (byte) 5);
                                lwbVar2.show();
                                return z7;
                            }
                        } else {
                            z5 = z3;
                        }
                        lm0Var = lm0Var322;
                        if (!z2) {
                            user2 = zv1Var2.f;
                            if (!user2.bot) {
                                z6 = true;
                                TLRPC.User user32222 = zv1Var2.f;
                                if (user32222 == null) {
                                }
                                boolean z82222 = z6;
                                bw5 H2222 = bw5.H(iwbVar3, zv1Var2.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                }
                                size = arrayList322.size();
                                while (i3 < size) {
                                }
                                bw5Var.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                                bw5Var.R(lm0Var2, swd.k(wqbVar), false);
                                bw5Var.Z();
                                ViewGroup viewGroup32222 = bw5Var.A;
                                lwbVar.T = viewGroup32222;
                                viewGroup32222.setPivotX(0.0f);
                                lwbVar.T.setPivotY(0.0f);
                                iwbVar5.addView(lwbVar.T, dve.e(-2, -2, 51));
                                viewGroup = lwbVar.T;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z5) {
                                }
                                lwbVar2.e();
                                lwbVar2.d0 = new su1(this, (byte) 5);
                                lwbVar2.show();
                                return z7;
                            }
                        }
                        z6 = false;
                        TLRPC.User user322222 = zv1Var2.f;
                        if (user322222 == null) {
                        }
                        boolean z822222 = z6;
                        bw5 H22222 = bw5.H(iwbVar3, zv1Var2.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList322.size();
                        while (i3 < size) {
                        }
                        bw5Var.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                        bw5Var.R(lm0Var2, swd.k(wqbVar), false);
                        bw5Var.Z();
                        ViewGroup viewGroup322222 = bw5Var.A;
                        lwbVar.T = viewGroup322222;
                        viewGroup322222.setPivotX(0.0f);
                        lwbVar.T.setPivotY(0.0f);
                        iwbVar5.addView(lwbVar.T, dve.e(-2, -2, 51));
                        viewGroup = lwbVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z5) {
                        }
                        lwbVar2.e();
                        lwbVar2.d0 = new su1(this, (byte) 5);
                        lwbVar2.show();
                        return z7;
                    }
                }
                iwbVar3 = iwbVar2;
                i2 = 51;
                G.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                om0 k222 = swd.k(wqbVar);
                lm0 lm0Var3222 = lwbVar3.G;
                G.R(lm0Var3222, k222, z);
                G.Z();
                ViewGroup viewGroup2222 = G.A;
                lwbVar3.R = viewGroup2222;
                viewGroup2222.setPivotX(0.0f);
                lwbVar3.R.setPivotY(0.0f);
                iwbVar5.addView(lwbVar3.R, dve.e(-2, -2, i2));
                ArrayList arrayList3222 = new ArrayList();
                ArrayList arrayList4222 = new ArrayList();
                ArrayList arrayList5222 = new ArrayList();
                zv1Var2.I6(s67Var, arrayList3222, arrayList4222, arrayList5222);
                gm1 gm1Var2222 = new gm1(zv1Var2, (byte) 10);
                s67Var2 = lwbVar3.H;
                ArrayList arrayList6222 = zv1Var2.getMediaDataController().n;
                if (zv1Var2.x()) {
                }
                if (s67Var2.k3()) {
                }
                if (!z2) {
                }
                if (zv1Var2.e == null) {
                }
                z5 = z3;
                lm0Var = lm0Var3222;
                if (!z2) {
                }
                z6 = false;
                TLRPC.User user3222222 = zv1Var2.f;
                if (user3222222 == null) {
                }
                boolean z8222222 = z6;
                bw5 H222222 = bw5.H(iwbVar3, zv1Var2.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList3222.size();
                while (i3 < size) {
                }
                bw5Var.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                bw5Var.R(lm0Var2, swd.k(wqbVar), false);
                bw5Var.Z();
                ViewGroup viewGroup3222222 = bw5Var.A;
                lwbVar.T = viewGroup3222222;
                viewGroup3222222.setPivotX(0.0f);
                lwbVar.T.setPivotY(0.0f);
                iwbVar5.addView(lwbVar.T, dve.e(-2, -2, 51));
                viewGroup = lwbVar.T;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z5) {
                }
                lwbVar2.e();
                lwbVar2.d0 = new su1(this, (byte) 5);
                lwbVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // vc2
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
        if (bd2Var == null || document == null) {
            return;
        }
        zv1 zv1Var = this.a;
        if (zv1Var.getParentLayout() == null || !W1(bd2Var)) {
            return;
        }
        boolean J3 = s67.J3(document);
        bd2Var.setScrimBlockBounds(rectF);
        bw5 I = bw5.I(zv1Var, bd2Var);
        I.b(R.drawable.msg_download, nd6.M0(J3 ? 2131745607 : 2131745627, null), new oo1(this, bd2Var, document, (byte) 6), false);
        I.p = new uu1(bd2Var, rectF, (byte) 0);
        I.a0();
    }

    @Override // vc2
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
        qm5 qm5Var;
        int i;
        int i2;
        qm5 qm5Var2;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        qm5Var = ((e) zv1Var).parentLayout;
        if (qm5Var != null) {
            qm5Var2 = ((e) zv1Var).parentLayout;
            if (((ActionBarLayout) qm5Var2).w()) {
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
            if (de2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) zv1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) zv1Var).currentAccount;
                kb4 kb4Var = new kb4(j, j2, 0, "open_channel", null, "channel_rec", null, hb4.g(i2), Utilities.b.nextLong());
                String i3 = hb4.i(i);
                if (i3 != null) {
                    hb4.e.postRunnable(new ab4(i3, kb4Var, b));
                }
            }
            zv1Var.presentFragment(new zv1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
        asb.h(brb.G8, zv1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        a8 a8Var = new a8(zv1Var.getParentActivity(), false, false);
        a8Var.j(nd6.M0(2131747506, null), R.drawable.msg_channel, null);
        a8Var.setMinimumWidth(op7.p2);
        a8Var.setOnClickListener(new l81(this, (byte) 10));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(zv1Var.getParentActivity(), false, false);
        a8Var2.j(nd6.M0(2131746357, null), R.drawable.msg_addbot, null);
        a8Var2.setMinimumWidth(op7.p2);
        a8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, bd2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        zv1 zv1Var2 = new zv1(bundle);
        zv1Var2.ha = true;
        zv1Var.presentFragmentAsPreviewWithMenu(zv1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        zv1Var.p5();
    }

    @Override // vc2
    public final void G(bd2 bd2Var) {
        s67 messageObject = bd2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.f6(true);
        zv1 zv1Var = this.a;
        zv1Var.getMessagesStorage().Z1(s67.B0(messageObject.k), messageObject.k);
        zv1Var.getMessagesController().j4.g(messageObject, true, false);
        f(bd2Var, true, false, true);
    }

    @Override // vc2
    public final boolean G0(bd2 bd2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean l3 = s67.l3(bd2Var.getMessageObject().k);
        zv1 zv1Var = this.a;
        if (l3) {
            TLRPC.Message message = bd2Var.getMessageObject().k;
            long n = fh3.n(message != null ? message.from_id : null);
            d41 b0 = d41.b0(zv1Var);
            i2 = ((e) zv1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, hm.S2(nd6.a0(null, null, 2131743708, fh3.k(i2, n)))).k(true);
            return false;
        }
        if (!bd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = bd2Var.getMessageObject().k;
            long n2 = fh3.n(message2 != null ? message2.from_id : null);
            d41 b02 = d41.b0(zv1Var);
            i = ((e) zv1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, hm.S2(nd6.a0(null, null, 2131743709, fh3.k(i, n2)))).k(true);
            return false;
        }
        if (!zv1Var.getUserConfig().p()) {
            d41.b0(zv1Var).Q(R.raw.star_premium_2, 36, hm.N2(nd6.M0(2131743685, null), -1, 2, new su1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = de2.M(zv1Var.e, zv1Var.r8, true);
        final jaa sendMessagesHelper = zv1Var.getSendMessagesHelper();
        final s67 messageObject = bd2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(s67.B0(messageObject.k)), Integer.valueOf(messageObject.e1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.e1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().k1(s67.B0(messageObject.k));
        if (z) {
            tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() { // from class: u9a
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                jaa jaaVar = jaa.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final nh7 messagesStorage = jaaVar.getMessagesStorage();
                    s67 s67Var = messageObject;
                    final long B0 = s67.B0(s67Var.k);
                    final int e1 = s67Var.e1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    aq3 aq3Var = messagesStorage.a;
                    final long j = M;
                    aq3Var.c(new Runnable() { // from class: tg7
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
                            nh7 nh7Var = nh7.this;
                            long j2 = B0;
                            int i4 = e1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = nh7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            s67.Y5(nh7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = nh7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                s67.p5(TLdeserialize);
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
                                                    fd4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (nh7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (nh7Var.u0(5, j2)) {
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
                                if (nh7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = nh7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            fd4.g(e, true);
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
                                            s67.Y5(nh7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = nh7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        fd4.g(e, true);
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
                    jaaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                hm.c3(new w74((Object) jaaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [jv1] */
    @Override // vc2
    public final void G1(bd2 bd2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull O0;
        TLRPC.User currentUser = bd2Var.getCurrentUser();
        zv1 zv1Var = this.a;
        if (!hm.C1(zv1Var.getParentActivity()) || (chat = zv1Var.e) == null || currentUser == null || de2.V(chat)) {
            return;
        }
        ye7 messagesController = zv1Var.getMessagesController();
        long j = zv1Var.e.id;
        long j2 = currentUser.id;
        zj6 zj6Var = (zj6) messagesController.q1.f(j);
        if (zj6Var == null && (O0 = messagesController.O0(j)) != null && O0.participants != null) {
            for (int i = 0; i < O0.participants.participants.size(); i++) {
                chatParticipant = O0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) zj6Var.f(j2);
        e(bd2Var, chatParticipant);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (fh3.n(r5) != r8.l6) goto L77;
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
    @Override // vc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(bd2 bd2Var, int i, float f, float f2, boolean z) {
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
        TLRPC.Chat N0;
        TLRPC.Message message2;
        TLRPC.MessageReplyHeader messageReplyHeader3;
        TLRPC.MessageReplyHeader messageReplyHeader4;
        TLRPC.Chat N02;
        TLRPC.MessageReplyHeader messageReplyHeader5;
        s67 s67Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        zv1 zv1Var = this.a;
        if (!b && !z) {
            aVar = ((e) zv1Var).actionBar;
            if ((aVar.z() || zv1Var.c8()) && !zv1Var.v9.y(bd2Var.getMessageObject())) {
                zv1Var.Sa(bd2Var, f, f2, !bd2Var.E2(f));
                return;
            }
            return;
        }
        if (nec.B(zv1Var.f)) {
            Z0(bd2Var);
            return;
        }
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.e4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    ht2.v(null, 2131744228, d41.b0(zv1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = fh3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.e1();
                storyItem.messageType = 3;
                q9b.b(storyItem, zv1Var.f);
                zv1Var.getOrCreateStoryViewer().J(zv1Var.getParentActivity(), storyItem, i9b.a(zv1Var.A0));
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
                long j2 = zv1Var.l6;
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
                                    j2 = fh3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = fh3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = fh3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            N0 = j >= 0 ? zv1Var.getMessagesController().N0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == zv1Var.l6 || N0 == null || de2.t0(N0) || (!N0.left && !N0.kicked)) {
                                    if (((j == zv1Var.l6 && (!de2.c0(zv1Var.e) || !z3)) || j == Long.MAX_VALUE) && (zv1Var.g4 != 3 || ((s67Var = messageObject.C) != null && s67Var.P1() == zv1Var.c()))) {
                                        int i2 = zv1Var.g4;
                                        if (i2 == 2 || i2 == 1) {
                                            zv1Var.o9.a0(i);
                                            zv1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            zv1Var.j8 = bArr;
                                        } else if (num != null) {
                                            zv1Var.i8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                zv1Var.f8 = true;
                                                zv1Var.h8 = messageReplyHeader5.quote_text;
                                                zv1Var.k8 = r9;
                                                zv1Var.e8 = true;
                                            }
                                        }
                                        o97 o97Var = new o97((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!zv1Var.D0.O) {
                                            o97Var.run();
                                            return;
                                        }
                                        zv1Var.G3 = false;
                                        zv1Var.Kb(false, true, false);
                                        zv1Var.od(zv1Var.getMediaDataController().e0(), zv1Var.getMediaDataController().f1, zv1Var.getMediaDataController().k0());
                                        hm.d3(o97Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.H1 != null) {
                                        l11 l11Var = zv1Var.sc;
                                        if (l11Var != null) {
                                            l11Var.a(false);
                                            zv1Var.sc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        final vu vuVar = new vu(this, messageObject, bd2Var);
                                        zv1Var.sc = vuVar;
                                        int e1 = messageObject.e1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (N02 = ye7.t1(launchActivity.P).N0(Long.valueOf(-j))) != null && de2.c0(N02)) {
                                            vuVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: n26
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    vu vuVar2 = vuVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.C1;
                                                            vuVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.C1;
                                                            vuVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, e1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        vuVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat N03 = ye7.t1(launchActivity.P).N0(Long.valueOf(j3));
                                            if (N03 != null && N03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: n26
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        vu vuVar2 = vuVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.C1;
                                                                vuVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.C1;
                                                                vuVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, e1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) b10.g(1, arrayList) : null;
                                        if (eVar == null || ye7.t1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            hm.c3(new a26(launchActivity, bundle, bArr3, i, num2, str5, i3, j, vuVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.O5()) {
                                TLRPC.Message message6 = messageObject.k;
                                d41.b0(zv1Var).Q(R.raw.error, 36, nd6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (N0 == null || !N0.megagroup) ? de2.T(N0) ? 2131746127 : 2131746128 : 2131746126 : (N0 == null && N0.megagroup) ? 2131745951 : !de2.T(N0) ? 2131745952 : 2131745953, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                zv1Var.Zc(messageObject, true);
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
                    d41.b0(zv1Var).Q(R.raw.error, 36, nd6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (N0 == null || !N0.megagroup) ? de2.T(N0) ? 2131746127 : 2131746128 : 2131746126 : (N0 == null && N0.megagroup) ? 2131745951 : !de2.T(N0) ? 2131745952 : 2131745953, null)).k(true);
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
                d41.b0(zv1Var).Q(R.raw.error, 36, nd6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (N0 == null || !N0.megagroup) ? de2.T(N0) ? 2131746127 : 2131746128 : 2131746126 : (N0 == null && N0.megagroup) ? 2131745951 : !de2.T(N0) ? 2131745952 : 2131745953, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = zv1Var.l6;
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
            d41.b0(zv1Var).Q(R.raw.error, 36, nd6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (N0 == null || !N0.megagroup) ? de2.T(N0) ? 2131746127 : 2131746128 : 2131746126 : (N0 == null && N0.megagroup) ? 2131745951 : !de2.T(N0) ? 2131745952 : 2131745953, null)).k(true);
        }
    }

    @Override // vc2
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        zv1 zv1Var = this.a;
        if (zv1Var.b8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (zv1Var.getParentActivity() != null) {
            if (zv1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ns1 ns1Var = zv1Var.a0;
                s67 messageObject = bd2Var.getMessageObject();
                s67 messageObject2 = bd2Var.getMessageObject();
                cr1 cr1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                l11 l11Var = zv1Var.sc;
                if (l11Var != null) {
                    l11Var.a(true);
                    zv1Var.sc = null;
                }
                if (str == null || bd2Var.getMessageObject() == null) {
                    zv1Var.sc = null;
                } else {
                    cr1Var = new cr1(zv1Var, bd2Var.getMessageObject().e1(), str, bd2Var, (byte) 1);
                    zv1Var.sc = cr1Var;
                }
                ns1Var.v0(keyboardButtonProto, messageObject, messageObject2, cr1Var);
            }
        }
    }

    @Override // vc2
    public final void I1(bd2 bd2Var) {
        s67 messageObject = bd2Var.getMessageObject();
        zv1 zv1Var = this.a;
        zv1Var.v5 = messageObject;
        zv1Var.D7();
    }

    @Override // vc2
    public final void J0(bd2 bd2Var) {
        int i;
        int i2;
        zr1 zr1Var;
        s67 primaryMessageObject = bd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            zv1 zv1Var = this.a;
            wr1 wr1Var = zv1Var.A0;
            if (wr1Var != null && (zr1Var = zv1Var.C0) != null && zr1Var.y < 0) {
                for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = zv1Var.A0.getChildAt(childCount);
                    zv1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (!(childAt instanceof bd2)) {
                            if (childAt instanceof dm1) {
                                i2 = zv1Var.i7(childAt);
                                break;
                            }
                        } else {
                            if (((bd2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = zv1Var.i7(childAt);
                                break;
                            }
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            zv1Var.ad(primaryMessageObject, false);
            ei5 ei5Var = zv1Var.P1;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            if (i < 0 || bd2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            zv1Var.C0.g1(i, i2);
        }
    }

    @Override // vc2
    public final og8 J1() {
        return this.a.Ua;
    }

    @Override // vc2
    public final boolean K() {
        SparseArray[] sparseArrayArr = this.a.o6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // vc2
    public final void K0(bd2 bd2Var, float f, float f2) {
        this.a.Y5(bd2Var, true, false, f, f2, false, false, false);
    }

    @Override // vc2
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ql2(str2, str, false), 0, spannableString.length(), 33);
        hm.g(spannableString);
        d41.b0(this.a).i(nd6.M0(2131751955, null)).j();
    }

    @Override // vc2
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
        r02 r02Var;
        zv1 zv1Var = this.a;
        if (!z && (r02Var = zv1Var.c4) != null) {
            r02Var.b(bd2Var.getMessageObject(), characterStyle instanceof lbc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof qp4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        zv1Var.m6(characterStyle, z, bd2Var.getMessageObject(), bd2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // vc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L1(long j) {
        TLRPC.ChatFull O0;
        zv1 zv1Var = this.a;
        TLRPC.Chat chat = zv1Var.e;
        if (chat != null && !de2.V(chat)) {
            ye7 messagesController = zv1Var.getMessagesController();
            long j2 = zv1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            zj6 zj6Var = (zj6) messagesController.q1.f(j2);
            if (zj6Var == null && (O0 = messagesController.O0(j2)) != null && O0.participants != null) {
                for (int i = 0; i < O0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) zj6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // vc2
    public final boolean M() {
        zv1 zv1Var = this.a;
        return nec.B(zv1Var.f) || nec.D(zv1Var.f);
    }

    @Override // vc2
    public final String M0(bd2 bd2Var) {
        zv1 zv1Var;
        int i;
        if (bd2Var.getMessageObject() == null || (i = (zv1Var = this.a).oc) == 0 || i != bd2Var.getMessageObject().e1() || zv1Var.pc != 3) {
            return null;
        }
        return zv1Var.rc;
    }

    @Override // vc2
    public final void M1(bd2 bd2Var, z58 z58Var) {
        TLRPC.Message message;
        if (bd2Var == null) {
            z58Var.run();
            return;
        }
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject == null || ((messageObject.n4() && !messageObject.Y2()) || (message = messageObject.k) == null || message.rich_message == null)) {
            z58Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // vc2
    public final int N() {
        return this.a.g4;
    }

    @Override // vc2
    public final void N0(bd2 bd2Var) {
        float L;
        if (bd2Var.getMessageObject().y3()) {
            Q0();
            return;
        }
        zv1 zv1Var = this.a;
        if (zv1Var.A3 || zv1Var.A0 == null || zv1Var.getParentActivity() == null || zv1Var.fragmentView == null) {
            return;
        }
        if (zv1Var.J2 == null) {
            int indexOfChild = zv1Var.m1.indexOfChild(zv1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            ei5 x4 = zv1Var.x4(250.0f, 3, indexOfChild + 1, false);
            zv1Var.J2 = x4;
            x4.u(nd6.M0(2131749051, null));
        }
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = bd2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float L2 = hm.L(22.0f);
                L = (messageObject.O3() || !bd2Var.w9 || bd2Var.h9 == null) ? L2 : hm.L(20.0f) + L2;
            } else {
                L = (bd2Var.getMeasuredHeight() - Math.max(0, bd2Var.getBottom() - ((View) bd2Var.getParent()).getMeasuredHeight())) - hm.L(50.0f);
            }
            if (zv1Var.x7(bd2Var, L) > hm.L(80.0f)) {
                zv1Var.J2.x(zv1Var.w7(bd2Var, bd2Var.getForwardNameCenterX()), zv1Var.x7(bd2Var, L) - hm.L(4.0f), true);
            }
        }
    }

    @Override // vc2
    public final void N1(bd2 bd2Var) {
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.X5();
        messageObject.M1 = true;
        bd2Var.J1();
        bd2Var.requestLayout();
        this.a.D0.M(messageObject, false, false);
    }

    @Override // vc2
    public final void O(bd2 bd2Var) {
        s67 primaryMessageObject = bd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ad(primaryMessageObject, false);
    }

    @Override // vc2
    public final int P(bd2 bd2Var) {
        jj8 jj8Var;
        zv1 zv1Var = this.a;
        if (!zv1Var.vd.f || (jj8Var = zv1Var.Bd) == null || jj8Var.n != bd2Var || jj8Var.a.getWidth() <= 0) {
            return 0;
        }
        return zv1Var.Bd.a.getHeight();
    }

    @Override // vc2
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        s67 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (bd2Var != null && pageBlock != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.getParentActivity() != null && (messageObject = bd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    vm9 vm9Var = (vm9) arrayList2.get(i);
                    if (vm9Var instanceof in9) {
                        arrayList.add(((in9) vm9Var).r0);
                    } else if (vm9Var instanceof un9) {
                        arrayList.add(((un9) vm9Var).r0);
                    } else if (vm9Var instanceof an9) {
                        ArrayList arrayList3 = ((an9) vm9Var).Y;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((pm9) obj).b);
                        }
                    } else if (vm9Var instanceof mn9) {
                        ArrayList arrayList4 = ((mn9) vm9Var).Y;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((pm9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, zv1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new qu1(zv1Var, arrayList), null, 0L, 0L, 0L, true, new pu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // vc2
    public final void Q(bd2 bd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() != null) {
            if (zv1Var.va == null) {
                y39 y39Var = new y39(zv1Var.getParentActivity());
                zv1Var.va = y39Var;
                zv1Var.m1.addView(y39Var, dve.e(-1, -1, 48));
            }
            y39 y39Var2 = zv1Var.va;
            HashMap hashMap = y39Var2.a;
            ArrayList arrayList = y39Var2.c;
            arrayList.clear();
            int i = y39Var2.d;
            aec h = aec.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = iu6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && ye7.t1(i).Y1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ye7.t1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !fh3.B(j3)) {
                        if (fh3.D(dialog.id)) {
                            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(dialog.id));
                            if (Y1 != null && !nec.v(Y1) && !nec.z(Y1) && !nec.C(Y1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-dialog.id));
                            if (N0 != null && !N0.forum && !de2.r0(N0) && ((!N0.gigagroup || de2.N(N0)) && (!de2.T(N0) || N0.creator || (((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages) || N0.megagroup)))) {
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
            String b = y39.b(bd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && fh3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                x39 x39Var = new x39(y39Var2, bd2Var, arrayList5, new d29(y39Var2, b, (byte) 6));
                x39Var.setBounds(0, 0, y39Var2.getMeasuredWidth(), y39Var2.getMeasuredHeight());
                x39Var.setCallback(y39Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, x39Var);
            }
        }
    }

    @Override // vc2
    public final void Q0() {
        zv1 zv1Var = this.a;
        zv1Var.i6();
        UndoView undoView = zv1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, zv1Var.l6, null);
    }

    @Override // vc2
    public final boolean R1(s67 s67Var) {
        return !this.a.s.containsKey(s67Var);
    }

    @Override // vc2
    public final iw1 S() {
        return this.a.Ic;
    }

    @Override // vc2
    public final void T(s67 s67Var) {
        this.a.s.put(s67Var, Boolean.TRUE);
    }

    @Override // vc2
    public final void T0(bd2 bd2Var) {
        zv1 zv1Var = this.a;
        if (!zv1Var.getMessagesController().h5()) {
            ie ieVar = new ie(3, null, zv1Var.getParentActivity());
            ieVar.q(200L);
            zv1Var.getMessagesController().S0(new gu(this, ieVar, bd2Var, (byte) 10));
        } else {
            if (bd2Var.getMessageObject() != null) {
                bd2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            bd2Var.K3();
        }
    }

    @Override // vc2
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        s67 messageObject;
        if (chat == null) {
            return;
        }
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.z() || zv1Var.c8()) {
            zv1Var.Sa(bd2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = bd2Var.getMessageObject()) == null || s67.B0(messageObject.k) == 1271266957) {
            j(bd2Var, chat, i, z);
        } else {
            zv1Var.Fa(fh3.n(messageObject.k.from_id));
        }
    }

    @Override // vc2
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        dr1 dr1Var;
        int i;
        rg7 rg7Var;
        s67 messageObject = bd2Var.getMessageObject();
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
                        TLRPC.TL_message O5 = zv1.O5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            O5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            O5.attachPath = message.attachPath;
                        }
                        O5.media = tL_messageExtendedMedia.media;
                        O5.noforwards = true;
                        arrayList.add(new s67(messageObject.K1, O5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                zv1 zv1Var = this.a;
                r0.T1(null, zv1Var, zv1Var.Ca);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.fb);
                return;
            }
            return;
        }
        zv1 zv1Var2 = this.a;
        l11 l11Var = zv1Var2.sc;
        if (l11Var != null) {
            l11Var.a(true);
            zv1Var2.sc = null;
        }
        if (bd2Var.getMessageObject() == null) {
            zv1Var2.sc = null;
            dr1Var = null;
        } else {
            dr1Var = new dr1(zv1Var2, bd2Var.getMessageObject().e1(), bd2Var, b);
            zv1Var2.sc = dr1Var;
        }
        i = ((e) this.a).currentAccount;
        e0b v = e0b.v(i, false);
        Objects.requireNonNull(dr1Var);
        zo1 zo1Var = new zo1(dr1Var, (byte) 10);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        wqb F = e0b.F();
        if (messageObject == null || context == null) {
            rg7Var = null;
        } else {
            long B0 = s67.B0(messageObject.k);
            int e1 = messageObject.e1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = ye7.t1(v.a).k1(B0);
            tL_inputInvoiceMessage.msg_id = e1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = wx0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            rg7Var = new rg7((Object) v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new av0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) zo1Var, (byte) 22)), (byte) 18);
        }
        if (rg7Var != null) {
            dr1Var.b = rg7Var;
            dr1Var.d();
        }
    }

    @Override // vc2
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(bd2Var, reactionCount, z, f, f2);
    }

    @Override // vc2
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        zv1 zv1Var = this.a;
        zv1Var.getSendMessagesHelper().m0(true, bd2Var.getMessageObject(), keyboardInlineButton, null, null, zv1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // vc2
    public final boolean V1(bd2 bd2Var, final TLRPC.User user) {
        char c;
        int i;
        yc0 b;
        int i2;
        rs1 rs1Var;
        qs1 qs1Var;
        final byte b2 = 0;
        if (!g()) {
            return false;
        }
        zv1 zv1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (zv1Var.e == null || ((rs1Var = zv1Var.d1) != null && rs1Var.getVisibility() == 0) || ((qs1Var = zv1Var.T) != null && qs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = zv1Var.e;
        ?? r4 = (chat == null || !(zv1Var.s4 == 0 || zv1Var.x4) || (de2.T(chat) && !zv1Var.e.megagroup)) ? 0 : 1;
        ed0[] ed0VarArr = new ed0[r2 + 2 + r4];
        ed0VarArr[0] = ed0.d;
        ed0VarArr[1] = ed0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            ed0VarArr[2] = ed0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            ed0VarArr[c] = ed0.r;
        }
        TLRPC.UserFull Z1 = zv1Var.getMessagesController().Z1(user.id);
        if (Z1 != null) {
            b = yc0.c(user, Z1, ed0VarArr);
            if (!bj4.h(b)) {
                i2 = ((e) zv1Var).classGuid;
                b = yc0.b(user, i2, ed0VarArr);
            }
        } else {
            i = ((e) zv1Var).classGuid;
            b = yc0.b(user, i, ed0VarArr);
        }
        if (bj4.h(b)) {
            bj4.t().J((ViewGroup) zv1Var.fragmentView, zv1Var.Ca, b, new jf((Object) this, (Object) bd2Var, (Object) user, (byte) 15));
            return true;
        }
        bw5 I = bw5.I(zv1Var, bd2Var);
        I.b(R.drawable.msg_openprofile, nd6.M0(2131747481, null), new Runnable(this) { // from class: xu1
            public final /* synthetic */ jv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b5) {
                    case 0:
                        jv1Var.o(user2, false);
                        break;
                    case 1:
                        jv1Var.c(user2);
                        break;
                    default:
                        jv1Var.a.Da(user2);
                        break;
                }
            }
        }, false);
        I.b(R.drawable.msg_discussion, nd6.M0(2131745297, null), new oo1(this, bd2Var, user, (byte) 7), false);
        I.k(R.drawable.msg_mention, nd6.M0(2131748331, null), new Runnable(this) { // from class: xu1
            public final /* synthetic */ jv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b5) {
                    case 0:
                        jv1Var.o(user2, false);
                        break;
                    case 1:
                        jv1Var.c(user2);
                        break;
                    default:
                        jv1Var.a.Da(user2);
                        break;
                }
            }
        }, r2);
        I.k(R.drawable.msg_search, nd6.M0(2131753719, null), new Runnable(this) { // from class: xu1
            public final /* synthetic */ jv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b5) {
                    case 0:
                        jv1Var.o(user2, false);
                        break;
                    case 1:
                        jv1Var.c(user2);
                        break;
                    default:
                        jv1Var.a.Da(user2);
                        break;
                }
            }
        }, r4);
        I.t = false;
        I.i = (byte) 3;
        I.c0 = true;
        I.b0(0.0f, -hm.L(48.0f));
        I.a0();
        return true;
    }

    @Override // vc2
    public final void W(bd2 bd2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        boolean z = true;
        if (aVar.z() || zv1Var.c8()) {
            zv1Var.Sa(bd2Var, f, f2, true);
            return;
        }
        if (bd2Var != null && bd2Var.getMessageObject() != null && bd2Var.getMessageObject().q4()) {
            q1(bd2Var, 10);
            return;
        }
        if (!de2.c0(zv1Var.e) && !zv1Var.k8()) {
            z = false;
        }
        o(user, z);
    }

    @Override // vc2
    public final boolean W1(bd2 bd2Var) {
        s67 messageObject = bd2Var == null ? null : bd2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        zv1 zv1Var = this.a;
        return (zv1Var.g4 == 1 || zv1Var.a8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // vc2
    public final void X0(bd2 bd2Var) {
        int i;
        ag2 ag2Var;
        n67 n67Var;
        int i2;
        zv1 zv1Var = this.a;
        y39 y39Var = zv1Var.va;
        if (y39Var != null) {
            HashMap hashMap = y39Var.a;
            x39 x39Var = (x39) hashMap.get(y39.b(bd2Var));
            v31 v31Var = null;
            s67 s67Var = x39Var != null ? x39Var.F : null;
            x39 x39Var2 = (x39) zv1Var.va.a.get(y39.b(bd2Var));
            long j = (x39Var2 == null || (i2 = x39Var2.S) == -1) ? 0L : x39Var2.x[i2].d;
            if (s67Var != null && j != 0) {
                Activity parentActivity = zv1Var.getParentActivity();
                i = ((e) zv1Var).currentAccount;
                if (!jk.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (s67Var.c1() == 0 || (n67Var = (n67) zv1Var.P6.f(s67Var.c1())) == null) ? null : n67Var.d;
                    if (arrayList == null) {
                        arrayList = te4.t(s67Var);
                    }
                    boolean z = j == aec.h(aec.t0).n;
                    long j2 = j;
                    ag2 ag2Var2 = new ag2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        ag2Var2.run();
                        ag2Var = null;
                    } else {
                        ag2Var = ag2Var2;
                    }
                    v31Var = d41.v(zv1Var.getParentActivity(), zv1Var, null, 1, j2, 1, zv1Var.getThemedColor(brb.wj), zv1Var.getThemedColor(brb.yj), 5000, false, ag2Var);
                    v31Var.k = true;
                    v31Var.k(v31Var.e instanceof g31);
                }
            }
            x39 x39Var3 = (x39) hashMap.get(y39.b(bd2Var));
            if (x39Var3 != null) {
                if (v31Var == null) {
                    x39Var3.S = -1;
                    x39Var3.d();
                    return;
                }
                z21 z21Var = v31Var.e;
                if (!(z21Var instanceof c31)) {
                    x39Var3.d();
                    return;
                }
                c31 c31Var = (c31) z21Var;
                x39Var3.X = c31Var;
                c31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = x39Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(x39Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // vc2
    public final void Y(int i) {
        int i2;
        SpannableStringBuilder S2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        zv1 zv1Var = this.a;
        try {
            if (i == 0) {
                zv1Var.t5();
                lt1 lt1Var = zv1Var.O3;
                if (lt1Var != null) {
                    lt1Var.l(0L, 84, null, new su1(this, b3));
                    zv1Var.O3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = nd6.x(zv1Var.getMessagesController().I3, true);
                if (zv1Var.getMessagesController().I3 > 0) {
                    i3 = ((e) zv1Var).currentAccount;
                    S2 = hm.S2(nd6.G(v5c.h(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) zv1Var).currentAccount;
                    S2 = hm.S2(nd6.G(v5c.h(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                d41.b0(zv1Var).G(R.raw.transcribe, 6, S2).k(true);
                zv1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = nd6.x(zv1Var.getMessagesController().I3, true);
                d41 b0 = d41.b0(zv1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) hm.S2(nd6.G(zv1Var.getMessagesController().H3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? hm.N2(nd6.M0(2131743591, null), -1, 0, new su1(this, b2), null) : zv1Var.getMessagesController().I3 <= 0 ? "" : hm.N2(nd6.a0(null, null, 2131743590, x2), -1, 0, new su1(this, b), null));
                b0.getClass();
                c31 c31Var = new c31(b0.X(), b0.c);
                c31Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                c31Var.b.setText(append);
                c31Var.b.setSingleLine(false);
                c31Var.b.setMaxLines(6);
                b0.b(c31Var, 7000).k(true);
                xx0.E.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // vc2
    public final boolean Z() {
        return this.a.g4 == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (de2.t0(r1) != false) goto L82;
     */
    @Override // vc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(bd2 bd2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        n67 n67Var;
        int i4;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() == null) {
            return;
        }
        m4c m4cVar = zv1Var.g2;
        boolean z = true;
        if (m4cVar != null && zv1Var.s4 == 0 && (bd2Var.l6 || bd2Var.m6)) {
            m4cVar.k(bd2Var.getMessageObject().Y1(), true);
            return;
        }
        if (zv1Var.getMessagesController().y2()) {
            i4 = ((e) zv1Var).currentAccount;
            i5.b(i4);
            return;
        }
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            ns1Var.U();
        }
        s67 messageObject = bd2Var.getMessageObject();
        int i5 = zv1Var.g4;
        if (i5 == 2) {
            zv1Var.o9.a0(messageObject.e1());
            zv1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && zv1Var.d4 == 2) || !((!nec.B(zv1Var.f) && !nec.D(zv1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (nec.B(zv1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                zv1Var.qa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (zv1Var.g4 == 7 && zv1Var.d4 == 2) {
                zv1Var.va(messageObject);
                return;
            } else {
                zv1Var.wa(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.c1() == 0 || (n67Var = (n67) zv1Var.P6.f(messageObject.c1())) == null) ? null : n67Var.d;
        if (arrayList == null) {
            arrayList = te4.t(messageObject);
        }
        if (zv1Var.getMessagesController().l5()) {
            int i6 = messageObject.K1;
            if (!messageObject.q4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = s67.B0(message2);
                TLRPC.Chat N0 = ye7.t1(i6).N0(Long.valueOf(-B0));
                if (N0 == null || !N0.noforwards) {
                    if (B0 >= 0 || !de2.V(N0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = fh3.n(peer);
                            TLRPC.Chat N02 = ye7.t1(i6).N0(Long.valueOf(-n));
                            if (n < 0) {
                                if (N02 != null) {
                                }
                                if (de2.V(N02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    zv1Var.showDialog(new dv1(this, zv1Var.getParentActivity(), zv1Var, arrayList, de2.T(zv1Var.e), z2, zv1Var.Ca, z2, messageObject));
                    Activity parentActivity = zv1Var.getParentActivity();
                    i2 = ((e) zv1Var).classGuid;
                    hm.g3(parentActivity, i2);
                    zv1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        zv1Var.showDialog(new dv1(this, zv1Var.getParentActivity(), zv1Var, arrayList, de2.T(zv1Var.e), z22, zv1Var.Ca, z22, messageObject));
        Activity parentActivity2 = zv1Var.getParentActivity();
        i2 = ((e) zv1Var).classGuid;
        hm.g3(parentActivity2, i2);
        zv1Var.fragmentView.requestLayout();
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        zv1 zv1Var = this.a;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            CharSequence fieldText = ns1Var.getFieldText();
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
            String K = de2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                zv1Var.a0.setFieldText(spannableStringBuilder);
                hm.d3(new su1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // vc2
    public final CharacterStyle a0(bd2 bd2Var) {
        zv1 zv1Var;
        int i;
        if (bd2Var.getMessageObject() == null || (i = (zv1Var = this.a).oc) == 0 || i != bd2Var.getMessageObject().e1() || zv1Var.pc != 1) {
            return null;
        }
        return zv1Var.qc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vc2
    public final void a2(bd2 bd2Var, float f, float f2) {
        s67 messageObject = bd2Var.getMessageObject();
        int i = messageObject.D;
        zv1 zv1Var = this.a;
        if (i != 16) {
            zv1Var.Y5(bd2Var, true, false, f, f2, messageObject.I3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = zv1Var.f;
            if (user != null) {
                boolean I4 = messageObject.I4();
                TLRPC.UserFull userFull = zv1Var.s8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                aoc.m(user, I4, i2, zv1Var.getParentActivity(), zv1Var.getMessagesController().Z1(zv1Var.f.id), zv1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(zv1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(fh3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.e1();
        ie ieVar = new ie(3, null, zv1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = zv1Var.getMessagesController().m4.E3.f();
        ieVar.setOnCancelListener(new gu0(this, zv1Var.getConnectionsManager().sendRequest(getgroupcall, new io0((Object) this, (Object) ieVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        ieVar.q(600L);
    }

    @Override // vc2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) zv1Var).actionBar;
        if (aVar2.z() || zv1Var.c8()) {
            return false;
        }
        z = ((e) zv1Var).inPreviewMode;
        return !z;
    }

    @Override // vc2
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject != null) {
            int a = yk8.a(messageObject);
            boolean a2 = nwd.a(a, 7);
            zv1 zv1Var = this.a;
            if (a2) {
                d41.b0(zv1Var).Q(R.raw.e_hand_2, 36, yk8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                zv1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                bd2Var.c0(true);
                return;
            }
            if (zv1Var.getParentActivity() != null) {
                if (zv1Var.C2 == null) {
                    int indexOfChild = zv1Var.m1.indexOfChild(zv1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ei5 x4 = zv1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    zv1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<ad2> pollButtons = bd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        ad2 ad2Var = pollButtons.get(i4);
                        float y = ((bd2Var.getY() + ad2Var.b) - hm.L(4.0f)) - zv1Var.Q9;
                        zv1Var.F2 = hm.L(13.3f) + ad2Var.a;
                        int A = b10.A(6.0f, ad2Var.b, i3);
                        zv1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = zv1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        zv1Var.A0.y0(0, (int) f, null);
                        zv1Var.E2 = bd2Var;
                        return;
                    }
                }
                zv1Var.rc(bd2Var, i, i2, i3);
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        zv1 zv1Var = this.a;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            CharSequence fieldText = ns1Var.getFieldText();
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
            String p = nec.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(te4.o(nec.k(user, false), " "));
                spannableString.setSpan(new lbc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            zv1Var.a0.setFieldText(spannableStringBuilder);
            hm.d3(new su1(this, (byte) 7), 200L);
        }
    }

    @Override // vc2
    public final boolean c0() {
        boolean z;
        zv1 zv1Var = this.a;
        if (zv1Var.c8()) {
            return false;
        }
        z = ((e) zv1Var).inPreviewMode;
        return !z;
    }

    @Override // vc2
    public final void d() {
        this.a.m1.getClass();
    }

    @Override // vc2
    public final void d0(s67 s67Var) {
        if (s67.K4(s67Var.k)) {
            this.a.Eb(s67Var, true);
        }
    }

    @Override // vc2
    public final void d2() {
        this.a.Q7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(bd2 bd2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        wqb wqbVar;
        TLRPC.User currentUser = bd2Var.getCurrentUser();
        zv1 zv1Var = this.a;
        zv1Var.getUserConfig().f();
        if (!hm.C1(zv1Var.getParentActivity()) || (chat = zv1Var.e) == null || currentUser == null || de2.V(chat)) {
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
                z = channelParticipant.promoted_by == zv1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == zv1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = zv1Var.getParentActivity();
                i = ((e) zv1Var).currentAccount;
                long j = -zv1Var.e.id;
                wqbVar = ((e) zv1Var).resourceProvider;
                tmb.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, wqbVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (de2.T(zv1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    zv1Var.getMessagesController();
                    tL_channels_getParticipant.channel = ye7.j1(zv1Var.e);
                    tL_channels_getParticipant.participant = zv1Var.getMessagesController().k1(currentUser.id);
                    zv1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new lc(b), new wf2((Object) this, (Object) bd2Var, (byte) 9));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == zv1Var.getUserConfig().e();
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
        Activity parentActivity2 = zv1Var.getParentActivity();
        i = ((e) zv1Var).currentAccount;
        long j2 = -zv1Var.e.id;
        wqbVar = ((e) zv1Var).resourceProvider;
        tmb.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, wqbVar);
    }

    @Override // vc2
    public final void e2(bd2 bd2Var) {
        zv1 zv1Var = this.a;
        zv1Var.Va.k(bd2Var, zv1Var, true);
        zv1Var.A0.K0(false);
    }

    public final void f(bd2 bd2Var, boolean z, boolean z2, boolean z3) {
        s67 primaryMessageObject;
        int i;
        int i2;
        zr1 zr1Var;
        if (bd2Var == null || (primaryMessageObject = bd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        zv1 zv1Var = this.a;
        wr1 wr1Var = zv1Var.A0;
        if (wr1Var != null && (zr1Var = zv1Var.C0) != null && zr1Var.y < 0) {
            for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = zv1Var.A0.getChildAt(childCount);
                zv1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (!(childAt instanceof bd2)) {
                        if (childAt instanceof dm1) {
                            i2 = zv1Var.i7(childAt);
                            break;
                        }
                    } else {
                        if (((bd2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = zv1Var.i7(childAt);
                            break;
                        }
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && bd2Var.getCurrentMessagesGroup() == null) {
            zr1 zr1Var2 = zv1Var.C0;
            if (z3) {
                zv1Var.A0.getClass();
                zr1Var2.h1(RecyclerView.S(bd2Var), bd2Var.getTop() - ((int) zv1Var.Q9), false);
            } else {
                zr1Var2.g1(i, i2);
            }
        }
        zv1Var.c1 = z2;
        zv1Var.ad(primaryMessageObject, false);
        zv1Var.c1 = false;
    }

    @Override // vc2
    public final void f1(bd2 bd2Var, float f, float f2) {
        x39 x39Var;
        y39 y39Var = this.a.va;
        if (y39Var == null || (x39Var = (x39) y39Var.a.get(y39.b(bd2Var))) == null) {
            return;
        }
        u39[] u39VarArr = x39Var.x;
        RectF rectF = x39Var.r;
        if (x39Var.N) {
            float f3 = (f - rectF.left) + x39Var.V;
            float f4 = (f2 - rectF.top) + x39Var.W;
            int b = (((float) (-hm.L(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : owe.b((int) Math.floor((f3 - (hm.L(9.0f) - (hm.L(11.0f) / 2.0f))) / hm.L(53.0f)), 0, u39VarArr.length - 1);
            if (x39Var.S != b) {
                x39Var.a.performHapticFeedback(3, 1);
                x39Var.S = b;
                int i = 0;
                while (i < u39VarArr.length) {
                    u39 u39Var = u39VarArr[i];
                    boolean z = b == i;
                    if (u39Var.p != z) {
                        ValueAnimator valueAnimator = u39Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        u39Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(u39Var.o, z ? 1.0f : 0.0f);
                        u39Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        u39Var.n.addUpdateListener(u39Var);
                        u39Var.n.setInterpolator(w39.a);
                        u39Var.n.start();
                    }
                    u39 u39Var2 = u39VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (u39Var2.m != z2) {
                        ValueAnimator valueAnimator2 = u39Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        u39Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(u39Var2.l, z2 ? 1.0f : 0.0f);
                        u39Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        u39Var2.k.addUpdateListener(u39Var2);
                        u39Var2.k.setInterpolator(w39.a);
                        u39Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    public final boolean g() {
        zv1 zv1Var = this.a;
        if (nec.D(zv1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = zv1Var.e;
        if (chat != null) {
            return !de2.T(chat) || zv1Var.e.megagroup;
        }
        return false;
    }

    @Override // vc2
    public final void g0(String str) {
        zv1 zv1Var = this.a;
        rs1 rs1Var = zv1Var.d1;
        if (rs1Var == null || rs1Var.getVisibility() != 0) {
            qs1 qs1Var = zv1Var.T;
            if ((qs1Var == null || qs1Var.getVisibility() != 0) && zv1Var.a0 != null && str != null && str.length() > 0) {
                zv1Var.a0.setFieldText("@" + str + " ");
                zv1Var.a0.q1();
            }
        }
    }

    @Override // vc2
    public final boolean h() {
        return false;
    }

    @Override // vc2
    public final void h0(bd2 bd2Var, int i) {
        boolean z = bd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        zv1 zv1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) bd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (zv1Var.l6 != j) {
                zv1Var.presentFragment(zv1.ha(j));
            } else {
                zv1Var.p1.e(false, false);
            }
        }
        if (bd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            zv1Var.presentFragment(ProfileActivity.S2(((TLRPC.TL_messageMediaGiveawayResults) bd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // vc2
    public final void h1(bd2 bd2Var) {
        jj8 jj8Var = this.a.Bd;
        if (jj8Var == null || jj8Var.n != bd2Var) {
            return;
        }
        jj8Var.x.getClass();
    }

    @Override // vc2
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
        f(bd2Var, z, true, z2);
    }

    @Override // vc2
    public final void i() {
        org.telegram.messenger.a.t();
        boolean z = f21.a;
        org.telegram.messenger.a.q();
        m11.u(this.a.getParentActivity(), f21.g);
    }

    @Override // vc2
    public final boolean i1() {
        zv1 zv1Var = this.a;
        return zv1Var.m1.getMeasuredWidth() > zv1Var.m1.getMeasuredHeight();
    }

    @Override // vc2
    public final boolean i2(int i) {
        boolean z;
        qm5 qm5Var;
        qm5 qm5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        zv1 zv1Var = this.a;
        z = ((e) zv1Var).inPreviewMode;
        if (!z || !zv1Var.ha) {
            return !b();
        }
        qm5Var = ((e) zv1Var).parentLayout;
        if (qm5Var != null) {
            qm5Var2 = ((e) zv1Var).parentLayout;
            ((ActionBarLayout) qm5Var2).p();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(bd2 bd2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        dr1 dr1Var;
        dr1 dr1Var2;
        kb4 kb4Var;
        zv1 zv1Var = this.a;
        TLRPC.Chat chat2 = zv1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                qr1 qr1Var = zv1Var.p1;
                if (qr1Var != null && i == 0) {
                    qr1Var.e(false, false);
                    return;
                } else {
                    if (bd2Var.getMessageObject() != null) {
                        zv1Var.J(i, bd2Var.getMessageObject().e1(), 0, 0, true, false);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !zv1Var.k8()) {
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
        r02 r02Var = zv1Var.c4;
        if (r02Var != null) {
            s67 messageObject = bd2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.e1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = r02Var.r.getCurrentAccount();
                    String str = r02Var.y;
                    long B0 = s67.B0(messageObject.k);
                    int e1 = messageObject.e1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = hb4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        kb4Var = null;
                    } else {
                        kb4Var = new kb4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        kb4Var.k = B0;
                        kb4Var.l = e1;
                    }
                    if (kb4Var != null) {
                        si2 si2Var = hb4.g;
                        ze zeVar = new ze(currentAccount, (Object) kb4Var, (byte) 24);
                        si2Var.b = bundle;
                        si2Var.c = zeVar;
                    }
                }
            }
        }
        if (z) {
            l11 l11Var = zv1Var.sc;
            if (l11Var != null) {
                l11Var.a(true);
                zv1Var.sc = null;
            }
            if (bd2Var != null && bd2Var.getMessageObject() != null) {
                dr1Var2 = new dr1(zv1Var, bd2Var.getMessageObject().e1(), bd2Var, (byte) 0);
                zv1Var.sc = dr1Var2;
                if (zv1Var.getMessagesController().C(bundle, zv1Var, bd2Var.getMessageObject(), dr1Var2)) {
                    return;
                }
                zv1 zv1Var2 = new zv1(bundle);
                if (dr1Var2 == null || i2 == 0) {
                    zv1Var.presentFragment(zv1Var2);
                    return;
                }
                dr1 dr1Var3 = dr1Var2;
                hm.d3(new o97((Object) this, (Object) dr1Var3, (Object) chat, i2, (Object) zv1Var2, (byte) 9), 5000L);
                dr1Var3.d();
                return;
            }
            dr1Var = null;
            zv1Var.sc = null;
        } else {
            dr1Var = null;
        }
        dr1Var2 = dr1Var;
        if (zv1Var.getMessagesController().C(bundle, zv1Var, bd2Var.getMessageObject(), dr1Var2)) {
        }
    }

    @Override // vc2
    public final void j0(bd2 bd2Var) {
        s67 messageObject = bd2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = nd6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = nd6.M0(2131746289, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        s67.d(spannableStringBuilder, false);
        n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
        zv1 zv1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((k67) arrayList.get(i)).l & 1) != 0) {
                    s67 s67Var = (s67) currentMessagesGroup.d.get(i);
                    if (s67Var != messageObject) {
                        int childCount = zv1Var.A0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = zv1Var.A0.getChildAt(i2);
                            if (childAt instanceof bd2) {
                                bd2 bd2Var2 = (bd2) childAt;
                                if (s67Var.T(bd2Var2.getMessageObject())) {
                                    bd2Var = bd2Var2;
                                }
                            }
                        }
                        messageObject = s67Var;
                    }
                } else {
                    i++;
                }
            }
        }
        zv1Var.mc(messageObject, spannableStringBuilder, 1);
        bd2Var.J3(1, false, true);
    }

    @Override // vc2
    public final boolean j1(s67 s67Var) {
        iu1 iu1Var;
        long B0 = s67.B0(s67Var.k);
        zv1 zv1Var = this.a;
        return (B0 == 1271266957 || ((iu1Var = zv1Var.D0) != null && iu1Var.O)) && zv1Var.g4 != 7;
    }

    @Override // vc2
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        c1a c1aVar;
        ei5 ei5Var;
        r02 r02Var;
        boolean z;
        long j2;
        r02 r02Var2;
        if (s67Var.R4() || s67Var.f4()) {
            d1a d1aVar = this.a.xa;
            if (d1aVar == null || d1aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!s67Var.O3()) {
                            d41.b0(this.a).w(R.drawable.tooltip_sound, nd6.M0(2131743133, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.xa = new d1a(this.a.getParentActivity());
                d1a d1aVar2 = this.a.xa;
                fn1 Eb = !s67Var.O3() ? this.a.Eb(s67Var, true) : null;
                ag2 Db = !s67Var.O3() ? this.a.Db(s67Var) : null;
                Activity activity = d1aVar2.a;
                b1a b1aVar = d1aVar2.c;
                d1aVar2.Y = Eb;
                d1aVar2.Z = Db;
                c1a c1aVar2 = d1aVar2.O;
                if (c1aVar2 != null) {
                    b1aVar.removeView(c1aVar2);
                    d1aVar2.O = null;
                }
                d1aVar2.P = bd2Var;
                s67 messageObject = bd2Var.getMessageObject();
                d1aVar2.N = messageObject;
                d1aVar2.T = messageObject != null && messageObject.g4();
                bd2 bd2Var2 = d1aVar2.P;
                d1aVar2.M = bd2Var2 != null ? bd2Var2.getResourcesProvider() : null;
                if (d1aVar2.P != null) {
                    d1aVar2.U = 0.0f;
                    d1aVar2.V = bd2Var.n;
                    if (bd2Var.getParent() instanceof View) {
                        View view = (View) bd2Var.getParent();
                        d1aVar2.U = view.getY() + d1aVar2.U;
                        d1aVar2.V = view.getY() + d1aVar2.V;
                    }
                    int width = d1aVar2.P.getWidth();
                    int height = d1aVar2.P.getHeight();
                    if (d1aVar2.T) {
                        height = Math.min(hm.L(360.0f), Math.min(width, hm.q.y));
                    }
                    d1aVar2.L = height - d1aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / hm.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = b1aVar;
                    c1a c1aVar3 = new c1a(d1aVar2, d1aVar2.getContext(), aec.t0, d1aVar2.P.getResourcesProvider(), width, i2);
                    d1aVar2.O = c1aVar3;
                    d1aVar2.P.u0(c1aVar3);
                    d1aVar2.O.t0(d1aVar2.P);
                    d1aVar2.O.setDelegate(new dmf((byte) 25));
                    c1a c1aVar4 = d1aVar2.O;
                    s67 s67Var2 = d1aVar2.N;
                    n67 currentMessagesGroup = d1aVar2.P.getCurrentMessagesGroup();
                    bd2 bd2Var3 = d1aVar2.P;
                    c1aVar4.z3(s67Var2, currentMessagesGroup, bd2Var3.G, bd2Var3.F, false, false);
                    if (!d1aVar2.T) {
                        o50 o50Var = new o50();
                        d1aVar2.W = o50Var;
                        c1a c1aVar5 = d1aVar2.O;
                        o50Var.i = c1aVar5;
                        c1aVar5.Jc = o50Var;
                        if (c1aVar5.getSeekBarWaveform() != null) {
                            q1a seekBarWaveform = d1aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = d1aVar2.s;
                            bd2 bd2Var4 = seekBarWaveform.n;
                            if (bd2Var4 != null) {
                                bd2Var4.invalidate();
                            }
                        }
                    }
                    d1aVar2.I = false;
                    viewGroup.addView(d1aVar2.O, new FrameLayout.LayoutParams(d1aVar2.P.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = b1aVar;
                    i = 360;
                }
                TextureView textureView = d1aVar2.Q;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    d1aVar2.Q = null;
                }
                if (d1aVar2.T) {
                    d1aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    d1aVar2.Q = textureView2;
                    viewGroup.addView(textureView2, 0, dve.c(i, i));
                }
                mic micVar = MediaController.z().j0;
                if (micVar != null) {
                    micVar.f0();
                }
                mic micVar2 = d1aVar2.x;
                if (micVar2 != null) {
                    micVar2.f0();
                    d1aVar2.x.l0();
                    d1aVar2.x = null;
                }
                bd2 bd2Var5 = d1aVar2.P;
                if (bd2Var5 != null && bd2Var5.getMessageObject() != null) {
                    ad4.G(d1aVar2.P.getMessageObject().K1);
                    File I = ad4.I(d1aVar2.P.getMessageObject().F0());
                    if (I != null && !I.exists()) {
                        I = new File(I.getPath() + ".enc");
                    }
                    if (I == null || !I.exists()) {
                        ad4.G(d1aVar2.P.getMessageObject().K1);
                        I = ad4.M(d1aVar2.P.getMessageObject().k, false, true);
                        if (I != null && !I.exists()) {
                            I = new File(I.getPath() + ".enc");
                        }
                    }
                    if ((I == null || !I.exists()) && d1aVar2.P.getMessageObject().k.attachPath != null) {
                        I = new File(d1aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (I != null && I.exists()) {
                        mic micVar3 = new mic();
                        d1aVar2.x = micVar3;
                        micVar3.K = new dr8(d1aVar2, (byte) 13);
                        if (d1aVar2.W != null) {
                            micVar3.L = new ha9((Object) d1aVar2, (byte) 8);
                        }
                        if (d1aVar2.T) {
                            micVar3.z0(d1aVar2.Q);
                        }
                        d1aVar2.x.i0(Uri.fromFile(I), "other");
                        d1aVar2.x.g0();
                        lu3 lu3Var = d1aVar2.F;
                        if (lu3Var != null) {
                            lu3Var.s = d1aVar2.x;
                            lu3Var.a();
                        }
                    }
                    zv1 zv1Var = this.a;
                    zv1Var.showDialog(zv1Var.xa);
                    return false;
                }
                ei5 ei5Var2 = d1aVar2.y;
                if (ei5Var2 != null) {
                    viewGroup.removeView(ei5Var2);
                    d1aVar2.y = null;
                }
                s67 s67Var3 = d1aVar2.N;
                boolean z2 = s67Var3 != null && s67Var3.O3();
                s67 s67Var4 = d1aVar2.N;
                if (s67Var4 != null && s67.B0(s67Var4.k) != aec.h(d1aVar2.N.K1).e()) {
                    ei5 ei5Var3 = new ei5(activity, 3);
                    d1aVar2.y = ei5Var3;
                    ei5Var3.q(true);
                    if (z2) {
                        long B0 = s67.B0(d1aVar2.N.k);
                        s67 s67Var5 = d1aVar2.N;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User Y1 = ye7.t1(s67Var5.K1).Y1(Long.valueOf(B0));
                            if (Y1 != null) {
                                str = nec.k(Y1, true);
                            }
                        } else {
                            TLRPC.Chat N0 = ye7.t1(s67Var5.K1).N0(Long.valueOf(-B0));
                            if (N0 != null) {
                                str = N0.title;
                            }
                        }
                        d1aVar2.y.u(hm.S2(nd6.a0(null, null, d1aVar2.T ? 2131743213 : 2131743134, str)));
                    } else {
                        d1aVar2.y.u(hm.S2(nd6.M0(d1aVar2.T ? 2131743214 : 2131743135, null)));
                    }
                    d1aVar2.y.r(12.0f);
                    d1aVar2.y.setPadding(hm.L((z2 || d1aVar2.P.G) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = d1aVar2.T;
                    ei5 ei5Var4 = d1aVar2.y;
                    if (z3) {
                        ei5Var4.p(0.5f, 0.0f);
                        ei5Var = d1aVar2.y;
                        ei5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ei5Var4.p(0.0f, hm.L(34.0f));
                        ei5Var = d1aVar2.y;
                        ei5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ei5Var.v(14.0f);
                    ei5 ei5Var5 = d1aVar2.y;
                    ei5Var5.h = ei5.a(ei5Var5.getText(), d1aVar2.y.getTextPaint());
                    boolean z4 = d1aVar2.T;
                    ei5 ei5Var6 = d1aVar2.y;
                    bd2 bd2Var6 = d1aVar2.P;
                    if (z4) {
                        viewGroup.addView(ei5Var6, dve.d((int) ((bd2Var6.getWidth() / hm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((d1aVar2.P.getHeight() + d1aVar2.L) / hm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(ei5Var6, dve.d((int) ((bd2Var6.getWidth() / hm.p) * 0.6f), 150.0f, 17, ((((d1aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + d1aVar2.P.getBoundsLeft()) / hm.p) + 1.0f, ((-75.0f) - ((d1aVar2.P.getHeight() / hm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    d1aVar2.y.w();
                }
                TextView textView = d1aVar2.E;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    d1aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                d1aVar2.E = textView2;
                textView2.setTextColor(-1);
                d1aVar2.E.setTypeface(hm.o());
                boolean o = brb.I.o();
                TextView textView3 = d1aVar2.E;
                if (o) {
                    textView3.setBackground(brb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(brb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                d1aVar2.E.setPadding(hm.L(12.0f), hm.L(6.0f), hm.L(12.0f), hm.L(6.0f));
                s1f.a(d1aVar2.E);
                d1aVar2.E.setText(nd6.M0(z2 ? 2131743139 : 2131743136, null));
                d1aVar2.E.setOnClickListener(new z0a(d1aVar2, (byte) 1));
                viewGroup.addView(d1aVar2.E, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (c1aVar = d1aVar2.O) != null && c1aVar.getMessageObject() != null && d1aVar2.O.getMessageObject().k != null) {
                    d1aVar2.O.getMessageObject().k.media_unread = false;
                    d1aVar2.O.invalidate();
                }
                zv1 zv1Var2 = this.a;
                zv1Var2.showDialog(zv1Var2.xa);
                return false;
            }
        } else {
            if (s67.Q4(s67Var.k) || s67Var.g4()) {
                boolean V = MediaController.z().V(s67Var);
                MediaController.z().u0(V ? this.a.j6(s67Var, false) : null, false);
                if (V && (r02Var = this.a.c4) != null) {
                    r02Var.a(s67Var, "open_media", hb4.f(s67Var), null, true);
                }
                return V;
            }
            if (s67Var.I3()) {
                MediaController z5 = MediaController.z();
                ArrayList G = this.a.D0.G();
                zv1 zv1Var3 = this.a;
                long j3 = zv1Var3.d7;
                boolean z6 = !zv1Var3.D0.O;
                if (zv1Var3.x4) {
                    long c = zv1Var3.c();
                    z = z6;
                    j2 = c;
                } else {
                    z = z6;
                    j2 = 0;
                }
                boolean q0 = z5.q0(G, s67Var, j3, z, null, j2);
                if (q0 && (r02Var2 = this.a.c4) != null) {
                    r02Var2.a(s67Var, "open_media", hb4.f(s67Var), null, true);
                }
                return q0;
            }
        }
        return false;
    }

    @Override // vc2
    public final void k(bd2 bd2Var) {
        zv1 zv1Var = this.a;
        zv1Var.getNotificationCenter().k(op7.o3, Long.valueOf(zv1Var.l6), bd2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // vc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k0(bd2 bd2Var, boolean z) {
        s67 messageObject;
        n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (s67) arrayList.get(0);
                if (messageObject != null) {
                    zv1 zv1Var = this.a;
                    boolean z2 = !zv1Var.hd && messageObject.e1() == zv1Var.gd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - zv1Var.id > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = bd2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // vc2
    public final boolean k1(bd2 bd2Var, int i) {
        zv1 zv1Var = this.a;
        return zv1Var.oc != 0 && bd2Var.getMessageObject() != null && zv1Var.oc == bd2Var.getMessageObject().e1() && zv1Var.pc == i;
    }

    @Override // vc2
    public final void k2() {
        zv1 zv1Var = this.a;
        if (!zv1Var.getUserConfig().p()) {
            d41.b0(zv1Var).Q(R.raw.star_premium_2, 36, hm.N2(nd6.H(',', "UnlockSimilarChannelsPremium", zv1Var.getMessagesController().m4.Z1.f()), -1, 0, new su1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", zv1Var.l6);
        bundle.putInt("start_from", 10);
        zv1Var.presentFragment(new co6(bundle, zv1Var.p1.getSharedMediaPreloader()));
    }

    public final void l(bd2 bd2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, bd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new zv1(bundle));
            }
        }
    }

    @Override // vc2
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        zv1 zv1Var = this.a;
        if (zv1Var.b8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (zv1Var.getParentActivity() != null) {
            if (zv1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        zv1Var.pa(null, tL_inlineButtonTypeUrl.url, true, bd2Var, bd2Var.getMessageObject());
                        try {
                            bd2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                my0 my0Var = new my0(1, (wqb) zv1Var.Ca, (Context) zv1Var.getParentActivity(), false);
                my0Var.J();
                my0Var.P = str;
                my0Var.Q = false;
                my0Var.R = true;
                CharSequence[] charSequenceArr = {nd6.M0(2131751700, null)};
                oi oiVar = new oi((Object) zv1Var, (Object) str, (byte) 3);
                my0Var.M = charSequenceArr;
                my0Var.L = oiVar;
                zv1Var.showDialog(my0Var);
            }
        }
    }

    @Override // vc2
    public final void l1(bd2 bd2Var, boolean z) {
        f(bd2Var, z, false, false);
    }

    @Override // vc2
    public final dpb l2() {
        return this.a.v9;
    }

    @Override // vc2
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        wqb wqbVar;
        wqb wqbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        s67 messageObject = bd2Var.getMessageObject();
        TLRPC.MessageMedia m1 = s67.m1(messageObject);
        if (messageMedia == null || messageObject == null || !(m1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            u1(bd2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        zv1 zv1Var = this.a;
        if (geoPoint != null) {
            if (hm.H1(zv1Var)) {
                gv1 gv1Var = new gv1(3);
                wqbVar2 = ((e) zv1Var).resourceProvider;
                gv1Var.setResourceProvider(wqbVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = zv1Var.getMessagesController().z1(zv1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                gv1Var.V0 = false;
                gv1Var.G0(new s67(aec.t0, tL_message, false, false));
                zv1Var.presentFragment(gv1Var);
                return;
            }
            return;
        }
        if (s67.N2(messageMedia.document)) {
            xx2.e().m(zv1Var.getParentActivity());
            xx2.e().l(new hv1(this, tL_messageMediaPoll, pollAnswer, bd2Var));
            xx2 e = xx2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = s67.H2(document4) ? 2 : 0;
            s67 messageObject2 = bd2Var.getMessageObject();
            wqbVar = ((e) zv1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, wqbVar, op7.d3);
            return;
        }
        if (s67.J3(messageMedia.document)) {
            s67 s67Var = MediaController.z().v0;
            if (MediaController.z().H(messageObject) && s67Var != null) {
                if (s67Var.m0 == (i == -3)) {
                    if (MediaController.z().G()) {
                        MediaController.z().V(s67Var);
                        return;
                    } else {
                        MediaController.z().U(s67Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message O5 = zv1.O5(message);
            O5.media = messageMedia;
            O5.attachPath = uj8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) zv1Var).currentAccount;
            s67 s67Var2 = new s67(i8, O5, false, true);
            s67Var2.m0 = i == -3;
            arrayList.add(s67Var2);
            if (MediaController.z().H(messageObject)) {
                MediaController.z().m(false, true, false, false);
            }
            MediaController.z().q0(arrayList, s67Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !s67.J4(document5)) {
            i6 = ((e) zv1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            be4 be4Var = new be4(i6, messageObject, document6, uj8.c(i, messageObject.k));
            if (be4Var.g) {
                ad4.G(i6).f(document6);
                be4Var.a();
                bd2Var.b0();
                return;
            }
            if (!be4Var.f) {
                ad4.G(i6).X(document6, messageObject, 2, 0);
                be4Var.a();
                bd2Var.b0();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message O52 = zv1.O5(message2);
            O52.media = messageMedia;
            O52.attachPath = uj8.c(i, message2);
            i7 = ((e) zv1Var).currentAccount;
            iv1 iv1Var = new iv1(i7, O52, false, true);
            if (!s67.y(messageMedia.document)) {
                try {
                    hm.r2(iv1Var, zv1Var.getParentActivity(), zv1Var.Ca, false);
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    zv1Var.F4(iv1Var);
                    return;
                }
            }
            PhotoViewer.r0().T1(null, zv1Var, zv1Var.Ca);
            PhotoViewer r0 = PhotoViewer.r0();
            if (iv1Var.D != 0) {
                j = zv1Var.l6;
                j2 = zv1Var.d7;
                j3 = zv1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.l1(iv1Var, zv1Var, j, j2, j3, zv1Var.eb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || s67.J4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message O53 = zv1.O5(message3);
            O53.media = messageMedia3;
            O53.attachPath = uj8.c(-2, message3);
            i5 = ((e) zv1Var).currentAccount;
            arrayList3.add(new zu1(i5, O53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || s67.J4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message O54 = zv1.O5(message3);
            O54.media = messageMedia2;
            O54.attachPath = uj8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            O54.message = pollResults2.solution;
            O54.entities = pollResults2.solution_entities;
            i4 = ((e) zv1Var).currentAccount;
            arrayList3.add(new av1(i4, O54, false, true));
            arrayList2.add(-3);
        }
        cwb.b(tL_messageMediaPoll.poll, zv1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || s67.J4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message O55 = zv1.O5(message3);
                O55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                O55.message = tL_textWithEntities2.text;
                O55.entities = tL_textWithEntities2.entities;
                O55.attachPath = uj8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) zv1Var).currentAccount;
                arrayList3.add(new bv1(i3, O55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().T1(null, zv1Var, zv1Var.Ca);
        PhotoViewer.r0().n1(arrayList3, i10, zv1Var.a(), 0L, 0L, zv1Var.fb);
    }

    @Override // vc2
    public final void m2(bd2 bd2Var) {
        this.a.Ma(bd2Var);
    }

    public final void n(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // vc2
    public final void n0(bd2 bd2Var, int i, int i2) {
        s67 messageObject;
        TLRPC.TL_factCheck R0;
        String str;
        zv1 zv1Var = this.a;
        ei5 ei5Var = zv1Var.P1;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
        if (zv1Var.getParentActivity() == null || (messageObject = bd2Var.getMessageObject()) == null || (R0 = messageObject.R0()) == null || R0.country == null) {
            return;
        }
        try {
            str = new Locale("", R0.country).getDisplayCountry(nd6.D0().y);
        } catch (Exception e) {
            fd4.g(e, true);
            str = R0.country;
        }
        ei5 ei5Var2 = new ei5(zv1Var.getParentActivity(), 3);
        ei5Var2.q(true);
        ei5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        ei5Var2.d = -1L;
        ei5Var2.U = true;
        ei5Var2.e = true;
        ei5Var2.r(12.0f);
        zv1Var.P1 = ei5Var2;
        ei5Var2.r0 = new vj1(this, ei5Var2, (byte) 23);
        ei5Var2.u(hm.S2(nd6.a0(null, null, 2131750781, str)));
        zv1Var.P1.l(zv1Var.L);
        zv1Var.m1.addView(zv1Var.P1, dve.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        zv1Var.m1.post(new ar1((Object) this, (Object) bd2Var, i2, i, (byte) 2));
    }

    @Override // vc2
    public final void n1(p67 p67Var) {
        StaticLayout staticLayout = p67Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = p67Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new ql2(p67Var.L, charSequence, false), 0, spannableString.length(), 33);
        hm.g(spannableString);
        d41.b0(this.a).i(nd6.M0(2131751955, null)).j();
    }

    public final void o(TLRPC.User user, boolean z) {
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
                zv1 zv1Var = this.a;
                TLRPC.User user2 = zv1Var.f;
                if (user2 != null && user2.id == j && zv1Var.g4 == 0 && zv1Var.p1 != null) {
                    i3 = ((e) zv1Var).currentAccount;
                    if (rs0.f0(i3, user.id) != null) {
                        zv1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) zv1Var).currentAccount;
                    rs0 f0 = rs0.f0(i, user.id);
                    if (f0 != null) {
                        zv1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = zv1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.B3(i4);
                Activity parentActivity = zv1Var.getParentActivity();
                i2 = ((e) zv1Var).classGuid;
                hm.g3(parentActivity, i2);
                zv1Var.presentFragment(profileActivity);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vc2
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        yc0 yc0Var;
        int i6;
        int i7;
        rs1 rs1Var;
        qs1 qs1Var;
        if (!g()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(de2.K(chat, false));
        zv1 zv1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || zv1Var.e == null || ((rs1Var = zv1Var.d1) != null && rs1Var.getVisibility() == 0) || ((qs1Var = zv1Var.T) != null && qs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = zv1Var.e;
        int i9 = (chat2 == null || !(zv1Var.s4 == 0 || zv1Var.x4) || (de2.T(chat2) && !zv1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = zv1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || zv1Var.k8()) ? 1 : 0;
        ed0[] ed0VarArr = new ed0[i10 + 1 + i8 + i9];
        ed0VarArr[0] = ed0.d;
        if (i10 != 0) {
            ed0VarArr[1] = chat.broadcast ? ed0.e : ed0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            ed0VarArr[i] = ed0.n;
            i++;
        }
        if (i9 != 0) {
            ed0VarArr[i] = ed0.r;
        }
        TLRPC.ChatFull O0 = zv1Var.getMessagesController().O0(chat.id);
        if (O0 != null) {
            yc0Var = yc0.a(chat, O0, ed0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) zv1Var).classGuid;
            ep5 m = ep5.m(aec.t0, 0, chat);
            ep5 m2 = ep5.m(aec.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            yc0Var = new yc0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, ed0VarArr, new xc0(i2, op7.T, chat));
        }
        if (bj4.h(yc0Var)) {
            bj4.t().J((ViewGroup) zv1Var.fragmentView, zv1Var.Ca, yc0Var, new jf((Object) this, (Object) chat, (Object) bd2Var, (byte) 16));
            return true;
        }
        bw5 I = bw5.I(zv1Var, bd2Var);
        I.b(R.drawable.msg_openprofile, nd6.M0(2131747481, str), new vu1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747506;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747494;
        }
        I.k(i6, nd6.M0(i7, str), new oo1(this, bd2Var, chat, (byte) 8), i3);
        I.k(R.drawable.msg_mention, nd6.M0(2131748331, str), new vu1(this, chat, (byte) 2), i4);
        I.k(R.drawable.msg_search, nd6.M0(2131753719, str), new vu1(this, chat, (byte) 3), i5);
        I.t = false;
        I.i = (byte) 3;
        I.c0 = true;
        I.b0(0.0f, -hm.L(48.0f));
        I.a0();
        return true;
    }

    @Override // vc2
    public final void q() {
        this.a.Ec();
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x066a, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0730, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0777 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // vc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(bd2 bd2Var, float f, float f2, boolean z) {
        r02 r02Var;
        int i;
        s67 s67Var;
        boolean z2;
        s67 s67Var2;
        long j;
        long j2;
        long j3;
        File file;
        boolean z3;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        s67 messageObject = bd2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        byte b = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = fh3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.e1();
            storyItem.messageType = 2;
            q9b.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, i9b.a(this.a.A0));
            return;
        }
        if (s67.K4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (sr3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.m4()) {
            this.a.Y5(bd2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.n4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            hm.J0(str, false);
            if (this.a.ua(str, bd2Var, null, messageObject.e1(), 2)) {
                return;
            }
            l11 l11Var = this.a.sc;
            if (l11Var != null) {
                l11Var.a(true);
            }
            this.a.sc = bd2Var.getMessageObject() != null ? new cv1(this, bd2Var, b2) : null;
            m11.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.sc, null, false, true, false, false);
            return;
        }
        if (messageObject.T2()) {
            tu1 tu1Var = new tu1(this, messageObject, b2);
            TLRPC.MessageMedia n1 = s67.n1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(n1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(n1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                tu1Var.run();
                return;
            }
            ye7 messagesController = this.a.getMessagesController();
            gu guVar = new gu(this, messageObject, tu1Var, (byte) 11);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.n5;
            if (emojiGameInfo != null) {
                guVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.m5;
            if (arrayList != null) {
                arrayList.add(guVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.m5 = arrayList2;
            arrayList2.add(guVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new lc(b2), new ia7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.G2() && (!messageObject.F2() || (this.a.Va.e.containsKey(yw3.p(s67.U(messageObject.F0()))) && this.a.f != null))) || messageObject.V3()) {
            this.a.ib(bd2Var);
            zv1 zv1Var = this.a;
            zv1Var.Va.k(bd2Var, zv1Var, true);
            this.a.A0.K0(false);
            return;
        }
        if (messageObject.l5()) {
            fn1 Eb = this.a.Eb(messageObject, false);
            ag2 Db = this.a.Db(messageObject);
            bd2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i4 = aec.t0;
            d.a = i4;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i4;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new vx9(parentActivity, null);
                a46 a46Var = new a46((byte) 19, parentActivity, d);
                d.d = a46Var;
                a46Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new su(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, dve.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new dx0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.K0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                x20 x20Var = new x20((byte) 7, parentActivity, d);
                d.G = x20Var;
                x20Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.H(1090519039, false);
                d.G.I(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(hm.L(70.0f));
                d.e.addView(d.G, dve.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new eq8(d, (byte) 13));
                ei5 ei5Var = new ei5(parentActivity, 1);
                d.r = ei5Var;
                ei5Var.o(1.0f, -26.0f);
                d.r.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
                d.e.addView(d.r, dve.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                w0a w0aVar = new w0a(d, parentActivity);
                d.n = w0aVar;
                d.e.addView(w0aVar, dve.d(op7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                et8 et8Var = new et8(d, (byte) 10);
                d.T = new x0a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, dve.e(-1, -1, op7.D1));
                yoa yoaVar = new yoa(d.e.getContext());
                d.R = yoaVar;
                yoaVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, dve.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                fi9 fi9Var = new fi9(b, parentActivity, d);
                d.Q = fi9Var;
                uic uicVar = new uic(fi9Var);
                d.P = uicVar;
                uicVar.z = hm.L(2.0f);
                uic uicVar2 = d.P;
                uicVar2.k = 872415231;
                uicVar2.l = 872415231;
                uicVar2.m = -1;
                uicVar2.n = -1;
                uicVar2.A = 1509949439;
                uicVar2.j = et8Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, dve.e(-1, 48, 80));
                td8 td8Var = new td8(null, new f73(), (byte) 1);
                d.X = td8Var;
                td8Var.j0 = true;
                td8Var.h0 = false;
                gf8 gf8Var = new gf8(d.e.getContext());
                d.Y = gf8Var;
                gf8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: s0a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new ff8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new pq0(secretMediaViewer, (byte) 3), new r0a());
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
                imageView.setBackground(brb.K(hm.L(64.0f), 1711276032));
                xh8 xh8Var = new xh8(28);
                d.V = xh8Var;
                xh8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(hm.L(32.0f));
                d.U.setPivotY(hm.L(32.0f));
                d.e.addView(d.U, dve.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                hm.f2();
                imageReceiver.p0(d.e);
                imageReceiver.V0 = true;
                npb m = d.X.m(d.d.getContext());
                hm.B2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.eb, Eb, Db);
            return;
        }
        if (s67.H2(messageObject.F0()) && s67.i1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(s67.i1(messageObject.F0()));
            zv1 zv1Var2 = this.a;
            qz3 qz3Var = new qz3(zv1Var2, zv1Var2.getParentActivity(), this.a.Ca, arrayList3);
            boolean Y7 = this.a.Y7();
            qz3Var.i0 = Y7;
            qz3Var.n = Y7;
            this.a.showDialog(qz3Var);
            return;
        }
        if (s67.j1(messageObject.k) != null) {
            p7b p7bVar = new p7b(this.a.getParentActivity(), this.a, s67.j1(messageObject.k), null, (this.a.d1.getVisibility() == 0 || !((chat = this.a.e) == null || de2.t(chat))) ? null : this.a.a0, this.a.Ca);
            boolean Y72 = this.a.Y7();
            p7bVar.i0 = Y72;
            p7bVar.n = Y72;
            this.a.showDialog(p7bVar);
            return;
        }
        if (s67.K4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.Z4()) || s67.t3(messageObject.k))) {
            if (messageObject.q4()) {
                if (s67.t3(messageObject.k) || s67.R3(messageObject.k)) {
                    byte b3 = 1;
                    this.a.Z9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        l11 l11Var2 = this.a.sc;
                        if (l11Var2 != null) {
                            l11Var2.a(true);
                        }
                        this.a.sc = bd2Var.getMessageObject() == null ? null : new cv1(this, bd2Var, b3);
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        zv1 zv1Var3 = this.a;
                        m11.t(parentActivity2, parse, true, false, false, zv1Var3.sc, null, false, zv1Var3.getMessagesController().m4.I2.f, false, false);
                        return;
                    }
                    return;
                }
                if (s67.K4(messageObject.k)) {
                    this.a.Z9(messageObject, true, false);
                }
            }
            if (messageObject.L0() > 0.0d && messageObject.g2() > 0 && !messageObject.j3) {
                messageObject.c0 = (float) (messageObject.g2() / messageObject.L0());
            }
            if (!this.a.xa(bd2Var, messageObject) || (r02Var = this.a.c4) == null) {
                return;
            }
            r02Var.a(messageObject, "open_media", hb4.f(messageObject), null, false);
            return;
        }
        int i5 = messageObject.D;
        if (i5 == 3) {
            this.a.Eb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    ad4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = ad4.M(message3, false, true);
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
                fd4.g(e, true);
                this.a.F4(messageObject);
                return;
            }
        }
        if (i5 == 4) {
            if (hm.H1(this.a)) {
                boolean C3 = messageObject.C3();
                zv1 zv1Var4 = this.a;
                if (!C3) {
                    te6 te6Var = new te6(zv1Var4.h == null ? 3 : 0);
                    te6Var.M0 = this.a;
                    te6Var.G0(messageObject);
                    this.a.presentFragment(te6Var);
                    return;
                }
                TLRPC.Chat chat2 = zv1Var4.e;
                if (chat2 != null && !de2.n(chat2) && !this.a.e.megagroup) {
                    b = 6;
                }
                te6 te6Var2 = new te6(b);
                te6Var2.M0 = this.a;
                te6Var2.G0(messageObject);
                this.a.presentFragment(te6Var2);
                return;
            }
            return;
        }
        if (i5 != 9 && i5 != 0) {
            return;
        }
        if (messageObject.I0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                ad4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                z3 = true;
                File M = ad4.M(message4, false, true);
                if (M.exists()) {
                    file = M;
                }
            } else {
                z3 = true;
            }
            arb u = brb.u(file, messageObject.I0(), null, z3);
            zv1 zv1Var5 = this.a;
            if (u != null) {
                zv1Var5.presentFragment(new stb(u));
                return;
            }
            zv1Var5.N4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            zv1 zv1Var6 = this.a;
            r0.T1(null, zv1Var6, zv1Var6.Ca);
            PhotoViewer r02 = PhotoViewer.r0();
            zv1 zv1Var7 = this.a;
            if (messageObject.D != 0) {
                j = zv1Var7.l6;
                j2 = zv1Var7.d7;
                j3 = zv1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            s67Var = messageObject;
            r02.l1(s67Var, zv1Var7, j, j2, j3, this.a.eb);
            z2 = true;
        } else {
            s67Var = messageObject;
            z2 = false;
        }
        Pattern pattern = bn6.a;
        String Q0 = s67Var.Q0();
        if (!"md".equalsIgnoreCase(Q0) && !"mkd".equalsIgnoreCase(Q0) && !"mdwn".equalsIgnoreCase(Q0) && !"mkdn".equalsIgnoreCase(Q0) && !"mdown".equalsIgnoreCase(Q0) && !"markdown".equalsIgnoreCase(Q0)) {
            String t1 = s67Var.t1();
            if (t1 != null) {
                String lowerCase = t1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!bn6.g(s67Var)) {
                s67Var2 = s67Var;
                if (z2) {
                    try {
                        hm.r2(s67Var2, this.a.getParentActivity(), this.a.Ca, false);
                        return;
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                        this.a.F4(s67Var2);
                        return;
                    }
                }
                return;
            }
        }
        s67Var2 = s67Var;
        zv1 zv1Var8 = this.a;
        if (zv1Var8.getParentActivity() != null) {
            ie ieVar = new ie(3, zv1Var8.Ca, zv1Var8.getParentActivity());
            ieVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            ieVar.setOnCancelListener(new ap1(zArr, (byte) 0));
            ieVar.q(150L);
            new Thread(new rb7(zv1Var8, s67Var2, ieVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // vc2
    public final void q1(bd2 bd2Var, int i) {
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.User user;
        String e;
        int i4;
        TLRPC.User user2;
        int i5;
        TLRPC.WebPage webPage;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        s67 messageObject = bd2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            l11 l11Var = this.a.sc;
            if (l11Var != null) {
                l11Var.a(true);
            }
            this.a.sc = bd2Var.getMessageObject() != null ? new cv1(this, bd2Var, (byte) 2) : null;
            zv1 zv1Var = this.a;
            final l11 l11Var2 = zv1Var.sc;
            final Activity parentActivity = zv1Var.getParentActivity();
            final wqb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            l11Var2.d();
            l11Var2.b = new un0(atomicBoolean, (byte) 0);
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
            final String b2 = yn0.b(messageObject);
            TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-messageObject.Z0()));
            final boolean z = N0 != null && de2.V(N0);
            final long j = messageObject.k.date * 1000;
            oo0.e(messageObject, new rfc(atomicBoolean, l11Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: vn0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ l11 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ wqb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // rfc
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
                    wqb wqbVar = this.g;
                    if (z2) {
                        yn0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, wqbVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        yn0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, wqbVar);
                    }
                }
            }, new nn0(atomicBoolean, l11Var2, (byte) 0));
            return;
        }
        byte b3 = 21;
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = f21.a;
            org.telegram.messenger.a.q();
            m11.u(this.a.getParentActivity(), f21.g);
            return;
        }
        if (i == 84) {
            this.a.La(bd2Var);
            return;
        }
        if (i == 80) {
            zv1 zv1Var2 = this.a;
            qn qnVar = gl8.L1;
            if (zv1Var2.getParentActivity() != null) {
                zv1Var2.showDialog(new gl8(zv1Var2.getContext(), zv1Var2.getCurrentAccount(), messageObject, zv1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            r02 r02Var = this.a.c4;
            if (r02Var != null) {
                String str = webPage.url;
                pb4 pb4Var = r02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(pb4Var.a) || uptimeMillis - pb4Var.b >= 1000) {
                    pb4Var.a = str;
                    pb4Var.b = uptimeMillis;
                    r02Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                this.a.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        byte b4 = 5;
        if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = ye7.t1(i5).Y1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            zv1 zv1Var3 = this.a;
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
                zv1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File f1 = hm.f1();
                    f1.mkdirs();
                    file = new File(f1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                zv1Var3.showDialog(new aa8(zv1Var3, null, user2, null, file, o98.h(str2, false), str4, str5, zv1Var3.Ca));
                return;
            } catch (Exception e2) {
                fd4.g(e2, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new zv1(ow6.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = ye7.t1(i4).Y1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    e = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = s67.n1(messageObject.k).phone_number;
                    e = !TextUtils.isEmpty(str6) ? o98.f().e(str6) : nd6.M0(2131747527, null);
                } else {
                    e = yqb.k(new StringBuilder("+"), user.phone, o98.f());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", e);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new hv2(bundle2));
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
            l11 l11Var3 = this.a.sc;
            if (l11Var3 != null) {
                l11Var3.a(true);
            }
            this.a.sc = bd2Var.getMessageObject() != null ? new cv1(this, bd2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (iu6.d0(i2).q0(group) == null) {
                    this.a.sc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.sc.b = new ze(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new t91(b, this, z3)), b3);
                    return;
                }
            }
            m11.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.sc, null, false, true, false, false);
            return;
        }
        if (messageObject.q4()) {
            this.a.Z9(messageObject, false, false);
            if (messageObject.T0 != null) {
                l11 l11Var4 = this.a.sc;
                if (l11Var4 != null) {
                    l11Var4.a(true);
                }
                this.a.sc = bd2Var.getMessageObject() != null ? new cv1(this, bd2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                zv1 zv1Var4 = this.a;
                m11.t(parentActivity2, parse, true, false, false, zv1Var4.sc, null, false, zv1Var4.getMessagesController().m4.I2.f, false, false);
                return;
            }
            return;
        }
        TLRPC.WebPage W1 = messageObject.W1();
        if (W1 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
            W1 = messageMedia2.webpage;
        }
        TLRPC.WebPage webPage3 = W1;
        if (webPage3 != null) {
            if (webPage3.attributes != null) {
                for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                    if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                        storyItem.dialogId = fh3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.e1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, i9b.a(this.a.A0));
                        return;
                    }
                }
            }
            if (this.a.ua(webPage3.url, bd2Var, null, messageObject.e1(), 2)) {
                return;
            }
            l11 l11Var5 = this.a.sc;
            if (l11Var5 != null) {
                l11Var5.a(true);
            }
            this.a.sc = bd2Var.getMessageObject() != null ? new cv1(this, bd2Var, b4) : null;
            m11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.sc, null, false, true, false, false);
        }
    }

    @Override // vc2
    public final void r0() {
        bd2 bd2Var;
        s67 messageObject;
        ln m;
        zv1 zv1Var = this.a;
        if (zv1Var.A3 || rha.w0 || zv1Var.A0 == null || zv1Var.getParentActivity() == null || zv1Var.fragmentView == null) {
            return;
        }
        ei5 ei5Var = zv1Var.I2;
        if (ei5Var == null) {
            int indexOfChild = zv1Var.m1.indexOfChild(zv1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            ei5 x4 = zv1Var.x4(250.0f, 3, indexOfChild + 1, false);
            zv1Var.I2 = x4;
            x4.d = 10000L;
            x4.m(zv1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            zv1Var.I2.u(nd6.M0(2131753723, null));
        } else if (ei5Var.W) {
            return;
        }
        int childCount = zv1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zv1Var.A0.getChildAt(i);
            if ((childAt instanceof bd2) && (messageObject = (bd2Var = (bd2) childAt).getMessageObject()) != null && s67.K4(messageObject.k) && (m = bd2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !zv1Var.I2.W) {
                ImageReceiver photoImage = bd2Var.getPhotoImage();
                float x7 = zv1Var.x7(bd2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) bd2Var.getParent();
                float x72 = zv1Var.x7(bd2Var, -bd2Var.getTop());
                if (x7 <= hm.L(80.0f)) {
                    continue;
                } else if ((x7 + f) - x72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    zv1Var.Xb = bd2Var;
                    ei5 ei5Var2 = zv1Var.I2;
                    ei5Var2.r0 = new go1(zv1Var, (byte) 9);
                    ei5Var2.x(zv1Var.w7(bd2Var, bd2Var.getNoSoundIconCenterX()), x7, true);
                    rha.C(true);
                    return;
                }
            }
        }
    }

    @Override // vc2
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
        f(bd2Var, z, false, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0695, code lost:
    
        if (r7.paid_reactions_available == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x069b, code lost:
    
        if (r4.isEmpty() != false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x06d3, code lost:
    
        if (r5.f != null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x06db, code lost:
    
        if (de2.p0(r5.e) == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x06e1, code lost:
    
        if (r4.isEmpty() != false) goto L184;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x087a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09bb A[LOOP:3: B:262:0x09b9->B:263:0x09bb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a1f  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0958  */
    @Override // vc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        vk8 vk8Var;
        TLRPC.PollAnswer pollAnswer2;
        vk8 vk8Var2;
        zv1 zv1Var;
        sk8 sk8Var;
        lm0 lm0Var;
        s67 s67Var;
        ViewGroup viewGroup;
        boolean z;
        lm0 lm0Var2;
        boolean z2;
        bw5 bw5Var;
        vk8 vk8Var3;
        s67 s67Var2;
        zv1 zv1Var2;
        boolean z3;
        gm1 gm1Var;
        int i;
        int size;
        int i2;
        ViewGroup viewGroup2;
        vk8 vk8Var4;
        boolean z4;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        boolean z5;
        byte[] bArr;
        sk8 sk8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z6;
        vk8 vk8Var5;
        ArrayList arrayList;
        byte[] bArr2;
        TLRPC.PollAnswer pollAnswer3;
        String str;
        boolean z7;
        String str2;
        boolean z8;
        ArrayList<TLRPC.PollAnswerVoters> arrayList2;
        sk8 sk8Var3;
        zv1 zv1Var3 = this.a;
        if (zv1Var3.getParentActivity() != null && zv1Var3.getParentActivity() != null) {
            ei5 ei5Var = zv1Var3.M1;
            if (ei5Var != null && ei5Var.W) {
                ei5Var.f(true);
            }
            yt1 yt1Var = zv1Var3.Q1;
            if (yt1Var != null && yt1Var.W) {
                yt1Var.f(true);
            }
            s67 primaryMessageObject = bd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia m1 = s67.m1(primaryMessageObject);
            if (primaryMessageObject != null && (m1 instanceof TLRPC.TL_messageMediaPoll)) {
                zv1Var3.v5 = primaryMessageObject;
                zv1Var3.w5 = null;
                vk8 vk8Var6 = new vk8(zv1Var3.getParentActivity(), zv1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                vk8Var6.M = bd2Var;
                vk8Var6.Q = bArr3;
                s67 messageObject = bd2Var.getMessageObject();
                vk8Var6.I = messageObject;
                vk8Var6.J = messageObject != null && messageObject.O3();
                bd2 bd2Var2 = vk8Var6.M;
                byte b = 23;
                sk8 sk8Var4 = vk8Var6.d;
                if (bd2Var2 != null) {
                    vk8Var6.N = zv1Var3.Q9 - hm.L(4.0f);
                    vk8Var6.O = bd2Var.n;
                    if (bd2Var.getParent() instanceof View) {
                        View view = (View) bd2Var.getParent();
                        vk8Var6.N = view.getY() + vk8Var6.N;
                        vk8Var6.O = view.getY() + vk8Var6.O;
                    }
                    int width = vk8Var6.M.getWidth();
                    int height = vk8Var6.M.getHeight();
                    vk8Var6.M.getHeight();
                    tk8 tk8Var = new tk8(vk8Var6, vk8Var6.getContext(), aec.t0, vk8Var6.M.getResourcesProvider(), bArr3, width, height);
                    vk8Var = vk8Var6;
                    vk8Var.K = tk8Var;
                    vk8Var.M.s0(tk8Var);
                    vk8Var.K.t0(vk8Var.M);
                    vk8Var.K.setDelegate(new iaf(b));
                    tk8 tk8Var2 = vk8Var.K;
                    s67 s67Var3 = vk8Var.I;
                    n67 currentMessagesGroup = vk8Var.M.getCurrentMessagesGroup();
                    bd2 bd2Var3 = vk8Var.M;
                    tk8Var2.z3(s67Var3, currentMessagesGroup, bd2Var3.G, bd2Var3.F, bd2Var3.H, false);
                    tk8 tk8Var3 = vk8Var.K;
                    tk8Var3.e6 = bArr3;
                    sk8Var4.addView(tk8Var3, new FrameLayout.LayoutParams(vk8Var.M.getWidth(), height, 51));
                    uk8 uk8Var = new uk8(vk8Var.getContext(), aec.t0, vk8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    vk8Var.L = uk8Var;
                    vk8Var.M.u0(uk8Var);
                    vk8Var.M.s0(vk8Var.L);
                    vk8Var.L.t0(vk8Var.M);
                    vk8Var.L.setDelegate(new i7f(b));
                    uk8 uk8Var2 = vk8Var.L;
                    s67 s67Var4 = vk8Var.I;
                    n67 currentMessagesGroup2 = vk8Var.M.getCurrentMessagesGroup();
                    bd2 bd2Var4 = vk8Var.M;
                    uk8Var2.z3(s67Var4, currentMessagesGroup2, bd2Var4.G, bd2Var4.F, bd2Var4.H, false);
                    sk8Var4.addView(vk8Var.L, new FrameLayout.LayoutParams(vk8Var.M.getWidth(), height, 51));
                } else {
                    vk8Var = vk8Var6;
                }
                is1 is1Var = vk8Var.f;
                is1Var.bringToFront();
                sk8 sk8Var5 = vk8Var.e;
                sk8Var5.bringToFront();
                vk8Var.n.bringToFront();
                is1Var.x(false);
                Activity activity = vk8Var.a;
                View view2 = new View(activity);
                wqb wqbVar = vk8Var.b;
                bw5 H = bw5.H(sk8Var4, wqbVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s67.m1(vk8Var.I);
                vk8Var.W = s67.V4(tL_messageMediaPoll);
                int i3 = 0;
                while (true) {
                    if (i3 >= tL_messageMediaPoll.poll.answers.size()) {
                        pollAnswer2 = null;
                        break;
                    }
                    if (Arrays.equals(tL_messageMediaPoll.poll.answers.get(i3).option, bArr3)) {
                        pollAnswer2 = tL_messageMediaPoll.poll.answers.get(i3);
                        break;
                    }
                    i3++;
                }
                lm0 lm0Var3 = vk8Var.H;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    boolean z9 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z10 = poll.multiple_choice;
                    ArrayList arrayList3 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                    if (pollResults == null || (arrayList2 = pollResults.results) == null) {
                        z5 = z10;
                        bArr = bArr3;
                        sk8Var2 = sk8Var4;
                        pollAnswerVoters = null;
                        z6 = false;
                    } else {
                        int size2 = arrayList2.size();
                        z5 = z10;
                        int i4 = 0;
                        z6 = false;
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = null;
                        while (i4 < size2) {
                            TLRPC.PollAnswerVoters pollAnswerVoters3 = arrayList2.get(i4);
                            int i5 = i4 + 1;
                            TLRPC.PollAnswerVoters pollAnswerVoters4 = pollAnswerVoters3;
                            ArrayList<TLRPC.PollAnswerVoters> arrayList4 = arrayList2;
                            boolean equals = Arrays.equals(pollAnswerVoters4.option, bArr3);
                            if (equals) {
                                pollAnswerVoters2 = pollAnswerVoters4;
                            }
                            byte[] bArr4 = bArr3;
                            if (pollAnswerVoters4.chosen) {
                                if (equals) {
                                    z6 = true;
                                }
                                ArrayList<TLRPC.PollAnswer> arrayList5 = tL_messageMediaPoll.poll.answers;
                                int size3 = arrayList5.size();
                                sk8Var3 = sk8Var4;
                                int i6 = 0;
                                while (i6 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList5.get(i6);
                                    int i7 = i6 + 1;
                                    ArrayList<TLRPC.PollAnswer> arrayList6 = arrayList5;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    int i8 = size3;
                                    if (Arrays.equals(pollAnswer5.option, pollAnswerVoters4.option)) {
                                        arrayList3.add(pollAnswer5);
                                    }
                                    size3 = i8;
                                    arrayList5 = arrayList6;
                                    i6 = i7;
                                }
                            } else {
                                sk8Var3 = sk8Var4;
                            }
                            arrayList2 = arrayList4;
                            i4 = i5;
                            bArr3 = bArr4;
                            sk8Var4 = sk8Var3;
                        }
                        bArr = bArr3;
                        sk8Var2 = sk8Var4;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !s67.A(tL_messageMediaPoll)) {
                        vk8Var5 = vk8Var;
                        arrayList = arrayList3;
                        s67Var = primaryMessageObject;
                        bArr2 = bArr;
                        sk8Var = sk8Var2;
                    } else {
                        g89 g89Var = new g89(zv1Var3.getCurrentAccount(), wqbVar, activity);
                        bw5 K = H.K();
                        K.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                        bm0 k = swd.k(wqbVar);
                        View view3 = K.B;
                        arrayList = arrayList3;
                        byte b2 = 0;
                        if (view3 != null) {
                            jm0 c = lm0Var3.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        K.b(R.drawable.ic_ab_back, nd6.M0(2131753717, null), new vo1(H, b2), false);
                        K.j();
                        vk8Var5 = vk8Var;
                        s67Var = primaryMessageObject;
                        byte[] bArr5 = bArr;
                        sk8Var = sk8Var2;
                        View a = g89Var.a(zv1Var3, s67.B0(vk8Var.I.k), vk8Var.I.e1(), bArr5, pollAnswerVoters.voters, new i45(vk8Var, zv1Var3, (byte) 20));
                        zv1Var3 = zv1Var3;
                        bArr2 = bArr5;
                        K.p(a);
                        g89Var.setMinimumHeight(hm.L(48.0f));
                        g89Var.setText(nd6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        g89Var.a.d(pollAnswerVoters.recent_voters, false);
                        g89Var.setLayoutParams(dve.o(-1, 48));
                        int i9 = brb.I5;
                        hg0 Y = brb.Y(brb.w0(null, i9, false), 12, 0);
                        wrb M = asb.M(i9);
                        g89Var.setBackground(Y);
                        asb.j(g89Var, Y, null, M, null);
                        g89Var.setOnClickListener(new qx5(H, K, (byte) 23));
                        H.p(g89Var);
                        H.j();
                    }
                    if (!z9) {
                        zv1Var = zv1Var3;
                        pollAnswer3 = pollAnswer2;
                        vk8Var2 = vk8Var5;
                        str = null;
                        z7 = false;
                    } else if (z6) {
                        str = null;
                        CharSequence M0 = nd6.M0(2131743447, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        vk8Var2 = vk8Var5;
                        Runnable pk8Var = new pk8(vk8Var2, z5, zv1Var3, arrayList, pollAnswer6);
                        zv1Var = zv1Var3;
                        pollAnswer3 = pollAnswer6;
                        z7 = false;
                        H.b(R.drawable.msg_unvote, M0, pk8Var, false);
                    } else {
                        zv1Var = zv1Var3;
                        pollAnswer3 = pollAnswer2;
                        vk8Var2 = vk8Var5;
                        str = null;
                        z7 = false;
                        if (yk8.a(vk8Var2.I) == 0) {
                            H.b(R.drawable.msg_select, nd6.M0(2131746851, null), new pk8(vk8Var2, z5, pollAnswer3, zv1Var, arrayList), false);
                        }
                    }
                    if (zv1Var.N4()) {
                        H.b(R.drawable.menu_reply, nd6.M0(2131746865, str), new bd8(vk8Var2, zv1Var, pollAnswer3, (byte) 3), z7);
                    }
                    if (s67.B0(vk8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        viewGroup = sk8Var5;
                        str2 = null;
                        z8 = false;
                    } else {
                        ye7 t1 = ye7.t1(vk8Var2.I.K1);
                        viewGroup = sk8Var5;
                        String q = fh3.q(t1.c2(s67.B0(vk8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(t1.N2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-s67.B0(vk8Var2.I.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(vk8Var2.I.e1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        H.b(R.drawable.msg_link, nd6.M0(2131751695, null), new h78(vk8Var2, sb2, (byte) 15), false);
                    }
                    H.b(R.drawable.msg_copy, nd6.M0(2131751700, str2), new h78(vk8Var2, pollAnswer3, (byte) 16), z8);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = fh3.n(peer);
                        long e = aec.h(vk8Var2.I.K1).e();
                        lm0Var = lm0Var3;
                        long currentTime = ConnectionsManager.getInstance(vk8Var2.I.K1).getCurrentTime();
                        zv1 zv1Var4 = zv1Var;
                        long g = ye7.t1(vk8Var2.I.K1).m4.V.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!s67.l3(vk8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                H.b(R.drawable.msg_delete, nd6.M0(2131751531, null), new h78(vk8Var2, bArr2, (byte) 17), true);
                            }
                        }
                        H.j();
                        TLObject c2 = ye7.t1(vk8Var2.I.K1).c2(n);
                        SpannableStringBuilder R2 = hm.R2(nd6.V(null, null, 2131746876, fh3.t(c2), nd6.x(pollAnswer3.date, true)));
                        zv1Var = zv1Var4;
                        as6 as6Var = new as6((Object) vk8Var2, n, (Object) zv1Var, (byte) 23);
                        Context context = H.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i10 = brb.i6;
                        wqb wqbVar2 = H.d;
                        hg0 Y2 = brb.Y(brb.v0(i10, wqbVar2), 0, 12);
                        wrb M2 = asb.M(i10);
                        frameLayout.setBackground(Y2);
                        asb.j(frameLayout, Y2, null, M2, wqbVar2);
                        df0 df0Var = new df0(context);
                        df0Var.setRoundRadius(hm.L(17.0f));
                        rc0 rc0Var = new rc0((wqb) null);
                        rc0Var.k(c2);
                        df0Var.g(c2, rc0Var);
                        frameLayout.addView(df0Var, dve.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        asb.X(textView, brb.j5, wqbVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(R2);
                        textView.setMaxWidth(hm.L(150.0f));
                        textView.setLineSpacing(hm.L(3.0f), 1.0f);
                        frameLayout.addView(textView, dve.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new sf3(H, as6Var, (byte) 29));
                        H.q(frameLayout, dve.o(-1, -2));
                    } else {
                        lm0Var = lm0Var3;
                    }
                } else {
                    vk8Var2 = vk8Var;
                    zv1Var = zv1Var3;
                    sk8Var = sk8Var4;
                    lm0Var = lm0Var3;
                    s67Var = primaryMessageObject;
                    viewGroup = sk8Var5;
                }
                H.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                lm0 lm0Var4 = lm0Var;
                H.R(lm0Var4, swd.k(wqbVar), false);
                H.Z();
                ViewGroup viewGroup3 = H.A;
                vk8Var2.S = viewGroup3;
                viewGroup3.setPivotX(0.0f);
                vk8Var2.S.setPivotY(0.0f);
                viewGroup.addView(vk8Var2.S, dve.e(-2, -2, 51));
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                zv1Var.I6(s67Var, arrayList7, arrayList8, arrayList9);
                gm1 gm1Var2 = new gm1(zv1Var, (byte) 10);
                s67 s67Var5 = vk8Var2.I;
                ArrayList arrayList10 = zv1Var.getMediaDataController().n;
                boolean z11 = (zv1Var.x() || zv1Var.X7() || zv1Var.f != null || !s67Var5.w2() || (de2.T(zv1Var.e) && !zv1Var.e.megagroup) || de2.p0(zv1Var.e) || arrayList10.isEmpty() || !s67Var5.k.reactions.can_see_list || s67Var5.k4()) ? false : true;
                if (s67Var5.k3()) {
                    TLRPC.ChatFull O0 = zv1Var.getMessagesController().O0(-s67Var5.Z0());
                    if (O0 != null) {
                        if (!zv1Var.x()) {
                            if (zv1Var.g4 != 5) {
                                if (!zv1Var.X7()) {
                                    if (s67Var5.c4()) {
                                        if (O0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    if (!s67Var5.k4() && zv1Var.g4 != 5 && !zv1Var.x() && !zv1Var.X7() && s67Var5.c4()) {
                        if ((r7 = zv1Var.r8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z12 = z;
                boolean z13 = (z11 || zv1Var.X7() || zv1Var.e == null || !s67Var5.O3() || !s67Var5.p4() || s67Var5.Y2() || s67Var5.n4() || s67Var5.m4() || s67Var5.k.media_unread || s67Var5.E4() || ConnectionsManager.getInstance(zv1Var.getCurrentAccount()).getCurrentTime() - s67Var5.k.date >= zv1Var.getMessagesController().m4.W0.f() || (!de2.n0(zv1Var.e) && de2.T(zv1Var.e)) || (chatFull = zv1Var.r8) == null || chatFull.participants_count > zv1Var.getMessagesController().m4.V0.f() || (s67Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || zv1Var.g4 == 3 || !s67Var5.z() || de2.p0(zv1Var.e)) ? false : true;
                if (zv1Var.e == null || s67Var5.N3() || !de2.p0(zv1Var.e) || !de2.A(zv1Var.getCurrentAccount(), zv1Var.e, 24)) {
                    lm0Var2 = lm0Var4;
                } else {
                    lm0Var2 = lm0Var4;
                    long j = zv1Var.e.linked_monoforum_id;
                    s67Var5.Z0();
                }
                if (!z11 && zv1Var.e == null && zv1Var.h == null && (user = zv1Var.f) != null && !nec.D(user) && !nec.B(zv1Var.f) && !nec.u(zv1Var.f)) {
                    TLRPC.User user2 = zv1Var.f;
                    if (!user2.bot && !nec.C(user2.id) && (((userFull = zv1Var.s8) == null || !userFull.read_dates_private) && !zv1Var.X7() && s67Var5.O3() && s67Var5.p4() && !s67Var5.Y2() && !s67Var5.n4() && !s67Var5.m4() && !s67Var5.k.media_unread && !s67Var5.E4() && zv1Var.getConnectionsManager().getCurrentTime() - s67Var5.k.date < zv1Var.getMessagesController().m4.X0.f() && !(s67Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = zv1Var.f;
                        boolean z14 = ((user3 == null && (nec.B(user3) || nec.u(zv1Var.f))) || zv1Var.X7() || !s67Var5.X2() || (s67Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        bw5 H2 = bw5.H(sk8Var, zv1Var.getResourceProvider(), null, !z11 || z13);
                        if (z13) {
                            vk8 vk8Var7 = vk8Var2;
                            bw5Var = H2;
                            vk8Var3 = vk8Var7;
                            s67Var2 = s67Var5;
                            zv1Var2 = zv1Var;
                            z3 = z12;
                            gm1Var = gm1Var2;
                            i = 24;
                            if (z2) {
                                bw5Var.q(new v77(vk8Var3.getContext(), 0, s67Var2, new nk8(vk8Var3, (byte) 1), vk8Var3.b), dve.o(-1, 36));
                                bw5Var.j();
                            } else if (z14) {
                                bw5Var.q(new v77(vk8Var3.getContext(), 1, s67Var2, new nk8(vk8Var3, (byte) 2), vk8Var3.b), dve.o(-1, 36));
                                bw5Var.j();
                            }
                        } else {
                            b87 b87Var = new b87(vk8Var2.getContext(), zv1Var.getCurrentAccount(), s67Var5, zv1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(vk8Var2.getContext());
                            frameLayout2.addView(b87Var, dve.c(36.0f, -1));
                            bw5 K2 = H2.K();
                            a8 a8Var = new a8(0, vk8Var2.b, vk8Var2.getContext(), true, false);
                            a8Var.setItemHeight(44);
                            vk8 vk8Var8 = vk8Var2;
                            a8Var.j(nd6.M0(2131753717, null), R.drawable.msg_arrow_back, null);
                            s67Var2 = s67Var5;
                            a8Var.getTextView().setPadding(nd6.a0 ? 0 : hm.L(40.0f), 0, nd6.a0 ? hm.L(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(vk8Var8.getContext());
                            LinearLayout linearLayout = new LinearLayout(vk8Var8.getContext());
                            asb.h(brb.G8, wqbVar, linearLayout);
                            linearLayout.setOrientation(1);
                            zv1 zv1Var5 = zv1Var;
                            u99 a2 = b87Var.a();
                            frameLayout3.addView(a8Var);
                            linearLayout.addView(frameLayout3);
                            z3 = z12;
                            linearLayout.addView(new j8(vk8Var8.getContext(), wqbVar), dve.o(-1, 8));
                            frameLayout3.setOnClickListener(new qk8(H2, (byte) 0));
                            gm1Var = gm1Var2;
                            i = 24;
                            rk8 rk8Var = new rk8(vk8Var8, b87Var, zv1Var5, a2, linearLayout, H2, K2);
                            zv1Var2 = zv1Var5;
                            vk8Var3 = vk8Var8;
                            bw5Var = H2;
                            b87Var.setOnClickListener(rk8Var);
                            linearLayout.addView(a2, dve.o(-1, -2));
                            K2.p(linearLayout);
                            bw5Var.p(frameLayout2);
                            bw5Var.j();
                        }
                        size = arrayList7.size();
                        for (i2 = 0; i2 < size; i2++) {
                            bw5Var.b(((Integer) arrayList7.get(i2)).intValue(), (CharSequence) arrayList8.get(i2), new d85((Object) vk8Var3, (Object) gm1Var, ((Integer) arrayList9.get(i2)).intValue(), (byte) 25), false);
                        }
                        bw5Var.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                        bw5Var.R(lm0Var2, swd.k(wqbVar), false);
                        bw5Var.Z();
                        ViewGroup viewGroup4 = bw5Var.A;
                        vk8Var3.U = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        vk8Var3.U.setPivotY(0.0f);
                        viewGroup.addView(vk8Var3.U, dve.e(-2, -2, 51));
                        viewGroup2 = vk8Var3.U;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new ez7(vk8Var3, (byte) 14));
                            vk8Var3.U.setOnTouchListener(new a7(vk8Var3, (byte) 14));
                        }
                        if (z3) {
                            vk8Var4 = vk8Var3;
                            z4 = true;
                        } else {
                            vk8 vk8Var9 = vk8Var3;
                            zv1 zv1Var6 = zv1Var2;
                            x69 x69Var = new x69((zv1Var2.getUserConfig().e() > zv1Var2.a() ? 1 : (zv1Var2.getUserConfig().e() == zv1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, zv1Var2.getCurrentAccount(), vk8Var3.b, vk8Var3.getContext(), zv1Var6);
                            x69Var.a = true;
                            int L = hm.L(4.0f) + (nd6.a0 ? 0 : i);
                            int L2 = hm.L(4.0f);
                            int L3 = hm.L(4.0f);
                            if (!nd6.a0) {
                                i = 0;
                            }
                            x69Var.setPadding(L, L2, L3 + i, hm.L(22.0f));
                            vk8Var4 = vk8Var9;
                            s67 s67Var6 = s67Var2;
                            x69Var.setDelegate(new t1d(vk8Var4, zv1Var6, s67Var6, x69Var, false, (byte) 12));
                            vk8Var4.R = x69Var;
                            viewGroup.addView(x69Var, dve.e(-2, (int) ((x69Var.getTopOffset() / hm.p) + 52.0f + 22.0f), 51));
                            TLRPC.ChatFull chatFull2 = zv1Var6.r8;
                            z4 = true;
                            x69Var.m(s67Var6, chatFull2, true);
                            vk8Var4.R.setTransitionProgress(1.0f);
                        }
                        vk8Var4.e();
                        vk8Var4.f0 = new su1(this, (byte) 0);
                        vk8Var4.show();
                        return z4;
                    }
                }
                z2 = false;
                TLRPC.User user32 = zv1Var.f;
                if (user32 == null) {
                }
                bw5 H22 = bw5.H(sk8Var, zv1Var.getResourceProvider(), null, !z11 || z13);
                if (z13) {
                }
                size = arrayList7.size();
                while (i2 < size) {
                }
                bw5Var.U(brb.p1(0.06f, brb.v0(brb.E8, wqbVar)));
                bw5Var.R(lm0Var2, swd.k(wqbVar), false);
                bw5Var.Z();
                ViewGroup viewGroup42 = bw5Var.A;
                vk8Var3.U = viewGroup42;
                viewGroup42.setPivotX(0.0f);
                vk8Var3.U.setPivotY(0.0f);
                viewGroup.addView(vk8Var3.U, dve.e(-2, -2, 51));
                viewGroup2 = vk8Var3.U;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z3) {
                }
                vk8Var4.e();
                vk8Var4.f0 = new su1(this, (byte) 0);
                vk8Var4.show();
                return z4;
            }
        }
        return false;
    }

    @Override // vc2
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        zv1 zv1Var = this.a;
        if (!nec.w(zv1Var.f)) {
            TLRPC.Chat chat = zv1Var.e;
            if (chat != null && !de2.V(chat) && (C0 = zv1Var.getMessagesController().C0(zv1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = zv1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return nd6.M0(2131743645, null);
            }
        }
        return null;
    }

    @Override // vc2
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            zv1 zv1Var = this.a;
            nw3.J0(zv1Var, s67Var, zv1Var.eb, str2, str3, str4, str, i, i2, -1, zv1Var.Y7());
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override // vc2
    public final void u(bd2 bd2Var, float f, float f2) {
        zv1 zv1Var = this.a;
        zv1Var.Y5(bd2Var, false, false, f, f2, true, false, false);
        zv1Var.A0.getClass();
        zv1Var.Gc(RecyclerView.S(bd2Var));
    }

    @Override // vc2
    public final void u0(bd2 bd2Var, long j) {
        Bundle k = ow6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, bd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new zv1(k));
        }
    }

    @Override // vc2
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !m11.j(str, false, false)) ? z : true;
        zv1 zv1Var = this.a;
        r02 r02Var = zv1Var.c4;
        if (r02Var != null) {
            r02Var.b(bd2Var.getMessageObject(), str);
        }
        l11 l11Var = zv1Var.sc;
        if (l11Var != null) {
            l11Var.a(true);
        }
        zv1Var.sc = bd2Var.getMessageObject() == null ? null : new fv1(this, bd2Var);
        if (z2 || m11.g(parse, false, null)) {
            m11.t(zv1Var.getParentActivity(), parse, true, true, false, zv1Var.sc, null, false, true, false, false);
        } else {
            jk.o0(zv1Var, str, true, true, true, !z2, zv1Var.sc, webPage, zv1Var.Ca);
        }
    }

    @Override // vc2
    public final void v1(bd2 bd2Var) {
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // vc2
    public final boolean w0(bd2 bd2Var) {
        int i;
        s67 messageObject;
        TLRPC.Message message;
        if (bd2Var == null) {
            return false;
        }
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) zv1Var).currentAccount;
        if (!ye7.t1(i).E4() || (messageObject = bd2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(zv1Var.e);
        }
        return false;
    }

    @Override // vc2
    public final boolean w1() {
        zv1 zv1Var = this.a;
        return zv1Var.m1.getKeyboardHeight() + zv1Var.Ma >= hm.L(20.0f);
    }

    @Override // vc2
    public final boolean y0(long j) {
        TLRPC.ChatFull O0;
        zv1 zv1Var = this.a;
        TLRPC.Chat chat = zv1Var.e;
        if (chat == null || de2.V(chat)) {
            return false;
        }
        ye7 messagesController = zv1Var.getMessagesController();
        long j2 = zv1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && N0 != null && N0.creator) {
            return true;
        }
        zj6 zj6Var = (zj6) messagesController.q1.f(j2);
        if (zj6Var == null && (O0 = messagesController.O0(j2)) != null && O0.participants != null) {
            for (int i = 0; i < O0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) zj6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // vc2
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = ir0Var.a;
        byte b2 = 4;
        zv1 zv1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    zv1Var.Y5(bd2Var, true, false, bd2Var.getLastTouchX(), bd2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        zv1Var.g2.k(messageObject.Y1(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) zv1Var).currentAccount;
                boolean A = de2.A(i, zv1Var.e, 24);
                if (A) {
                    i2 = ((e) zv1Var).currentAccount;
                    de2.A(i2, zv1Var.e, 5);
                }
                lh lhVar = new lh((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                zv1Var.s5(lhVar, ok.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = fh3.n(message.from_id);
        y0 y0Var = new y0(this, message, (byte) 29);
        Pattern pattern = jk.a;
        Activity parentActivity = zv1Var.getParentActivity();
        byte b3 = 0;
        ne neVar = new ne(0, null, parentActivity);
        String M0 = nd6.M0(2131744008, null);
        ie ieVar = neVar.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.a0(null, null, 2131744007, ye7.t1(aec.t0).B1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        asb.X(editText, brb.G6, null);
        editText.setHint(nd6.M0(2131744006, null));
        asb.D(editText, brb.H6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(brb.T(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new ak(parentActivity)});
        editText.setPadding(nd6.a0 ? hm.L(24.0f) : 0, hm.L(8.0f), nd6.a0 ? 0 : hm.L(24.0f), hm.L(8.0f));
        editText.setSelection(editText.getText().toString().length());
        neVar.n(frameLayout);
        neVar.j(nd6.M0(2131751537, null), new o(y0Var, editText, b2));
        neVar.g(nd6.M0(2131752538, null), null);
        ieVar.O = new xf(editText, b3);
        frameLayout.addView(editText, dve.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        hm.d3(new c1(editText, (byte) 13), 100L);
        zv1Var.showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, null);
        }
    }

    @Override // vc2
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        ep5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        zv1 zv1Var = this.a;
        if (!isEmpty) {
            m11.u(zv1Var.getParentActivity(), "https://" + zv1Var.getMessagesController().N2 + "/nft/" + str);
            return;
        }
        i = ((e) zv1Var).currentAccount;
        wn8 wn8Var = new wn8(zv1Var, i, user, null, null, zv1Var.Ca);
        bd2Var.getLocationOnScreen(new int[2]);
        wn8Var.q2 = bd2Var.getNameStatusX();
        wn8Var.r2 = bd2Var.getNameStatusY();
        wn8Var.u2 = bd2Var.getScaleX();
        wn8Var.s2 = bd2Var.getLeft();
        wn8Var.t2 = bd2Var.getTop();
        wn8Var.v2 = bd2Var;
        int f = nec.f(user);
        if (f < 7) {
            wn8Var.p2 = Integer.valueOf(zv1Var.getThemedColor(brb.r8[f]));
        } else {
            i2 = ((e) zv1Var).currentAccount;
            pe7 pe7Var = ye7.t1(i2).F3;
            oe7 d = pe7Var != null ? pe7Var.d(f) : null;
            wn8Var.p2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        um umVar = bd2Var.Da;
        if (umVar != null && (umVar.f[0] instanceof wm)) {
            wn8Var.u2 *= 0.95f;
            if (document != null) {
                df0 df0Var = new df0(zv1Var.getParentActivity());
                gjb d2 = sq3.d(document.thumbs, brb.m6, 0.2f, false);
                TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = ep5.b(document);
                    if (d2 != null) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && s67.K2(document, false)) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    b = ep5.b(document);
                    str2 = "160_160";
                }
                ep5 ep5Var = b;
                String str3 = str2;
                df0Var.setLayerNum(7);
                df0Var.setRoundRadius(hm.L(4.0f));
                df0Var.k(ep5Var, str3, ep5.c(w, document), "140_140", d2, document);
                if (s67.B4(document)) {
                    Integer num = wn8Var.p2;
                    df0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : zv1Var.getThemedColor(brb.v6), PorterDuff.Mode.SRC_IN));
                    wn8Var.x2 = s67.i1(document);
                } else {
                    wn8Var.x2 = s67.i1(document);
                }
                wn8Var.w2 = df0Var;
                wn8Var.z2 = true;
            }
        }
        zv1Var.showDialog(wn8Var);
    }

    @Override // vc2
    public final void z1() {
        wqb wqbVar;
        zv1 zv1Var = this.a;
        if (zv1Var.m1 == null || zv1Var.getParentActivity() == null) {
            return;
        }
        Context context = zv1Var.m1.getContext();
        wqbVar = ((e) zv1Var).resourceProvider;
        kh9.Z0(context, zv1Var, false, wqbVar, null);
    }
}
