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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mu1 implements zb2 {
    public final /* synthetic */ cv1 a;

    public mu1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // zb2
    public final void A(fc2 fc2Var) {
        a77 messageObject;
        if (fc2Var == null || (messageObject = fc2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int e1 = messageObject.e1();
        cv1 cv1Var = this.a;
        if (cv1Var.pc == e1 && cv1Var.qc == 7) {
            return;
        }
        TLRPC.InputPeer j1 = cv1Var.getMessagesController().j1(a77.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = j1;
        getrichmessage.id = e1;
        m01 m01Var = cv1Var.tc;
        if (m01Var != null) {
            m01Var.a(true);
            cv1Var.tc = null;
        }
        int[] iArr = new int[1];
        fq1 fq1Var = new fq1(cv1Var, e1, fc2Var, (byte) 2);
        fq1Var.b = new lj1(cv1Var, iArr, (byte) 14);
        cv1Var.tc = fq1Var;
        fq1Var.d();
        iArr[0] = cv1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new ic((byte) 0), new rm1(cv1Var, fq1Var, iArr, fc2Var, messageObject, (byte) 2));
    }

    @Override // zb2
    public final void A0(fc2 fc2Var, boolean z) {
        f(fc2Var, z, true, false);
    }

    @Override // zb2
    public final boolean A1(hm hmVar) {
        TLRPC.InputStickerSet i1;
        int i;
        cv1 cv1Var = this.a;
        if (!cv1Var.getMessagesController().M3() && hmVar != null && !hmVar.standard) {
            long documentId = hmVar.getDocumentId();
            TLRPC.Document document = hmVar.document;
            if (document == null) {
                i = ((e) cv1Var).currentAccount;
                document = wl.e(i, documentId);
            }
            if (document != null && (i1 = a77.i1(document)) != null) {
                qu6.d0(wec.t0).n0(i1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(i1);
                xy3 xy3Var = new xy3(cv1Var, cv1Var.getParentActivity(), cv1Var.Da, arrayList);
                py3 py3Var = xy3Var.p1;
                py3Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(py3Var);
                py3Var.w = imageReceiver;
                if (py3Var.d) {
                    imageReceiver.I();
                }
                py3Var.x = true;
                py3Var.y.e(true, 1.0f);
                py3Var.w.Z(mp5.b(document), "140_140", mp5.c(zc4.x(document.thumbs, 90, false, null, false), document), "140_140", yp3.d(document.thumbs, xrb.m6, 0.2f, true), 0L, null, null, 0);
                py3Var.w.m0(7);
                ImageReceiver imageReceiver2 = py3Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = py3Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(py3Var);
                boolean W7 = cv1Var.W7();
                xy3Var.i0 = W7;
                xy3Var.n = W7;
                cv1Var.showDialog(xy3Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // zb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(fc2 fc2Var) {
        a77 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (a77) arrayList.get(0);
                a77 a77Var = messageObject;
                messageReplies = a77Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                cv1 cv1Var = this.a;
                cv1Var.oa(cv1Var.e.id, a77Var, a77Var.e1(), j2, i2, 0, null);
            }
        }
        messageObject = fc2Var.getMessageObject();
        a77 a77Var2 = messageObject;
        messageReplies = a77Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        cv1 cv1Var2 = this.a;
        cv1Var2.oa(cv1Var2.e.id, a77Var2, a77Var2.e1(), j22, i22, 0, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x04fc, code lost:
    
        if (r10.paid_reactions_available == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0502, code lost:
    
        if (r0.isEmpty() != false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x053d, code lost:
    
        if (r4.f != null) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0545, code lost:
    
        if (gd2.p0(r4.e) == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x054b, code lost:
    
        if (r0.isEmpty() != false) goto L165;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x06cd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x081f A[LOOP:2: B:230:0x081d->B:231:0x081f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0489  */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean, byte] */
    @Override // zb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        fxb fxbVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        fxb fxbVar2;
        a77 a77Var;
        String str;
        boolean z;
        final ?? r10;
        fxb fxbVar3;
        int i2;
        a77 a77Var2;
        boolean z2;
        fxb fxbVar4;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        a77 a77Var3;
        cv1 cv1Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        jw5 jw5Var;
        il1 il1Var;
        ll0 ll0Var;
        ixb ixbVar;
        int size;
        int i3;
        ViewGroup viewGroup;
        ixb ixbVar2;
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
        final cv1 cv1Var2 = this.a;
        if (cv1Var2.getParentActivity() != null && cv1Var2.getParentActivity() != null) {
            ni5 ni5Var = cv1Var2.M1;
            if (ni5Var != null && ni5Var.W) {
                ni5Var.f(true);
            }
            at1 at1Var = cv1Var2.Q1;
            if (at1Var != null && at1Var.W) {
                at1Var.f(true);
            }
            a77 primaryMessageObject = fc2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia m1 = a77.m1(primaryMessageObject);
            if (primaryMessageObject != null && (m1 instanceof TLRPC.TL_messageMediaToDo)) {
                cv1Var2.v5 = primaryMessageObject;
                cv1Var2.w5 = null;
                final ixb ixbVar3 = new ixb(cv1Var2.getParentActivity(), cv1Var2.getResourceProvider());
                final int i4 = todoItem.id;
                ixbVar3.L = fc2Var;
                ixbVar3.P = i4;
                a77 messageObject = fc2Var.getMessageObject();
                ixbVar3.H = messageObject;
                ixbVar3.I = messageObject != null && messageObject.O3();
                fc2 fc2Var2 = ixbVar3.L;
                byte b2 = 27;
                fxb fxbVar5 = ixbVar3.c;
                if (fc2Var2 != null) {
                    ixbVar3.M = cv1Var2.R9 - hl.M(4.0f);
                    ixbVar3.N = fc2Var.n;
                    if (fc2Var.getParent() instanceof View) {
                        View view = (View) fc2Var.getParent();
                        ixbVar3.M = view.getY() + ixbVar3.M;
                        ixbVar3.N = view.getY() + ixbVar3.N;
                    }
                    int width = ixbVar3.L.getWidth();
                    int height = ixbVar3.L.getHeight();
                    ixbVar3.L.getHeight();
                    fxbVar = fxbVar5;
                    gxb gxbVar = new gxb(ixbVar3, ixbVar3.getContext(), wec.t0, ixbVar3.L.getResourcesProvider(), i4, width, height);
                    ixbVar3.J = gxbVar;
                    ixbVar3.L.s0(gxbVar);
                    ixbVar3.J.t0(ixbVar3.L);
                    ixbVar3.J.setDelegate(new hxb(ixbVar3));
                    gxb gxbVar2 = ixbVar3.J;
                    a77 a77Var4 = ixbVar3.H;
                    v67 currentMessagesGroup = ixbVar3.L.getCurrentMessagesGroup();
                    fc2 fc2Var3 = ixbVar3.L;
                    gxbVar2.z3(a77Var4, currentMessagesGroup, fc2Var3.G, fc2Var3.F, fc2Var3.H, false);
                    fxbVar.addView(ixbVar3.J, new FrameLayout.LayoutParams(ixbVar3.L.getWidth(), height, 51));
                    tl8 tl8Var = new tl8(ixbVar3.getContext(), wec.t0, ixbVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    ixbVar3.K = tl8Var;
                    ixbVar3.L.u0(tl8Var);
                    ixbVar3.L.s0(ixbVar3.K);
                    ixbVar3.K.t0(ixbVar3.L);
                    ixbVar3.K.setDelegate(new jnf(b2));
                    tl8 tl8Var2 = ixbVar3.K;
                    a77 a77Var5 = ixbVar3.H;
                    v67 currentMessagesGroup2 = ixbVar3.L.getCurrentMessagesGroup();
                    fc2 fc2Var4 = ixbVar3.L;
                    tl8Var2.z3(a77Var5, currentMessagesGroup2, fc2Var4.G, fc2Var4.F, fc2Var4.H, false);
                    fxbVar.addView(ixbVar3.K, new FrameLayout.LayoutParams(ixbVar3.L.getWidth(), height, 51));
                } else {
                    fxbVar = fxbVar5;
                }
                kr1 kr1Var = ixbVar3.e;
                kr1Var.bringToFront();
                fxb fxbVar6 = ixbVar3.d;
                fxbVar6.bringToFront();
                ixbVar3.h.bringToFront();
                kr1Var.x(false);
                trb trbVar = ixbVar3.a;
                jw5 I = jw5.I(fxbVar, trbVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) a77.m1(ixbVar3.H);
                int i5 = 0;
                while (true) {
                    if (i5 >= tL_messageMediaToDo.todo.list.size()) {
                        todoItem2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i5).id == i4) {
                        todoItem2 = tL_messageMediaToDo.todo.list.get(i5);
                        i = i5;
                        break;
                    }
                    i5++;
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= tL_messageMediaToDo.completions.size()) {
                        todoCompletion = null;
                        break;
                    }
                    if (tL_messageMediaToDo.completions.get(i6).id == i4) {
                        todoCompletion = tL_messageMediaToDo.completions.get(i6);
                        break;
                    }
                    i6++;
                }
                if (!ixbVar3.H.q()) {
                    fxbVar2 = fxbVar;
                    a77Var = primaryMessageObject;
                    str = null;
                    z = false;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        fxbVar2 = fxbVar;
                    } catch (Exception e) {
                        e = e;
                        fxbVar2 = fxbVar;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        a77Var = primaryMessageObject;
                        try {
                            int i10 = calendar.get(1);
                            str3 = (i9 == i7 && i8 == i10) ? xd6.a0(null, null, 2131743726, xd6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? xd6.a0(null, null, 2131743725, xd6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? xd6.a0(null, null, 2131743727, xd6.D0().p0().format(new Date(j)), xd6.D0().o0().format(new Date(j))) : xd6.a0(null, null, 2131743727, xd6.D0().B0().format(new Date(j)), xd6.D0().o0().format(new Date(j)));
                            b = 1;
                        } catch (Exception e2) {
                            e = e2;
                            b = 1;
                            ed4.g(e, true);
                            str3 = "LOC_ERR";
                            I.p(14, -1, str3);
                            I.k();
                            str = null;
                            z = false;
                            I.b(R.drawable.msg_cancel, xd6.M0(2131743697, null), new Runnable() { // from class: bxb
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b;
                                    int i11 = i4;
                                    cv1 cv1Var3 = cv1Var2;
                                    ixb ixbVar4 = ixbVar3;
                                    switch (b3) {
                                        case 0:
                                            hl8 hl8Var = new hl8(cv1Var3);
                                            hl8Var.r0(a77.m1(ixbVar4.H), false, i11);
                                            hl8Var.f0 = new r0a(ixbVar4, cv1Var3, (byte) 13);
                                            cv1Var3.presentFragment(hl8Var);
                                            ixbVar4.b(false);
                                            break;
                                        case 1:
                                            if (cv1Var3.V7()) {
                                                Toast.makeText(ixbVar4.getContext(), xd6.M0(2131748239, null), 1).show();
                                            } else {
                                                gxb gxbVar3 = ixbVar4.J;
                                                gxbVar3.P3(gxbVar3.e2(i11), false);
                                            }
                                            ixbVar4.b(true);
                                            break;
                                        default:
                                            if (cv1Var3.V7()) {
                                                Toast.makeText(ixbVar4.getContext(), xd6.M0(2131748239, null), 1).show();
                                            } else {
                                                gxb gxbVar4 = ixbVar4.J;
                                                gxbVar4.P3(gxbVar4.e2(i11), false);
                                            }
                                            ixbVar4.b(true);
                                            break;
                                    }
                                }
                            }, false);
                            byte b3 = 17;
                            if (todoItem2 != null) {
                            }
                            if (ixbVar3.H.u(cv1Var2.e)) {
                            }
                            fxbVar3 = fxbVar2;
                            i2 = 51;
                            I.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                            ol0 k = cyd.k(trbVar);
                            ll0 ll0Var2 = ixbVar3.G;
                            I.T(ll0Var2, k, r10);
                            I.b0();
                            ViewGroup viewGroup2 = I.F;
                            ixbVar3.R = viewGroup2;
                            viewGroup2.setPivotX(0.0f);
                            ixbVar3.R.setPivotY(0.0f);
                            fxbVar6.addView(ixbVar3.R, rwe.e(-2, -2, i2));
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            cv1Var2.H6(a77Var, arrayList3, arrayList4, arrayList5);
                            il1 il1Var2 = new il1(cv1Var2, (byte) 10);
                            a77Var2 = ixbVar3.H;
                            ArrayList arrayList6 = cv1Var2.getMediaDataController().n;
                            if (cv1Var2.x()) {
                            }
                            if (a77Var2.k3()) {
                            }
                            if (!z2) {
                            }
                            if (cv1Var2.e != null) {
                            }
                            if (!z2) {
                            }
                            z5 = false;
                            TLRPC.User user3 = cv1Var2.f;
                            if (user3 == null) {
                            }
                            jw5 J = jw5.J(fxbVar3, cv1Var2.getResourceProvider(), null, !z2 || z4);
                            if (z4) {
                            }
                            size = arrayList3.size();
                            while (i3 < size) {
                            }
                            jw5Var.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                            jw5Var.T(ll0Var, cyd.k(trbVar), false);
                            jw5Var.b0();
                            ViewGroup viewGroup3 = jw5Var.F;
                            ixbVar.T = viewGroup3;
                            viewGroup3.setPivotX(0.0f);
                            ixbVar.T.setPivotY(0.0f);
                            ViewGroup viewGroup4 = fxbVar4;
                            viewGroup4.addView(ixbVar.T, rwe.e(-2, -2, 51));
                            viewGroup = ixbVar.T;
                            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            }
                            if (z6) {
                            }
                            ixbVar2.e();
                            ixbVar2.d0 = new vt1(this, (byte) 5);
                            ixbVar2.show();
                            return z7;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        a77Var = primaryMessageObject;
                        b = 1;
                        ed4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, xd6.M0(2131743697, null), new Runnable() { // from class: bxb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b;
                                int i11 = i4;
                                cv1 cv1Var3 = cv1Var2;
                                ixb ixbVar4 = ixbVar3;
                                switch (b32) {
                                    case 0:
                                        hl8 hl8Var = new hl8(cv1Var3);
                                        hl8Var.r0(a77.m1(ixbVar4.H), false, i11);
                                        hl8Var.f0 = new r0a(ixbVar4, cv1Var3, (byte) 13);
                                        cv1Var3.presentFragment(hl8Var);
                                        ixbVar4.b(false);
                                        break;
                                    case 1:
                                        if (cv1Var3.V7()) {
                                            Toast.makeText(ixbVar4.getContext(), xd6.M0(2131748239, null), 1).show();
                                        } else {
                                            gxb gxbVar3 = ixbVar4.J;
                                            gxbVar3.P3(gxbVar3.e2(i11), false);
                                        }
                                        ixbVar4.b(true);
                                        break;
                                    default:
                                        if (cv1Var3.V7()) {
                                            Toast.makeText(ixbVar4.getContext(), xd6.M0(2131748239, null), 1).show();
                                        } else {
                                            gxb gxbVar4 = ixbVar4.J;
                                            gxbVar4.P3(gxbVar4.e2(i11), false);
                                        }
                                        ixbVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        byte b32 = 17;
                        if (todoItem2 != null) {
                        }
                        if (ixbVar3.H.u(cv1Var2.e)) {
                        }
                        fxbVar3 = fxbVar2;
                        i2 = 51;
                        I.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                        ol0 k2 = cyd.k(trbVar);
                        ll0 ll0Var22 = ixbVar3.G;
                        I.T(ll0Var22, k2, r10);
                        I.b0();
                        ViewGroup viewGroup22 = I.F;
                        ixbVar3.R = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        ixbVar3.R.setPivotY(0.0f);
                        fxbVar6.addView(ixbVar3.R, rwe.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        cv1Var2.H6(a77Var, arrayList32, arrayList42, arrayList52);
                        il1 il1Var22 = new il1(cv1Var2, (byte) 10);
                        a77Var2 = ixbVar3.H;
                        ArrayList arrayList62 = cv1Var2.getMediaDataController().n;
                        if (cv1Var2.x()) {
                        }
                        if (a77Var2.k3()) {
                        }
                        if (!z2) {
                        }
                        if (cv1Var2.e != null) {
                        }
                        if (!z2) {
                        }
                        z5 = false;
                        TLRPC.User user32 = cv1Var2.f;
                        if (user32 == null) {
                        }
                        jw5 J2 = jw5.J(fxbVar3, cv1Var2.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        jw5Var.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                        jw5Var.T(ll0Var, cyd.k(trbVar), false);
                        jw5Var.b0();
                        ViewGroup viewGroup32 = jw5Var.F;
                        ixbVar.T = viewGroup32;
                        viewGroup32.setPivotX(0.0f);
                        ixbVar.T.setPivotY(0.0f);
                        ViewGroup viewGroup42 = fxbVar4;
                        viewGroup42.addView(ixbVar.T, rwe.e(-2, -2, 51));
                        viewGroup = ixbVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        ixbVar2.e();
                        ixbVar2.d0 = new vt1(this, (byte) 5);
                        ixbVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, xd6.M0(2131743697, null), new Runnable() { // from class: bxb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b322 = b;
                            int i11 = i4;
                            cv1 cv1Var3 = cv1Var2;
                            ixb ixbVar4 = ixbVar3;
                            switch (b322) {
                                case 0:
                                    hl8 hl8Var = new hl8(cv1Var3);
                                    hl8Var.r0(a77.m1(ixbVar4.H), false, i11);
                                    hl8Var.f0 = new r0a(ixbVar4, cv1Var3, (byte) 13);
                                    cv1Var3.presentFragment(hl8Var);
                                    ixbVar4.b(false);
                                    break;
                                case 1:
                                    if (cv1Var3.V7()) {
                                        Toast.makeText(ixbVar4.getContext(), xd6.M0(2131748239, null), 1).show();
                                    } else {
                                        gxb gxbVar3 = ixbVar4.J;
                                        gxbVar3.P3(gxbVar3.e2(i11), false);
                                    }
                                    ixbVar4.b(true);
                                    break;
                                default:
                                    if (cv1Var3.V7()) {
                                        Toast.makeText(ixbVar4.getContext(), xd6.M0(2131748239, null), 1).show();
                                    } else {
                                        gxb gxbVar4 = ixbVar4.J;
                                        gxbVar4.P3(gxbVar4.e2(i11), false);
                                    }
                                    ixbVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    fxbVar2 = fxbVar;
                    a77Var = primaryMessageObject;
                    str = null;
                    z = false;
                    final byte b4 = 2;
                    I.b(R.drawable.msg_select, xd6.M0(2131743734, null), new Runnable() { // from class: bxb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b322 = b4;
                            int i11 = i4;
                            cv1 cv1Var3 = cv1Var2;
                            ixb ixbVar4 = ixbVar3;
                            switch (b322) {
                                case 0:
                                    hl8 hl8Var = new hl8(cv1Var3);
                                    hl8Var.r0(a77.m1(ixbVar4.H), false, i11);
                                    hl8Var.f0 = new r0a(ixbVar4, cv1Var3, (byte) 13);
                                    cv1Var3.presentFragment(hl8Var);
                                    ixbVar4.b(false);
                                    break;
                                case 1:
                                    if (cv1Var3.V7()) {
                                        Toast.makeText(ixbVar4.getContext(), xd6.M0(2131748239, null), 1).show();
                                    } else {
                                        gxb gxbVar3 = ixbVar4.J;
                                        gxbVar3.P3(gxbVar3.e2(i11), false);
                                    }
                                    ixbVar4.b(true);
                                    break;
                                default:
                                    if (cv1Var3.V7()) {
                                        Toast.makeText(ixbVar4.getContext(), xd6.M0(2131748239, null), 1).show();
                                    } else {
                                        gxb gxbVar4 = ixbVar4.J;
                                        gxbVar4.P3(gxbVar4.e2(i11), false);
                                    }
                                    ixbVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                byte b322 = 17;
                if (todoItem2 != null) {
                    I.b(R.drawable.menu_reply, xd6.M0(2131743718, str), new twb((Object) ixbVar3, (Object) cv1Var2, (Object) todoItem2, (byte) 1), z);
                    if (a77.B0(ixbVar3.H.k) < 0) {
                        ef7 s1 = ef7.s1(ixbVar3.H.K1);
                        String q = ig3.q(s1.b2(a77.B0(ixbVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.N2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-a77.B0(ixbVar3.H.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(ixbVar3.H.e1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, xd6.M0(2131751719, null), new pcb(ixbVar3, sb2, b322), false);
                    } else {
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, xd6.M0(2131751724, str2), new pcb((Object) ixbVar3, (Object) todoItem2, (byte) 18), z8);
                    r10 = z8;
                } else {
                    r10 = z;
                }
                if (ixbVar3.H.u(cv1Var2.e)) {
                    I.b(R.drawable.msg_edit, xd6.M0(2131743721, null), new Runnable() { // from class: bxb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3222 = r10;
                            int i11 = i;
                            cv1 cv1Var3 = cv1Var2;
                            ixb ixbVar4 = ixbVar3;
                            switch (b3222) {
                                case 0:
                                    hl8 hl8Var = new hl8(cv1Var3);
                                    hl8Var.r0(a77.m1(ixbVar4.H), false, i11);
                                    hl8Var.f0 = new r0a(ixbVar4, cv1Var3, (byte) 13);
                                    cv1Var3.presentFragment(hl8Var);
                                    ixbVar4.b(false);
                                    break;
                                case 1:
                                    if (cv1Var3.V7()) {
                                        Toast.makeText(ixbVar4.getContext(), xd6.M0(2131748239, null), 1).show();
                                    } else {
                                        gxb gxbVar3 = ixbVar4.J;
                                        gxbVar3.P3(gxbVar3.e2(i11), false);
                                    }
                                    ixbVar4.b(true);
                                    break;
                                default:
                                    if (cv1Var3.V7()) {
                                        Toast.makeText(ixbVar4.getContext(), xd6.M0(2131748239, null), 1).show();
                                    } else {
                                        gxb gxbVar4 = ixbVar4.J;
                                        gxbVar4.P3(gxbVar4.e2(i11), false);
                                    }
                                    ixbVar4.b(true);
                                    break;
                            }
                        }
                    }, r10);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        String M0 = xd6.M0(2131743722, null);
                        fxbVar3 = fxbVar2;
                        i2 = 51;
                        lja ljaVar = new lja((Object) ixbVar3, (Object) tL_messageMediaToDo, i4, (Object) cv1Var2, (byte) 11);
                        cv1Var2 = cv1Var2;
                        I.b(R.drawable.msg_delete, M0, ljaVar, r10);
                        I.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                        ol0 k22 = cyd.k(trbVar);
                        ll0 ll0Var222 = ixbVar3.G;
                        I.T(ll0Var222, k22, r10);
                        I.b0();
                        ViewGroup viewGroup222 = I.F;
                        ixbVar3.R = viewGroup222;
                        viewGroup222.setPivotX(0.0f);
                        ixbVar3.R.setPivotY(0.0f);
                        fxbVar6.addView(ixbVar3.R, rwe.e(-2, -2, i2));
                        ArrayList arrayList322 = new ArrayList();
                        ArrayList arrayList422 = new ArrayList();
                        ArrayList arrayList522 = new ArrayList();
                        cv1Var2.H6(a77Var, arrayList322, arrayList422, arrayList522);
                        il1 il1Var222 = new il1(cv1Var2, (byte) 10);
                        a77Var2 = ixbVar3.H;
                        ArrayList arrayList622 = cv1Var2.getMediaDataController().n;
                        z2 = cv1Var2.x() && !cv1Var2.V7() && cv1Var2.f == null && a77Var2.w2() && !((gd2.T(cv1Var2.e) && !cv1Var2.e.megagroup) || gd2.p0(cv1Var2.e) || arrayList622.isEmpty() || !a77Var2.k.reactions.can_see_list || a77Var2.k4());
                        if (a77Var2.k3()) {
                            fxbVar4 = fxbVar6;
                            if (!a77Var2.k4() && cv1Var2.g4 != 5 && !cv1Var2.x() && !cv1Var2.V7() && a77Var2.c4()) {
                                if ((r10 = cv1Var2.s8) != null) {
                                }
                            }
                            z3 = false;
                        } else {
                            fxbVar4 = fxbVar6;
                            TLRPC.ChatFull N0 = cv1Var2.getMessagesController().N0(-a77Var2.Z0());
                            if (N0 != null) {
                                if (!cv1Var2.x()) {
                                    if (cv1Var2.g4 != 5) {
                                        if (!cv1Var2.V7()) {
                                            if (a77Var2.c4()) {
                                                if (N0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        }
                        z4 = (!z2 || cv1Var2.V7() || cv1Var2.e == null || !a77Var2.O3() || !a77Var2.p4() || a77Var2.Y2() || a77Var2.n4() || a77Var2.m4() || a77Var2.k.media_unread || a77Var2.E4() || ConnectionsManager.getInstance(cv1Var2.getCurrentAccount()).getCurrentTime() - a77Var2.k.date >= cv1Var2.getMessagesController().l4.X0.f() || (!gd2.n0(cv1Var2.e) && gd2.T(cv1Var2.e)) || (chatFull = cv1Var2.s8) == null || chatFull.participants_count > cv1Var2.getMessagesController().l4.W0.f() || (a77Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || cv1Var2.g4 == 3 || !a77Var2.z() || gd2.p0(cv1Var2.e)) ? false : true;
                        if (cv1Var2.e != null && !a77Var2.N3() && gd2.p0(cv1Var2.e) && gd2.A(cv1Var2.getCurrentAccount(), cv1Var2.e, 24)) {
                            long j2 = cv1Var2.e.linked_monoforum_id;
                            a77Var2.Z0();
                        }
                        if (!z2 && cv1Var2.e == null && cv1Var2.h == null && (user = cv1Var2.f) != null && !jfc.D(user) && !jfc.B(cv1Var2.f) && !jfc.u(cv1Var2.f)) {
                            user2 = cv1Var2.f;
                            if (!user2.bot && !jfc.C(user2.id) && (((userFull = cv1Var2.t8) == null || !userFull.read_dates_private) && !cv1Var2.V7() && a77Var2.O3() && a77Var2.p4() && !a77Var2.Y2() && !a77Var2.n4() && !a77Var2.m4() && !a77Var2.k.media_unread && !a77Var2.E4() && cv1Var2.getConnectionsManager().getCurrentTime() - a77Var2.k.date < cv1Var2.getMessagesController().l4.Y0.f() && !(a77Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z5 = true;
                                TLRPC.User user322 = cv1Var2.f;
                                boolean z9 = ((user322 == null && (jfc.B(user322) || jfc.u(cv1Var2.f))) || cv1Var2.V7() || !a77Var2.X2() || (a77Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                jw5 J22 = jw5.J(fxbVar3, cv1Var2.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                    z6 = z3;
                                    a77Var3 = a77Var2;
                                    cv1Var = cv1Var2;
                                    arrayList = arrayList422;
                                    arrayList2 = arrayList522;
                                    jw5Var = J22;
                                    il1Var = il1Var222;
                                    ll0Var = ll0Var222;
                                    ixbVar = ixbVar3;
                                    if (z5) {
                                        jw5Var.r(new d87(ixbVar.getContext(), 0, a77Var3, new axb(ixbVar, (byte) 0), ixbVar.a), rwe.o(-1, 36));
                                        jw5Var.k();
                                    } else if (z9) {
                                        jw5Var.r(new d87(ixbVar.getContext(), 1, a77Var3, new axb(ixbVar, (byte) 2), ixbVar.a), rwe.o(-1, 36));
                                        jw5Var.k();
                                    }
                                } else {
                                    j87 j87Var = new j87(ixbVar3.getContext(), cv1Var2.getCurrentAccount(), a77Var2, cv1Var2.e);
                                    FrameLayout frameLayout = new FrameLayout(ixbVar3.getContext());
                                    frameLayout.addView(j87Var, rwe.c(36.0f, -1));
                                    jw5 M = J22.M();
                                    a8 a8Var = new a8(0, ixbVar3.a, ixbVar3.getContext(), true, false);
                                    a8Var.setItemHeight(44);
                                    z6 = z3;
                                    a8Var.j(xd6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                                    a77Var3 = a77Var2;
                                    a8Var.getTextView().setPadding(xd6.a0 ? 0 : hl.M(40.0f), 0, xd6.a0 ? hl.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(ixbVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(ixbVar3.getContext());
                                    vsb.h(xrb.G8, trbVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    ra9 a = j87Var.a();
                                    frameLayout2.addView(a8Var);
                                    linearLayout.addView(frameLayout2);
                                    linearLayout.addView(new j8(ixbVar3.getContext(), trbVar), rwe.o(-1, 8));
                                    frameLayout2.setOnClickListener(new pl8(J22, (byte) 1));
                                    cv1Var = cv1Var2;
                                    arrayList2 = arrayList522;
                                    arrayList = arrayList422;
                                    exb exbVar = new exb(ixbVar3, j87Var, cv1Var, a, linearLayout, J22, M);
                                    jw5Var = J22;
                                    ixbVar = ixbVar3;
                                    j87Var.setOnClickListener(exbVar);
                                    linearLayout.addView(a, rwe.o(-1, -2));
                                    M.q(linearLayout);
                                    jw5Var.q(frameLayout);
                                    jw5Var.k();
                                    il1Var = il1Var222;
                                    ll0Var = ll0Var222;
                                }
                                size = arrayList322.size();
                                for (i3 = 0; i3 < size; i3++) {
                                    jw5Var.b(((Integer) arrayList322.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new o69((Object) ixbVar, (Object) il1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 27), false);
                                }
                                jw5Var.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                                jw5Var.T(ll0Var, cyd.k(trbVar), false);
                                jw5Var.b0();
                                ViewGroup viewGroup322 = jw5Var.F;
                                ixbVar.T = viewGroup322;
                                viewGroup322.setPivotX(0.0f);
                                ixbVar.T.setPivotY(0.0f);
                                ViewGroup viewGroup422 = fxbVar4;
                                viewGroup422.addView(ixbVar.T, rwe.e(-2, -2, 51));
                                viewGroup = ixbVar.T;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new dxb(ixbVar, (byte) 0));
                                    ixbVar.T.setOnTouchListener(new a7(ixbVar, (byte) 17));
                                }
                                if (z6) {
                                    ixbVar2 = ixbVar;
                                    z7 = true;
                                } else {
                                    cv1 cv1Var3 = cv1Var;
                                    w79 w79Var = new w79((cv1Var.getUserConfig().e() > cv1Var.a() ? 1 : (cv1Var.getUserConfig().e() == cv1Var.a() ? 0 : -1)) == 0 ? 3 : 0, cv1Var.getCurrentAccount(), ixbVar.a, ixbVar.getContext(), cv1Var3);
                                    w79Var.a = true;
                                    w79Var.setPadding(hl.M(4.0f) + (xd6.a0 ? 0 : 24), hl.M(4.0f), hl.M(4.0f) + (xd6.a0 ? 24 : 0), hl.M(22.0f));
                                    ixbVar2 = ixbVar;
                                    a77 a77Var6 = a77Var3;
                                    w79Var.setDelegate(new a3d(ixbVar2, cv1Var3, a77Var6, w79Var, false, (byte) 16));
                                    ixbVar2.Q = w79Var;
                                    viewGroup422.addView(w79Var, rwe.e(-2, (int) ((w79Var.getTopOffset() / hl.p) + 52.0f + 22.0f), 51));
                                    z7 = true;
                                    w79Var.m(a77Var6, cv1Var3.s8, true);
                                    ixbVar2.Q.setTransitionProgress(1.0f);
                                }
                                ixbVar2.e();
                                ixbVar2.d0 = new vt1(this, (byte) 5);
                                ixbVar2.show();
                                return z7;
                            }
                        }
                        z5 = false;
                        TLRPC.User user3222 = cv1Var2.f;
                        if (user3222 == null) {
                        }
                        jw5 J222 = jw5.J(fxbVar3, cv1Var2.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList322.size();
                        while (i3 < size) {
                        }
                        jw5Var.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                        jw5Var.T(ll0Var, cyd.k(trbVar), false);
                        jw5Var.b0();
                        ViewGroup viewGroup3222 = jw5Var.F;
                        ixbVar.T = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        ixbVar.T.setPivotY(0.0f);
                        ViewGroup viewGroup4222 = fxbVar4;
                        viewGroup4222.addView(ixbVar.T, rwe.e(-2, -2, 51));
                        viewGroup = ixbVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        ixbVar2.e();
                        ixbVar2.d0 = new vt1(this, (byte) 5);
                        ixbVar2.show();
                        return z7;
                    }
                }
                fxbVar3 = fxbVar2;
                i2 = 51;
                I.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                ol0 k222 = cyd.k(trbVar);
                ll0 ll0Var2222 = ixbVar3.G;
                I.T(ll0Var2222, k222, r10);
                I.b0();
                ViewGroup viewGroup2222 = I.F;
                ixbVar3.R = viewGroup2222;
                viewGroup2222.setPivotX(0.0f);
                ixbVar3.R.setPivotY(0.0f);
                fxbVar6.addView(ixbVar3.R, rwe.e(-2, -2, i2));
                ArrayList arrayList3222 = new ArrayList();
                ArrayList arrayList4222 = new ArrayList();
                ArrayList arrayList5222 = new ArrayList();
                cv1Var2.H6(a77Var, arrayList3222, arrayList4222, arrayList5222);
                il1 il1Var2222 = new il1(cv1Var2, (byte) 10);
                a77Var2 = ixbVar3.H;
                ArrayList arrayList6222 = cv1Var2.getMediaDataController().n;
                if (cv1Var2.x()) {
                }
                if (a77Var2.k3()) {
                }
                if (!z2) {
                }
                if (cv1Var2.e != null) {
                    long j22 = cv1Var2.e.linked_monoforum_id;
                    a77Var2.Z0();
                }
                if (!z2) {
                    user2 = cv1Var2.f;
                    if (!user2.bot) {
                        z5 = true;
                        TLRPC.User user32222 = cv1Var2.f;
                        if (user32222 == null) {
                        }
                        jw5 J2222 = jw5.J(fxbVar3, cv1Var2.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList3222.size();
                        while (i3 < size) {
                        }
                        jw5Var.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                        jw5Var.T(ll0Var, cyd.k(trbVar), false);
                        jw5Var.b0();
                        ViewGroup viewGroup32222 = jw5Var.F;
                        ixbVar.T = viewGroup32222;
                        viewGroup32222.setPivotX(0.0f);
                        ixbVar.T.setPivotY(0.0f);
                        ViewGroup viewGroup42222 = fxbVar4;
                        viewGroup42222.addView(ixbVar.T, rwe.e(-2, -2, 51));
                        viewGroup = ixbVar.T;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        ixbVar2.e();
                        ixbVar2.d0 = new vt1(this, (byte) 5);
                        ixbVar2.show();
                        return z7;
                    }
                }
                z5 = false;
                TLRPC.User user322222 = cv1Var2.f;
                if (user322222 == null) {
                }
                jw5 J22222 = jw5.J(fxbVar3, cv1Var2.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList3222.size();
                while (i3 < size) {
                }
                jw5Var.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                jw5Var.T(ll0Var, cyd.k(trbVar), false);
                jw5Var.b0();
                ViewGroup viewGroup322222 = jw5Var.F;
                ixbVar.T = viewGroup322222;
                viewGroup322222.setPivotX(0.0f);
                ixbVar.T.setPivotY(0.0f);
                ViewGroup viewGroup422222 = fxbVar4;
                viewGroup422222.addView(ixbVar.T, rwe.e(-2, -2, 51));
                viewGroup = ixbVar.T;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                ixbVar2.e();
                ixbVar2.d0 = new vt1(this, (byte) 5);
                ixbVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // zb2
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
        if (fc2Var == null || document == null) {
            return;
        }
        cv1 cv1Var = this.a;
        if (cv1Var.getParentLayout() == null || !W1(fc2Var)) {
            return;
        }
        boolean J3 = a77.J3(document);
        fc2Var.setScrimBlockBounds(rectF);
        jw5 K = jw5.K(cv1Var, fc2Var);
        K.b(R.drawable.msg_download, xd6.M0(J3 ? 2131745631 : 2131745651, null), new qn1(this, fc2Var, document, (byte) 6), false);
        K.p = new xt1(fc2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // zb2
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
        zm5 zm5Var;
        int i;
        int i2;
        zm5 zm5Var2;
        cv1 cv1Var = this.a;
        if (cv1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        zm5Var = ((e) cv1Var).parentLayout;
        if (zm5Var != null) {
            zm5Var2 = ((e) cv1Var).parentLayout;
            if (((ActionBarLayout) zm5Var2).w()) {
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
            if (gd2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) cv1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) cv1Var).currentAccount;
                jb4 jb4Var = new jb4(j, j2, 0, "open_channel", null, "channel_rec", null, gb4.g(i2), Utilities.b.nextLong());
                String i3 = gb4.i(i);
                if (i3 != null) {
                    gb4.e.postRunnable(new za4(i3, jb4Var, b));
                }
            }
            cv1Var.presentFragment(new cv1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, cv1Var.getResourceProvider(), cv1Var.getParentActivity());
        vsb.h(xrb.G8, cv1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        a8 a8Var = new a8(cv1Var.getParentActivity(), false, false);
        a8Var.j(xd6.M0(2131747530, null), R.drawable.msg_channel, null);
        a8Var.setMinimumWidth(lq7.p2);
        a8Var.setOnClickListener(new t81(this, (byte) 9));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(cv1Var.getParentActivity(), false, false);
        a8Var2.j(xd6.M0(2131746381, null), R.drawable.msg_addbot, null);
        a8Var2.setMinimumWidth(lq7.p2);
        a8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, fc2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        cv1 cv1Var2 = new cv1(bundle);
        cv1Var2.ia = true;
        cv1Var.presentFragmentAsPreviewWithMenu(cv1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        cv1Var.o5();
    }

    @Override // zb2
    public final void G(fc2 fc2Var) {
        a77 messageObject = fc2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.f6(true);
        cv1 cv1Var = this.a;
        cv1Var.getMessagesStorage().Z1(a77.B0(messageObject.k), messageObject.k);
        cv1Var.getMessagesController().j4.g(messageObject, true, false);
        f(fc2Var, true, false, true);
    }

    @Override // zb2
    public final boolean G0(fc2 fc2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean l3 = a77.l3(fc2Var.getMessageObject().k);
        cv1 cv1Var = this.a;
        if (l3) {
            TLRPC.Message message = fc2Var.getMessageObject().k;
            long n = ig3.n(message != null ? message.from_id : null);
            e31 b0 = e31.b0(cv1Var);
            i2 = ((e) cv1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, hl.T2(xd6.a0(null, null, 2131743732, ig3.k(i2, n)))).k(true);
            return false;
        }
        if (!fc2Var.getMessageObject().q()) {
            TLRPC.Message message2 = fc2Var.getMessageObject().k;
            long n2 = ig3.n(message2 != null ? message2.from_id : null);
            e31 b02 = e31.b0(cv1Var);
            i = ((e) cv1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, hl.T2(xd6.a0(null, null, 2131743733, ig3.k(i, n2)))).k(true);
            return false;
        }
        if (!cv1Var.getUserConfig().p()) {
            e31.b0(cv1Var).Q(R.raw.star_premium_2, 36, hl.O2(xd6.M0(2131743709, null), -1, 2, new vt1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = gd2.M(cv1Var.e, cv1Var.s8, true);
        final kba sendMessagesHelper = cv1Var.getSendMessagesHelper();
        final a77 messageObject = fc2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(a77.B0(messageObject.k)), Integer.valueOf(messageObject.e1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.e1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(a77.B0(messageObject.k));
        if (z) {
            tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() { // from class: uaa
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                kba kbaVar = kba.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final uh7 messagesStorage = kbaVar.getMessagesStorage();
                    a77 a77Var = messageObject;
                    final long B0 = a77.B0(a77Var.k);
                    final int e1 = a77Var.e1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    gp3 gp3Var = messagesStorage.a;
                    final long j = M;
                    gp3Var.c(new Runnable() { // from class: ah7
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
                            uh7 uh7Var = uh7.this;
                            long j2 = B0;
                            int i4 = e1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = uh7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            a77.Y5(uh7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = uh7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                a77.p5(TLdeserialize);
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
                                                    ed4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (uh7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (uh7Var.u0(5, j2)) {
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
                                if (uh7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = uh7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            ed4.g(e, true);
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
                                            a77.Y5(uh7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = uh7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        ed4.g(e, true);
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
                    kbaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                }
                hl.d3(new e74((Object) kbaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [mu1] */
    @Override // zb2
    public final void G1(fc2 fc2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = fc2Var.getCurrentUser();
        cv1 cv1Var = this.a;
        if (!hl.D1(cv1Var.getParentActivity()) || (chat = cv1Var.e) == null || currentUser == null || gd2.V(chat)) {
            return;
        }
        ef7 messagesController = cv1Var.getMessagesController();
        long j = cv1Var.e.id;
        long j2 = currentUser.id;
        ik6 ik6Var = (ik6) messagesController.q1.f(j);
        if (ik6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) ik6Var.f(j2);
        e(fc2Var, chatParticipant);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (ig3.n(r5) != r8.l6) goto L77;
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
    @Override // zb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(fc2 fc2Var, int i, float f, float f2, boolean z) {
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
        a77 a77Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        cv1 cv1Var = this.a;
        if (!b && !z) {
            aVar = ((e) cv1Var).actionBar;
            if ((aVar.y() || cv1Var.a8()) && !cv1Var.w9.y(fc2Var.getMessageObject())) {
                cv1Var.Qa(fc2Var, f, f2, !fc2Var.E2(f));
                return;
            }
            return;
        }
        if (jfc.B(cv1Var.f)) {
            a1(fc2Var);
            return;
        }
        a77 messageObject = fc2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.e4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    ls2.u(null, 2131744252, e31.b0(cv1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = ig3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.e1();
                storyItem.messageType = 3;
                pab.b(storyItem, cv1Var.f);
                cv1Var.getOrCreateStoryViewer().J(cv1Var.getParentActivity(), storyItem, hab.a(cv1Var.A0));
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
                long j2 = cv1Var.l6;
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
                                    j2 = ig3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = ig3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = ig3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? cv1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == cv1Var.l6 || M0 == null || gd2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == cv1Var.l6 && (!gd2.c0(cv1Var.e) || !z3)) || j == Long.MAX_VALUE) && (cv1Var.g4 != 3 || ((a77Var = messageObject.C) != null && a77Var.P1() == cv1Var.c()))) {
                                        int i2 = cv1Var.g4;
                                        if (i2 == 2 || i2 == 1) {
                                            cv1Var.p9.a0(i);
                                            cv1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            cv1Var.k8 = bArr;
                                        } else if (num != null) {
                                            cv1Var.j8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                cv1Var.g8 = true;
                                                cv1Var.i8 = messageReplyHeader5.quote_text;
                                                cv1Var.l8 = r9;
                                                cv1Var.f8 = true;
                                            }
                                        }
                                        u97 u97Var = new u97((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!cv1Var.D0.O) {
                                            u97Var.run();
                                            return;
                                        }
                                        cv1Var.G3 = false;
                                        cv1Var.Jb(false, true, false);
                                        cv1Var.md(cv1Var.getMediaDataController().e0(), cv1Var.getMediaDataController().f1, cv1Var.getMediaDataController().k0());
                                        hl.e3(u97Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.H1 != null) {
                                        m01 m01Var = cv1Var.tc;
                                        if (m01Var != null) {
                                            m01Var.a(false);
                                            cv1Var.tc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        final vt vtVar = new vt(this, messageObject, fc2Var);
                                        cv1Var.tc = vtVar;
                                        int e1 = messageObject.e1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (M02 = ef7.s1(launchActivity.P).M0(Long.valueOf(-j))) != null && gd2.c0(M02)) {
                                            vtVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: v26
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    vt vtVar2 = vtVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.C1;
                                                            vtVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.C1;
                                                            vtVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, e1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        vtVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = ef7.s1(launchActivity.P).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: v26
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        vt vtVar2 = vtVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.C1;
                                                                vtVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.C1;
                                                                vtVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, e1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) b00.g(1, arrayList) : null;
                                        if (eVar == null || ef7.s1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            hl.d3(new i26(launchActivity, bundle, bArr3, i, num2, str5, i3, j, vtVar, eVar));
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
                                e31.b0(cv1Var).Q(R.raw.error, 36, xd6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? gd2.T(M0) ? 2131746151 : 2131746152 : 2131746150 : (M0 == null && M0.megagroup) ? 2131745975 : !gd2.T(M0) ? 2131745976 : 2131745977, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                cv1Var.Xc(messageObject, true);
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
                    e31.b0(cv1Var).Q(R.raw.error, 36, xd6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? gd2.T(M0) ? 2131746151 : 2131746152 : 2131746150 : (M0 == null && M0.megagroup) ? 2131745975 : !gd2.T(M0) ? 2131745976 : 2131745977, null)).k(true);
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
                e31.b0(cv1Var).Q(R.raw.error, 36, xd6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? gd2.T(M0) ? 2131746151 : 2131746152 : 2131746150 : (M0 == null && M0.megagroup) ? 2131745975 : !gd2.T(M0) ? 2131745976 : 2131745977, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = cv1Var.l6;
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
            e31.b0(cv1Var).Q(R.raw.error, 36, xd6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? gd2.T(M0) ? 2131746151 : 2131746152 : 2131746150 : (M0 == null && M0.megagroup) ? 2131745975 : !gd2.T(M0) ? 2131745976 : 2131745977, null)).k(true);
        }
    }

    @Override // zb2
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        cv1 cv1Var = this.a;
        if (cv1Var.Z7()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) blb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (cv1Var.getParentActivity() != null) {
            if (cv1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                pr1 pr1Var = cv1Var.a0;
                a77 messageObject = fc2Var.getMessageObject();
                a77 messageObject2 = fc2Var.getMessageObject();
                eq1 eq1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                m01 m01Var = cv1Var.tc;
                if (m01Var != null) {
                    m01Var.a(true);
                    cv1Var.tc = null;
                }
                if (str == null || fc2Var.getMessageObject() == null) {
                    cv1Var.tc = null;
                } else {
                    eq1Var = new eq1(cv1Var, fc2Var.getMessageObject().e1(), str, fc2Var, (byte) 1);
                    cv1Var.tc = eq1Var;
                }
                pr1Var.v0(keyboardButtonProto, messageObject, messageObject2, eq1Var);
            }
        }
    }

    @Override // zb2
    public final void I1(fc2 fc2Var) {
        a77 messageObject = fc2Var.getMessageObject();
        cv1 cv1Var = this.a;
        cv1Var.v5 = messageObject;
        cv1Var.B7();
    }

    @Override // zb2
    public final void J0(fc2 fc2Var) {
        int i;
        int i2;
        br1 br1Var;
        a77 primaryMessageObject = fc2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            cv1 cv1Var = this.a;
            yq1 yq1Var = cv1Var.A0;
            if (yq1Var != null && (br1Var = cv1Var.C0) != null && br1Var.y < 0) {
                for (int childCount = yq1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = cv1Var.A0.getChildAt(childCount);
                    cv1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (!(childAt instanceof fc2)) {
                            if (childAt instanceof fl1) {
                                i2 = cv1Var.g7(childAt);
                                break;
                            }
                        } else {
                            if (((fc2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = cv1Var.g7(childAt);
                                break;
                            }
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            cv1Var.Yc(primaryMessageObject, false);
            ni5 ni5Var = cv1Var.P1;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            if (i < 0 || fc2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            cv1Var.C0.g1(i, i2);
        }
    }

    @Override // zb2
    public final nh8 J1() {
        return this.a.Va;
    }

    @Override // zb2
    public final boolean K() {
        SparseArray[] sparseArrayArr = this.a.o6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // zb2
    public final void K0(fc2 fc2Var, float f, float f2) {
        this.a.X5(fc2Var, true, false, f, f2, false, false, false);
    }

    @Override // zb2
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new tk2(str2, str, false), 0, spannableString.length(), 33);
        hl.g(spannableString);
        e31.b0(this.a).i(xd6.M0(2131751979, null)).j();
    }

    @Override // zb2
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
        vz1 vz1Var;
        cv1 cv1Var = this.a;
        if (!z && (vz1Var = cv1Var.c4) != null) {
            vz1Var.b(fc2Var.getMessageObject(), characterStyle instanceof hcc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof qp4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        cv1Var.l6(characterStyle, z, fc2Var.getMessageObject(), fc2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // zb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L1(long j) {
        TLRPC.ChatFull N0;
        cv1 cv1Var = this.a;
        TLRPC.Chat chat = cv1Var.e;
        if (chat != null && !gd2.V(chat)) {
            ef7 messagesController = cv1Var.getMessagesController();
            long j2 = cv1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            ik6 ik6Var = (ik6) messagesController.q1.f(j2);
            if (ik6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) ik6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // zb2
    public final boolean M() {
        cv1 cv1Var = this.a;
        return jfc.B(cv1Var.f) || jfc.D(cv1Var.f);
    }

    @Override // zb2
    public final String M0(fc2 fc2Var) {
        cv1 cv1Var;
        int i;
        if (fc2Var.getMessageObject() == null || (i = (cv1Var = this.a).pc) == 0 || i != fc2Var.getMessageObject().e1() || cv1Var.qc != 3) {
            return null;
        }
        return cv1Var.sc;
    }

    @Override // zb2
    public final void M1(fc2 fc2Var, x68 x68Var) {
        TLRPC.Message message;
        if (fc2Var == null) {
            x68Var.run();
            return;
        }
        a77 messageObject = fc2Var.getMessageObject();
        if (messageObject == null || ((messageObject.n4() && !messageObject.Y2()) || (message = messageObject.k) == null || message.rich_message == null)) {
            x68Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // zb2
    public final int N() {
        return this.a.g4;
    }

    @Override // zb2
    public final void N0(fc2 fc2Var) {
        float M;
        if (fc2Var.getMessageObject().y3()) {
            Q0();
            return;
        }
        cv1 cv1Var = this.a;
        if (cv1Var.A3 || cv1Var.A0 == null || cv1Var.getParentActivity() == null || cv1Var.fragmentView == null) {
            return;
        }
        if (cv1Var.J2 == null) {
            int indexOfChild = cv1Var.m1.indexOfChild(cv1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            ni5 w4 = cv1Var.w4(250.0f, 3, indexOfChild + 1, false);
            cv1Var.J2 = w4;
            w4.u(xd6.M0(2131749075, null));
        }
        a77 messageObject = fc2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = fc2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = hl.M(22.0f);
                M = (messageObject.O3() || !fc2Var.w9 || fc2Var.h9 == null) ? M2 : hl.M(20.0f) + M2;
            } else {
                M = (fc2Var.getMeasuredHeight() - Math.max(0, fc2Var.getBottom() - ((View) fc2Var.getParent()).getMeasuredHeight())) - hl.M(50.0f);
            }
            if (cv1Var.v7(fc2Var, M) > hl.M(80.0f)) {
                cv1Var.J2.x(cv1Var.u7(fc2Var, fc2Var.getForwardNameCenterX()), cv1Var.v7(fc2Var, M) - hl.M(4.0f), true);
            }
        }
    }

    @Override // zb2
    public final void N1(fc2 fc2Var) {
        a77 messageObject = fc2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.X5();
        messageObject.M1 = true;
        fc2Var.J1();
        fc2Var.requestLayout();
        this.a.D0.M(messageObject, false, false);
    }

    @Override // zb2
    public final void O(fc2 fc2Var) {
        a77 primaryMessageObject = fc2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.Yc(primaryMessageObject, false);
    }

    @Override // zb2
    public final int P(fc2 fc2Var) {
        ik8 ik8Var;
        cv1 cv1Var = this.a;
        if (!cv1Var.wd.f || (ik8Var = cv1Var.Cd) == null || ik8Var.n != fc2Var || ik8Var.a.getWidth() <= 0) {
            return 0;
        }
        return cv1Var.Cd.a.getHeight();
    }

    @Override // zb2
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        a77 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (fc2Var != null && pageBlock != null) {
            cv1 cv1Var = this.a;
            if (cv1Var.getParentActivity() != null && (messageObject = fc2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    sn9 sn9Var = (sn9) arrayList2.get(i);
                    if (sn9Var instanceof fo9) {
                        arrayList.add(((fo9) sn9Var).t0);
                    } else if (sn9Var instanceof ro9) {
                        arrayList.add(((ro9) sn9Var).t0);
                    } else if (sn9Var instanceof xn9) {
                        ArrayList arrayList3 = ((xn9) sn9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((mn9) obj).b);
                        }
                    } else if (sn9Var instanceof jo9) {
                        ArrayList arrayList4 = ((jo9) sn9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((mn9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, cv1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new tt1(cv1Var, arrayList), null, 0L, 0L, 0L, true, new st1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // zb2
    public final void Q(fc2 fc2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cv1 cv1Var = this.a;
        if (cv1Var.getParentActivity() != null) {
            if (cv1Var.wa == null) {
                x49 x49Var = new x49(cv1Var.getParentActivity());
                cv1Var.wa = x49Var;
                cv1Var.m1.addView(x49Var, rwe.e(-1, -1, 48));
            }
            x49 x49Var2 = cv1Var.wa;
            HashMap hashMap = x49Var2.a;
            ArrayList arrayList = x49Var2.c;
            arrayList.clear();
            int i = x49Var2.d;
            wec h = wec.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = qu6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && ef7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ef7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !ig3.B(j3)) {
                        if (ig3.D(dialog.id)) {
                            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !jfc.v(X1) && !jfc.z(X1) && !jfc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !gd2.r0(M0) && ((!M0.gigagroup || gd2.N(M0)) && (!gd2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = x49.b(fc2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && ig3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                w49 w49Var = new w49(x49Var2, fc2Var, arrayList5, new c39(x49Var2, b, (byte) 9));
                w49Var.setBounds(0, 0, x49Var2.getMeasuredWidth(), x49Var2.getMeasuredHeight());
                w49Var.setCallback(x49Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, w49Var);
            }
        }
    }

    @Override // zb2
    public final void Q0() {
        cv1 cv1Var = this.a;
        cv1Var.h6();
        UndoView undoView = cv1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, cv1Var.l6, null);
    }

    @Override // zb2
    public final boolean R1(a77 a77Var) {
        return !this.a.s.containsKey(a77Var);
    }

    @Override // zb2
    public final lv1 S() {
        return this.a.Jc;
    }

    @Override // zb2
    public final void T(a77 a77Var) {
        this.a.s.put(a77Var, Boolean.TRUE);
    }

    @Override // zb2
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        a77 messageObject;
        if (chat == null) {
            return;
        }
        cv1 cv1Var = this.a;
        aVar = ((e) cv1Var).actionBar;
        if (aVar.y() || cv1Var.a8()) {
            cv1Var.Qa(fc2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = fc2Var.getMessageObject()) == null || a77.B0(messageObject.k) == 1271266957) {
            j(fc2Var, chat, i, z);
        } else {
            cv1Var.Da(ig3.n(messageObject.k.from_id));
        }
    }

    @Override // zb2
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        fq1 fq1Var;
        int i;
        yg7 yg7Var;
        a77 messageObject = fc2Var.getMessageObject();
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
                        TLRPC.TL_message N5 = cv1.N5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            N5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            N5.attachPath = message.attachPath;
                        }
                        N5.media = tL_messageExtendedMedia.media;
                        N5.noforwards = true;
                        arrayList.add(new a77(messageObject.K1, N5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                cv1 cv1Var = this.a;
                r0.T1(null, cv1Var, cv1Var.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
                return;
            }
            return;
        }
        cv1 cv1Var2 = this.a;
        m01 m01Var = cv1Var2.tc;
        if (m01Var != null) {
            m01Var.a(true);
            cv1Var2.tc = null;
        }
        if (fc2Var.getMessageObject() == null) {
            cv1Var2.tc = null;
            fq1Var = null;
        } else {
            fq1Var = new fq1(cv1Var2, fc2Var.getMessageObject().e1(), fc2Var, b);
            cv1Var2.tc = fq1Var;
        }
        i = ((e) this.a).currentAccount;
        e1b v = e1b.v(i, false);
        Objects.requireNonNull(fq1Var);
        io1 io1Var = new io1(fq1Var, (byte) 8);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        trb F = e1b.F();
        if (messageObject == null || context == null) {
            yg7Var = null;
        } else {
            long B0 = a77.B0(messageObject.k);
            int e1 = messageObject.e1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = ef7.s1(v.a).j1(B0);
            tL_inputInvoiceMessage.msg_id = e1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = xw0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            yg7Var = new yg7((Object) v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new au0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) io1Var, (byte) 22)), (byte) 18);
        }
        if (yg7Var != null) {
            fq1Var.b = yg7Var;
            fq1Var.d();
        }
    }

    @Override // zb2
    public final void U0(fc2 fc2Var) {
        cv1 cv1Var = this.a;
        if (!cv1Var.getMessagesController().g5()) {
            id idVar = new id(3, null, cv1Var.getParentActivity());
            idVar.q(200L);
            cv1Var.getMessagesController().R0(new ft(this, idVar, fc2Var, (byte) 10));
        } else {
            if (fc2Var.getMessageObject() != null) {
                fc2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            fc2Var.K3();
        }
    }

    @Override // zb2
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        cv1 cv1Var = this.a;
        cv1Var.getSendMessagesHelper().m0(true, fc2Var.getMessageObject(), keyboardInlineButton, null, null, cv1Var);
    }

    @Override // zb2
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.n6(fc2Var, reactionCount, z, f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // zb2
    public final boolean V1(fc2 fc2Var, final TLRPC.User user) {
        char c;
        int i;
        yb0 b;
        int i2;
        tr1 tr1Var;
        sr1 sr1Var;
        final byte b2 = 0;
        if (!g()) {
            return false;
        }
        cv1 cv1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (cv1Var.e == null || ((tr1Var = cv1Var.d1) != null && tr1Var.getVisibility() == 0) || ((sr1Var = cv1Var.T) != null && sr1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = cv1Var.e;
        ?? r4 = (chat == null || !(cv1Var.s4 == 0 || cv1Var.x4) || (gd2.T(chat) && !cv1Var.e.megagroup)) ? 0 : 1;
        ec0[] ec0VarArr = new ec0[r2 + 2 + r4];
        ec0VarArr[0] = ec0.d;
        ec0VarArr[1] = ec0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            ec0VarArr[2] = ec0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            ec0VarArr[c] = ec0.r;
        }
        TLRPC.UserFull Y1 = cv1Var.getMessagesController().Y1(user.id);
        if (Y1 != null) {
            b = yb0.c(user, Y1, ec0VarArr);
            if (!zi4.h(b)) {
                i2 = ((e) cv1Var).classGuid;
                b = yb0.b(user, i2, ec0VarArr);
            }
        } else {
            i = ((e) cv1Var).classGuid;
            b = yb0.b(user, i, ec0VarArr);
        }
        if (zi4.h(b)) {
            zi4.t().J((ViewGroup) cv1Var.fragmentView, cv1Var.Da, b, new ie((Object) this, (Object) fc2Var, (Object) user, (byte) 15));
            return true;
        }
        jw5 K = jw5.K(cv1Var, fc2Var);
        K.b(R.drawable.msg_openprofile, xd6.M0(2131747505, null), new Runnable(this) { // from class: au1
            public final /* synthetic */ mu1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                mu1 mu1Var = this.b;
                switch (b5) {
                    case 0:
                        mu1Var.o(user2, false);
                        break;
                    case 1:
                        mu1Var.c(user2);
                        break;
                    default:
                        mu1Var.a.Ba(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, xd6.M0(2131745321, null), new qn1(this, fc2Var, user, (byte) 7), false);
        K.l(R.drawable.msg_mention, xd6.M0(2131748355, null), new Runnable(this) { // from class: au1
            public final /* synthetic */ mu1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                mu1 mu1Var = this.b;
                switch (b5) {
                    case 0:
                        mu1Var.o(user2, false);
                        break;
                    case 1:
                        mu1Var.c(user2);
                        break;
                    default:
                        mu1Var.a.Ba(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, xd6.M0(2131753743, null), new Runnable(this) { // from class: au1
            public final /* synthetic */ mu1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                mu1 mu1Var = this.b;
                switch (b5) {
                    case 0:
                        mu1Var.o(user2, false);
                        break;
                    case 1:
                        mu1Var.c(user2);
                        break;
                    default:
                        mu1Var.a.Ba(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -hl.M(48.0f));
        K.c0();
        return true;
    }

    @Override // zb2
    public final void W(fc2 fc2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        cv1 cv1Var = this.a;
        aVar = ((e) cv1Var).actionBar;
        boolean z = true;
        if (aVar.y() || cv1Var.a8()) {
            cv1Var.Qa(fc2Var, f, f2, true);
            return;
        }
        if (fc2Var != null && fc2Var.getMessageObject() != null && fc2Var.getMessageObject().q4()) {
            q1(fc2Var, 10);
            return;
        }
        if (!gd2.c0(cv1Var.e) && !cv1Var.i8()) {
            z = false;
        }
        o(user, z);
    }

    @Override // zb2
    public final boolean W1(fc2 fc2Var) {
        a77 messageObject = fc2Var == null ? null : fc2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        cv1 cv1Var = this.a;
        return (cv1Var.g4 == 1 || cv1Var.Y7() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // zb2
    public final void Y(int i) {
        int i2;
        SpannableStringBuilder T2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        cv1 cv1Var = this.a;
        try {
            if (i == 0) {
                cv1Var.s5();
                ns1 ns1Var = cv1Var.O3;
                if (ns1Var != null) {
                    ns1Var.l(0L, 84, null, new vt1(this, b3));
                    cv1Var.O3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = xd6.x(cv1Var.getMessagesController().I3, true);
                if (cv1Var.getMessagesController().I3 > 0) {
                    i3 = ((e) cv1Var).currentAccount;
                    T2 = hl.T2(xd6.G(s6c.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) cv1Var).currentAccount;
                    T2 = hl.T2(xd6.G(s6c.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                e31.b0(cv1Var).G(R.raw.transcribe, 6, T2).k(true);
                cv1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = xd6.x(cv1Var.getMessagesController().I3, true);
                e31 b0 = e31.b0(cv1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) hl.T2(xd6.G(cv1Var.getMessagesController().H3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? hl.O2(xd6.M0(2131743615, null), -1, 0, new vt1(this, b2), null) : cv1Var.getMessagesController().I3 <= 0 ? "" : hl.O2(xd6.a0(null, null, 2131743614, x2), -1, 0, new vt1(this, b), null));
                b0.getClass();
                d21 d21Var = new d21(b0.X(), b0.c);
                d21Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                d21Var.b.setText(append);
                d21Var.b.setSingleLine(false);
                d21Var.b.setMaxLines(6);
                b0.b(d21Var, 7000).k(true);
                yw0.E.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // zb2
    public final void Y0(fc2 fc2Var) {
        int i;
        ef2 ef2Var;
        v67 v67Var;
        int i2;
        cv1 cv1Var = this.a;
        x49 x49Var = cv1Var.wa;
        if (x49Var != null) {
            HashMap hashMap = x49Var.a;
            w49 w49Var = (w49) hashMap.get(x49.b(fc2Var));
            w21 w21Var = null;
            a77 a77Var = w49Var != null ? w49Var.F : null;
            w49 w49Var2 = (w49) cv1Var.wa.a.get(x49.b(fc2Var));
            long j = (w49Var2 == null || (i2 = w49Var2.S) == -1) ? 0L : w49Var2.x[i2].d;
            if (a77Var != null && j != 0) {
                Activity parentActivity = cv1Var.getParentActivity();
                i = ((e) cv1Var).currentAccount;
                if (!jj.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (a77Var.c1() == 0 || (v67Var = (v67) cv1Var.P6.f(a77Var.c1())) == null) ? null : v67Var.d;
                    if (arrayList == null) {
                        arrayList = se4.u(a77Var);
                    }
                    boolean z = j == wec.h(wec.t0).n;
                    long j2 = j;
                    ef2 ef2Var2 = new ef2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        ef2Var2.run();
                        ef2Var = null;
                    } else {
                        ef2Var = ef2Var2;
                    }
                    w21Var = e31.v(cv1Var.getParentActivity(), cv1Var, null, 1, j2, 1, cv1Var.getThemedColor(xrb.wj), cv1Var.getThemedColor(xrb.yj), 5000, false, ef2Var);
                    w21Var.k = true;
                    w21Var.k(w21Var.e instanceof h21);
                }
            }
            w49 w49Var3 = (w49) hashMap.get(x49.b(fc2Var));
            if (w49Var3 != null) {
                if (w21Var == null) {
                    w49Var3.S = -1;
                    w49Var3.d();
                    return;
                }
                a21 a21Var = w21Var.e;
                if (!(a21Var instanceof d21)) {
                    w49Var3.d();
                    return;
                }
                d21 d21Var = (d21) a21Var;
                w49Var3.X = d21Var;
                d21Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = w49Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(w49Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // zb2
    public final boolean Z() {
        return this.a.g4 == 0;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        cv1 cv1Var = this.a;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            CharSequence fieldText = pr1Var.getFieldText();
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
            String K = gd2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                cv1Var.a0.setFieldText(spannableStringBuilder);
                hl.e3(new vt1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // zb2
    public final CharacterStyle a0(fc2 fc2Var) {
        cv1 cv1Var;
        int i;
        if (fc2Var.getMessageObject() == null || (i = (cv1Var = this.a).pc) == 0 || i != fc2Var.getMessageObject().e1() || cv1Var.qc != 1) {
            return null;
        }
        return cv1Var.rc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (gd2.t0(r1) != false) goto L82;
     */
    @Override // zb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(fc2 fc2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        v67 v67Var;
        int i4;
        cv1 cv1Var = this.a;
        if (cv1Var.getParentActivity() == null) {
            return;
        }
        j5c j5cVar = cv1Var.g2;
        boolean z = true;
        if (j5cVar != null && cv1Var.s4 == 0 && (fc2Var.l6 || fc2Var.m6)) {
            j5cVar.k(fc2Var.getMessageObject().Y1(), true);
            return;
        }
        if (cv1Var.getMessagesController().x2()) {
            i4 = ((e) cv1Var).currentAccount;
            i5.b(i4);
            return;
        }
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            pr1Var.U();
        }
        a77 messageObject = fc2Var.getMessageObject();
        int i5 = cv1Var.g4;
        if (i5 == 2) {
            cv1Var.p9.a0(messageObject.e1());
            cv1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && cv1Var.d4 == 2) || !((!jfc.B(cv1Var.f) && !jfc.D(cv1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (jfc.B(cv1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                cv1Var.oa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (cv1Var.g4 == 7 && cv1Var.d4 == 2) {
                cv1Var.ta(messageObject);
                return;
            } else {
                cv1Var.ua(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.c1() == 0 || (v67Var = (v67) cv1Var.P6.f(messageObject.c1())) == null) ? null : v67Var.d;
        if (arrayList == null) {
            arrayList = se4.u(messageObject);
        }
        if (cv1Var.getMessagesController().k5()) {
            int i6 = messageObject.K1;
            if (!messageObject.q4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = a77.B0(message2);
                TLRPC.Chat M0 = ef7.s1(i6).M0(Long.valueOf(-B0));
                if (M0 == null || !M0.noforwards) {
                    if (B0 >= 0 || !gd2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = ig3.n(peer);
                            TLRPC.Chat M02 = ef7.s1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (gd2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    cv1Var.showDialog(new gu1(this, cv1Var.getParentActivity(), cv1Var, arrayList, gd2.T(cv1Var.e), z2, cv1Var.Da, z2, messageObject));
                    Activity parentActivity = cv1Var.getParentActivity();
                    i2 = ((e) cv1Var).classGuid;
                    hl.h3(parentActivity, i2);
                    cv1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        cv1Var.showDialog(new gu1(this, cv1Var.getParentActivity(), cv1Var, arrayList, gd2.T(cv1Var.e), z22, cv1Var.Da, z22, messageObject));
        Activity parentActivity2 = cv1Var.getParentActivity();
        i2 = ((e) cv1Var).classGuid;
        hl.h3(parentActivity2, i2);
        cv1Var.fragmentView.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zb2
    public final void a2(fc2 fc2Var, float f, float f2) {
        a77 messageObject = fc2Var.getMessageObject();
        int i = messageObject.D;
        cv1 cv1Var = this.a;
        if (i != 16) {
            cv1Var.X5(fc2Var, true, false, f, f2, messageObject.I3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = cv1Var.f;
            if (user != null) {
                boolean I4 = messageObject.I4();
                TLRPC.UserFull userFull = cv1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                yoc.m(user, I4, i2, cv1Var.getParentActivity(), cv1Var.getMessagesController().Y1(cv1Var.f.id), cv1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(cv1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(ig3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.e1();
        id idVar = new id(3, null, cv1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = cv1Var.getMessagesController().l4.F3.f();
        idVar.setOnCancelListener(new gt0(this, cv1Var.getConnectionsManager().sendRequest(getgroupcall, new in0((Object) this, (Object) idVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        idVar.q(600L);
    }

    @Override // zb2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        cv1 cv1Var = this.a;
        aVar = ((e) cv1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) cv1Var).actionBar;
        if (aVar2.y() || cv1Var.a8()) {
            return false;
        }
        z = ((e) cv1Var).inPreviewMode;
        return !z;
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        cv1 cv1Var = this.a;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            CharSequence fieldText = pr1Var.getFieldText();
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
            String p = jfc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(se4.p(jfc.k(user, false), " "));
                spannableString.setSpan(new hcc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            cv1Var.a0.setFieldText(spannableStringBuilder);
            hl.e3(new vt1(this, (byte) 7), 200L);
        }
    }

    @Override // zb2
    public final boolean c0() {
        boolean z;
        cv1 cv1Var = this.a;
        if (cv1Var.a8()) {
            return false;
        }
        z = ((e) cv1Var).inPreviewMode;
        return !z;
    }

    @Override // zb2
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
        a77 messageObject = fc2Var.getMessageObject();
        if (messageObject != null) {
            int a = yl8.a(messageObject);
            boolean a2 = uxd.a(a, 7);
            cv1 cv1Var = this.a;
            if (a2) {
                e31.b0(cv1Var).Q(R.raw.e_hand_2, 36, yl8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                cv1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                fc2Var.c0(true);
                return;
            }
            if (cv1Var.getParentActivity() != null) {
                if (cv1Var.C2 == null) {
                    int indexOfChild = cv1Var.m1.indexOfChild(cv1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ni5 w4 = cv1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    cv1Var.C2 = w4;
                    w4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<ec2> pollButtons = fc2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        ec2 ec2Var = pollButtons.get(i4);
                        float y = ((fc2Var.getY() + ec2Var.b) - hl.M(4.0f)) - cv1Var.R9;
                        cv1Var.F2 = hl.M(13.3f) + ec2Var.a;
                        int A = b00.A(6.0f, ec2Var.b, i3);
                        cv1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = cv1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        cv1Var.A0.z0(0, (int) f, null);
                        cv1Var.E2 = fc2Var;
                        return;
                    }
                }
                cv1Var.pc(fc2Var, i, i2, i3);
            }
        }
    }

    @Override // zb2
    public final void d() {
        this.a.m1.getClass();
    }

    @Override // zb2
    public final void d0(a77 a77Var) {
        if (a77.K4(a77Var.k)) {
            this.a.Db(a77Var, true);
        }
    }

    @Override // zb2
    public final void d2() {
        this.a.O7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(fc2 fc2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        trb trbVar;
        TLRPC.User currentUser = fc2Var.getCurrentUser();
        cv1 cv1Var = this.a;
        cv1Var.getUserConfig().f();
        if (!hl.D1(cv1Var.getParentActivity()) || (chat = cv1Var.e) == null || currentUser == null || gd2.V(chat)) {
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
                z = channelParticipant.promoted_by == cv1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == cv1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = cv1Var.getParentActivity();
                i = ((e) cv1Var).currentAccount;
                long j = -cv1Var.e.id;
                trbVar = ((e) cv1Var).resourceProvider;
                pnb.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, trbVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (gd2.T(cv1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    cv1Var.getMessagesController();
                    tL_channels_getParticipant.channel = ef7.i1(cv1Var.e);
                    tL_channels_getParticipant.participant = cv1Var.getMessagesController().j1(currentUser.id);
                    cv1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new ic(b), new af2((Object) this, (Object) fc2Var, (byte) 7));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == cv1Var.getUserConfig().e();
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
        Activity parentActivity2 = cv1Var.getParentActivity();
        i = ((e) cv1Var).currentAccount;
        long j2 = -cv1Var.e.id;
        trbVar = ((e) cv1Var).resourceProvider;
        pnb.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, trbVar);
    }

    @Override // zb2
    public final void e2(fc2 fc2Var) {
        cv1 cv1Var = this.a;
        cv1Var.Wa.k(fc2Var, cv1Var, true);
        cv1Var.A0.L0(false);
    }

    public final void f(fc2 fc2Var, boolean z, boolean z2, boolean z3) {
        a77 primaryMessageObject;
        int i;
        int i2;
        br1 br1Var;
        if (fc2Var == null || (primaryMessageObject = fc2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        cv1 cv1Var = this.a;
        yq1 yq1Var = cv1Var.A0;
        if (yq1Var != null && (br1Var = cv1Var.C0) != null && br1Var.y < 0) {
            for (int childCount = yq1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = cv1Var.A0.getChildAt(childCount);
                cv1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (!(childAt instanceof fc2)) {
                        if (childAt instanceof fl1) {
                            i2 = cv1Var.g7(childAt);
                            break;
                        }
                    } else {
                        if (((fc2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = cv1Var.g7(childAt);
                            break;
                        }
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && fc2Var.getCurrentMessagesGroup() == null) {
            br1 br1Var2 = cv1Var.C0;
            if (z3) {
                cv1Var.A0.getClass();
                br1Var2.h1(RecyclerView.S(fc2Var), fc2Var.getTop() - ((int) cv1Var.R9), false);
            } else {
                br1Var2.g1(i, i2);
            }
        }
        cv1Var.c1 = z2;
        cv1Var.Yc(primaryMessageObject, false);
        cv1Var.c1 = false;
    }

    @Override // zb2
    public final void f1(fc2 fc2Var, float f, float f2) {
        w49 w49Var;
        x49 x49Var = this.a.wa;
        if (x49Var == null || (w49Var = (w49) x49Var.a.get(x49.b(fc2Var))) == null) {
            return;
        }
        t49[] t49VarArr = w49Var.x;
        RectF rectF = w49Var.r;
        if (w49Var.N) {
            float f3 = (f - rectF.left) + w49Var.V;
            float f4 = (f2 - rectF.top) + w49Var.W;
            int b = (((float) (-hl.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : xxe.b((int) Math.floor((f3 - (hl.M(9.0f) - (hl.M(11.0f) / 2.0f))) / hl.M(53.0f)), 0, t49VarArr.length - 1);
            if (w49Var.S != b) {
                w49Var.a.performHapticFeedback(3, 1);
                w49Var.S = b;
                int i = 0;
                while (i < t49VarArr.length) {
                    t49 t49Var = t49VarArr[i];
                    boolean z = b == i;
                    if (t49Var.p != z) {
                        ValueAnimator valueAnimator = t49Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        t49Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(t49Var.o, z ? 1.0f : 0.0f);
                        t49Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        t49Var.n.addUpdateListener(t49Var);
                        t49Var.n.setInterpolator(v49.a);
                        t49Var.n.start();
                    }
                    t49 t49Var2 = t49VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (t49Var2.m != z2) {
                        ValueAnimator valueAnimator2 = t49Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        t49Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(t49Var2.l, z2 ? 1.0f : 0.0f);
                        t49Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        t49Var2.k.addUpdateListener(t49Var2);
                        t49Var2.k.setInterpolator(v49.a);
                        t49Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    public final boolean g() {
        cv1 cv1Var = this.a;
        if (jfc.D(cv1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = cv1Var.e;
        if (chat != null) {
            return !gd2.T(chat) || cv1Var.e.megagroup;
        }
        return false;
    }

    @Override // zb2
    public final void g0(String str) {
        cv1 cv1Var = this.a;
        tr1 tr1Var = cv1Var.d1;
        if (tr1Var == null || tr1Var.getVisibility() != 0) {
            sr1 sr1Var = cv1Var.T;
            if ((sr1Var == null || sr1Var.getVisibility() != 0) && cv1Var.a0 != null && str != null && str.length() > 0) {
                cv1Var.a0.setFieldText("@" + str + " ");
                cv1Var.a0.o1();
            }
        }
    }

    @Override // zb2
    public final boolean h() {
        return false;
    }

    @Override // zb2
    public final void h0(fc2 fc2Var, int i) {
        boolean z = fc2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        cv1 cv1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) fc2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (cv1Var.l6 != j) {
                cv1Var.presentFragment(cv1.fa(j));
            } else {
                cv1Var.p1.e(false, false);
            }
        }
        if (fc2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            cv1Var.presentFragment(ProfileActivity.P2(((TLRPC.TL_messageMediaGiveawayResults) fc2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // zb2
    public final void h1(fc2 fc2Var) {
        ik8 ik8Var = this.a.Cd;
        if (ik8Var == null || ik8Var.n != fc2Var) {
            return;
        }
        ik8Var.x.getClass();
    }

    @Override // zb2
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
        f(fc2Var, z, true, z2);
    }

    @Override // zb2
    public final void i() {
        org.telegram.messenger.a.t();
        boolean z = g11.a;
        org.telegram.messenger.a.q();
        n01.u(this.a.getParentActivity(), g11.g);
    }

    @Override // zb2
    public final boolean i1() {
        cv1 cv1Var = this.a;
        return cv1Var.m1.getMeasuredWidth() > cv1Var.m1.getMeasuredHeight();
    }

    @Override // zb2
    public final boolean i2(int i) {
        boolean z;
        zm5 zm5Var;
        zm5 zm5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        cv1 cv1Var = this.a;
        z = ((e) cv1Var).inPreviewMode;
        if (!z || !cv1Var.ia) {
            return !b();
        }
        zm5Var = ((e) cv1Var).parentLayout;
        if (zm5Var != null) {
            zm5Var2 = ((e) cv1Var).parentLayout;
            ((ActionBarLayout) zm5Var2).p();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(fc2 fc2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        fq1 fq1Var;
        fq1 fq1Var2;
        jb4 jb4Var;
        cv1 cv1Var = this.a;
        TLRPC.Chat chat2 = cv1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                sq1 sq1Var = cv1Var.p1;
                if (sq1Var != null && i == 0) {
                    sq1Var.e(false, false);
                    return;
                } else {
                    if (fc2Var.getMessageObject() != null) {
                        cv1Var.I(i, fc2Var.getMessageObject().e1(), 0, 0, true, false);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !cv1Var.i8()) {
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
        vz1 vz1Var = cv1Var.c4;
        if (vz1Var != null) {
            a77 messageObject = fc2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.e1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = vz1Var.r.getCurrentAccount();
                    String str = vz1Var.y;
                    long B0 = a77.B0(messageObject.k);
                    int e1 = messageObject.e1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = gb4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        jb4Var = null;
                    } else {
                        jb4Var = new jb4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        jb4Var.k = B0;
                        jb4Var.l = e1;
                    }
                    if (jb4Var != null) {
                        vz6 vz6Var = gb4.g;
                        zd zdVar = new zd(currentAccount, (Object) jb4Var, (byte) 24);
                        vz6Var.b = bundle;
                        vz6Var.c = zdVar;
                    }
                }
            }
        }
        if (z) {
            m01 m01Var = cv1Var.tc;
            if (m01Var != null) {
                m01Var.a(true);
                cv1Var.tc = null;
            }
            if (fc2Var != null && fc2Var.getMessageObject() != null) {
                fq1Var2 = new fq1(cv1Var, fc2Var.getMessageObject().e1(), fc2Var, (byte) 0);
                cv1Var.tc = fq1Var2;
                if (cv1Var.getMessagesController().C(bundle, cv1Var, fc2Var.getMessageObject(), fq1Var2)) {
                    return;
                }
                cv1 cv1Var2 = new cv1(bundle);
                if (fq1Var2 == null || i2 == 0) {
                    cv1Var.presentFragment(cv1Var2);
                    return;
                }
                fq1 fq1Var3 = fq1Var2;
                hl.e3(new u97((Object) this, (Object) fq1Var3, (Object) chat, i2, (Object) cv1Var2, (byte) 9), 5000L);
                fq1Var3.d();
                return;
            }
            fq1Var = null;
            cv1Var.tc = null;
        } else {
            fq1Var = null;
        }
        fq1Var2 = fq1Var;
        if (cv1Var.getMessagesController().C(bundle, cv1Var, fc2Var.getMessageObject(), fq1Var2)) {
        }
    }

    @Override // zb2
    public final void j0(fc2 fc2Var) {
        a77 messageObject = fc2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = xd6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = xd6.M0(2131746313, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        a77.d(spannableStringBuilder, false);
        v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
        cv1 cv1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((s67) arrayList.get(i)).l & 1) != 0) {
                    a77 a77Var = (a77) currentMessagesGroup.d.get(i);
                    if (a77Var != messageObject) {
                        int childCount = cv1Var.A0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = cv1Var.A0.getChildAt(i2);
                            if (childAt instanceof fc2) {
                                fc2 fc2Var2 = (fc2) childAt;
                                if (a77Var.T(fc2Var2.getMessageObject())) {
                                    fc2Var = fc2Var2;
                                }
                            }
                        }
                        messageObject = a77Var;
                    }
                } else {
                    i++;
                }
            }
        }
        cv1Var.kc(messageObject, spannableStringBuilder, 1);
        fc2Var.J3(1, false, true);
    }

    @Override // zb2
    public final boolean j1(a77 a77Var) {
        lt1 lt1Var;
        cv1 cv1Var = this.a;
        if (cv1Var.Ab != 0 && a77Var.e1() == cv1Var.Ab && a77.B0(a77Var.k) == cv1Var.l6 && cv1Var.g4 == 0) {
            return true;
        }
        return (a77.B0(a77Var.k) == 1271266957 || ((lt1Var = cv1Var.D0) != null && lt1Var.O)) && cv1Var.g4 != 7;
    }

    @Override // zb2
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        b2a b2aVar;
        ni5 ni5Var;
        vz1 vz1Var;
        boolean z;
        long j2;
        vz1 vz1Var2;
        if (a77Var.R4() || a77Var.f4()) {
            c2a c2aVar = this.a.ya;
            if (c2aVar == null || c2aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!a77Var.O3()) {
                            e31.b0(this.a).w(R.drawable.tooltip_sound, xd6.M0(2131743157, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new c2a(this.a.getParentActivity());
                c2a c2aVar2 = this.a.ya;
                hm1 Db = !a77Var.O3() ? this.a.Db(a77Var, true) : null;
                ef2 Cb = !a77Var.O3() ? this.a.Cb(a77Var) : null;
                Activity activity = c2aVar2.a;
                a2a a2aVar = c2aVar2.c;
                c2aVar2.Y = Db;
                c2aVar2.Z = Cb;
                b2a b2aVar2 = c2aVar2.O;
                if (b2aVar2 != null) {
                    a2aVar.removeView(b2aVar2);
                    c2aVar2.O = null;
                }
                c2aVar2.P = fc2Var;
                a77 messageObject = fc2Var.getMessageObject();
                c2aVar2.N = messageObject;
                c2aVar2.T = messageObject != null && messageObject.g4();
                fc2 fc2Var2 = c2aVar2.P;
                c2aVar2.M = fc2Var2 != null ? fc2Var2.getResourcesProvider() : null;
                if (c2aVar2.P != null) {
                    c2aVar2.U = 0.0f;
                    c2aVar2.V = fc2Var.n;
                    if (fc2Var.getParent() instanceof View) {
                        View view = (View) fc2Var.getParent();
                        c2aVar2.U = view.getY() + c2aVar2.U;
                        c2aVar2.V = view.getY() + c2aVar2.V;
                    }
                    int width = c2aVar2.P.getWidth();
                    int height = c2aVar2.P.getHeight();
                    if (c2aVar2.T) {
                        height = Math.min(hl.M(360.0f), Math.min(width, hl.q.y));
                    }
                    c2aVar2.L = height - c2aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / hl.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = a2aVar;
                    b2a b2aVar3 = new b2a(c2aVar2, c2aVar2.getContext(), wec.t0, c2aVar2.P.getResourcesProvider(), width, i2);
                    c2aVar2.O = b2aVar3;
                    c2aVar2.P.u0(b2aVar3);
                    c2aVar2.O.t0(c2aVar2.P);
                    c2aVar2.O.setDelegate(new jnf((byte) 25));
                    b2a b2aVar4 = c2aVar2.O;
                    a77 a77Var2 = c2aVar2.N;
                    v67 currentMessagesGroup = c2aVar2.P.getCurrentMessagesGroup();
                    fc2 fc2Var3 = c2aVar2.P;
                    b2aVar4.z3(a77Var2, currentMessagesGroup, fc2Var3.G, fc2Var3.F, false, false);
                    if (!c2aVar2.T) {
                        o40 o40Var = new o40();
                        c2aVar2.W = o40Var;
                        b2a b2aVar5 = c2aVar2.O;
                        o40Var.i = b2aVar5;
                        b2aVar5.Jc = o40Var;
                        if (b2aVar5.getSeekBarWaveform() != null) {
                            p2a seekBarWaveform = c2aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = c2aVar2.s;
                            fc2 fc2Var4 = seekBarWaveform.n;
                            if (fc2Var4 != null) {
                                fc2Var4.invalidate();
                            }
                        }
                    }
                    c2aVar2.I = false;
                    viewGroup.addView(c2aVar2.O, new FrameLayout.LayoutParams(c2aVar2.P.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = a2aVar;
                    i = 360;
                }
                TextureView textureView = c2aVar2.Q;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    c2aVar2.Q = null;
                }
                if (c2aVar2.T) {
                    c2aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    c2aVar2.Q = textureView2;
                    viewGroup.addView(textureView2, 0, rwe.c(i, i));
                }
                jjc jjcVar = MediaController.z().j0;
                if (jjcVar != null) {
                    jjcVar.f0();
                }
                jjc jjcVar2 = c2aVar2.x;
                if (jjcVar2 != null) {
                    jjcVar2.f0();
                    c2aVar2.x.l0();
                    c2aVar2.x = null;
                }
                fc2 fc2Var5 = c2aVar2.P;
                if (fc2Var5 != null && fc2Var5.getMessageObject() != null) {
                    zc4.H(c2aVar2.P.getMessageObject().K1);
                    File J = zc4.J(c2aVar2.P.getMessageObject().F0());
                    if (J != null && !J.exists()) {
                        J = new File(J.getPath() + ".enc");
                    }
                    if (J == null || !J.exists()) {
                        zc4.H(c2aVar2.P.getMessageObject().K1);
                        J = zc4.N(c2aVar2.P.getMessageObject().k, false, true);
                        if (J != null && !J.exists()) {
                            J = new File(J.getPath() + ".enc");
                        }
                    }
                    if ((J == null || !J.exists()) && c2aVar2.P.getMessageObject().k.attachPath != null) {
                        J = new File(c2aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (J != null && J.exists()) {
                        jjc jjcVar3 = new jjc();
                        c2aVar2.x = jjcVar3;
                        jjcVar3.K = new es8(c2aVar2, (byte) 13);
                        if (c2aVar2.W != null) {
                            jjcVar3.L = new eb9((Object) c2aVar2, (byte) 8);
                        }
                        if (c2aVar2.T) {
                            jjcVar3.z0(c2aVar2.Q);
                        }
                        c2aVar2.x.i0(Uri.fromFile(J), "other");
                        c2aVar2.x.g0();
                        qt3 qt3Var = c2aVar2.F;
                        if (qt3Var != null) {
                            qt3Var.s = c2aVar2.x;
                            qt3Var.a();
                        }
                    }
                    cv1 cv1Var = this.a;
                    cv1Var.showDialog(cv1Var.ya);
                    return false;
                }
                ni5 ni5Var2 = c2aVar2.y;
                if (ni5Var2 != null) {
                    viewGroup.removeView(ni5Var2);
                    c2aVar2.y = null;
                }
                a77 a77Var3 = c2aVar2.N;
                boolean z2 = a77Var3 != null && a77Var3.O3();
                a77 a77Var4 = c2aVar2.N;
                if (a77Var4 != null && a77.B0(a77Var4.k) != wec.h(c2aVar2.N.K1).e()) {
                    ni5 ni5Var3 = new ni5(activity, 3);
                    c2aVar2.y = ni5Var3;
                    ni5Var3.q(true);
                    if (z2) {
                        long B0 = a77.B0(c2aVar2.N.k);
                        a77 a77Var5 = c2aVar2.N;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User X1 = ef7.s1(a77Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = jfc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = ef7.s1(a77Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        c2aVar2.y.u(hl.T2(xd6.a0(null, null, c2aVar2.T ? 2131743237 : 2131743158, str)));
                    } else {
                        c2aVar2.y.u(hl.T2(xd6.M0(c2aVar2.T ? 2131743238 : 2131743159, null)));
                    }
                    c2aVar2.y.r(12.0f);
                    c2aVar2.y.setPadding(hl.M((z2 || c2aVar2.P.G) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = c2aVar2.T;
                    ni5 ni5Var4 = c2aVar2.y;
                    if (z3) {
                        ni5Var4.p(0.5f, 0.0f);
                        ni5Var = c2aVar2.y;
                        ni5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ni5Var4.p(0.0f, hl.M(34.0f));
                        ni5Var = c2aVar2.y;
                        ni5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ni5Var.v(14.0f);
                    ni5 ni5Var5 = c2aVar2.y;
                    ni5Var5.h = ni5.a(ni5Var5.getText(), c2aVar2.y.getTextPaint());
                    boolean z4 = c2aVar2.T;
                    ni5 ni5Var6 = c2aVar2.y;
                    fc2 fc2Var6 = c2aVar2.P;
                    if (z4) {
                        viewGroup.addView(ni5Var6, rwe.d((int) ((fc2Var6.getWidth() / hl.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((c2aVar2.P.getHeight() + c2aVar2.L) / hl.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(ni5Var6, rwe.d((int) ((fc2Var6.getWidth() / hl.p) * 0.6f), 150.0f, 17, ((((c2aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + c2aVar2.P.getBoundsLeft()) / hl.p) + 1.0f, ((-75.0f) - ((c2aVar2.P.getHeight() / hl.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    c2aVar2.y.w();
                }
                TextView textView = c2aVar2.E;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    c2aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                c2aVar2.E = textView2;
                textView2.setTextColor(-1);
                c2aVar2.E.setTypeface(hl.o());
                boolean o = xrb.I.o();
                TextView textView3 = c2aVar2.E;
                if (o) {
                    textView3.setBackground(xrb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(xrb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                c2aVar2.E.setPadding(hl.M(12.0f), hl.M(6.0f), hl.M(12.0f), hl.M(6.0f));
                c3f.a(c2aVar2.E);
                c2aVar2.E.setText(xd6.M0(z2 ? 2131743163 : 2131743160, null));
                c2aVar2.E.setOnClickListener(new y1a(c2aVar2, (byte) 1));
                viewGroup.addView(c2aVar2.E, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (b2aVar = c2aVar2.O) != null && b2aVar.getMessageObject() != null && c2aVar2.O.getMessageObject().k != null) {
                    c2aVar2.O.getMessageObject().k.media_unread = false;
                    c2aVar2.O.invalidate();
                }
                cv1 cv1Var2 = this.a;
                cv1Var2.showDialog(cv1Var2.ya);
                return false;
            }
        } else {
            if (a77.Q4(a77Var.k) || a77Var.g4()) {
                boolean V = MediaController.z().V(a77Var);
                MediaController.z().u0(V ? this.a.i6(a77Var, false) : null, false);
                if (V && (vz1Var = this.a.c4) != null) {
                    vz1Var.a(a77Var, "open_media", gb4.f(a77Var), null, true);
                }
                return V;
            }
            if (a77Var.I3()) {
                MediaController z5 = MediaController.z();
                ArrayList G = this.a.D0.G();
                cv1 cv1Var3 = this.a;
                long j3 = cv1Var3.d7;
                boolean z6 = !cv1Var3.D0.O;
                if (cv1Var3.x4) {
                    long c = cv1Var3.c();
                    z = z6;
                    j2 = c;
                } else {
                    z = z6;
                    j2 = 0;
                }
                boolean q0 = z5.q0(G, a77Var, j3, z, null, j2);
                if (q0 && (vz1Var2 = this.a.c4) != null) {
                    vz1Var2.a(a77Var, "open_media", gb4.f(a77Var), null, true);
                }
                return q0;
            }
        }
        return false;
    }

    @Override // zb2
    public final void k(fc2 fc2Var) {
        cv1 cv1Var = this.a;
        cv1Var.getNotificationCenter().k(lq7.o3, Long.valueOf(cv1Var.l6), fc2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // zb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k0(fc2 fc2Var, boolean z) {
        a77 messageObject;
        v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (a77) arrayList.get(0);
                if (messageObject != null) {
                    cv1 cv1Var = this.a;
                    boolean z2 = !cv1Var.id && messageObject.e1() == cv1Var.hd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - cv1Var.jd > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = fc2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // zb2
    public final boolean k1(fc2 fc2Var, int i) {
        cv1 cv1Var = this.a;
        return cv1Var.pc != 0 && fc2Var.getMessageObject() != null && cv1Var.pc == fc2Var.getMessageObject().e1() && cv1Var.qc == i;
    }

    @Override // zb2
    public final void k2() {
        cv1 cv1Var = this.a;
        if (!cv1Var.getUserConfig().p()) {
            e31.b0(cv1Var).Q(R.raw.star_premium_2, 36, hl.O2(xd6.H(',', "UnlockSimilarChannelsPremium", cv1Var.getMessagesController().l4.a2.f()), -1, 0, new vt1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", cv1Var.l6);
        bundle.putInt("start_from", 10);
        cv1Var.presentFragment(new lo6(bundle, cv1Var.p1.getSharedMediaPreloader()));
    }

    public final void l(fc2 fc2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, fc2Var.getMessageObject(), null)) {
                eVar.presentFragment(new cv1(bundle));
            }
        }
    }

    @Override // zb2
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        cv1 cv1Var = this.a;
        if (cv1Var.Z7()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) blb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) blb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (cv1Var.getParentActivity() != null) {
            if (cv1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        cv1Var.na(null, tL_inlineButtonTypeUrl.url, true, fc2Var, fc2Var.getMessageObject());
                        try {
                            fc2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                nx0 nx0Var = new nx0(1, (trb) cv1Var.Da, (Context) cv1Var.getParentActivity(), false);
                nx0Var.J();
                nx0Var.P = str;
                nx0Var.Q = false;
                nx0Var.R = true;
                CharSequence[] charSequenceArr = {xd6.M0(2131751724, null)};
                oh ohVar = new oh((Object) cv1Var, (Object) str, (byte) 3);
                nx0Var.M = charSequenceArr;
                nx0Var.L = ohVar;
                cv1Var.showDialog(nx0Var);
            }
        }
    }

    @Override // zb2
    public final void l1(fc2 fc2Var, boolean z) {
        f(fc2Var, z, false, false);
    }

    @Override // zb2
    public final zpb l2() {
        return this.a.w9;
    }

    @Override // zb2
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        trb trbVar;
        trb trbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        a77 messageObject = fc2Var.getMessageObject();
        TLRPC.MessageMedia m1 = a77.m1(messageObject);
        if (messageMedia == null || messageObject == null || !(m1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            u1(fc2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        cv1 cv1Var = this.a;
        if (geoPoint != null) {
            if (hl.I1(cv1Var)) {
                ju1 ju1Var = new ju1(3);
                trbVar2 = ((e) cv1Var).resourceProvider;
                ju1Var.setResourceProvider(trbVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = cv1Var.getMessagesController().y1(cv1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                ju1Var.V0 = false;
                ju1Var.F0(new a77(wec.t0, tL_message, false, false));
                cv1Var.presentFragment(ju1Var);
                return;
            }
            return;
        }
        if (a77.N2(messageMedia.document)) {
            cx2.e().m(cv1Var.getParentActivity());
            cx2.e().l(new ku1(this, tL_messageMediaPoll, pollAnswer, fc2Var));
            cx2 e = cx2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = a77.H2(document4) ? 2 : 0;
            a77 messageObject2 = fc2Var.getMessageObject();
            trbVar = ((e) cv1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, trbVar, lq7.d3);
            return;
        }
        if (a77.J3(messageMedia.document)) {
            a77 a77Var = MediaController.z().v0;
            if (MediaController.z().H(messageObject) && a77Var != null) {
                if (a77Var.m0 == (i == -3)) {
                    if (MediaController.z().G()) {
                        MediaController.z().V(a77Var);
                        return;
                    } else {
                        MediaController.z().U(a77Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message N5 = cv1.N5(message);
            N5.media = messageMedia;
            N5.attachPath = tk8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) cv1Var).currentAccount;
            a77 a77Var2 = new a77(i8, N5, false, true);
            a77Var2.m0 = i == -3;
            arrayList.add(a77Var2);
            if (MediaController.z().H(messageObject)) {
                MediaController.z().m(false, true, false, false);
            }
            MediaController.z().q0(arrayList, a77Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !a77.J4(document5)) {
            i6 = ((e) cv1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            ae4 ae4Var = new ae4(i6, messageObject, document6, tk8.c(i, messageObject.k));
            if (ae4Var.g) {
                zc4.H(i6).g(document6);
                ae4Var.a();
                fc2Var.b0();
                return;
            }
            if (!ae4Var.f) {
                zc4.H(i6).Y(document6, messageObject, 2, 0);
                ae4Var.a();
                fc2Var.b0();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message N52 = cv1.N5(message2);
            N52.media = messageMedia;
            N52.attachPath = tk8.c(i, message2);
            i7 = ((e) cv1Var).currentAccount;
            lu1 lu1Var = new lu1(i7, N52, false, true);
            if (!a77.y(messageMedia.document)) {
                try {
                    hl.s2(lu1Var, cv1Var.getParentActivity(), cv1Var.Da, false);
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    cv1Var.E4(lu1Var);
                    return;
                }
            }
            PhotoViewer.r0().T1(null, cv1Var, cv1Var.Da);
            PhotoViewer r0 = PhotoViewer.r0();
            if (lu1Var.D != 0) {
                j = cv1Var.l6;
                j2 = cv1Var.d7;
                j3 = cv1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.l1(lu1Var, cv1Var, j, j2, j3, cv1Var.fb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || a77.J4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message N53 = cv1.N5(message3);
            N53.media = messageMedia3;
            N53.attachPath = tk8.c(-2, message3);
            i5 = ((e) cv1Var).currentAccount;
            arrayList3.add(new cu1(i5, N53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || a77.J4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message N54 = cv1.N5(message3);
            N54.media = messageMedia2;
            N54.attachPath = tk8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            N54.message = pollResults2.solution;
            N54.entities = pollResults2.solution_entities;
            i4 = ((e) cv1Var).currentAccount;
            arrayList3.add(new du1(i4, N54, false, true));
            arrayList2.add(-3);
        }
        ywb.b(tL_messageMediaPoll.poll, cv1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || a77.J4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message N55 = cv1.N5(message3);
                N55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                N55.message = tL_textWithEntities2.text;
                N55.entities = tL_textWithEntities2.entities;
                N55.attachPath = tk8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) cv1Var).currentAccount;
                arrayList3.add(new eu1(i3, N55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().T1(null, cv1Var, cv1Var.Da);
        PhotoViewer.r0().n1(arrayList3, i10, cv1Var.a(), 0L, 0L, cv1Var.gb);
    }

    @Override // zb2
    public final void m2(fc2 fc2Var) {
        this.a.Ka(fc2Var);
    }

    public final void n(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // zb2
    public final void n0(fc2 fc2Var, int i, int i2) {
        a77 messageObject;
        TLRPC.TL_factCheck R0;
        String str;
        cv1 cv1Var = this.a;
        ni5 ni5Var = cv1Var.P1;
        if (ni5Var != null) {
            ni5Var.f(true);
        }
        if (cv1Var.getParentActivity() == null || (messageObject = fc2Var.getMessageObject()) == null || (R0 = messageObject.R0()) == null || R0.country == null) {
            return;
        }
        try {
            str = new Locale("", R0.country).getDisplayCountry(xd6.D0().y);
        } catch (Exception e) {
            ed4.g(e, true);
            str = R0.country;
        }
        ni5 ni5Var2 = new ni5(cv1Var.getParentActivity(), 3);
        ni5Var2.q(true);
        ni5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        ni5Var2.d = -1L;
        ni5Var2.U = true;
        ni5Var2.e = true;
        ni5Var2.r(12.0f);
        cv1Var.P1 = ni5Var2;
        ni5Var2.r0 = new lj1(this, ni5Var2, (byte) 22);
        ni5Var2.u(hl.T2(xd6.a0(null, null, 2131750805, str)));
        cv1Var.P1.l(cv1Var.L);
        cv1Var.m1.addView(cv1Var.P1, rwe.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        cv1Var.m1.post(new cq1((Object) this, (Object) fc2Var, i2, i, (byte) 2));
    }

    @Override // zb2
    public final void n1(x67 x67Var) {
        StaticLayout staticLayout = x67Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = x67Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new tk2(x67Var.L, charSequence, false), 0, spannableString.length(), 33);
        hl.g(spannableString);
        e31.b0(this.a).i(xd6.M0(2131751979, null)).j();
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
                cv1 cv1Var = this.a;
                TLRPC.User user2 = cv1Var.f;
                if (user2 != null && user2.id == j && cv1Var.g4 == 0 && cv1Var.p1 != null) {
                    i3 = ((e) cv1Var).currentAccount;
                    if (rr0.e0(i3, user.id) != null) {
                        cv1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) cv1Var).currentAccount;
                    rr0 e0 = rr0.e0(i, user.id);
                    if (e0 != null) {
                        cv1Var.presentFragment(e0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = cv1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.x3(i4);
                Activity parentActivity = cv1Var.getParentActivity();
                i2 = ((e) cv1Var).classGuid;
                hl.h3(parentActivity, i2);
                cv1Var.presentFragment(profileActivity);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zb2
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        yb0 yb0Var;
        int i6;
        int i7;
        tr1 tr1Var;
        sr1 sr1Var;
        if (!g()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(gd2.K(chat, false));
        cv1 cv1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || cv1Var.e == null || ((tr1Var = cv1Var.d1) != null && tr1Var.getVisibility() == 0) || ((sr1Var = cv1Var.T) != null && sr1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = cv1Var.e;
        int i9 = (chat2 == null || !(cv1Var.s4 == 0 || cv1Var.x4) || (gd2.T(chat2) && !cv1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = cv1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || cv1Var.i8()) ? 1 : 0;
        ec0[] ec0VarArr = new ec0[i10 + 1 + i8 + i9];
        ec0VarArr[0] = ec0.d;
        if (i10 != 0) {
            ec0VarArr[1] = chat.broadcast ? ec0.e : ec0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            ec0VarArr[i] = ec0.n;
            i++;
        }
        if (i9 != 0) {
            ec0VarArr[i] = ec0.r;
        }
        TLRPC.ChatFull N0 = cv1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            yb0Var = yb0.a(chat, N0, ec0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) cv1Var).classGuid;
            mp5 m = mp5.m(wec.t0, 0, chat);
            mp5 m2 = mp5.m(wec.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            yb0Var = new yb0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, ec0VarArr, new xb0(i2, lq7.T, chat));
        }
        if (zi4.h(yb0Var)) {
            zi4.t().J((ViewGroup) cv1Var.fragmentView, cv1Var.Da, yb0Var, new ie((Object) this, (Object) chat, (Object) fc2Var, (byte) 16));
            return true;
        }
        jw5 K = jw5.K(cv1Var, fc2Var);
        K.b(R.drawable.msg_openprofile, xd6.M0(2131747505, str), new yt1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747530;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747518;
        }
        K.l(i6, xd6.M0(i7, str), new qn1(this, fc2Var, chat, (byte) 8), i3);
        K.l(R.drawable.msg_mention, xd6.M0(2131748355, str), new yt1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, xd6.M0(2131753743, str), new yt1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -hl.M(48.0f));
        K.c0();
        return true;
    }

    @Override // zb2
    public final void q() {
        this.a.Cc();
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x066b, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0731, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0779 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // zb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(fc2 fc2Var, float f, float f2, boolean z) {
        vz1 vz1Var;
        int i;
        a77 a77Var;
        boolean z2;
        a77 a77Var2;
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
        a77 messageObject = fc2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = ig3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.e1();
            storyItem.messageType = 2;
            pab.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, hab.a(this.a.A0));
            return;
        }
        if (a77.K4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (yq3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.m4()) {
            this.a.X5(fc2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.n4()) {
            return;
        }
        byte b = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            hl.K0(str, false);
            if (this.a.sa(str, fc2Var, null, messageObject.e1(), 2)) {
                return;
            }
            m01 m01Var = this.a.tc;
            if (m01Var != null) {
                m01Var.a(true);
            }
            this.a.tc = fc2Var.getMessageObject() != null ? new fu1(this, fc2Var, b) : null;
            n01.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.tc, null, false, true, false, false);
            return;
        }
        if (messageObject.T2()) {
            wt1 wt1Var = new wt1(this, messageObject, b);
            TLRPC.MessageMedia n1 = a77.n1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(n1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(n1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                wt1Var.run();
                return;
            }
            ef7 messagesController = this.a.getMessagesController();
            ft ftVar = new ft(this, messageObject, wt1Var, (byte) 11);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.m5;
            if (emojiGameInfo != null) {
                ftVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.l5;
            if (arrayList != null) {
                arrayList.add(ftVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.l5 = arrayList2;
            arrayList2.add(ftVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new ic(b), new oa7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.G2() && (!messageObject.F2() || (this.a.Wa.e.containsKey(fw3.p(a77.U(messageObject.F0()))) && this.a.f != null))) || messageObject.V3()) {
            this.a.hb(fc2Var);
            cv1 cv1Var = this.a;
            cv1Var.Wa.k(fc2Var, cv1Var, true);
            this.a.A0.L0(false);
            return;
        }
        if (messageObject.l5()) {
            hm1 Db = this.a.Db(messageObject, false);
            ef2 Cb = this.a.Cb(messageObject);
            fc2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = wec.t0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new uy9(parentActivity, null);
                i46 i46Var = new i46((byte) 19, parentActivity, d);
                d.d = i46Var;
                i46Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new st(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, rwe.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new ew0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.K0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                x10 x10Var = new x10((byte) 7, parentActivity, d);
                d.G = x10Var;
                x10Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.G(1090519039, false);
                d.G.H(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(hl.M(70.0f));
                d.e.addView(d.G, rwe.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new fr8(d, (byte) 13));
                ni5 ni5Var = new ni5(parentActivity, 1);
                d.r = ni5Var;
                ni5Var.o(1.0f, -26.0f);
                d.r.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
                d.e.addView(d.r, rwe.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                v1a v1aVar = new v1a(d, parentActivity);
                d.n = v1aVar;
                d.e.addView(v1aVar, rwe.d(lq7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                du8 du8Var = new du8(d, (byte) 10);
                d.T = new w1a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, rwe.e(-1, -1, lq7.D1));
                xpa xpaVar = new xpa(d.e.getContext());
                d.R = xpaVar;
                xpaVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, rwe.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                eu8 eu8Var = new eu8((byte) 3, parentActivity, d);
                d.Q = eu8Var;
                rjc rjcVar = new rjc(eu8Var);
                d.P = rjcVar;
                rjcVar.z = hl.M(2.0f);
                rjc rjcVar2 = d.P;
                rjcVar2.k = 872415231;
                rjcVar2.l = 872415231;
                rjcVar2.m = -1;
                rjcVar2.n = -1;
                rjcVar2.A = 1509949439;
                rjcVar2.j = du8Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, rwe.e(-1, 48, 80));
                re8 re8Var = new re8(null, new j63(), (byte) 1);
                d.X = re8Var;
                re8Var.j0 = true;
                re8Var.h0 = false;
                eg8 eg8Var = new eg8(d.e.getContext());
                d.Y = eg8Var;
                eg8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: r1a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new dg8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new pp0(secretMediaViewer, (byte) 3), new q1a());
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
                imageView.setBackground(xrb.K(hl.M(64.0f), 1711276032));
                wi8 wi8Var = new wi8(28);
                d.V = wi8Var;
                wi8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(hl.M(32.0f));
                d.U.setPivotY(hl.M(32.0f));
                d.e.addView(d.U, rwe.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                hl.g2();
                imageReceiver.p0(d.e);
                imageReceiver.V0 = true;
                jqb m = d.X.m(d.d.getContext());
                hl.C2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.fb, Db, Cb);
            return;
        }
        if (a77.H2(messageObject.F0()) && a77.i1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(a77.i1(messageObject.F0()));
            cv1 cv1Var2 = this.a;
            xy3 xy3Var = new xy3(cv1Var2, cv1Var2.getParentActivity(), this.a.Da, arrayList3);
            boolean W7 = this.a.W7();
            xy3Var.i0 = W7;
            xy3Var.n = W7;
            this.a.showDialog(xy3Var);
            return;
        }
        if (a77.j1(messageObject.k) != null) {
            p8b p8bVar = new p8b(this.a.getParentActivity(), this.a, a77.j1(messageObject.k), null, (this.a.d1.getVisibility() == 0 || !((chat = this.a.e) == null || gd2.t(chat))) ? null : this.a.a0, this.a.Da);
            boolean W72 = this.a.W7();
            p8bVar.i0 = W72;
            p8bVar.n = W72;
            this.a.showDialog(p8bVar);
            return;
        }
        if (a77.K4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.Z4()) || a77.t3(messageObject.k))) {
            if (messageObject.q4()) {
                if (a77.t3(messageObject.k) || a77.R3(messageObject.k)) {
                    byte b2 = 1;
                    this.a.X9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        m01 m01Var2 = this.a.tc;
                        if (m01Var2 != null) {
                            m01Var2.a(true);
                        }
                        this.a.tc = fc2Var.getMessageObject() != null ? new fu1(this, fc2Var, b2) : null;
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        cv1 cv1Var3 = this.a;
                        n01.t(parentActivity2, parse, true, false, false, cv1Var3.tc, null, false, cv1Var3.getMessagesController().l4.J2.f, false, false);
                        return;
                    }
                    return;
                }
                if (a77.K4(messageObject.k)) {
                    this.a.X9(messageObject, true, false);
                }
            }
            if (messageObject.L0() > 0.0d && messageObject.g2() > 0 && !messageObject.j3) {
                messageObject.c0 = (float) (messageObject.g2() / messageObject.L0());
            }
            if (!this.a.va(fc2Var, messageObject) || (vz1Var = this.a.c4) == null) {
                return;
            }
            vz1Var.a(messageObject, "open_media", gb4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Db(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    zc4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = zc4.N(message3, false, true);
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
                ed4.g(e, true);
                this.a.E4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (hl.I1(this.a)) {
                boolean C3 = messageObject.C3();
                cv1 cv1Var4 = this.a;
                if (!C3) {
                    df6 df6Var = new df6(cv1Var4.h == null ? 3 : 0);
                    df6Var.M0 = this.a;
                    df6Var.F0(messageObject);
                    this.a.presentFragment(df6Var);
                    return;
                }
                TLRPC.Chat chat2 = cv1Var4.e;
                if (chat2 != null && !gd2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                df6 df6Var2 = new df6(i4);
                df6Var2.M0 = this.a;
                df6Var2.F0(messageObject);
                this.a.presentFragment(df6Var2);
                return;
            }
            return;
        }
        if (i6 != 9 && i6 != 0) {
            return;
        }
        if (messageObject.I0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                zc4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                z3 = true;
                File N = zc4.N(message4, false, true);
                if (N.exists()) {
                    file = N;
                }
            } else {
                z3 = true;
            }
            wrb u = xrb.u(file, messageObject.I0(), null, z3);
            cv1 cv1Var5 = this.a;
            if (u != null) {
                cv1Var5.presentFragment(new nub(u));
                return;
            }
            cv1Var5.N4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            cv1 cv1Var6 = this.a;
            r0.T1(null, cv1Var6, cv1Var6.Da);
            PhotoViewer r02 = PhotoViewer.r0();
            cv1 cv1Var7 = this.a;
            if (messageObject.D != 0) {
                j = cv1Var7.l6;
                j2 = cv1Var7.d7;
                j3 = cv1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            a77Var = messageObject;
            r02.l1(a77Var, cv1Var7, j, j2, j3, this.a.fb);
            z2 = true;
        } else {
            a77Var = messageObject;
            z2 = false;
        }
        Pattern pattern = kn6.a;
        String Q0 = a77Var.Q0();
        if (!"md".equalsIgnoreCase(Q0) && !"mkd".equalsIgnoreCase(Q0) && !"mdwn".equalsIgnoreCase(Q0) && !"mkdn".equalsIgnoreCase(Q0) && !"mdown".equalsIgnoreCase(Q0) && !"markdown".equalsIgnoreCase(Q0)) {
            String t1 = a77Var.t1();
            if (t1 != null) {
                String lowerCase = t1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!kn6.g(a77Var)) {
                a77Var2 = a77Var;
                if (z2) {
                    try {
                        hl.s2(a77Var2, this.a.getParentActivity(), this.a.Da, false);
                        return;
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                        this.a.E4(a77Var2);
                        return;
                    }
                }
                return;
            }
        }
        a77Var2 = a77Var;
        cv1 cv1Var8 = this.a;
        if (cv1Var8.getParentActivity() != null) {
            id idVar = new id(3, cv1Var8.Da, cv1Var8.getParentActivity());
            idVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            idVar.setOnCancelListener(new bo1(zArr, (byte) 0));
            idVar.q(150L);
            new Thread(new xb7(cv1Var8, a77Var2, idVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // zb2
    public final void q1(fc2 fc2Var, int i) {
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
        a77 messageObject = fc2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            m01 m01Var = this.a.tc;
            if (m01Var != null) {
                m01Var.a(true);
            }
            this.a.tc = fc2Var.getMessageObject() != null ? new fu1(this, fc2Var, (byte) 2) : null;
            cv1 cv1Var = this.a;
            final m01 m01Var2 = cv1Var.tc;
            final Activity parentActivity = cv1Var.getParentActivity();
            final trb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            m01Var2.d();
            m01Var2.b = new um0(atomicBoolean, (byte) 0);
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
            final String b2 = ym0.b(messageObject);
            TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(-messageObject.Z0()));
            final boolean z = M0 != null && gd2.V(M0);
            final long j = messageObject.k.date * 1000;
            on0.e(messageObject, new ngc(atomicBoolean, m01Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: vm0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ m01 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ trb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // ngc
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
                    trb trbVar = this.g;
                    if (z2) {
                        ym0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, trbVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        ym0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, trbVar);
                    }
                }
            }, new nm0(atomicBoolean, m01Var2, (byte) 0));
            return;
        }
        byte b3 = 21;
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = g11.a;
            org.telegram.messenger.a.q();
            n01.u(this.a.getParentActivity(), g11.g);
            return;
        }
        if (i == 84) {
            this.a.Ja(fc2Var);
            return;
        }
        if (i == 80) {
            cv1 cv1Var2 = this.a;
            qm qmVar = gm8.L1;
            if (cv1Var2.getParentActivity() != null) {
                cv1Var2.showDialog(new gm8(cv1Var2.getContext(), cv1Var2.getCurrentAccount(), messageObject, cv1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            vz1 vz1Var = this.a.c4;
            if (vz1Var != null) {
                String str = webPage.url;
                ob4 ob4Var = vz1Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(ob4Var.a) || uptimeMillis - ob4Var.b >= 1000) {
                    ob4Var.a = str;
                    ob4Var.b = uptimeMillis;
                    vz1Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = ef7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            cv1 cv1Var3 = this.a;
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
                cv1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File g1 = hl.g1();
                    g1.mkdirs();
                    file = new File(g1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                cv1Var3.showDialog(new wa8(cv1Var3, null, user2, null, file, ka8.h(str2, false), str4, str5, cv1Var3.Da));
                return;
            } catch (Exception e2) {
                ed4.g(e2, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new cv1(uv6.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = ef7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    e = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = a77.n1(messageObject.k).phone_number;
                    e = !TextUtils.isEmpty(str6) ? ka8.f().e(str6) : xd6.M0(2131747551, null);
                } else {
                    e = irb.l(new StringBuilder("+"), user.phone, ka8.f());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", e);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new mu2(bundle2));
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
            m01 m01Var3 = this.a.tc;
            if (m01Var3 != null) {
                m01Var3.a(true);
            }
            this.a.tc = fc2Var.getMessageObject() != null ? new fu1(this, fc2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (qu6.d0(i2).q0(group) == null) {
                    this.a.tc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.tc.b = new zd(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new s81(b, this, z3)), b3);
                    return;
                }
            }
            n01.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.tc, null, false, true, false, false);
            return;
        }
        if (messageObject.q4()) {
            this.a.X9(messageObject, false, false);
            if (messageObject.T0 != null) {
                m01 m01Var4 = this.a.tc;
                if (m01Var4 != null) {
                    m01Var4.a(true);
                }
                this.a.tc = fc2Var.getMessageObject() != null ? new fu1(this, fc2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                cv1 cv1Var4 = this.a;
                n01.t(parentActivity2, parse, true, false, false, cv1Var4.tc, null, false, cv1Var4.getMessagesController().l4.J2.f, false, false);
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
                        storyItem.dialogId = ig3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.e1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, hab.a(this.a.A0));
                        return;
                    }
                }
            }
            if (this.a.sa(webPage3.url, fc2Var, null, messageObject.e1(), 2)) {
                return;
            }
            m01 m01Var5 = this.a.tc;
            if (m01Var5 != null) {
                m01Var5.a(true);
            }
            this.a.tc = fc2Var.getMessageObject() != null ? new fu1(this, fc2Var, b4) : null;
            n01.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.tc, null, false, true, false, false);
        }
    }

    @Override // zb2
    public final void r0() {
        fc2 fc2Var;
        a77 messageObject;
        lm m;
        cv1 cv1Var = this.a;
        if (cv1Var.A3 || qia.w0 || cv1Var.A0 == null || cv1Var.getParentActivity() == null || cv1Var.fragmentView == null) {
            return;
        }
        ni5 ni5Var = cv1Var.I2;
        if (ni5Var == null) {
            int indexOfChild = cv1Var.m1.indexOfChild(cv1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            ni5 w4 = cv1Var.w4(250.0f, 3, indexOfChild + 1, false);
            cv1Var.I2 = w4;
            w4.d = 10000L;
            w4.m(cv1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            cv1Var.I2.u(xd6.M0(2131753747, null));
        } else if (ni5Var.W) {
            return;
        }
        int childCount = cv1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = cv1Var.A0.getChildAt(i);
            if ((childAt instanceof fc2) && (messageObject = (fc2Var = (fc2) childAt).getMessageObject()) != null && a77.K4(messageObject.k) && (m = fc2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !cv1Var.I2.W) {
                ImageReceiver photoImage = fc2Var.getPhotoImage();
                float v7 = cv1Var.v7(fc2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) fc2Var.getParent();
                float v72 = cv1Var.v7(fc2Var, -fc2Var.getTop());
                if (v7 <= hl.M(80.0f)) {
                    continue;
                } else if ((v7 + f) - v72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    cv1Var.ac = fc2Var;
                    ni5 ni5Var2 = cv1Var.I2;
                    ni5Var2.r0 = new in1(cv1Var, (byte) 9);
                    ni5Var2.x(cv1Var.u7(fc2Var, fc2Var.getNoSoundIconCenterX()), v7, true);
                    qia.C(true);
                    return;
                }
            }
        }
    }

    @Override // zb2
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
        f(fc2Var, z, false, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x06a4, code lost:
    
        if (r7.paid_reactions_available == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x06aa, code lost:
    
        if (r4.isEmpty() != false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x06e2, code lost:
    
        if (r5.f != null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x06ea, code lost:
    
        if (gd2.p0(r5.e) == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x06f0, code lost:
    
        if (r4.isEmpty() != false) goto L184;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09c5 A[LOOP:3: B:262:0x09c3->B:263:0x09c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a29  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a43  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0965  */
    @Override // zb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        ul8 ul8Var;
        TLRPC.PollAnswer pollAnswer2;
        ul8 ul8Var2;
        cv1 cv1Var;
        rl8 rl8Var;
        ll0 ll0Var;
        a77 a77Var;
        boolean z;
        boolean z2;
        boolean z3;
        ul8 ul8Var3;
        a77 a77Var2;
        jw5 jw5Var;
        cv1 cv1Var2;
        boolean z4;
        il1 il1Var;
        int size;
        int i;
        ViewGroup viewGroup;
        ul8 ul8Var4;
        boolean z5;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        boolean z6;
        byte[] bArr;
        rl8 rl8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z7;
        ul8 ul8Var5;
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
        cv1 cv1Var3 = this.a;
        if (cv1Var3.getParentActivity() != null && cv1Var3.getParentActivity() != null) {
            ni5 ni5Var = cv1Var3.M1;
            if (ni5Var != null && ni5Var.W) {
                ni5Var.f(true);
            }
            at1 at1Var = cv1Var3.Q1;
            if (at1Var != null && at1Var.W) {
                at1Var.f(true);
            }
            a77 primaryMessageObject = fc2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia m1 = a77.m1(primaryMessageObject);
            if (primaryMessageObject != null && (m1 instanceof TLRPC.TL_messageMediaPoll)) {
                cv1Var3.v5 = primaryMessageObject;
                cv1Var3.w5 = null;
                ul8 ul8Var6 = new ul8(cv1Var3.getParentActivity(), cv1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                ul8Var6.M = fc2Var;
                ul8Var6.Q = bArr3;
                a77 messageObject = fc2Var.getMessageObject();
                ul8Var6.I = messageObject;
                ul8Var6.J = messageObject != null && messageObject.O3();
                fc2 fc2Var2 = ul8Var6.M;
                rl8 rl8Var3 = ul8Var6.d;
                if (fc2Var2 != null) {
                    ul8Var6.N = cv1Var3.R9 - hl.M(4.0f);
                    ul8Var6.O = fc2Var.n;
                    if (fc2Var.getParent() instanceof View) {
                        View view = (View) fc2Var.getParent();
                        ul8Var6.N = view.getY() + ul8Var6.N;
                        ul8Var6.O = view.getY() + ul8Var6.O;
                    }
                    int width = ul8Var6.M.getWidth();
                    int height = ul8Var6.M.getHeight();
                    ul8Var6.M.getHeight();
                    sl8 sl8Var = new sl8(ul8Var6, ul8Var6.getContext(), wec.t0, ul8Var6.M.getResourcesProvider(), bArr3, width, height);
                    ul8Var = ul8Var6;
                    ul8Var.K = sl8Var;
                    ul8Var.M.s0(sl8Var);
                    ul8Var.K.t0(ul8Var.M);
                    ul8Var.K.setDelegate(new obf((byte) 23));
                    sl8 sl8Var2 = ul8Var.K;
                    a77 a77Var3 = ul8Var.I;
                    v67 currentMessagesGroup = ul8Var.M.getCurrentMessagesGroup();
                    fc2 fc2Var3 = ul8Var.M;
                    sl8Var2.z3(a77Var3, currentMessagesGroup, fc2Var3.G, fc2Var3.F, fc2Var3.H, false);
                    sl8 sl8Var3 = ul8Var.K;
                    sl8Var3.e6 = bArr3;
                    rl8Var3.addView(sl8Var3, new FrameLayout.LayoutParams(ul8Var.M.getWidth(), height, 51));
                    tl8 tl8Var = new tl8(ul8Var.getContext(), wec.t0, ul8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    ul8Var.L = tl8Var;
                    ul8Var.M.u0(tl8Var);
                    ul8Var.M.s0(ul8Var.L);
                    ul8Var.L.t0(ul8Var.M);
                    ul8Var.L.setDelegate(new o8f((byte) 23));
                    tl8 tl8Var2 = ul8Var.L;
                    a77 a77Var4 = ul8Var.I;
                    v67 currentMessagesGroup2 = ul8Var.M.getCurrentMessagesGroup();
                    fc2 fc2Var4 = ul8Var.M;
                    tl8Var2.z3(a77Var4, currentMessagesGroup2, fc2Var4.G, fc2Var4.F, fc2Var4.H, false);
                    rl8Var3.addView(ul8Var.L, new FrameLayout.LayoutParams(ul8Var.M.getWidth(), height, 51));
                } else {
                    ul8Var = ul8Var6;
                }
                kr1 kr1Var = ul8Var.f;
                kr1Var.bringToFront();
                rl8 rl8Var4 = ul8Var.e;
                rl8Var4.bringToFront();
                ul8Var.n.bringToFront();
                kr1Var.x(false);
                Activity activity = ul8Var.a;
                View view2 = new View(activity);
                trb trbVar = ul8Var.b;
                jw5 J = jw5.J(rl8Var3, trbVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll5 = (TLRPC.TL_messageMediaPoll) a77.m1(ul8Var.I);
                ul8Var.W = a77.V4(tL_messageMediaPoll5);
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messageMediaPoll5.poll.answers.size()) {
                        pollAnswer2 = null;
                        break;
                    }
                    if (Arrays.equals(tL_messageMediaPoll5.poll.answers.get(i2).option, bArr3)) {
                        pollAnswer2 = tL_messageMediaPoll5.poll.answers.get(i2);
                        break;
                    }
                    i2++;
                }
                ll0 ll0Var2 = ul8Var.H;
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
                        rl8Var2 = rl8Var3;
                        pollAnswerVoters = null;
                        z7 = false;
                    } else {
                        int size2 = arrayList2.size();
                        z6 = z11;
                        int i3 = 0;
                        z7 = false;
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = null;
                        while (i3 < size2) {
                            TLRPC.PollAnswerVoters pollAnswerVoters3 = arrayList2.get(i3);
                            int i4 = i3 + 1;
                            TLRPC.PollAnswerVoters pollAnswerVoters4 = pollAnswerVoters3;
                            rl8 rl8Var5 = rl8Var3;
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
                                int i5 = 0;
                                while (i5 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList4.get(i5);
                                    int i6 = i5 + 1;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    ArrayList<TLRPC.PollAnswer> arrayList5 = arrayList4;
                                    int i7 = size3;
                                    if (Arrays.equals(pollAnswer5.option, pollAnswerVoters4.option)) {
                                        arrayList3.add(pollAnswer5);
                                    }
                                    arrayList4 = arrayList5;
                                    i5 = i6;
                                    size3 = i7;
                                }
                            } else {
                                tL_messageMediaPoll4 = tL_messageMediaPoll5;
                            }
                            rl8Var3 = rl8Var5;
                            i3 = i4;
                            bArr3 = bArr4;
                            tL_messageMediaPoll5 = tL_messageMediaPoll4;
                        }
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        bArr = bArr3;
                        rl8Var2 = rl8Var3;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !a77.A(tL_messageMediaPoll)) {
                        ul8Var5 = ul8Var;
                        arrayList = arrayList3;
                        a77Var = primaryMessageObject;
                        rl8Var = rl8Var2;
                        bArr2 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                    } else {
                        f99 f99Var = new f99(cv1Var3.getCurrentAccount(), trbVar, activity);
                        jw5 M = J.M();
                        M.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                        bl0 k = cyd.k(trbVar);
                        View view3 = M.G;
                        byte b = 0;
                        if (view3 != null) {
                            jl0 c = ll0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, xd6.M0(2131753741, null), new xn1(J, b), false);
                        M.k();
                        ul8Var5 = ul8Var;
                        a77Var = primaryMessageObject;
                        arrayList = arrayList3;
                        rl8Var = rl8Var2;
                        byte[] bArr5 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        View a = f99Var.a(cv1Var3, a77.B0(ul8Var.I.k), ul8Var.I.e1(), bArr5, pollAnswerVoters.voters, new c55(ul8Var, cv1Var3, (byte) 20));
                        cv1Var3 = cv1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        f99Var.setMinimumHeight(hl.M(48.0f));
                        f99Var.setText(xd6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        f99Var.a.d(pollAnswerVoters.recent_voters, false);
                        f99Var.setLayoutParams(rwe.o(-1, 48));
                        int i8 = xrb.I5;
                        hf0 Y = xrb.Y(xrb.w0(null, i8, false), 12, 0);
                        rsb M2 = vsb.M(i8);
                        f99Var.setBackground(Y);
                        vsb.j(f99Var, Y, null, M2, null);
                        f99Var.setOnClickListener(new yx5(J, M, (byte) 24));
                        J.q(f99Var);
                        J.k();
                    }
                    if (!z10) {
                        ul8Var2 = ul8Var5;
                        cv1Var = cv1Var3;
                        pollAnswer3 = pollAnswer2;
                        str = null;
                        z8 = false;
                    } else if (z7) {
                        str = null;
                        CharSequence M0 = xd6.M0(2131743471, null);
                        ul8Var2 = ul8Var5;
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        Runnable ol8Var = new ol8(ul8Var2, z6, cv1Var3, arrayList, pollAnswer6);
                        cv1Var = cv1Var3;
                        pollAnswer3 = pollAnswer6;
                        z8 = false;
                        J.b(R.drawable.msg_unvote, M0, ol8Var, false);
                    } else {
                        ul8Var2 = ul8Var5;
                        cv1Var = cv1Var3;
                        pollAnswer3 = pollAnswer2;
                        ArrayList arrayList6 = arrayList;
                        str = null;
                        z8 = false;
                        if (yl8.a(ul8Var2.I) == 0) {
                            J.b(R.drawable.msg_select, xd6.M0(2131746875, null), new ol8(ul8Var2, z6, pollAnswer3, cv1Var, arrayList6), false);
                        }
                    }
                    if (cv1Var.M4()) {
                        J.b(R.drawable.menu_reply, xd6.M0(2131746889, str), new h98((Object) ul8Var2, (Object) cv1Var, (Object) pollAnswer3, (byte) 8), z8);
                    }
                    if (a77.B0(ul8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        str2 = null;
                        z9 = false;
                    } else {
                        ef7 s1 = ef7.s1(ul8Var2.I.K1);
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        String q = ig3.q(s1.b2(a77.B0(ul8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.N2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-a77.B0(ul8Var2.I.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(ul8Var2.I.e1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        String sb2 = sb.toString();
                        str2 = null;
                        z9 = false;
                        J.b(R.drawable.msg_link, xd6.M0(2131751719, null), new i58(ul8Var2, sb2, (byte) 19), false);
                    }
                    J.b(R.drawable.msg_copy, xd6.M0(2131751724, str2), new i58(ul8Var2, pollAnswer3, (byte) 20), z9);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = ig3.n(peer);
                        long e = wec.h(ul8Var2.I.K1).e();
                        ll0Var = ll0Var2;
                        long currentTime = ConnectionsManager.getInstance(ul8Var2.I.K1).getCurrentTime();
                        cv1 cv1Var4 = cv1Var;
                        long g = ef7.s1(ul8Var2.I.K1).l4.V.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!a77.l3(ul8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll3.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, xd6.M0(2131751555, null), new i58(ul8Var2, bArr2, (byte) 21), true);
                            }
                        }
                        J.k();
                        TLObject b2 = ef7.s1(ul8Var2.I.K1).b2(n);
                        SpannableStringBuilder S2 = hl.S2(xd6.V(null, null, 2131746900, ig3.t(b2), xd6.x(pollAnswer3.date, true)));
                        cv1Var = cv1Var4;
                        is6 is6Var = new is6((Object) ul8Var2, n, (Object) cv1Var, (byte) 23);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = xrb.i6;
                        trb trbVar2 = J.d;
                        hf0 Y2 = xrb.Y(xrb.v0(i9, trbVar2), 0, 12);
                        rsb M3 = vsb.M(i9);
                        frameLayout.setBackground(Y2);
                        vsb.j(frameLayout, Y2, null, M3, trbVar2);
                        de0 de0Var = new de0(context);
                        de0Var.setRoundRadius(hl.M(17.0f));
                        rb0 rb0Var = new rb0((trb) null);
                        rb0Var.k(b2);
                        de0Var.g(b2, rb0Var);
                        frameLayout.addView(de0Var, rwe.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        vsb.X(textView, xrb.j5, trbVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(S2);
                        textView.setMaxWidth(hl.M(150.0f));
                        textView.setLineSpacing(hl.M(3.0f), 1.0f);
                        frameLayout.addView(textView, rwe.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new ve3(J, is6Var, (byte) 29));
                        J.r(frameLayout, rwe.o(-1, -2));
                    } else {
                        ll0Var = ll0Var2;
                    }
                } else {
                    ul8Var2 = ul8Var;
                    cv1Var = cv1Var3;
                    rl8Var = rl8Var3;
                    ll0Var = ll0Var2;
                    a77Var = primaryMessageObject;
                }
                J.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                J.T(ll0Var, cyd.k(trbVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.F;
                ul8Var2.S = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                ul8Var2.S.setPivotY(0.0f);
                rl8Var4.addView(ul8Var2.S, rwe.e(-2, -2, 51));
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                cv1Var.H6(a77Var, arrayList7, arrayList8, arrayList9);
                il1 il1Var2 = new il1(cv1Var, (byte) 10);
                a77 a77Var5 = ul8Var2.I;
                ArrayList arrayList10 = cv1Var.getMediaDataController().n;
                boolean z12 = (cv1Var.x() || cv1Var.V7() || cv1Var.f != null || !a77Var5.w2() || (gd2.T(cv1Var.e) && !cv1Var.e.megagroup) || gd2.p0(cv1Var.e) || arrayList10.isEmpty() || !a77Var5.k.reactions.can_see_list || a77Var5.k4()) ? false : true;
                if (a77Var5.k3()) {
                    TLRPC.ChatFull N0 = cv1Var.getMessagesController().N0(-a77Var5.Z0());
                    if (N0 != null) {
                        if (!cv1Var.x()) {
                            if (cv1Var.g4 != 5) {
                                if (!cv1Var.V7()) {
                                    if (a77Var5.c4()) {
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
                    if (!a77Var5.k4() && cv1Var.g4 != 5 && !cv1Var.x() && !cv1Var.V7() && a77Var5.c4()) {
                        if ((r7 = cv1Var.s8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z13 = z;
                boolean z14 = (z12 || cv1Var.V7() || cv1Var.e == null || !a77Var5.O3() || !a77Var5.p4() || a77Var5.Y2() || a77Var5.n4() || a77Var5.m4() || a77Var5.k.media_unread || a77Var5.E4() || ConnectionsManager.getInstance(cv1Var.getCurrentAccount()).getCurrentTime() - a77Var5.k.date >= cv1Var.getMessagesController().l4.X0.f() || (!gd2.n0(cv1Var.e) && gd2.T(cv1Var.e)) || (chatFull = cv1Var.s8) == null || chatFull.participants_count > cv1Var.getMessagesController().l4.W0.f() || (a77Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || cv1Var.g4 == 3 || !a77Var5.z() || gd2.p0(cv1Var.e)) ? false : true;
                if (cv1Var.e != null && !a77Var5.N3() && gd2.p0(cv1Var.e) && gd2.A(cv1Var.getCurrentAccount(), cv1Var.e, 24)) {
                    long j = cv1Var.e.linked_monoforum_id;
                    a77Var5.Z0();
                }
                if (!z12 && cv1Var.e == null && cv1Var.h == null && (user = cv1Var.f) != null && !jfc.D(user) && !jfc.B(cv1Var.f) && !jfc.u(cv1Var.f)) {
                    TLRPC.User user2 = cv1Var.f;
                    if (!user2.bot && !jfc.C(user2.id) && (((userFull = cv1Var.t8) == null || !userFull.read_dates_private) && !cv1Var.V7() && a77Var5.O3() && a77Var5.p4() && !a77Var5.Y2() && !a77Var5.n4() && !a77Var5.m4() && !a77Var5.k.media_unread && !a77Var5.E4() && cv1Var.getConnectionsManager().getCurrentTime() - a77Var5.k.date < cv1Var.getMessagesController().l4.Y0.f() && !(a77Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = cv1Var.f;
                        boolean z15 = ((user3 == null && (jfc.B(user3) || jfc.u(cv1Var.f))) || cv1Var.V7() || !a77Var5.X2() || (a77Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        z3 = z14;
                        jw5 J2 = jw5.J(rl8Var, cv1Var.getResourceProvider(), null, !z12 || z14);
                        if (z3) {
                            ul8Var3 = ul8Var2;
                            a77Var2 = a77Var5;
                            jw5Var = J2;
                            cv1Var2 = cv1Var;
                            z4 = z13;
                            il1Var = il1Var2;
                            if (z2) {
                                jw5Var.r(new d87(ul8Var3.getContext(), 0, a77Var2, new ml8(ul8Var3, (byte) 1), ul8Var3.b), rwe.o(-1, 36));
                                jw5Var.k();
                            } else if (z15) {
                                jw5Var.r(new d87(ul8Var3.getContext(), 1, a77Var2, new ml8(ul8Var3, (byte) 2), ul8Var3.b), rwe.o(-1, 36));
                                jw5Var.k();
                            }
                        } else {
                            j87 j87Var = new j87(ul8Var2.getContext(), cv1Var.getCurrentAccount(), a77Var5, cv1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(ul8Var2.getContext());
                            frameLayout2.addView(j87Var, rwe.c(36.0f, -1));
                            jw5 M4 = J2.M();
                            a8 a8Var = new a8(0, ul8Var2.b, ul8Var2.getContext(), true, false);
                            a8Var.setItemHeight(44);
                            ul8 ul8Var7 = ul8Var2;
                            a8Var.j(xd6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                            a77Var2 = a77Var5;
                            a8Var.getTextView().setPadding(xd6.a0 ? 0 : hl.M(40.0f), 0, xd6.a0 ? hl.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(ul8Var7.getContext());
                            LinearLayout linearLayout = new LinearLayout(ul8Var7.getContext());
                            vsb.h(xrb.G8, trbVar, linearLayout);
                            linearLayout.setOrientation(1);
                            cv1 cv1Var5 = cv1Var;
                            ra9 a2 = j87Var.a();
                            frameLayout3.addView(a8Var);
                            linearLayout.addView(frameLayout3);
                            z4 = z13;
                            linearLayout.addView(new j8(ul8Var7.getContext(), trbVar), rwe.o(-1, 8));
                            frameLayout3.setOnClickListener(new pl8(J2, (byte) 0));
                            il1Var = il1Var2;
                            ql8 ql8Var = new ql8(ul8Var7, j87Var, cv1Var5, a2, linearLayout, J2, M4);
                            cv1Var2 = cv1Var5;
                            ul8Var3 = ul8Var7;
                            jw5Var = J2;
                            j87Var.setOnClickListener(ql8Var);
                            linearLayout.addView(a2, rwe.o(-1, -2));
                            M4.q(linearLayout);
                            jw5Var.q(frameLayout2);
                            jw5Var.k();
                        }
                        size = arrayList7.size();
                        for (i = 0; i < size; i++) {
                            jw5Var.b(((Integer) arrayList7.get(i)).intValue(), (CharSequence) arrayList8.get(i), new m85((Object) ul8Var3, (Object) il1Var, ((Integer) arrayList9.get(i)).intValue(), (byte) 25), false);
                        }
                        jw5Var.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                        jw5Var.T(ll0Var, cyd.k(trbVar), false);
                        jw5Var.b0();
                        ViewGroup viewGroup3 = jw5Var.F;
                        ul8Var3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        ul8Var3.U.setPivotY(0.0f);
                        rl8Var4.addView(ul8Var3.U, rwe.e(-2, -2, 51));
                        viewGroup = ul8Var3.U;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new o28(ul8Var3, (byte) 11));
                            ul8Var3.U.setOnTouchListener(new a7(ul8Var3, (byte) 14));
                        }
                        if (z4) {
                            ul8Var4 = ul8Var3;
                            z5 = true;
                        } else {
                            ul8 ul8Var8 = ul8Var3;
                            cv1 cv1Var6 = cv1Var2;
                            w79 w79Var = new w79((cv1Var2.getUserConfig().e() > cv1Var2.a() ? 1 : (cv1Var2.getUserConfig().e() == cv1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, cv1Var2.getCurrentAccount(), ul8Var3.b, ul8Var3.getContext(), cv1Var6);
                            w79Var.a = true;
                            w79Var.setPadding(hl.M(4.0f) + (xd6.a0 ? 0 : 24), hl.M(4.0f), hl.M(4.0f) + (xd6.a0 ? 24 : 0), hl.M(22.0f));
                            ul8Var4 = ul8Var8;
                            a77 a77Var6 = a77Var2;
                            w79Var.setDelegate(new a3d(ul8Var4, cv1Var6, a77Var6, w79Var, false, (byte) 12));
                            ul8Var4.R = w79Var;
                            rl8Var4.addView(w79Var, rwe.e(-2, (int) ((w79Var.getTopOffset() / hl.p) + 52.0f + 22.0f), 51));
                            TLRPC.ChatFull chatFull2 = cv1Var6.s8;
                            z5 = true;
                            w79Var.m(a77Var6, chatFull2, true);
                            ul8Var4.R.setTransitionProgress(1.0f);
                        }
                        ul8Var4.e();
                        ul8Var4.f0 = new vt1(this, (byte) 0);
                        ul8Var4.show();
                        return z5;
                    }
                }
                z2 = false;
                TLRPC.User user32 = cv1Var.f;
                if (user32 == null) {
                }
                z3 = z14;
                jw5 J22 = jw5.J(rl8Var, cv1Var.getResourceProvider(), null, !z12 || z14);
                if (z3) {
                }
                size = arrayList7.size();
                while (i < size) {
                }
                jw5Var.W(xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar)));
                jw5Var.T(ll0Var, cyd.k(trbVar), false);
                jw5Var.b0();
                ViewGroup viewGroup32 = jw5Var.F;
                ul8Var3.U = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                ul8Var3.U.setPivotY(0.0f);
                rl8Var4.addView(ul8Var3.U, rwe.e(-2, -2, 51));
                viewGroup = ul8Var3.U;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z4) {
                }
                ul8Var4.e();
                ul8Var4.f0 = new vt1(this, (byte) 0);
                ul8Var4.show();
                return z5;
            }
        }
        return false;
    }

    @Override // zb2
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        cv1 cv1Var = this.a;
        if (!jfc.w(cv1Var.f)) {
            TLRPC.Chat chat = cv1Var.e;
            if (chat != null && !gd2.V(chat) && (C0 = cv1Var.getMessagesController().C0(cv1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = cv1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return xd6.M0(2131743669, null);
            }
        }
        return null;
    }

    @Override // zb2
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            cv1 cv1Var = this.a;
            uv3.J0(cv1Var, a77Var, cv1Var.fb, str2, str3, str4, str, i, i2, -1, cv1Var.W7());
        } catch (Throwable th) {
            ed4.g(th, true);
        }
    }

    @Override // zb2
    public final void u(fc2 fc2Var, float f, float f2) {
        cv1 cv1Var = this.a;
        cv1Var.X5(fc2Var, false, false, f, f2, true, false, false);
        cv1Var.A0.getClass();
        cv1Var.Ec(RecyclerView.S(fc2Var));
    }

    @Override // zb2
    public final void u0(fc2 fc2Var, long j) {
        Bundle k = uv6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, fc2Var.getMessageObject(), null)) {
            eVar.presentFragment(new cv1(k));
        }
    }

    @Override // zb2
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !n01.j(str, false, false)) ? z : true;
        cv1 cv1Var = this.a;
        vz1 vz1Var = cv1Var.c4;
        if (vz1Var != null) {
            vz1Var.b(fc2Var.getMessageObject(), str);
        }
        m01 m01Var = cv1Var.tc;
        if (m01Var != null) {
            m01Var.a(true);
        }
        cv1Var.tc = fc2Var.getMessageObject() == null ? null : new iu1(this, fc2Var);
        if (z2 || n01.g(parse, false, null)) {
            n01.t(cv1Var.getParentActivity(), parse, true, true, false, cv1Var.tc, null, false, true, false, false);
        } else {
            jj.o0(cv1Var, str, true, true, true, !z2, cv1Var.tc, webPage, cv1Var.Da);
        }
    }

    @Override // zb2
    public final void v1(fc2 fc2Var) {
        a77 messageObject = fc2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // zb2
    public final boolean w0(fc2 fc2Var) {
        int i;
        a77 messageObject;
        TLRPC.Message message;
        if (fc2Var == null) {
            return false;
        }
        cv1 cv1Var = this.a;
        if (cv1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) cv1Var).currentAccount;
        if (!ef7.s1(i).D4() || (messageObject = fc2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(cv1Var.e);
        }
        return false;
    }

    @Override // zb2
    public final boolean w1() {
        cv1 cv1Var = this.a;
        return cv1Var.m1.getKeyboardHeight() + cv1Var.Na >= hl.M(20.0f);
    }

    @Override // zb2
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        cv1 cv1Var = this.a;
        TLRPC.Chat chat = cv1Var.e;
        if (chat == null || gd2.V(chat)) {
            return false;
        }
        ef7 messagesController = cv1Var.getMessagesController();
        long j2 = cv1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        ik6 ik6Var = (ik6) messagesController.q1.f(j2);
        if (ik6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) ik6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // zb2
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        a77 messageObject = fc2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = iq0Var.a;
        byte b2 = 4;
        cv1 cv1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    cv1Var.X5(fc2Var, true, false, fc2Var.getLastTouchX(), fc2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        cv1Var.g2.k(messageObject.Y1(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) cv1Var).currentAccount;
                boolean A = gd2.A(i, cv1Var.e, 24);
                if (A) {
                    i2 = ((e) cv1Var).currentAccount;
                    gd2.A(i2, cv1Var.e, 5);
                }
                lg lgVar = new lg((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                cv1Var.r5(lgVar, oj.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = ig3.n(message.from_id);
        y0 y0Var = new y0(this, message, (byte) 28);
        Pattern pattern = jj.a;
        Activity parentActivity = cv1Var.getParentActivity();
        byte b3 = 0;
        nd ndVar = new nd(0, null, parentActivity);
        String M0 = xd6.M0(2131744032, null);
        id idVar = ndVar.a;
        idVar.S = M0;
        idVar.U = hl.T2(xd6.a0(null, null, 2131744031, ef7.s1(wec.t0).A1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        vsb.X(editText, xrb.G6, null);
        editText.setHint(xd6.M0(2131744030, null));
        vsb.D(editText, xrb.H6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(xrb.T(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new aj(parentActivity)});
        editText.setPadding(xd6.a0 ? hl.M(24.0f) : 0, hl.M(8.0f), xd6.a0 ? 0 : hl.M(24.0f), hl.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        ndVar.n(frameLayout);
        ndVar.j(xd6.M0(2131751561, null), new o(y0Var, editText, b2));
        ndVar.g(xd6.M0(2131752562, null), null);
        idVar.O = new we(editText, b3);
        frameLayout.addView(editText, rwe.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        hl.e3(new c1(editText, (byte) 11), 100L);
        cv1Var.showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, null);
        }
    }

    @Override // zb2
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        mp5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        cv1 cv1Var = this.a;
        if (!isEmpty) {
            n01.u(cv1Var.getParentActivity(), "https://" + cv1Var.getMessagesController().N2 + "/nft/" + str);
            return;
        }
        i = ((e) cv1Var).currentAccount;
        wo8 wo8Var = new wo8(cv1Var, i, user, null, null, cv1Var.Da);
        fc2Var.getLocationOnScreen(new int[2]);
        wo8Var.q2 = fc2Var.getNameStatusX();
        wo8Var.r2 = fc2Var.getNameStatusY();
        wo8Var.u2 = fc2Var.getScaleX();
        wo8Var.s2 = fc2Var.getLeft();
        wo8Var.t2 = fc2Var.getTop();
        wo8Var.v2 = fc2Var;
        int f = jfc.f(user);
        if (f < 7) {
            wo8Var.p2 = Integer.valueOf(cv1Var.getThemedColor(xrb.r8[f]));
        } else {
            i2 = ((e) cv1Var).currentAccount;
            ve7 ve7Var = ef7.s1(i2).F3;
            ue7 d = ve7Var != null ? ve7Var.d(f) : null;
            wo8Var.p2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        ul ulVar = fc2Var.Da;
        if (ulVar != null && (ulVar.f[0] instanceof wl)) {
            wo8Var.u2 *= 0.95f;
            if (document != null) {
                de0 de0Var = new de0(cv1Var.getParentActivity());
                dkb d2 = yp3.d(document.thumbs, xrb.m6, 0.2f, false);
                TLRPC.PhotoSize x = zc4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = mp5.b(document);
                    if (d2 != null) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && a77.K2(document, false)) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    b = mp5.b(document);
                    str2 = "160_160";
                }
                mp5 mp5Var = b;
                String str3 = str2;
                de0Var.setLayerNum(7);
                de0Var.setRoundRadius(hl.M(4.0f));
                de0Var.k(mp5Var, str3, mp5.c(x, document), "140_140", d2, document);
                if (a77.B4(document)) {
                    Integer num = wo8Var.p2;
                    de0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : cv1Var.getThemedColor(xrb.v6), PorterDuff.Mode.SRC_IN));
                    wo8Var.x2 = a77.i1(document);
                } else {
                    wo8Var.x2 = a77.i1(document);
                }
                wo8Var.w2 = de0Var;
                wo8Var.z2 = true;
            }
        }
        cv1Var.showDialog(wo8Var);
    }

    @Override // zb2
    public final void z1() {
        trb trbVar;
        cv1 cv1Var = this.a;
        if (cv1Var.m1 == null || cv1Var.getParentActivity() == null) {
            return;
        }
        Context context = cv1Var.m1.getContext();
        trbVar = ((e) cv1Var).resourceProvider;
        zf5.a1(context, cv1Var, trbVar, null);
    }
}
