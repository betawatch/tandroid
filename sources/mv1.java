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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mv1 implements gd2 {
    public final /* synthetic */ cw1 a;

    public mv1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override // gd2
    public final void A(md2 md2Var) {
        u87 messageObject;
        if (md2Var == null || (messageObject = md2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int f1 = messageObject.f1();
        cw1 cw1Var = this.a;
        if (cw1Var.pc == f1 && cw1Var.qc == 7) {
            return;
        }
        TLRPC.InputPeer j1 = cw1Var.getMessagesController().j1(u87.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = j1;
        getrichmessage.id = f1;
        k11 k11Var = cw1Var.tc;
        if (k11Var != null) {
            k11Var.a(true);
            cw1Var.tc = null;
        }
        int[] iArr = new int[1];
        fr1 fr1Var = new fr1(cw1Var, f1, md2Var, (byte) 2);
        fr1Var.b = new lk1(cw1Var, iArr, (byte) 14);
        cw1Var.tc = fr1Var;
        fr1Var.d();
        iArr[0] = cw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new qc((byte) 0), new rn1(cw1Var, fr1Var, iArr, md2Var, messageObject, (byte) 2));
    }

    @Override // gd2
    public final void A0(md2 md2Var, boolean z) {
        f(md2Var, z, true, false);
    }

    @Override // gd2
    public final boolean A1(pm pmVar) {
        TLRPC.InputStickerSet j1;
        int i;
        cw1 cw1Var = this.a;
        if (!cw1Var.getMessagesController().N3() && pmVar != null && !pmVar.standard) {
            long documentId = pmVar.getDocumentId();
            TLRPC.Document document = pmVar.document;
            if (document == null) {
                i = ((e) cw1Var).currentAccount;
                document = em.e(i, documentId);
            }
            if (document != null && (j1 = u87.j1(document)) != null) {
                iw6.d0(ygc.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                p04 p04Var = new p04(cw1Var, cw1Var.getParentActivity(), cw1Var.Da, arrayList);
                h04 h04Var = p04Var.l1;
                h04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(h04Var);
                h04Var.w = imageReceiver;
                if (h04Var.d) {
                    imageReceiver.I();
                }
                h04Var.x = true;
                h04Var.y.e(true, 1.0f);
                h04Var.w.Z(er5.b(document), "140_140", er5.c(qe4.x(document.thumbs, 90, false, null, false), document), "140_140", nr3.d(document.thumbs, wtb.m6, 0.2f, true), 0L, null, null, 0);
                h04Var.w.m0(7);
                ImageReceiver imageReceiver2 = h04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = h04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(h04Var);
                boolean X7 = cw1Var.X7();
                p04Var.g0 = X7;
                p04Var.h = X7;
                cw1Var.showDialog(p04Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // gd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(md2 md2Var) {
        u87 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (u87) arrayList.get(0);
                u87 u87Var = messageObject;
                messageReplies = u87Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                cw1 cw1Var = this.a;
                cw1Var.pa(cw1Var.e.id, u87Var, u87Var.f1(), j2, i2, 0, null);
            }
        }
        messageObject = md2Var.getMessageObject();
        u87 u87Var2 = messageObject;
        messageReplies = u87Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        cw1 cw1Var2 = this.a;
        cw1Var2.pa(cw1Var2.e.id, u87Var2, u87Var2.f1(), j22, i22, 0, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x04f6, code lost:
    
        if (r8.paid_reactions_available == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x04fc, code lost:
    
        if (r11.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0536, code lost:
    
        if (r6.f != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x053e, code lost:
    
        if (oe2.p0(r6.e) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0544, code lost:
    
        if (r11.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0826 A[LOOP:2: B:226:0x0824->B:227:0x0826, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04c7  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r11v42 */
    @Override // gd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        fzb fzbVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        u87 u87Var;
        String str;
        boolean z;
        final ?? r11;
        cw1 cw1Var;
        fzb fzbVar2;
        int i2;
        jm0 jm0Var;
        u87 u87Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        jm0 jm0Var2;
        ViewGroup viewGroup;
        boolean z5;
        u87 u87Var3;
        izb izbVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        cw1 cw1Var2;
        im1 im1Var;
        dy5 dy5Var;
        boolean z6;
        jm0 jm0Var3;
        int size;
        int i3;
        ViewGroup viewGroup2;
        izb izbVar2;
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
        final cw1 cw1Var3 = this.a;
        if (cw1Var3.getParentActivity() != null && cw1Var3.getParentActivity() != null) {
            gk5 gk5Var = cw1Var3.M1;
            if (gk5Var != null && gk5Var.W) {
                gk5Var.f(true);
            }
            au1 au1Var = cw1Var3.Q1;
            if (au1Var != null && au1Var.W) {
                au1Var.f(true);
            }
            u87 primaryMessageObject = md2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = u87.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaToDo)) {
                cw1Var3.v5 = primaryMessageObject;
                cw1Var3.w5 = null;
                final izb izbVar3 = new izb(cw1Var3.getParentActivity(), cw1Var3.getResourceProvider());
                final int i4 = todoItem.id;
                izbVar3.L = md2Var;
                izbVar3.P = i4;
                u87 messageObject = md2Var.getMessageObject();
                izbVar3.H = messageObject;
                izbVar3.I = messageObject != null && messageObject.P3();
                md2 md2Var2 = izbVar3.L;
                fzb fzbVar3 = izbVar3.c;
                if (md2Var2 != null) {
                    izbVar3.M = cw1Var3.R9 - pl.M(4.0f);
                    izbVar3.N = md2Var.n;
                    if (md2Var.getParent() instanceof View) {
                        View view = (View) md2Var.getParent();
                        izbVar3.M = view.getY() + izbVar3.M;
                        izbVar3.N = view.getY() + izbVar3.N;
                    }
                    int width = izbVar3.L.getWidth();
                    int height = izbVar3.L.getHeight();
                    izbVar3.L.getHeight();
                    gzb gzbVar = new gzb(izbVar3, izbVar3.getContext(), ygc.t0, izbVar3.L.getResourcesProvider(), i4, width, height);
                    izbVar3.J = gzbVar;
                    izbVar3.L.s0(gzbVar);
                    izbVar3.J.t0(izbVar3.L);
                    izbVar3.J.setDelegate(new hzb(izbVar3));
                    gzb gzbVar2 = izbVar3.J;
                    u87 u87Var4 = izbVar3.H;
                    p87 currentMessagesGroup = izbVar3.L.getCurrentMessagesGroup();
                    md2 md2Var3 = izbVar3.L;
                    gzbVar2.z3(u87Var4, currentMessagesGroup, md2Var3.G, md2Var3.F, md2Var3.H, false);
                    fzbVar3.addView(izbVar3.J, new FrameLayout.LayoutParams(izbVar3.L.getWidth(), height, 51));
                    on8 on8Var = new on8(izbVar3.getContext(), ygc.t0, izbVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    izbVar3.K = on8Var;
                    izbVar3.L.u0(on8Var);
                    izbVar3.L.s0(izbVar3.K);
                    izbVar3.K.t0(izbVar3.L);
                    izbVar3.K.setDelegate(new lpf((byte) 27));
                    on8 on8Var2 = izbVar3.K;
                    u87 u87Var5 = izbVar3.H;
                    p87 currentMessagesGroup2 = izbVar3.L.getCurrentMessagesGroup();
                    md2 md2Var4 = izbVar3.L;
                    on8Var2.z3(u87Var5, currentMessagesGroup2, md2Var4.G, md2Var4.F, md2Var4.H, false);
                    fzbVar3.addView(izbVar3.K, new FrameLayout.LayoutParams(izbVar3.L.getWidth(), height, 51));
                }
                js1 js1Var = izbVar3.e;
                js1Var.bringToFront();
                fzb fzbVar4 = izbVar3.d;
                fzbVar4.bringToFront();
                izbVar3.h.bringToFront();
                js1Var.v(false);
                stb stbVar = izbVar3.a;
                dy5 I = dy5.I(fzbVar3, stbVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) u87.n1(izbVar3.H);
                int i5 = 0;
                while (true) {
                    fzbVar = fzbVar3;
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
                    fzbVar3 = fzbVar;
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
                if (!izbVar3.H.q()) {
                    u87Var = primaryMessageObject;
                    str = null;
                    z = false;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        u87Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        u87Var = primaryMessageObject;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i10) ? qf6.a0(null, null, 2131743718, qf6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? qf6.a0(null, null, 2131743717, qf6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? qf6.a0(null, null, 2131743719, qf6.D0().p0().format(new Date(j)), qf6.D0().o0().format(new Date(j))) : qf6.a0(null, null, 2131743719, qf6.D0().B0().format(new Date(j)), qf6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        ve4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, qf6.M0(2131743689, null), new Runnable() { // from class: bzb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i4;
                                cw1 cw1Var4 = cw1Var3;
                                izb izbVar4 = izbVar3;
                                switch (b2) {
                                    case 0:
                                        cn8 cn8Var = new cn8(cw1Var4);
                                        cn8Var.s0(u87.n1(izbVar4.H), false, i11);
                                        cn8Var.f0 = new k2a(izbVar4, cw1Var4, (byte) 13);
                                        cw1Var4.presentFragment(cn8Var);
                                        izbVar4.b(false);
                                        break;
                                    case 1:
                                        if (cw1Var4.W7()) {
                                            Toast.makeText(izbVar4.getContext(), qf6.M0(2131748236, null), 1).show();
                                        } else {
                                            gzb gzbVar3 = izbVar4.J;
                                            gzbVar3.Q3(gzbVar3.e2(i11), false);
                                        }
                                        izbVar4.b(true);
                                        break;
                                    default:
                                        if (cw1Var4.W7()) {
                                            Toast.makeText(izbVar4.getContext(), qf6.M0(2131748236, null), 1).show();
                                        } else {
                                            gzb gzbVar4 = izbVar4.J;
                                            gzbVar4.Q3(gzbVar4.e2(i11), false);
                                        }
                                        izbVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        if (todoItem2 == null) {
                        }
                        if (izbVar3.H.u(cw1Var3.e)) {
                        }
                        cw1Var = cw1Var3;
                        fzbVar2 = fzbVar;
                        i2 = 51;
                        I.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                        mm0 k = h0e.k(stbVar);
                        jm0Var = izbVar3.G;
                        I.T(jm0Var, k, r11);
                        I.b0();
                        ViewGroup viewGroup3 = I.F;
                        izbVar3.R = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        izbVar3.R.setPivotY(0.0f);
                        fzbVar4.addView(izbVar3.R, sye.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        cw1Var.I6(u87Var, arrayList3, arrayList4, arrayList5);
                        im1 im1Var2 = new im1(cw1Var, (byte) 10);
                        u87Var2 = izbVar3.H;
                        ArrayList arrayList6 = cw1Var.getMediaDataController().n;
                        if (cw1Var.y()) {
                        }
                        if (u87Var2.l3()) {
                        }
                        boolean z9 = z3;
                        if (!z2) {
                        }
                        if (cw1Var.e == null) {
                        }
                        jm0Var2 = jm0Var;
                        viewGroup = fzbVar4;
                        if (!z2) {
                        }
                        z5 = false;
                        TLRPC.User user3 = cw1Var.f;
                        if (user3 == null) {
                        }
                        boolean z10 = z5;
                        dy5 J = dy5.J(fzbVar2, cw1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList3.size();
                        while (i3 < size) {
                        }
                        dy5Var.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                        dy5Var.T(jm0Var3, h0e.k(stbVar), false);
                        dy5Var.b0();
                        ViewGroup viewGroup4 = dy5Var.F;
                        izbVar.T = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        izbVar.T.setPivotY(0.0f);
                        viewGroup.addView(izbVar.T, sye.e(-2, -2, 51));
                        viewGroup2 = izbVar.T;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        izbVar2.e();
                        izbVar2.d0 = new vu1(this, (byte) 5);
                        izbVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, qf6.M0(2131743689, null), new Runnable() { // from class: bzb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            int i11 = i4;
                            cw1 cw1Var4 = cw1Var3;
                            izb izbVar4 = izbVar3;
                            switch (b2) {
                                case 0:
                                    cn8 cn8Var = new cn8(cw1Var4);
                                    cn8Var.s0(u87.n1(izbVar4.H), false, i11);
                                    cn8Var.f0 = new k2a(izbVar4, cw1Var4, (byte) 13);
                                    cw1Var4.presentFragment(cn8Var);
                                    izbVar4.b(false);
                                    break;
                                case 1:
                                    if (cw1Var4.W7()) {
                                        Toast.makeText(izbVar4.getContext(), qf6.M0(2131748236, null), 1).show();
                                    } else {
                                        gzb gzbVar3 = izbVar4.J;
                                        gzbVar3.Q3(gzbVar3.e2(i11), false);
                                    }
                                    izbVar4.b(true);
                                    break;
                                default:
                                    if (cw1Var4.W7()) {
                                        Toast.makeText(izbVar4.getContext(), qf6.M0(2131748236, null), 1).show();
                                    } else {
                                        gzb gzbVar4 = izbVar4.J;
                                        gzbVar4.Q3(gzbVar4.e2(i11), false);
                                    }
                                    izbVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    u87Var = primaryMessageObject;
                    str = null;
                    z = false;
                    final byte b2 = 2;
                    I.b(R.drawable.msg_select, qf6.M0(2131743726, null), new Runnable() { // from class: bzb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            int i11 = i4;
                            cw1 cw1Var4 = cw1Var3;
                            izb izbVar4 = izbVar3;
                            switch (b22) {
                                case 0:
                                    cn8 cn8Var = new cn8(cw1Var4);
                                    cn8Var.s0(u87.n1(izbVar4.H), false, i11);
                                    cn8Var.f0 = new k2a(izbVar4, cw1Var4, (byte) 13);
                                    cw1Var4.presentFragment(cn8Var);
                                    izbVar4.b(false);
                                    break;
                                case 1:
                                    if (cw1Var4.W7()) {
                                        Toast.makeText(izbVar4.getContext(), qf6.M0(2131748236, null), 1).show();
                                    } else {
                                        gzb gzbVar3 = izbVar4.J;
                                        gzbVar3.Q3(gzbVar3.e2(i11), false);
                                    }
                                    izbVar4.b(true);
                                    break;
                                default:
                                    if (cw1Var4.W7()) {
                                        Toast.makeText(izbVar4.getContext(), qf6.M0(2131748236, null), 1).show();
                                    } else {
                                        gzb gzbVar4 = izbVar4.J;
                                        gzbVar4.Q3(gzbVar4.e2(i11), false);
                                    }
                                    izbVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                if (todoItem2 == null) {
                    I.b(R.drawable.menu_reply, qf6.M0(2131743710, str), new tyb((Object) izbVar3, (Object) cw1Var3, (Object) todoItem2, (byte) 1), z);
                    if (u87.B0(izbVar3.H.k) < 0) {
                        ah7 s1 = ah7.s1(izbVar3.H.K1);
                        String q = vh3.q(s1.b2(u87.B0(izbVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-u87.B0(izbVar3.H.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(izbVar3.H.f1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, qf6.M0(2131751719, null), new ieb((Object) izbVar3, (Object) sb2, (byte) 18), false);
                    } else {
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, qf6.M0(2131751724, str2), new ieb((Object) izbVar3, (Object) todoItem2, (byte) 19), z8);
                    r11 = z8;
                } else {
                    r11 = z;
                }
                if (izbVar3.H.u(cw1Var3.e)) {
                    I.b(R.drawable.msg_edit, qf6.M0(2131743713, null), new Runnable() { // from class: bzb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = r11;
                            int i11 = i;
                            cw1 cw1Var4 = cw1Var3;
                            izb izbVar4 = izbVar3;
                            switch (b22) {
                                case 0:
                                    cn8 cn8Var = new cn8(cw1Var4);
                                    cn8Var.s0(u87.n1(izbVar4.H), false, i11);
                                    cn8Var.f0 = new k2a(izbVar4, cw1Var4, (byte) 13);
                                    cw1Var4.presentFragment(cn8Var);
                                    izbVar4.b(false);
                                    break;
                                case 1:
                                    if (cw1Var4.W7()) {
                                        Toast.makeText(izbVar4.getContext(), qf6.M0(2131748236, null), 1).show();
                                    } else {
                                        gzb gzbVar3 = izbVar4.J;
                                        gzbVar3.Q3(gzbVar3.e2(i11), false);
                                    }
                                    izbVar4.b(true);
                                    break;
                                default:
                                    if (cw1Var4.W7()) {
                                        Toast.makeText(izbVar4.getContext(), qf6.M0(2131748236, null), 1).show();
                                    } else {
                                        gzb gzbVar4 = izbVar4.J;
                                        gzbVar4.Q3(gzbVar4.e2(i11), false);
                                    }
                                    izbVar4.b(true);
                                    break;
                            }
                        }
                    }, r11);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        cw1Var = cw1Var3;
                        fzbVar2 = fzbVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, qf6.M0(2131743714, null), new tka((Object) izbVar3, (Object) tL_messageMediaToDo, i4, (Object) cw1Var, (byte) 12), r11);
                        I.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                        mm0 k2 = h0e.k(stbVar);
                        jm0Var = izbVar3.G;
                        I.T(jm0Var, k2, r11);
                        I.b0();
                        ViewGroup viewGroup32 = I.F;
                        izbVar3.R = viewGroup32;
                        viewGroup32.setPivotX(0.0f);
                        izbVar3.R.setPivotY(0.0f);
                        fzbVar4.addView(izbVar3.R, sye.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        cw1Var.I6(u87Var, arrayList32, arrayList42, arrayList52);
                        im1 im1Var22 = new im1(cw1Var, (byte) 10);
                        u87Var2 = izbVar3.H;
                        ArrayList arrayList62 = cw1Var.getMediaDataController().n;
                        z2 = cw1Var.y() && !cw1Var.W7() && cw1Var.f == null && u87Var2.x2() && !((oe2.T(cw1Var.e) && !cw1Var.e.megagroup) || oe2.p0(cw1Var.e) || arrayList62.isEmpty() || !u87Var2.k.reactions.can_see_list || u87Var2.l4());
                        if (u87Var2.l3()) {
                            TLRPC.ChatFull N0 = cw1Var.getMessagesController().N0(-u87Var2.a1());
                            if (N0 != null) {
                                if (cw1Var.y()) {
                                    if (cw1Var.g4 == 5) {
                                        if (cw1Var.W7()) {
                                            if (!u87Var2.d4()) {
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
                            if (!u87Var2.l4() && cw1Var.g4 != 5 && !cw1Var.y() && !cw1Var.W7() && u87Var2.d4()) {
                                if ((r8 = cw1Var.s8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z92 = z3;
                        z4 = (!z2 || cw1Var.W7() || cw1Var.e == null || !u87Var2.P3() || !u87Var2.q4() || u87Var2.Z2() || u87Var2.o4() || u87Var2.n4() || u87Var2.k.media_unread || u87Var2.F4() || ConnectionsManager.getInstance(cw1Var.getCurrentAccount()).getCurrentTime() - u87Var2.k.date >= cw1Var.getMessagesController().n4.Y0.f() || (!oe2.n0(cw1Var.e) && oe2.T(cw1Var.e)) || (chatFull = cw1Var.s8) == null || chatFull.participants_count > cw1Var.getMessagesController().n4.X0.f() || (u87Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || cw1Var.g4 == 3 || !u87Var2.z() || oe2.p0(cw1Var.e)) ? false : true;
                        if (cw1Var.e == null && !u87Var2.O3() && oe2.p0(cw1Var.e)) {
                            jm0Var2 = jm0Var;
                            if (oe2.A(cw1Var.getCurrentAccount(), cw1Var.e, 24)) {
                                viewGroup = fzbVar4;
                                long j2 = cw1Var.e.linked_monoforum_id;
                                u87Var2.a1();
                                if (!z2 && cw1Var.e == null && cw1Var.h == null && (user = cw1Var.f) != null && !mhc.D(user) && !mhc.B(cw1Var.f) && !mhc.u(cw1Var.f)) {
                                    user2 = cw1Var.f;
                                    if (!user2.bot && !mhc.C(user2.id) && (((userFull = cw1Var.t8) == null || !userFull.read_dates_private) && !cw1Var.W7() && u87Var2.P3() && u87Var2.q4() && !u87Var2.Z2() && !u87Var2.o4() && !u87Var2.n4() && !u87Var2.k.media_unread && !u87Var2.F4() && cw1Var.getConnectionsManager().getCurrentTime() - u87Var2.k.date < cw1Var.getMessagesController().n4.Z0.f() && !(u87Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                        z5 = true;
                                        TLRPC.User user32 = cw1Var.f;
                                        boolean z11 = ((user32 == null && (mhc.B(user32) || mhc.u(cw1Var.f))) || cw1Var.W7() || !u87Var2.Y2() || (u87Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                        boolean z102 = z5;
                                        dy5 J2 = dy5.J(fzbVar2, cw1Var.getResourceProvider(), null, !z2 || z4);
                                        if (z4) {
                                            u87Var3 = u87Var2;
                                            izbVar = izbVar3;
                                            arrayList = arrayList42;
                                            arrayList2 = arrayList52;
                                            cw1Var2 = cw1Var;
                                            im1Var = im1Var22;
                                            dy5Var = J2;
                                            z6 = z92;
                                            jm0Var3 = jm0Var2;
                                            if (z102) {
                                                dy5Var.r(new y97(izbVar.getContext(), 0, u87Var3, new azb(izbVar, (byte) 0), izbVar.a), sye.o(-1, 36));
                                                dy5Var.k();
                                            } else if (z11) {
                                                dy5Var.r(new y97(izbVar.getContext(), 1, u87Var3, new azb(izbVar, (byte) 2), izbVar.a), sye.o(-1, 36));
                                                dy5Var.k();
                                            }
                                        } else {
                                            ea7 ea7Var = new ea7(izbVar3.getContext(), cw1Var.getCurrentAccount(), u87Var2, cw1Var.e);
                                            FrameLayout frameLayout = new FrameLayout(izbVar3.getContext());
                                            frameLayout.addView(ea7Var, sye.c(36.0f, -1));
                                            dy5 M = J2.M();
                                            a8 a8Var = new a8(0, izbVar3.a, izbVar3.getContext(), true, false);
                                            a8Var.setItemHeight(44);
                                            u87Var3 = u87Var2;
                                            a8Var.j(qf6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                                            a8Var.getTextView().setPadding(qf6.a0 ? 0 : pl.M(40.0f), 0, qf6.a0 ? pl.M(40.0f) : 0, 0);
                                            FrameLayout frameLayout2 = new FrameLayout(izbVar3.getContext());
                                            LinearLayout linearLayout = new LinearLayout(izbVar3.getContext());
                                            uub.h(wtb.G8, stbVar, linearLayout);
                                            linearLayout.setOrientation(1);
                                            arrayList2 = arrayList52;
                                            cw1Var2 = cw1Var;
                                            mc9 a = ea7Var.a();
                                            frameLayout2.addView(a8Var);
                                            linearLayout.addView(frameLayout2);
                                            z6 = z92;
                                            linearLayout.addView(new j8(izbVar3.getContext(), stbVar), sye.o(-1, 8));
                                            frameLayout2.setOnClickListener(new kn8(J2, (byte) 1));
                                            im1Var = im1Var22;
                                            arrayList = arrayList42;
                                            jm0Var3 = jm0Var2;
                                            ezb ezbVar = new ezb(izbVar3, ea7Var, cw1Var2, a, linearLayout, J2, M);
                                            dy5Var = J2;
                                            izbVar = izbVar3;
                                            ea7Var.setOnClickListener(ezbVar);
                                            linearLayout.addView(a, sye.o(-1, -2));
                                            M.q(linearLayout);
                                            dy5Var.q(frameLayout);
                                            dy5Var.k();
                                        }
                                        size = arrayList32.size();
                                        for (i3 = 0; i3 < size; i3++) {
                                            dy5Var.b(((Integer) arrayList32.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new q49((Object) izbVar, (Object) im1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 28), false);
                                        }
                                        dy5Var.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                                        dy5Var.T(jm0Var3, h0e.k(stbVar), false);
                                        dy5Var.b0();
                                        ViewGroup viewGroup42 = dy5Var.F;
                                        izbVar.T = viewGroup42;
                                        viewGroup42.setPivotX(0.0f);
                                        izbVar.T.setPivotY(0.0f);
                                        viewGroup.addView(izbVar.T, sye.e(-2, -2, 51));
                                        viewGroup2 = izbVar.T;
                                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new dzb(izbVar, (byte) 0));
                                            izbVar.T.setOnTouchListener(new a7(izbVar, (byte) 17));
                                        }
                                        if (z6) {
                                            izbVar2 = izbVar;
                                            z7 = true;
                                        } else {
                                            cw1 cw1Var4 = cw1Var2;
                                            s99 s99Var = new s99((cw1Var2.getUserConfig().e() > cw1Var2.a() ? 1 : (cw1Var2.getUserConfig().e() == cw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, cw1Var2.getCurrentAccount(), izbVar.a, izbVar.getContext(), cw1Var4);
                                            s99Var.a = true;
                                            s99Var.setPadding(pl.M(4.0f) + (qf6.a0 ? 0 : 24), pl.M(4.0f), pl.M(4.0f) + (qf6.a0 ? 24 : 0), pl.M(22.0f));
                                            izbVar2 = izbVar;
                                            u87 u87Var6 = u87Var3;
                                            s99Var.setDelegate(new d5d(izbVar2, cw1Var4, u87Var6, s99Var, false, (byte) 16));
                                            izbVar2.Q = s99Var;
                                            viewGroup.addView(s99Var, sye.e(-2, (int) ((s99Var.getTopOffset() / pl.p) + 52.0f + 22.0f), 51));
                                            z7 = true;
                                            s99Var.m(u87Var6, cw1Var4.s8, true);
                                            izbVar2.Q.setTransitionProgress(1.0f);
                                        }
                                        izbVar2.e();
                                        izbVar2.d0 = new vu1(this, (byte) 5);
                                        izbVar2.show();
                                        return z7;
                                    }
                                }
                                z5 = false;
                                TLRPC.User user322 = cw1Var.f;
                                if (user322 == null) {
                                }
                                boolean z1022 = z5;
                                dy5 J22 = dy5.J(fzbVar2, cw1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                }
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                dy5Var.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                                dy5Var.T(jm0Var3, h0e.k(stbVar), false);
                                dy5Var.b0();
                                ViewGroup viewGroup422 = dy5Var.F;
                                izbVar.T = viewGroup422;
                                viewGroup422.setPivotX(0.0f);
                                izbVar.T.setPivotY(0.0f);
                                viewGroup.addView(izbVar.T, sye.e(-2, -2, 51));
                                viewGroup2 = izbVar.T;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z6) {
                                }
                                izbVar2.e();
                                izbVar2.d0 = new vu1(this, (byte) 5);
                                izbVar2.show();
                                return z7;
                            }
                        } else {
                            jm0Var2 = jm0Var;
                        }
                        viewGroup = fzbVar4;
                        if (!z2) {
                            user2 = cw1Var.f;
                            if (!user2.bot) {
                                z5 = true;
                                TLRPC.User user3222 = cw1Var.f;
                                if (user3222 == null) {
                                }
                                boolean z10222 = z5;
                                dy5 J222 = dy5.J(fzbVar2, cw1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                }
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                dy5Var.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                                dy5Var.T(jm0Var3, h0e.k(stbVar), false);
                                dy5Var.b0();
                                ViewGroup viewGroup4222 = dy5Var.F;
                                izbVar.T = viewGroup4222;
                                viewGroup4222.setPivotX(0.0f);
                                izbVar.T.setPivotY(0.0f);
                                viewGroup.addView(izbVar.T, sye.e(-2, -2, 51));
                                viewGroup2 = izbVar.T;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z6) {
                                }
                                izbVar2.e();
                                izbVar2.d0 = new vu1(this, (byte) 5);
                                izbVar2.show();
                                return z7;
                            }
                        }
                        z5 = false;
                        TLRPC.User user32222 = cw1Var.f;
                        if (user32222 == null) {
                        }
                        boolean z102222 = z5;
                        dy5 J2222 = dy5.J(fzbVar2, cw1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        dy5Var.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                        dy5Var.T(jm0Var3, h0e.k(stbVar), false);
                        dy5Var.b0();
                        ViewGroup viewGroup42222 = dy5Var.F;
                        izbVar.T = viewGroup42222;
                        viewGroup42222.setPivotX(0.0f);
                        izbVar.T.setPivotY(0.0f);
                        viewGroup.addView(izbVar.T, sye.e(-2, -2, 51));
                        viewGroup2 = izbVar.T;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        izbVar2.e();
                        izbVar2.d0 = new vu1(this, (byte) 5);
                        izbVar2.show();
                        return z7;
                    }
                }
                cw1Var = cw1Var3;
                fzbVar2 = fzbVar;
                i2 = 51;
                I.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                mm0 k22 = h0e.k(stbVar);
                jm0Var = izbVar3.G;
                I.T(jm0Var, k22, r11);
                I.b0();
                ViewGroup viewGroup322 = I.F;
                izbVar3.R = viewGroup322;
                viewGroup322.setPivotX(0.0f);
                izbVar3.R.setPivotY(0.0f);
                fzbVar4.addView(izbVar3.R, sye.e(-2, -2, i2));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                cw1Var.I6(u87Var, arrayList322, arrayList422, arrayList522);
                im1 im1Var222 = new im1(cw1Var, (byte) 10);
                u87Var2 = izbVar3.H;
                ArrayList arrayList622 = cw1Var.getMediaDataController().n;
                if (cw1Var.y()) {
                }
                if (u87Var2.l3()) {
                }
                boolean z922 = z3;
                if (!z2) {
                }
                if (cw1Var.e == null) {
                }
                jm0Var2 = jm0Var;
                viewGroup = fzbVar4;
                if (!z2) {
                }
                z5 = false;
                TLRPC.User user322222 = cw1Var.f;
                if (user322222 == null) {
                }
                boolean z1022222 = z5;
                dy5 J22222 = dy5.J(fzbVar2, cw1Var.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList322.size();
                while (i3 < size) {
                }
                dy5Var.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                dy5Var.T(jm0Var3, h0e.k(stbVar), false);
                dy5Var.b0();
                ViewGroup viewGroup422222 = dy5Var.F;
                izbVar.T = viewGroup422222;
                viewGroup422222.setPivotX(0.0f);
                izbVar.T.setPivotY(0.0f);
                viewGroup.addView(izbVar.T, sye.e(-2, -2, 51));
                viewGroup2 = izbVar.T;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                izbVar2.e();
                izbVar2.d0 = new vu1(this, (byte) 5);
                izbVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // gd2
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
        if (md2Var == null || document == null) {
            return;
        }
        cw1 cw1Var = this.a;
        if (cw1Var.getParentLayout() == null || !W1(md2Var)) {
            return;
        }
        boolean K3 = u87.K3(document);
        md2Var.setScrimBlockBounds(rectF);
        dy5 K = dy5.K(cw1Var, md2Var);
        K.b(R.drawable.msg_download, qf6.M0(K3 ? 2131745624 : 2131745644, null), new ko1(this, md2Var, document, (byte) 6), false);
        K.p = new xu1(md2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // gd2
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
        so5 so5Var;
        int i;
        int i2;
        so5 so5Var2;
        cw1 cw1Var = this.a;
        if (cw1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        so5Var = ((e) cw1Var).parentLayout;
        if (so5Var != null) {
            so5Var2 = ((e) cw1Var).parentLayout;
            if (((ActionBarLayout) so5Var2).w()) {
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
            if (oe2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) cw1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) cw1Var).currentAccount;
                zc4 zc4Var = new zc4(j, j2, 0, "open_channel", null, "channel_rec", null, wc4.g(i2), Utilities.b.nextLong());
                String i3 = wc4.i(i);
                if (i3 != null) {
                    wc4.e.postRunnable(new pc4(i3, zc4Var, b));
                }
            }
            cw1Var.presentFragment(new cw1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, cw1Var.getResourceProvider(), cw1Var.getParentActivity());
        uub.h(wtb.G8, cw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        a8 a8Var = new a8(cw1Var.getParentActivity(), false, false);
        a8Var.j(qf6.M0(2131747525, null), R.drawable.msg_channel, null);
        a8Var.setMinimumWidth(es7.p2);
        a8Var.setOnClickListener(new s91(this, (byte) 9));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(cw1Var.getParentActivity(), false, false);
        a8Var2.j(qf6.M0(2131746376, null), R.drawable.msg_addbot, null);
        a8Var2.setMinimumWidth(es7.p2);
        a8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, md2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        cw1 cw1Var2 = new cw1(bundle);
        cw1Var2.ia = true;
        cw1Var.presentFragmentAsPreviewWithMenu(cw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        cw1Var.p5();
    }

    @Override // gd2
    public final void G(md2 md2Var) {
        u87 messageObject = md2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.h6(true);
        cw1 cw1Var = this.a;
        cw1Var.getMessagesStorage().a2(u87.B0(messageObject.k), messageObject.k);
        cw1Var.getMessagesController().l4.g(messageObject, true, false);
        f(md2Var, true, false, true);
    }

    @Override // gd2
    public final boolean G0(md2 md2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean m3 = u87.m3(md2Var.getMessageObject().k);
        cw1 cw1Var = this.a;
        if (m3) {
            TLRPC.Message message = md2Var.getMessageObject().k;
            long n = vh3.n(message != null ? message.from_id : null);
            c41 b0 = c41.b0(cw1Var);
            i2 = ((e) cw1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, pl.U2(qf6.a0(null, null, 2131743724, vh3.k(i2, n)))).k(true);
            return false;
        }
        if (!md2Var.getMessageObject().q()) {
            TLRPC.Message message2 = md2Var.getMessageObject().k;
            long n2 = vh3.n(message2 != null ? message2.from_id : null);
            c41 b02 = c41.b0(cw1Var);
            i = ((e) cw1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, pl.U2(qf6.a0(null, null, 2131743725, vh3.k(i, n2)))).k(true);
            return false;
        }
        if (!cw1Var.getUserConfig().p()) {
            c41.b0(cw1Var).Q(R.raw.star_premium_2, 36, pl.P2(qf6.M0(2131743701, null), -1, 2, new vu1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = oe2.M(cw1Var.e, cw1Var.s8, true);
        final dda sendMessagesHelper = cw1Var.getSendMessagesHelper();
        final u87 messageObject = md2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(u87.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(u87.B0(messageObject.k));
        if (z) {
            tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() { // from class: oca
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                dda ddaVar = dda.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final pj7 messagesStorage = ddaVar.getMessagesStorage();
                    u87 u87Var = messageObject;
                    final long B0 = u87.B0(u87Var.k);
                    final int f1 = u87Var.f1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    vq3 vq3Var = messagesStorage.a;
                    final long j = M;
                    vq3Var.b(new Runnable() { // from class: vi7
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
                            pj7 pj7Var = pj7.this;
                            long j2 = B0;
                            int i4 = f1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = pj7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            u87.a6(pj7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = pj7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                u87.r5(TLdeserialize);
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
                                                    ve4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (pj7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (pj7Var.u0(5, j2)) {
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
                                if (pj7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = pj7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            ve4.g(e, true);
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
                                            u87.a6(pj7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = pj7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        ve4.g(e, true);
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
                    ddaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                pl.e3(new v84((Object) ddaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [mv1] */
    @Override // gd2
    public final void G1(md2 md2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = md2Var.getCurrentUser();
        cw1 cw1Var = this.a;
        if (!pl.E1(cw1Var.getParentActivity()) || (chat = cw1Var.e) == null || currentUser == null || oe2.V(chat)) {
            return;
        }
        ah7 messagesController = cw1Var.getMessagesController();
        long j = cw1Var.e.id;
        long j2 = currentUser.id;
        bm6 bm6Var = (bm6) messagesController.s1.f(j);
        if (bm6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) bm6Var.f(j2);
        e(md2Var, chatParticipant);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (vh3.n(r5) != r8.l6) goto L77;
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
    @Override // gd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(md2 md2Var, int i, float f, float f2, boolean z) {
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
        u87 u87Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        cw1 cw1Var = this.a;
        if (!b && !z) {
            aVar = ((e) cw1Var).actionBar;
            if ((aVar.B() || cw1Var.b8()) && !cw1Var.w9.y(md2Var.getMessageObject())) {
                cw1Var.Ra(md2Var, f, f2, !md2Var.E2(f));
                return;
            }
            return;
        }
        if (mhc.B(cw1Var.f)) {
            Z0(md2Var);
            return;
        }
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.f4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    zt2.v(null, 2131744244, c41.b0(cw1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = vh3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.f1();
                storyItem.messageType = 3;
                ocb.b(storyItem, cw1Var.f);
                cw1Var.getOrCreateStoryViewer().J(cw1Var.getParentActivity(), storyItem, fcb.a(cw1Var.A0));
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
                long j2 = cw1Var.l6;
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
                                    j2 = vh3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = vh3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = vh3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? cw1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == cw1Var.l6 || M0 == null || oe2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == cw1Var.l6 && (!oe2.c0(cw1Var.e) || !z3)) || j == Long.MAX_VALUE) && (cw1Var.g4 != 3 || ((u87Var = messageObject.C) != null && u87Var.Q1() == cw1Var.c()))) {
                                        int i2 = cw1Var.g4;
                                        if (i2 == 2 || i2 == 1) {
                                            cw1Var.p9.j(i);
                                            cw1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            cw1Var.k8 = bArr;
                                        } else if (num != null) {
                                            cw1Var.j8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                cw1Var.g8 = true;
                                                cw1Var.i8 = messageReplyHeader5.quote_text;
                                                cw1Var.l8 = r9;
                                                cw1Var.f8 = true;
                                            }
                                        }
                                        ob7 ob7Var = new ob7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!cw1Var.D0.O) {
                                            ob7Var.run();
                                            return;
                                        }
                                        cw1Var.G3 = false;
                                        cw1Var.Kb(false, true, false);
                                        cw1Var.nd(cw1Var.getMediaDataController().e0(), cw1Var.getMediaDataController().f1, cw1Var.getMediaDataController().k0());
                                        pl.f3(ob7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.H1 != null) {
                                        k11 k11Var = cw1Var.tc;
                                        if (k11Var != null) {
                                            k11Var.a(false);
                                            cw1Var.tc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        final iu iuVar = new iu(this, messageObject, md2Var);
                                        cw1Var.tc = iuVar;
                                        int f1 = messageObject.f1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (M02 = ah7.s1(launchActivity.P).M0(Long.valueOf(-j))) != null && oe2.c0(M02)) {
                                            iuVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: o46
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    iu iuVar2 = iuVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.C1;
                                                            iuVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.C1;
                                                            iuVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, f1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        iuVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = ah7.s1(launchActivity.P).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: o46
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        iu iuVar2 = iuVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.C1;
                                                                iuVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.C1;
                                                                iuVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, f1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) a10.g(1, arrayList) : null;
                                        if (eVar == null || ah7.s1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            pl.e3(new b46(launchActivity, bundle, bArr3, i, num2, str5, i3, j, iuVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.Q5()) {
                                TLRPC.Message message6 = messageObject.k;
                                c41.b0(cw1Var).Q(R.raw.error, 36, qf6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? oe2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745968 : !oe2.T(M0) ? 2131745969 : 2131745970, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                cw1Var.Yc(messageObject, true);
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
                    c41.b0(cw1Var).Q(R.raw.error, 36, qf6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? oe2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745968 : !oe2.T(M0) ? 2131745969 : 2131745970, null)).k(true);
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
                c41.b0(cw1Var).Q(R.raw.error, 36, qf6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? oe2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745968 : !oe2.T(M0) ? 2131745969 : 2131745970, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = cw1Var.l6;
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
            c41.b0(cw1Var).Q(R.raw.error, 36, qf6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? oe2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745968 : !oe2.T(M0) ? 2131745969 : 2131745970, null)).k(true);
        }
    }

    @Override // gd2
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        cw1 cw1Var = this.a;
        if (cw1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (cw1Var.getParentActivity() != null) {
            if (cw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                os1 os1Var = cw1Var.a0;
                u87 messageObject = md2Var.getMessageObject();
                u87 messageObject2 = md2Var.getMessageObject();
                er1 er1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                k11 k11Var = cw1Var.tc;
                if (k11Var != null) {
                    k11Var.a(true);
                    cw1Var.tc = null;
                }
                if (str == null || md2Var.getMessageObject() == null) {
                    cw1Var.tc = null;
                } else {
                    er1Var = new er1(cw1Var, md2Var.getMessageObject().f1(), str, md2Var, (byte) 1);
                    cw1Var.tc = er1Var;
                }
                os1Var.u0(keyboardButtonProto, messageObject, messageObject2, er1Var);
            }
        }
    }

    @Override // gd2
    public final void I1(md2 md2Var) {
        u87 messageObject = md2Var.getMessageObject();
        cw1 cw1Var = this.a;
        cw1Var.v5 = messageObject;
        cw1Var.C7();
    }

    @Override // gd2
    public final void J0(md2 md2Var) {
        int i;
        int i2;
        as1 as1Var;
        u87 primaryMessageObject = md2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            cw1 cw1Var = this.a;
            xr1 xr1Var = cw1Var.A0;
            if (xr1Var != null && (as1Var = cw1Var.C0) != null && as1Var.y < 0) {
                for (int childCount = xr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = cw1Var.A0.getChildAt(childCount);
                    cw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (!(childAt instanceof md2)) {
                            if (childAt instanceof fm1) {
                                i2 = cw1Var.h7(childAt);
                                break;
                            }
                        } else {
                            if (((md2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = cw1Var.h7(childAt);
                                break;
                            }
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            cw1Var.Zc(primaryMessageObject, false);
            gk5 gk5Var = cw1Var.P1;
            if (gk5Var != null) {
                gk5Var.f(true);
            }
            if (i < 0 || md2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            cw1Var.C0.g1(i, i2);
        }
    }

    @Override // gd2
    public final ij8 J1() {
        return this.a.Va;
    }

    @Override // gd2
    public final boolean K() {
        SparseArray[] sparseArrayArr = this.a.o6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // gd2
    public final void K0(md2 md2Var, float f, float f2) {
        this.a.Y5(md2Var, true, false, f, f2, false, false, false);
    }

    @Override // gd2
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new am2(str2, str, false), 0, spannableString.length(), 33);
        pl.g(spannableString);
        c41.b0(this.a).i(qf6.M0(2131751979, null)).j();
    }

    @Override // gd2
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
        u02 u02Var;
        cw1 cw1Var = this.a;
        if (!z && (u02Var = cw1Var.c4) != null) {
            u02Var.b(md2Var.getMessageObject(), characterStyle instanceof jec ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof hr4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        cw1Var.m6(characterStyle, z, md2Var.getMessageObject(), md2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // gd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L1(long j) {
        TLRPC.ChatFull N0;
        cw1 cw1Var = this.a;
        TLRPC.Chat chat = cw1Var.e;
        if (chat != null && !oe2.V(chat)) {
            ah7 messagesController = cw1Var.getMessagesController();
            long j2 = cw1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            bm6 bm6Var = (bm6) messagesController.s1.f(j2);
            if (bm6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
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

    @Override // gd2
    public final boolean M() {
        cw1 cw1Var = this.a;
        return mhc.B(cw1Var.f) || mhc.D(cw1Var.f);
    }

    @Override // gd2
    public final String M0(md2 md2Var) {
        cw1 cw1Var;
        int i;
        if (md2Var.getMessageObject() == null || (i = (cw1Var = this.a).pc) == 0 || i != md2Var.getMessageObject().f1() || cw1Var.qc != 3) {
            return null;
        }
        return cw1Var.sc;
    }

    @Override // gd2
    public final void M1(md2 md2Var, r88 r88Var) {
        TLRPC.Message message;
        if (md2Var == null) {
            r88Var.run();
            return;
        }
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject == null || ((messageObject.o4() && !messageObject.Z2()) || (message = messageObject.k) == null || message.rich_message == null)) {
            r88Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // gd2
    public final int N() {
        return this.a.g4;
    }

    @Override // gd2
    public final void N0(md2 md2Var) {
        float M;
        if (md2Var.getMessageObject().z3()) {
            Q0();
            return;
        }
        cw1 cw1Var = this.a;
        if (cw1Var.A3 || cw1Var.A0 == null || cw1Var.getParentActivity() == null || cw1Var.fragmentView == null) {
            return;
        }
        if (cw1Var.J2 == null) {
            int indexOfChild = cw1Var.m1.indexOfChild(cw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            gk5 x4 = cw1Var.x4(250.0f, 3, indexOfChild + 1, false);
            cw1Var.J2 = x4;
            x4.u(qf6.M0(2131749075, null));
        }
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = md2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = pl.M(22.0f);
                M = (messageObject.P3() || !md2Var.z9 || md2Var.k9 == null) ? M2 : pl.M(20.0f) + M2;
            } else {
                M = (md2Var.getMeasuredHeight() - Math.max(0, md2Var.getBottom() - ((View) md2Var.getParent()).getMeasuredHeight())) - pl.M(50.0f);
            }
            if (cw1Var.w7(md2Var, M) > pl.M(80.0f)) {
                cw1Var.J2.x(cw1Var.v7(md2Var, md2Var.getForwardNameCenterX()), cw1Var.w7(md2Var, M) - pl.M(4.0f), true);
            }
        }
    }

    @Override // gd2
    public final void N1(md2 md2Var) {
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.Z5();
        messageObject.M1 = true;
        md2Var.J1();
        md2Var.requestLayout();
        this.a.D0.M(messageObject, false, false);
    }

    @Override // gd2
    public final void O(md2 md2Var) {
        u87 primaryMessageObject = md2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.Zc(primaryMessageObject, false);
    }

    @Override // gd2
    public final int P(md2 md2Var) {
        dm8 dm8Var;
        cw1 cw1Var = this.a;
        if (!cw1Var.wd.f || (dm8Var = cw1Var.Fd) == null || dm8Var.n != md2Var || dm8Var.a.getWidth() <= 0) {
            return 0;
        }
        return cw1Var.Fd.a.getHeight();
    }

    @Override // gd2
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        u87 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (md2Var != null && pageBlock != null) {
            cw1 cw1Var = this.a;
            if (cw1Var.getParentActivity() != null && (messageObject = md2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    np9 np9Var = (np9) arrayList2.get(i);
                    if (np9Var instanceof aq9) {
                        arrayList.add(((aq9) np9Var).t0);
                    } else if (np9Var instanceof mq9) {
                        arrayList.add(((mq9) np9Var).t0);
                    } else if (np9Var instanceof sp9) {
                        ArrayList arrayList3 = ((sp9) np9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((hp9) obj).b);
                        }
                    } else if (np9Var instanceof eq9) {
                        ArrayList arrayList4 = ((eq9) np9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((hp9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, cw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new tu1(cw1Var, arrayList), null, 0L, 0L, 0L, true, new su1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // gd2
    public final void Q(md2 md2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cw1 cw1Var = this.a;
        if (cw1Var.getParentActivity() != null) {
            if (cw1Var.wa == null) {
                t69 t69Var = new t69(cw1Var.getParentActivity());
                cw1Var.wa = t69Var;
                cw1Var.m1.addView(t69Var, sye.e(-1, -1, 48));
            }
            t69 t69Var2 = cw1Var.wa;
            HashMap hashMap = t69Var2.a;
            ArrayList arrayList = t69Var2.c;
            arrayList.clear();
            int i = t69Var2.d;
            ygc h = ygc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = iw6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && ah7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ah7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !vh3.B(j3)) {
                        if (vh3.D(dialog.id)) {
                            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !mhc.v(X1) && !mhc.z(X1) && !mhc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !oe2.r0(M0) && ((!M0.gigagroup || oe2.N(M0)) && (!oe2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = t69.b(md2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && vh3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                s69 s69Var = new s69(t69Var2, md2Var, arrayList5, new s49(t69Var2, b, (byte) 10));
                s69Var.setBounds(0, 0, t69Var2.getMeasuredWidth(), t69Var2.getMeasuredHeight());
                s69Var.setCallback(t69Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, s69Var);
            }
        }
    }

    @Override // gd2
    public final void Q0() {
        cw1 cw1Var = this.a;
        cw1Var.i6();
        UndoView undoView = cw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, cw1Var.l6, null);
    }

    @Override // gd2
    public final boolean R1(u87 u87Var) {
        return !this.a.s.containsKey(u87Var);
    }

    @Override // gd2
    public final lw1 S() {
        return this.a.Jc;
    }

    @Override // gd2
    public final void T(u87 u87Var) {
        this.a.s.put(u87Var, Boolean.TRUE);
    }

    @Override // gd2
    public final void T0(md2 md2Var) {
        cw1 cw1Var = this.a;
        if (!cw1Var.getMessagesController().h5()) {
            qd qdVar = new qd(3, null, cw1Var.getParentActivity());
            qdVar.q(200L);
            cw1Var.getMessagesController().R0(new tt(this, qdVar, md2Var, (byte) 10));
        } else {
            if (md2Var.getMessageObject() != null) {
                md2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            md2Var.L3();
        }
    }

    @Override // gd2
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        u87 messageObject;
        if (chat == null) {
            return;
        }
        cw1 cw1Var = this.a;
        aVar = ((e) cw1Var).actionBar;
        if (aVar.B() || cw1Var.b8()) {
            cw1Var.Ra(md2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = md2Var.getMessageObject()) == null || u87.B0(messageObject.k) == 1271266957) {
            j(md2Var, chat, i, z);
        } else {
            cw1Var.Ea(vh3.n(messageObject.k.from_id));
        }
    }

    @Override // gd2
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        fr1 fr1Var;
        int i;
        oi7 oi7Var;
        u87 messageObject = md2Var.getMessageObject();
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
                        TLRPC.TL_message O5 = cw1.O5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            O5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            O5.attachPath = message.attachPath;
                        }
                        O5.media = tL_messageExtendedMedia.media;
                        O5.noforwards = true;
                        arrayList.add(new u87(messageObject.K1, O5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                cw1 cw1Var = this.a;
                r0.T1(null, cw1Var, cw1Var.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
                return;
            }
            return;
        }
        cw1 cw1Var2 = this.a;
        k11 k11Var = cw1Var2.tc;
        if (k11Var != null) {
            k11Var.a(true);
            cw1Var2.tc = null;
        }
        if (md2Var.getMessageObject() == null) {
            cw1Var2.tc = null;
            fr1Var = null;
        } else {
            fr1Var = new fr1(cw1Var2, md2Var.getMessageObject().f1(), md2Var, b);
            cw1Var2.tc = fr1Var;
        }
        i = ((e) this.a).currentAccount;
        c3b v = c3b.v(i, false);
        Objects.requireNonNull(fr1Var);
        cp1 cp1Var = new cp1(fr1Var, (byte) 10);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        stb F = c3b.F();
        if (messageObject == null || context == null) {
            oi7Var = null;
        } else {
            long B0 = u87.B0(messageObject.k);
            int f1 = messageObject.f1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = ah7.s1(v.a).j1(B0);
            tL_inputInvoiceMessage.msg_id = f1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = vx0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            oi7Var = new oi7((Object) v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new zu0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) cp1Var, (byte) 22)), (byte) 20);
        }
        if (oi7Var != null) {
            fr1Var.b = oi7Var;
            fr1Var.d();
        }
    }

    @Override // gd2
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(md2Var, reactionCount, z, f, f2);
    }

    @Override // gd2
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        cw1 cw1Var = this.a;
        cw1Var.getSendMessagesHelper().m0(true, md2Var.getMessageObject(), keyboardInlineButton, null, null, cw1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // gd2
    public final boolean V1(md2 md2Var, final TLRPC.User user) {
        char c;
        int i;
        wc0 b;
        int i2;
        ss1 ss1Var;
        rs1 rs1Var;
        final byte b2 = 0;
        if (!i()) {
            return false;
        }
        cw1 cw1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (cw1Var.e == null || ((ss1Var = cw1Var.d1) != null && ss1Var.getVisibility() == 0) || ((rs1Var = cw1Var.T) != null && rs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = cw1Var.e;
        ?? r4 = (chat == null || !(cw1Var.s4 == 0 || cw1Var.x4) || (oe2.T(chat) && !cw1Var.e.megagroup)) ? 0 : 1;
        cd0[] cd0VarArr = new cd0[r2 + 2 + r4];
        cd0VarArr[0] = cd0.d;
        cd0VarArr[1] = cd0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            cd0VarArr[2] = cd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            cd0VarArr[c] = cd0.r;
        }
        TLRPC.UserFull Y1 = cw1Var.getMessagesController().Y1(user.id);
        if (Y1 != null) {
            b = wc0.c(user, Y1, cd0VarArr);
            if (!qk4.i(b)) {
                i2 = ((e) cw1Var).classGuid;
                b = wc0.b(user, i2, cd0VarArr);
            }
        } else {
            i = ((e) cw1Var).classGuid;
            b = wc0.b(user, i, cd0VarArr);
        }
        if (qk4.i(b)) {
            qk4.t().J((ViewGroup) cw1Var.fragmentView, cw1Var.Da, b, new qe((Object) this, (Object) md2Var, (Object) user, (byte) 15));
            return true;
        }
        dy5 K = dy5.K(cw1Var, md2Var);
        K.b(R.drawable.msg_openprofile, qf6.M0(2131747500, null), new Runnable(this) { // from class: av1
            public final /* synthetic */ mv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                mv1 mv1Var = this.b;
                switch (b5) {
                    case 0:
                        mv1Var.n(user2, false);
                        break;
                    case 1:
                        mv1Var.c(user2);
                        break;
                    default:
                        mv1Var.a.Ca(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, qf6.M0(2131745314, null), new ko1(this, md2Var, user, (byte) 7), false);
        K.l(R.drawable.msg_mention, qf6.M0(2131748352, null), new Runnable(this) { // from class: av1
            public final /* synthetic */ mv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                mv1 mv1Var = this.b;
                switch (b5) {
                    case 0:
                        mv1Var.n(user2, false);
                        break;
                    case 1:
                        mv1Var.c(user2);
                        break;
                    default:
                        mv1Var.a.Ca(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, qf6.M0(2131753743, null), new Runnable(this) { // from class: av1
            public final /* synthetic */ mv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                mv1 mv1Var = this.b;
                switch (b5) {
                    case 0:
                        mv1Var.n(user2, false);
                        break;
                    case 1:
                        mv1Var.c(user2);
                        break;
                    default:
                        mv1Var.a.Ca(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -pl.M(48.0f));
        K.c0();
        return true;
    }

    @Override // gd2
    public final void W(md2 md2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        cw1 cw1Var = this.a;
        aVar = ((e) cw1Var).actionBar;
        boolean z = true;
        if (aVar.B() || cw1Var.b8()) {
            cw1Var.Ra(md2Var, f, f2, true);
            return;
        }
        if (md2Var != null && md2Var.getMessageObject() != null && md2Var.getMessageObject().r4()) {
            q1(md2Var, 10);
            return;
        }
        if (!oe2.c0(cw1Var.e) && !cw1Var.j8()) {
            z = false;
        }
        n(user, z);
    }

    @Override // gd2
    public final boolean W1(md2 md2Var) {
        u87 messageObject = md2Var == null ? null : md2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        cw1 cw1Var = this.a;
        return (cw1Var.g4 == 1 || cw1Var.Z7() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // gd2
    public final void X0(md2 md2Var) {
        int i;
        lg2 lg2Var;
        p87 p87Var;
        int i2;
        cw1 cw1Var = this.a;
        t69 t69Var = cw1Var.wa;
        if (t69Var != null) {
            HashMap hashMap = t69Var.a;
            s69 s69Var = (s69) hashMap.get(t69.b(md2Var));
            u31 u31Var = null;
            u87 u87Var = s69Var != null ? s69Var.F : null;
            s69 s69Var2 = (s69) cw1Var.wa.a.get(t69.b(md2Var));
            long j = (s69Var2 == null || (i2 = s69Var2.S) == -1) ? 0L : s69Var2.x[i2].d;
            if (u87Var != null && j != 0) {
                Activity parentActivity = cw1Var.getParentActivity();
                i = ((e) cw1Var).currentAccount;
                if (!rj.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (u87Var.d1() == 0 || (p87Var = (p87) cw1Var.P6.f(u87Var.d1())) == null) ? null : p87Var.d;
                    if (arrayList == null) {
                        arrayList = en4.t(u87Var);
                    }
                    boolean z = j == ygc.h(ygc.t0).n;
                    long j2 = j;
                    lg2 lg2Var2 = new lg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        lg2Var2.run();
                        lg2Var = null;
                    } else {
                        lg2Var = lg2Var2;
                    }
                    u31Var = c41.v(cw1Var.getParentActivity(), cw1Var, null, 1, j2, 1, cw1Var.getThemedColor(wtb.wj), cw1Var.getThemedColor(wtb.yj), 5000, false, lg2Var);
                    u31Var.k = true;
                    u31Var.k(u31Var.e instanceof f31);
                }
            }
            s69 s69Var3 = (s69) hashMap.get(t69.b(md2Var));
            if (s69Var3 != null) {
                if (u31Var == null) {
                    s69Var3.S = -1;
                    s69Var3.d();
                    return;
                }
                y21 y21Var = u31Var.e;
                if (!(y21Var instanceof b31)) {
                    s69Var3.d();
                    return;
                }
                b31 b31Var = (b31) y21Var;
                s69Var3.X = b31Var;
                b31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = s69Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(s69Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // gd2
    public final void Y(int i) {
        int i2;
        SpannableStringBuilder U2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        cw1 cw1Var = this.a;
        try {
            if (i == 0) {
                cw1Var.t5();
                nt1 nt1Var = cw1Var.O3;
                if (nt1Var != null) {
                    nt1Var.l(0L, 84, null, new vu1(this, b3));
                    cw1Var.O3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = qf6.x(cw1Var.getMessagesController().K3, true);
                if (cw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) cw1Var).currentAccount;
                    U2 = pl.U2(qf6.G(s8c.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) cw1Var).currentAccount;
                    U2 = pl.U2(qf6.G(s8c.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                c41.b0(cw1Var).G(R.raw.transcribe, 6, U2).k(true);
                cw1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = qf6.x(cw1Var.getMessagesController().K3, true);
                c41 b0 = c41.b0(cw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) pl.U2(qf6.G(cw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? pl.P2(qf6.M0(2131743607, null), -1, 0, new vu1(this, b2), null) : cw1Var.getMessagesController().K3 <= 0 ? "" : pl.P2(qf6.a0(null, null, 2131743606, x2), -1, 0, new vu1(this, b), null));
                b0.getClass();
                b31 b31Var = new b31(b0.X(), b0.c);
                b31Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                b31Var.b.setText(append);
                b31Var.b.setSingleLine(false);
                b31Var.b.setMaxLines(6);
                b0.b(b31Var, 7000).k(true);
                wx0.E.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // gd2
    public final boolean Z() {
        return this.a.g4 == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (oe2.t0(r1) != false) goto L82;
     */
    @Override // gd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(md2 md2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        p87 p87Var;
        int i4;
        cw1 cw1Var = this.a;
        if (cw1Var.getParentActivity() == null) {
            return;
        }
        j7c j7cVar = cw1Var.g2;
        boolean z = true;
        if (j7cVar != null && cw1Var.s4 == 0 && (md2Var.o6 || md2Var.p6)) {
            j7cVar.k(md2Var.getMessageObject().Z1(), true);
            return;
        }
        if (cw1Var.getMessagesController().x2()) {
            i4 = ((e) cw1Var).currentAccount;
            i5.b(i4);
            return;
        }
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            os1Var.V();
        }
        u87 messageObject = md2Var.getMessageObject();
        int i5 = cw1Var.g4;
        if (i5 == 2) {
            cw1Var.p9.j(messageObject.f1());
            cw1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && cw1Var.d4 == 2) || !((!mhc.B(cw1Var.f) && !mhc.D(cw1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (mhc.B(cw1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                cw1Var.pa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (cw1Var.g4 == 7 && cw1Var.d4 == 2) {
                cw1Var.ua(messageObject);
                return;
            } else {
                cw1Var.va(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.d1() == 0 || (p87Var = (p87) cw1Var.P6.f(messageObject.d1())) == null) ? null : p87Var.d;
        if (arrayList == null) {
            arrayList = en4.t(messageObject);
        }
        if (cw1Var.getMessagesController().l5()) {
            int i6 = messageObject.K1;
            if (!messageObject.r4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = u87.B0(message2);
                TLRPC.Chat M0 = ah7.s1(i6).M0(Long.valueOf(-B0));
                if (M0 == null || !M0.noforwards) {
                    if (B0 >= 0 || !oe2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = vh3.n(peer);
                            TLRPC.Chat M02 = ah7.s1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (oe2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    cw1Var.showDialog(new gv1(this, cw1Var.getParentActivity(), cw1Var, arrayList, oe2.T(cw1Var.e), z2, cw1Var.Da, z2, messageObject));
                    Activity parentActivity = cw1Var.getParentActivity();
                    i2 = ((e) cw1Var).classGuid;
                    pl.i3(parentActivity, i2);
                    cw1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        cw1Var.showDialog(new gv1(this, cw1Var.getParentActivity(), cw1Var, arrayList, oe2.T(cw1Var.e), z22, cw1Var.Da, z22, messageObject));
        Activity parentActivity2 = cw1Var.getParentActivity();
        i2 = ((e) cw1Var).classGuid;
        pl.i3(parentActivity2, i2);
        cw1Var.fragmentView.requestLayout();
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        cw1 cw1Var = this.a;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            CharSequence fieldText = os1Var.getFieldText();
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
            String K = oe2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                cw1Var.a0.setFieldText(spannableStringBuilder);
                pl.f3(new vu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // gd2
    public final CharacterStyle a0(md2 md2Var) {
        cw1 cw1Var;
        int i;
        if (md2Var.getMessageObject() == null || (i = (cw1Var = this.a).pc) == 0 || i != md2Var.getMessageObject().f1() || cw1Var.qc != 1) {
            return null;
        }
        return cw1Var.rc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gd2
    public final void a2(md2 md2Var, float f, float f2) {
        u87 messageObject = md2Var.getMessageObject();
        int i = messageObject.D;
        cw1 cw1Var = this.a;
        if (i != 16) {
            cw1Var.Y5(md2Var, true, false, f, f2, messageObject.J3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = cw1Var.f;
            if (user != null) {
                boolean J4 = messageObject.J4();
                TLRPC.UserFull userFull = cw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                brc.m(user, J4, i2, cw1Var.getParentActivity(), cw1Var.getMessagesController().Y1(cw1Var.f.id), cw1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(cw1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(vh3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
        qd qdVar = new qd(3, null, cw1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = cw1Var.getMessagesController().n4.G3.f();
        qdVar.setOnCancelListener(new fu0(this, cw1Var.getConnectionsManager().sendRequest(getgroupcall, new go0((Object) this, (Object) qdVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        qdVar.q(600L);
    }

    @Override // gd2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        cw1 cw1Var = this.a;
        aVar = ((e) cw1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) cw1Var).actionBar;
        if (aVar2.B() || cw1Var.b8()) {
            return false;
        }
        z = ((e) cw1Var).inPreviewMode;
        return !z;
    }

    @Override // gd2
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject != null) {
            int a = tn8.a(messageObject);
            boolean a2 = a0e.a(a, 7);
            cw1 cw1Var = this.a;
            if (a2) {
                c41.b0(cw1Var).Q(R.raw.e_hand_2, 36, tn8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                cw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                md2Var.c0(true);
                return;
            }
            if (cw1Var.getParentActivity() != null) {
                if (cw1Var.C2 == null) {
                    int indexOfChild = cw1Var.m1.indexOfChild(cw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    gk5 x4 = cw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    cw1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<ld2> pollButtons = md2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        ld2 ld2Var = pollButtons.get(i4);
                        float y = ((md2Var.getY() + ld2Var.b) - pl.M(4.0f)) - cw1Var.R9;
                        cw1Var.F2 = pl.M(13.3f) + ld2Var.a;
                        int A = a10.A(6.0f, ld2Var.b, i3);
                        cw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = cw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        cw1Var.A0.A0(0, (int) f, null);
                        cw1Var.E2 = md2Var;
                        return;
                    }
                }
                cw1Var.pc(md2Var, i, i2, i3);
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        cw1 cw1Var = this.a;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            CharSequence fieldText = os1Var.getFieldText();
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
            String p = mhc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(en4.o(mhc.k(user, false), " "));
                spannableString.setSpan(new jec(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            cw1Var.a0.setFieldText(spannableStringBuilder);
            pl.f3(new vu1(this, (byte) 7), 200L);
        }
    }

    @Override // gd2
    public final boolean c0() {
        boolean z;
        cw1 cw1Var = this.a;
        if (cw1Var.b8()) {
            return false;
        }
        z = ((e) cw1Var).inPreviewMode;
        return !z;
    }

    @Override // gd2
    public final void d() {
        this.a.m1.getClass();
    }

    @Override // gd2
    public final void d0(u87 u87Var) {
        if (u87.L4(u87Var.k)) {
            this.a.Eb(u87Var, true);
        }
    }

    @Override // gd2
    public final void d2() {
        this.a.P7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(md2 md2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        stb stbVar;
        TLRPC.User currentUser = md2Var.getCurrentUser();
        cw1 cw1Var = this.a;
        cw1Var.getUserConfig().f();
        if (!pl.E1(cw1Var.getParentActivity()) || (chat = cw1Var.e) == null || currentUser == null || oe2.V(chat)) {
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
                z = channelParticipant.promoted_by == cw1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == cw1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = cw1Var.getParentActivity();
                i = ((e) cw1Var).currentAccount;
                long j = -cw1Var.e.id;
                stbVar = ((e) cw1Var).resourceProvider;
                ppb.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, stbVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (oe2.T(cw1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    cw1Var.getMessagesController();
                    tL_channels_getParticipant.channel = ah7.i1(cw1Var.e);
                    tL_channels_getParticipant.participant = cw1Var.getMessagesController().j1(currentUser.id);
                    cw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new qc(b), new hg2((Object) this, (Object) md2Var, (byte) 7));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == cw1Var.getUserConfig().e();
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
        Activity parentActivity2 = cw1Var.getParentActivity();
        i = ((e) cw1Var).currentAccount;
        long j2 = -cw1Var.e.id;
        stbVar = ((e) cw1Var).resourceProvider;
        ppb.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, stbVar);
    }

    @Override // gd2
    public final void e2(md2 md2Var) {
        cw1 cw1Var = this.a;
        cw1Var.Wa.k(md2Var, cw1Var, true);
        cw1Var.A0.M0(false);
    }

    public final void f(md2 md2Var, boolean z, boolean z2, boolean z3) {
        u87 primaryMessageObject;
        int i;
        int i2;
        as1 as1Var;
        if (md2Var == null || (primaryMessageObject = md2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        cw1 cw1Var = this.a;
        xr1 xr1Var = cw1Var.A0;
        if (xr1Var != null && (as1Var = cw1Var.C0) != null && as1Var.y < 0) {
            for (int childCount = xr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = cw1Var.A0.getChildAt(childCount);
                cw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (!(childAt instanceof md2)) {
                        if (childAt instanceof fm1) {
                            i2 = cw1Var.h7(childAt);
                            break;
                        }
                    } else {
                        if (((md2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = cw1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && md2Var.getCurrentMessagesGroup() == null) {
            as1 as1Var2 = cw1Var.C0;
            if (z3) {
                cw1Var.A0.getClass();
                as1Var2.h1(RecyclerView.S(md2Var), md2Var.getTop() - ((int) cw1Var.R9), false);
            } else {
                as1Var2.g1(i, i2);
            }
        }
        cw1Var.c1 = z2;
        cw1Var.Zc(primaryMessageObject, false);
        cw1Var.c1 = false;
    }

    @Override // gd2
    public final void f1(md2 md2Var, float f, float f2) {
        s69 s69Var;
        t69 t69Var = this.a.wa;
        if (t69Var == null || (s69Var = (s69) t69Var.a.get(t69.b(md2Var))) == null) {
            return;
        }
        p69[] p69VarArr = s69Var.x;
        RectF rectF = s69Var.r;
        if (s69Var.N) {
            float f3 = (f - rectF.left) + s69Var.V;
            float f4 = (f2 - rectF.top) + s69Var.W;
            int b = (((float) (-pl.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : yze.b((int) Math.floor((f3 - (pl.M(9.0f) - (pl.M(11.0f) / 2.0f))) / pl.M(53.0f)), 0, p69VarArr.length - 1);
            if (s69Var.S != b) {
                s69Var.a.performHapticFeedback(3, 1);
                s69Var.S = b;
                int i = 0;
                while (i < p69VarArr.length) {
                    p69 p69Var = p69VarArr[i];
                    boolean z = b == i;
                    if (p69Var.p != z) {
                        ValueAnimator valueAnimator = p69Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        p69Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(p69Var.o, z ? 1.0f : 0.0f);
                        p69Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        p69Var.n.addUpdateListener(p69Var);
                        p69Var.n.setInterpolator(r69.a);
                        p69Var.n.start();
                    }
                    p69 p69Var2 = p69VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (p69Var2.m != z2) {
                        ValueAnimator valueAnimator2 = p69Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        p69Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(p69Var2.l, z2 ? 1.0f : 0.0f);
                        p69Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        p69Var2.k.addUpdateListener(p69Var2);
                        p69Var2.k.setInterpolator(r69.a);
                        p69Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // gd2
    public final boolean g() {
        return false;
    }

    @Override // gd2
    public final void g0(String str) {
        cw1 cw1Var = this.a;
        ss1 ss1Var = cw1Var.d1;
        if (ss1Var == null || ss1Var.getVisibility() != 0) {
            rs1 rs1Var = cw1Var.T;
            if ((rs1Var == null || rs1Var.getVisibility() != 0) && cw1Var.a0 != null && str != null && str.length() > 0) {
                cw1Var.a0.setFieldText("@" + str + " ");
                cw1Var.a0.n1();
            }
        }
    }

    @Override // gd2
    public final void h() {
        org.telegram.messenger.a.t();
        boolean z = e21.a;
        org.telegram.messenger.a.q();
        l11.u(this.a.getParentActivity(), e21.g);
    }

    @Override // gd2
    public final void h0(md2 md2Var, int i) {
        boolean z = md2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        cw1 cw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) md2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (cw1Var.l6 != j) {
                cw1Var.presentFragment(cw1.ga(j));
            } else {
                cw1Var.p1.e(false, false);
            }
        }
        if (md2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            cw1Var.presentFragment(ProfileActivity.Q2(((TLRPC.TL_messageMediaGiveawayResults) md2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // gd2
    public final void h1(md2 md2Var) {
        dm8 dm8Var = this.a.Fd;
        if (dm8Var == null || dm8Var.n != md2Var) {
            return;
        }
        dm8Var.x.getClass();
    }

    @Override // gd2
    public final void h2(md2 md2Var, boolean z, boolean z2) {
        f(md2Var, z, true, z2);
    }

    public final boolean i() {
        cw1 cw1Var = this.a;
        if (mhc.D(cw1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = cw1Var.e;
        if (chat != null) {
            return !oe2.T(chat) || cw1Var.e.megagroup;
        }
        return false;
    }

    @Override // gd2
    public final boolean i1() {
        cw1 cw1Var = this.a;
        return cw1Var.m1.getMeasuredWidth() > cw1Var.m1.getMeasuredHeight();
    }

    @Override // gd2
    public final boolean i2(int i) {
        boolean z;
        so5 so5Var;
        so5 so5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        cw1 cw1Var = this.a;
        z = ((e) cw1Var).inPreviewMode;
        if (!z || !cw1Var.ia) {
            return !b();
        }
        so5Var = ((e) cw1Var).parentLayout;
        if (so5Var != null) {
            so5Var2 = ((e) cw1Var).parentLayout;
            ((ActionBarLayout) so5Var2).p();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(md2 md2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        fr1 fr1Var;
        fr1 fr1Var2;
        zc4 zc4Var;
        cw1 cw1Var = this.a;
        TLRPC.Chat chat2 = cw1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                sr1 sr1Var = cw1Var.p1;
                if (sr1Var != null && i == 0) {
                    sr1Var.e(false, false);
                    return;
                } else {
                    if (md2Var.getMessageObject() != null) {
                        cw1Var.k(i, md2Var.getMessageObject().f1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !cw1Var.j8()) {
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
        u02 u02Var = cw1Var.c4;
        if (u02Var != null) {
            u87 messageObject = md2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.f1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = u02Var.r.getCurrentAccount();
                    String str = u02Var.y;
                    long B0 = u87.B0(messageObject.k);
                    int f1 = messageObject.f1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = wc4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        zc4Var = null;
                    } else {
                        zc4Var = new zc4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        zc4Var.k = B0;
                        zc4Var.l = f1;
                    }
                    if (zc4Var != null) {
                        bj2 bj2Var = wc4.g;
                        he heVar = new he(currentAccount, (Object) zc4Var, (byte) 24);
                        bj2Var.b = bundle;
                        bj2Var.c = heVar;
                    }
                }
            }
        }
        if (z) {
            k11 k11Var = cw1Var.tc;
            if (k11Var != null) {
                k11Var.a(true);
                cw1Var.tc = null;
            }
            if (md2Var != null && md2Var.getMessageObject() != null) {
                fr1Var2 = new fr1(cw1Var, md2Var.getMessageObject().f1(), md2Var, (byte) 0);
                cw1Var.tc = fr1Var2;
                if (cw1Var.getMessagesController().C(bundle, cw1Var, md2Var.getMessageObject(), fr1Var2)) {
                    return;
                }
                cw1 cw1Var2 = new cw1(bundle);
                if (fr1Var2 == null || i2 == 0) {
                    cw1Var.presentFragment(cw1Var2);
                    return;
                }
                fr1 fr1Var3 = fr1Var2;
                pl.f3(new ob7((Object) this, (Object) fr1Var3, (Object) chat, i2, (Object) cw1Var2, (byte) 9), 5000L);
                fr1Var3.d();
                return;
            }
            fr1Var = null;
            cw1Var.tc = null;
        } else {
            fr1Var = null;
        }
        fr1Var2 = fr1Var;
        if (cw1Var.getMessagesController().C(bundle, cw1Var, md2Var.getMessageObject(), fr1Var2)) {
        }
    }

    @Override // gd2
    public final void j0(md2 md2Var) {
        u87 messageObject = md2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = qf6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = qf6.M0(2131746308, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        u87.d(spannableStringBuilder, false);
        p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
        cw1 cw1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((m87) arrayList.get(i)).l & 1) != 0) {
                    u87 u87Var = (u87) currentMessagesGroup.d.get(i);
                    if (u87Var != messageObject) {
                        int childCount = cw1Var.A0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = cw1Var.A0.getChildAt(i2);
                            if (childAt instanceof md2) {
                                md2 md2Var2 = (md2) childAt;
                                if (u87Var.T(md2Var2.getMessageObject())) {
                                    md2Var = md2Var2;
                                }
                            }
                        }
                        messageObject = u87Var;
                    }
                } else {
                    i++;
                }
            }
        }
        cw1Var.kc(messageObject, spannableStringBuilder, 1);
        md2Var.K3(1, false, true);
    }

    @Override // gd2
    public final boolean j1(u87 u87Var) {
        lu1 lu1Var;
        cw1 cw1Var = this.a;
        if (cw1Var.Ab != 0 && u87Var.f1() == cw1Var.Ab && u87.B0(u87Var.k) == cw1Var.l6 && cw1Var.g4 == 0) {
            return true;
        }
        return (u87.B0(u87Var.k) == 1271266957 || ((lu1Var = cw1Var.D0) != null && lu1Var.O)) && cw1Var.g4 != 7;
    }

    @Override // gd2
    public final boolean j2(md2 md2Var, u87 u87Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        u3a u3aVar;
        gk5 gk5Var;
        u02 u02Var;
        boolean z;
        long j2;
        u02 u02Var2;
        if (u87Var.S4() || u87Var.g4()) {
            v3a v3aVar = this.a.ya;
            if (v3aVar == null || v3aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!u87Var.P3()) {
                            c41.b0(this.a).w(R.drawable.tooltip_sound, qf6.M0(2131743149, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new v3a(this.a.getParentActivity());
                v3a v3aVar2 = this.a.ya;
                hn1 Eb = !u87Var.P3() ? this.a.Eb(u87Var, true) : null;
                lg2 Db = !u87Var.P3() ? this.a.Db(u87Var) : null;
                Activity activity = v3aVar2.a;
                t3a t3aVar = v3aVar2.c;
                v3aVar2.Y = Eb;
                v3aVar2.Z = Db;
                u3a u3aVar2 = v3aVar2.O;
                if (u3aVar2 != null) {
                    t3aVar.removeView(u3aVar2);
                    v3aVar2.O = null;
                }
                v3aVar2.P = md2Var;
                u87 messageObject = md2Var.getMessageObject();
                v3aVar2.N = messageObject;
                v3aVar2.T = messageObject != null && messageObject.h4();
                md2 md2Var2 = v3aVar2.P;
                v3aVar2.M = md2Var2 != null ? md2Var2.getResourcesProvider() : null;
                if (v3aVar2.P != null) {
                    v3aVar2.U = 0.0f;
                    v3aVar2.V = md2Var.n;
                    if (md2Var.getParent() instanceof View) {
                        View view = (View) md2Var.getParent();
                        v3aVar2.U = view.getY() + v3aVar2.U;
                        v3aVar2.V = view.getY() + v3aVar2.V;
                    }
                    int width = v3aVar2.P.getWidth();
                    int height = v3aVar2.P.getHeight();
                    if (v3aVar2.T) {
                        height = Math.min(pl.M(360.0f), Math.min(width, pl.q.y));
                    }
                    v3aVar2.L = height - v3aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / pl.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = t3aVar;
                    u3a u3aVar3 = new u3a(v3aVar2, v3aVar2.getContext(), ygc.t0, v3aVar2.P.getResourcesProvider(), width, i2);
                    v3aVar2.O = u3aVar3;
                    v3aVar2.P.u0(u3aVar3);
                    v3aVar2.O.t0(v3aVar2.P);
                    v3aVar2.O.setDelegate(new lpf((byte) 25));
                    u3a u3aVar4 = v3aVar2.O;
                    u87 u87Var2 = v3aVar2.N;
                    p87 currentMessagesGroup = v3aVar2.P.getCurrentMessagesGroup();
                    md2 md2Var3 = v3aVar2.P;
                    u3aVar4.z3(u87Var2, currentMessagesGroup, md2Var3.G, md2Var3.F, false, false);
                    if (!v3aVar2.T) {
                        m50 m50Var = new m50();
                        v3aVar2.W = m50Var;
                        u3a u3aVar5 = v3aVar2.O;
                        m50Var.i = u3aVar5;
                        u3aVar5.Mc = m50Var;
                        if (u3aVar5.getSeekBarWaveform() != null) {
                            i4a seekBarWaveform = v3aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = v3aVar2.s;
                            md2 md2Var4 = seekBarWaveform.n;
                            if (md2Var4 != null) {
                                md2Var4.invalidate();
                            }
                        }
                    }
                    v3aVar2.I = false;
                    viewGroup.addView(v3aVar2.O, new FrameLayout.LayoutParams(v3aVar2.P.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = t3aVar;
                    i = 360;
                }
                TextureView textureView = v3aVar2.Q;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    v3aVar2.Q = null;
                }
                if (v3aVar2.T) {
                    v3aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    v3aVar2.Q = textureView2;
                    viewGroup.addView(textureView2, 0, sye.c(i, i));
                }
                mlc mlcVar = MediaController.z().j0;
                if (mlcVar != null) {
                    mlcVar.f0();
                }
                mlc mlcVar2 = v3aVar2.x;
                if (mlcVar2 != null) {
                    mlcVar2.f0();
                    v3aVar2.x.l0();
                    v3aVar2.x = null;
                }
                md2 md2Var5 = v3aVar2.P;
                if (md2Var5 != null && md2Var5.getMessageObject() != null) {
                    qe4.H(v3aVar2.P.getMessageObject().K1);
                    File J = qe4.J(v3aVar2.P.getMessageObject().F0());
                    if (J != null && !J.exists()) {
                        J = new File(J.getPath() + ".enc");
                    }
                    if (J == null || !J.exists()) {
                        qe4.H(v3aVar2.P.getMessageObject().K1);
                        J = qe4.O(v3aVar2.P.getMessageObject().k, false, true);
                        if (J != null && !J.exists()) {
                            J = new File(J.getPath() + ".enc");
                        }
                    }
                    if ((J == null || !J.exists()) && v3aVar2.P.getMessageObject().k.attachPath != null) {
                        J = new File(v3aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (J != null && J.exists()) {
                        mlc mlcVar3 = new mlc();
                        v3aVar2.x = mlcVar3;
                        mlcVar3.K = new yt8(v3aVar2, (byte) 13);
                        if (v3aVar2.W != null) {
                            mlcVar3.L = new gw8((Object) v3aVar2, (byte) 12);
                        }
                        if (v3aVar2.T) {
                            mlcVar3.z0(v3aVar2.Q);
                        }
                        v3aVar2.x.i0(Uri.fromFile(J), "other");
                        v3aVar2.x.g0();
                        fv3 fv3Var = v3aVar2.F;
                        if (fv3Var != null) {
                            fv3Var.s = v3aVar2.x;
                            fv3Var.a();
                        }
                    }
                    cw1 cw1Var = this.a;
                    cw1Var.showDialog(cw1Var.ya);
                    return false;
                }
                gk5 gk5Var2 = v3aVar2.y;
                if (gk5Var2 != null) {
                    viewGroup.removeView(gk5Var2);
                    v3aVar2.y = null;
                }
                u87 u87Var3 = v3aVar2.N;
                boolean z2 = u87Var3 != null && u87Var3.P3();
                u87 u87Var4 = v3aVar2.N;
                if (u87Var4 != null && u87.B0(u87Var4.k) != ygc.h(v3aVar2.N.K1).e()) {
                    gk5 gk5Var3 = new gk5(activity, 3);
                    v3aVar2.y = gk5Var3;
                    gk5Var3.q(true);
                    if (z2) {
                        long B0 = u87.B0(v3aVar2.N.k);
                        u87 u87Var5 = v3aVar2.N;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User X1 = ah7.s1(u87Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = mhc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = ah7.s1(u87Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        v3aVar2.y.u(pl.U2(qf6.a0(null, null, v3aVar2.T ? 2131743229 : 2131743150, str)));
                    } else {
                        v3aVar2.y.u(pl.U2(qf6.M0(v3aVar2.T ? 2131743230 : 2131743151, null)));
                    }
                    v3aVar2.y.r(12.0f);
                    v3aVar2.y.setPadding(pl.M((z2 || v3aVar2.P.G) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = v3aVar2.T;
                    gk5 gk5Var4 = v3aVar2.y;
                    if (z3) {
                        gk5Var4.p(0.5f, 0.0f);
                        gk5Var = v3aVar2.y;
                        gk5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        gk5Var4.p(0.0f, pl.M(34.0f));
                        gk5Var = v3aVar2.y;
                        gk5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    gk5Var.v(14.0f);
                    gk5 gk5Var5 = v3aVar2.y;
                    gk5Var5.h = gk5.a(gk5Var5.getText(), v3aVar2.y.getTextPaint());
                    boolean z4 = v3aVar2.T;
                    gk5 gk5Var6 = v3aVar2.y;
                    md2 md2Var6 = v3aVar2.P;
                    if (z4) {
                        viewGroup.addView(gk5Var6, sye.d((int) ((md2Var6.getWidth() / pl.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((v3aVar2.P.getHeight() + v3aVar2.L) / pl.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(gk5Var6, sye.d((int) ((md2Var6.getWidth() / pl.p) * 0.6f), 150.0f, 17, ((((v3aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + v3aVar2.P.getBoundsLeft()) / pl.p) + 1.0f, ((-75.0f) - ((v3aVar2.P.getHeight() / pl.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    v3aVar2.y.w();
                }
                TextView textView = v3aVar2.E;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    v3aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                v3aVar2.E = textView2;
                textView2.setTextColor(-1);
                v3aVar2.E.setTypeface(pl.o());
                boolean o = wtb.I.o();
                TextView textView3 = v3aVar2.E;
                if (o) {
                    textView3.setBackground(wtb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(wtb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                v3aVar2.E.setPadding(pl.M(12.0f), pl.M(6.0f), pl.M(12.0f), pl.M(6.0f));
                d5f.a(v3aVar2.E);
                v3aVar2.E.setText(qf6.M0(z2 ? 2131743155 : 2131743152, null));
                v3aVar2.E.setOnClickListener(new r3a(v3aVar2, (byte) 1));
                viewGroup.addView(v3aVar2.E, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (u3aVar = v3aVar2.O) != null && u3aVar.getMessageObject() != null && v3aVar2.O.getMessageObject().k != null) {
                    v3aVar2.O.getMessageObject().k.media_unread = false;
                    v3aVar2.O.invalidate();
                }
                cw1 cw1Var2 = this.a;
                cw1Var2.showDialog(cw1Var2.ya);
                return false;
            }
        } else {
            if (u87.R4(u87Var.k) || u87Var.h4()) {
                boolean V = MediaController.z().V(u87Var);
                MediaController.z().u0(V ? this.a.j6(u87Var, false) : null, false);
                if (V && (u02Var = this.a.c4) != null) {
                    u02Var.a(u87Var, "open_media", wc4.f(u87Var), null, true);
                }
                return V;
            }
            if (u87Var.J3()) {
                MediaController z5 = MediaController.z();
                ArrayList G = this.a.D0.G();
                cw1 cw1Var3 = this.a;
                long j3 = cw1Var3.d7;
                boolean z6 = !cw1Var3.D0.O;
                if (cw1Var3.x4) {
                    long c = cw1Var3.c();
                    z = z6;
                    j2 = c;
                } else {
                    z = z6;
                    j2 = 0;
                }
                boolean q0 = z5.q0(G, u87Var, j3, z, null, j2);
                if (q0 && (u02Var2 = this.a.c4) != null) {
                    u02Var2.a(u87Var, "open_media", wc4.f(u87Var), null, true);
                }
                return q0;
            }
        }
        return false;
    }

    public final void k(md2 md2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, md2Var.getMessageObject(), null)) {
                eVar.presentFragment(new cw1(bundle));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // gd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k0(md2 md2Var, boolean z) {
        u87 messageObject;
        p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (u87) arrayList.get(0);
                if (messageObject != null) {
                    cw1 cw1Var = this.a;
                    boolean z2 = !cw1Var.id && messageObject.f1() == cw1Var.hd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - cw1Var.jd > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = md2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // gd2
    public final boolean k1(md2 md2Var, int i) {
        cw1 cw1Var = this.a;
        return cw1Var.pc != 0 && md2Var.getMessageObject() != null && cw1Var.pc == md2Var.getMessageObject().f1() && cw1Var.qc == i;
    }

    @Override // gd2
    public final void k2() {
        cw1 cw1Var = this.a;
        if (!cw1Var.getUserConfig().p()) {
            c41.b0(cw1Var).Q(R.raw.star_premium_2, 36, pl.P2(qf6.H(',', "UnlockSimilarChannelsPremium", cw1Var.getMessagesController().n4.b2.f()), -1, 0, new vu1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", cw1Var.l6);
        bundle.putInt("start_from", 10);
        cw1Var.presentFragment(new eq6(bundle, cw1Var.p1.getSharedMediaPreloader()));
    }

    @Override // gd2
    public final void l(md2 md2Var) {
        cw1 cw1Var = this.a;
        cw1Var.getNotificationCenter().k(es7.o3, Long.valueOf(cw1Var.l6), md2Var);
    }

    @Override // gd2
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        cw1 cw1Var = this.a;
        if (cw1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (cw1Var.getParentActivity() != null) {
            if (cw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        cw1Var.oa(null, tL_inlineButtonTypeUrl.url, true, md2Var, md2Var.getMessageObject());
                        try {
                            md2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                ly0 ly0Var = new ly0(1, (stb) cw1Var.Da, (Context) cw1Var.getParentActivity(), false);
                ly0Var.F();
                ly0Var.O = str;
                ly0Var.P = false;
                ly0Var.Q = true;
                CharSequence[] charSequenceArr = {qf6.M0(2131751724, null)};
                wh whVar = new wh((Object) cw1Var, (Object) str, (byte) 3);
                ly0Var.L = charSequenceArr;
                ly0Var.K = whVar;
                cw1Var.showDialog(ly0Var);
            }
        }
    }

    @Override // gd2
    public final void l1(md2 md2Var, boolean z) {
        f(md2Var, z, false, false);
    }

    @Override // gd2
    public final asb l2() {
        return this.a.w9;
    }

    public final void m(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // gd2
    public final void m2(md2 md2Var) {
        this.a.La(md2Var);
    }

    public final void n(TLRPC.User user, boolean z) {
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
                cw1 cw1Var = this.a;
                TLRPC.User user2 = cw1Var.f;
                if (user2 != null && user2.id == j && cw1Var.g4 == 0 && cw1Var.p1 != null) {
                    i3 = ((e) cw1Var).currentAccount;
                    if (ps0.f0(i3, user.id) != null) {
                        cw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) cw1Var).currentAccount;
                    ps0 f0 = ps0.f0(i, user.id);
                    if (f0 != null) {
                        cw1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = cw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.y3(i4);
                Activity parentActivity = cw1Var.getParentActivity();
                i2 = ((e) cw1Var).classGuid;
                pl.i3(parentActivity, i2);
                cw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // gd2
    public final void n0(md2 md2Var, int i, int i2) {
        u87 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        cw1 cw1Var = this.a;
        gk5 gk5Var = cw1Var.P1;
        if (gk5Var != null) {
            gk5Var.f(true);
        }
        if (cw1Var.getParentActivity() == null || (messageObject = md2Var.getMessageObject()) == null || (S0 = messageObject.S0()) == null || S0.country == null) {
            return;
        }
        try {
            str = new Locale("", S0.country).getDisplayCountry(qf6.D0().y);
        } catch (Exception e) {
            ve4.g(e, true);
            str = S0.country;
        }
        gk5 gk5Var2 = new gk5(cw1Var.getParentActivity(), 3);
        gk5Var2.q(true);
        gk5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        gk5Var2.d = -1L;
        gk5Var2.U = true;
        gk5Var2.e = true;
        gk5Var2.r(12.0f);
        cw1Var.P1 = gk5Var2;
        gk5Var2.r0 = new lk1(this, gk5Var2, (byte) 22);
        gk5Var2.u(pl.U2(qf6.a0(null, null, 2131750805, str)));
        cw1Var.P1.l(cw1Var.L);
        cw1Var.m1.addView(cw1Var.P1, sye.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        cw1Var.m1.post(new cr1((Object) this, (Object) md2Var, i2, i, (byte) 2));
    }

    @Override // gd2
    public final void n1(r87 r87Var) {
        StaticLayout staticLayout = r87Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = r87Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new am2(r87Var.L, charSequence, false), 0, spannableString.length(), 33);
        pl.g(spannableString);
        c41.b0(this.a).i(qf6.M0(2131751979, null)).j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gd2
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        wc0 wc0Var;
        int i6;
        int i7;
        ss1 ss1Var;
        rs1 rs1Var;
        if (!i()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(oe2.K(chat, false));
        cw1 cw1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || cw1Var.e == null || ((ss1Var = cw1Var.d1) != null && ss1Var.getVisibility() == 0) || ((rs1Var = cw1Var.T) != null && rs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = cw1Var.e;
        int i9 = (chat2 == null || !(cw1Var.s4 == 0 || cw1Var.x4) || (oe2.T(chat2) && !cw1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = cw1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || cw1Var.j8()) ? 1 : 0;
        cd0[] cd0VarArr = new cd0[i10 + 1 + i8 + i9];
        cd0VarArr[0] = cd0.d;
        if (i10 != 0) {
            cd0VarArr[1] = chat.broadcast ? cd0.e : cd0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            cd0VarArr[i] = cd0.n;
            i++;
        }
        if (i9 != 0) {
            cd0VarArr[i] = cd0.r;
        }
        TLRPC.ChatFull N0 = cw1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            wc0Var = wc0.a(chat, N0, cd0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) cw1Var).classGuid;
            er5 m = er5.m(ygc.t0, 0, chat);
            er5 m2 = er5.m(ygc.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            wc0Var = new wc0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, cd0VarArr, new vc0(i2, es7.T, chat));
        }
        if (qk4.i(wc0Var)) {
            qk4.t().J((ViewGroup) cw1Var.fragmentView, cw1Var.Da, wc0Var, new qe((Object) this, (Object) chat, (Object) md2Var, (byte) 16));
            return true;
        }
        dy5 K = dy5.K(cw1Var, md2Var);
        K.b(R.drawable.msg_openprofile, qf6.M0(2131747500, str), new yu1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747525;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747513;
        }
        K.l(i6, qf6.M0(i7, str), new ko1(this, md2Var, chat, (byte) 8), i3);
        K.l(R.drawable.msg_mention, qf6.M0(2131748352, str), new yu1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, qf6.M0(2131753743, str), new yu1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -pl.M(48.0f));
        K.c0();
        return true;
    }

    @Override // gd2
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        stb stbVar;
        stb stbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        u87 messageObject = md2Var.getMessageObject();
        TLRPC.MessageMedia n1 = u87.n1(messageObject);
        if (messageMedia == null || messageObject == null || !(n1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            u1(md2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        cw1 cw1Var = this.a;
        if (geoPoint != null) {
            if (pl.J1(cw1Var)) {
                jv1 jv1Var = new jv1(3);
                stbVar2 = ((e) cw1Var).resourceProvider;
                jv1Var.setResourceProvider(stbVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = cw1Var.getMessagesController().y1(cw1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                jv1Var.V0 = false;
                jv1Var.G0(new u87(ygc.t0, tL_message, false, false));
                cw1Var.presentFragment(jv1Var);
                return;
            }
            return;
        }
        if (u87.O2(messageMedia.document)) {
            py2.e().m(cw1Var.getParentActivity());
            py2.e().l(new kv1(this, tL_messageMediaPoll, pollAnswer, md2Var));
            py2 e = py2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = u87.I2(document4) ? 2 : 0;
            u87 messageObject2 = md2Var.getMessageObject();
            stbVar = ((e) cw1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, stbVar, es7.d3);
            return;
        }
        if (u87.K3(messageMedia.document)) {
            u87 u87Var = MediaController.z().v0;
            if (MediaController.z().H(messageObject) && u87Var != null) {
                if (u87Var.m0 == (i == -3)) {
                    if (MediaController.z().G()) {
                        MediaController.z().V(u87Var);
                        return;
                    } else {
                        MediaController.z().U(u87Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message O5 = cw1.O5(message);
            O5.media = messageMedia;
            O5.attachPath = om8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) cw1Var).currentAccount;
            u87 u87Var2 = new u87(i8, O5, false, true);
            u87Var2.m0 = i == -3;
            arrayList.add(u87Var2);
            if (MediaController.z().H(messageObject)) {
                MediaController.z().m(false, true, false, false);
            }
            MediaController.z().q0(arrayList, u87Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !u87.K4(document5)) {
            i6 = ((e) cw1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            sf4 sf4Var = new sf4(i6, messageObject, document6, om8.c(i, messageObject.k));
            if (sf4Var.g) {
                qe4.H(i6).g(document6);
                sf4Var.a();
                md2Var.b0();
                return;
            }
            if (!sf4Var.f) {
                qe4.H(i6).Z(document6, messageObject, 2, 0);
                sf4Var.a();
                md2Var.b0();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message O52 = cw1.O5(message2);
            O52.media = messageMedia;
            O52.attachPath = om8.c(i, message2);
            i7 = ((e) cw1Var).currentAccount;
            lv1 lv1Var = new lv1(i7, O52, false, true);
            if (!u87.y(messageMedia.document)) {
                try {
                    pl.t2(lv1Var, cw1Var.getParentActivity(), cw1Var.Da, false);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    cw1Var.F4(lv1Var);
                    return;
                }
            }
            PhotoViewer.r0().T1(null, cw1Var, cw1Var.Da);
            PhotoViewer r0 = PhotoViewer.r0();
            if (lv1Var.D != 0) {
                j = cw1Var.l6;
                j2 = cw1Var.d7;
                j3 = cw1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.l1(lv1Var, cw1Var, j, j2, j3, cw1Var.fb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || u87.K4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message O53 = cw1.O5(message3);
            O53.media = messageMedia3;
            O53.attachPath = om8.c(-2, message3);
            i5 = ((e) cw1Var).currentAccount;
            arrayList3.add(new cv1(i5, O53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || u87.K4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message O54 = cw1.O5(message3);
            O54.media = messageMedia2;
            O54.attachPath = om8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            O54.message = pollResults2.solution;
            O54.entities = pollResults2.solution_entities;
            i4 = ((e) cw1Var).currentAccount;
            arrayList3.add(new dv1(i4, O54, false, true));
            arrayList2.add(-3);
        }
        yyb.b(tL_messageMediaPoll.poll, cw1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || u87.K4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message O55 = cw1.O5(message3);
                O55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                O55.message = tL_textWithEntities2.text;
                O55.entities = tL_textWithEntities2.entities;
                O55.attachPath = om8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) cw1Var).currentAccount;
                arrayList3.add(new ev1(i3, O55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().T1(null, cw1Var, cw1Var.Da);
        PhotoViewer.r0().n1(arrayList3, i10, cw1Var.a(), 0L, 0L, cw1Var.gb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x066d, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0733, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x077b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // gd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(md2 md2Var, float f, float f2, boolean z) {
        u02 u02Var;
        int i;
        u87 u87Var;
        boolean z2;
        u87 u87Var2;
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
        u87 messageObject = md2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = vh3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.f1();
            storyItem.messageType = 2;
            ocb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, fcb.a(this.a.A0));
            return;
        }
        if (u87.L4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (ns3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.n4()) {
            this.a.Y5(md2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.o4()) {
            return;
        }
        byte b = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            pl.K0(str, false);
            if (this.a.ta(str, md2Var, null, messageObject.f1(), 2)) {
                return;
            }
            k11 k11Var = this.a.tc;
            if (k11Var != null) {
                k11Var.a(true);
            }
            this.a.tc = md2Var.getMessageObject() != null ? new fv1(this, md2Var, b) : null;
            l11.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.tc, null, false, true, false, false);
            return;
        }
        if (messageObject.U2()) {
            wu1 wu1Var = new wu1(this, messageObject, b);
            TLRPC.MessageMedia o1 = u87.o1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(o1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                wu1Var.run();
                return;
            }
            ah7 messagesController = this.a.getMessagesController();
            tt ttVar = new tt(this, messageObject, wu1Var, (byte) 11);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.o5;
            if (emojiGameInfo != null) {
                ttVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.n5;
            if (arrayList != null) {
                arrayList.add(ttVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.n5 = arrayList2;
            arrayList2.add(ttVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new qc(b), new ic7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.H2() && (!messageObject.G2() || (this.a.Wa.e.containsKey(xx3.p(u87.U(messageObject.F0()))) && this.a.f != null))) || messageObject.W3()) {
            this.a.ib(md2Var);
            cw1 cw1Var = this.a;
            cw1Var.Wa.k(md2Var, cw1Var, true);
            this.a.A0.M0(false);
            return;
        }
        byte b2 = 6;
        if (messageObject.n5()) {
            hn1 Eb = this.a.Eb(messageObject, false);
            lg2 Db = this.a.Db(messageObject);
            md2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = ygc.t0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new n0a(parentActivity, null);
                b66 b66Var = new b66((byte) 19, parentActivity, d);
                d.d = b66Var;
                b66Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new fu(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, sye.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new cx0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.K0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                v20 v20Var = new v20(b2, parentActivity, d);
                d.G = v20Var;
                v20Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.K(1090519039, false);
                d.G.L(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(pl.M(70.0f));
                d.e.addView(d.G, sye.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new bt8(d, (byte) 12));
                gk5 gk5Var = new gk5(parentActivity, 1);
                d.r = gk5Var;
                gk5Var.o(1.0f, -26.0f);
                d.r.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
                d.e.addView(d.r, sye.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                o3a o3aVar = new o3a(d, parentActivity);
                d.n = o3aVar;
                d.e.addView(o3aVar, sye.d(es7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                yc9 yc9Var = new yc9(d, (byte) 6);
                d.T = new p3a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, sye.e(-1, -1, es7.D1));
                ura uraVar = new ura(d.e.getContext());
                d.R = uraVar;
                uraVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, sye.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                yv8 yv8Var = new yv8((byte) 3, parentActivity, d);
                d.Q = yv8Var;
                ulc ulcVar = new ulc(yv8Var);
                d.P = ulcVar;
                ulcVar.z = pl.M(2.0f);
                ulc ulcVar2 = d.P;
                ulcVar2.k = 872415231;
                ulcVar2.l = 872415231;
                ulcVar2.m = -1;
                ulcVar2.n = -1;
                ulcVar2.A = 1509949439;
                ulcVar2.j = yc9Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, sye.e(-1, 48, 80));
                mg8 mg8Var = new mg8(null, new x73(), (byte) 1);
                d.X = mg8Var;
                mg8Var.j0 = true;
                mg8Var.h0 = false;
                zh8 zh8Var = new zh8(d.e.getContext());
                d.Y = zh8Var;
                zh8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: k3a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new yh8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new nq0(secretMediaViewer, (byte) 3), new j3a());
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
                imageView.setBackground(wtb.K(pl.M(64.0f), 1711276032));
                sk8 sk8Var = new sk8(28);
                d.V = sk8Var;
                sk8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(pl.M(32.0f));
                d.U.setPivotY(pl.M(32.0f));
                d.e.addView(d.U, sye.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                pl.h2();
                imageReceiver.p0(d.e);
                imageReceiver.V0 = true;
                ksb m = d.X.m(d.d.getContext());
                pl.D2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.fb, Eb, Db);
            return;
        }
        if (u87.I2(messageObject.F0()) && u87.j1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(u87.j1(messageObject.F0()));
            cw1 cw1Var2 = this.a;
            p04 p04Var = new p04(cw1Var2, cw1Var2.getParentActivity(), this.a.Da, arrayList3);
            boolean X7 = this.a.X7();
            p04Var.g0 = X7;
            p04Var.h = X7;
            this.a.showDialog(p04Var);
            return;
        }
        if (u87.k1(messageObject.k) != null) {
            nab nabVar = new nab(this.a.getParentActivity(), this.a, u87.k1(messageObject.k), null, (this.a.d1.getVisibility() == 0 || !((chat = this.a.e) == null || oe2.t(chat))) ? null : this.a.a0, this.a.Da);
            boolean X72 = this.a.X7();
            nabVar.g0 = X72;
            nabVar.h = X72;
            this.a.showDialog(nabVar);
            return;
        }
        if (u87.L4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.a5()) || u87.u3(messageObject.k))) {
            if (messageObject.r4()) {
                if (u87.u3(messageObject.k) || u87.S3(messageObject.k)) {
                    byte b3 = 1;
                    this.a.Y9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        k11 k11Var2 = this.a.tc;
                        if (k11Var2 != null) {
                            k11Var2.a(true);
                        }
                        this.a.tc = md2Var.getMessageObject() != null ? new fv1(this, md2Var, b3) : null;
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        cw1 cw1Var3 = this.a;
                        l11.t(parentActivity2, parse, true, false, false, cw1Var3.tc, null, false, cw1Var3.getMessagesController().n4.K2.f, false, false);
                        return;
                    }
                    return;
                }
                if (u87.L4(messageObject.k)) {
                    this.a.Y9(messageObject, true, false);
                }
            }
            if (messageObject.M0() > 0.0d && messageObject.h2() > 0 && !messageObject.j3) {
                messageObject.c0 = (float) (messageObject.h2() / messageObject.M0());
            }
            if (!this.a.wa(md2Var, messageObject) || (u02Var = this.a.c4) == null) {
                return;
            }
            u02Var.a(messageObject, "open_media", wc4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Eb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    qe4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = qe4.O(message3, false, true);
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
                ve4.g(e, true);
                this.a.F4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (pl.J1(this.a)) {
                boolean D3 = messageObject.D3();
                cw1 cw1Var4 = this.a;
                if (!D3) {
                    wg6 wg6Var = new wg6(cw1Var4.h == null ? 3 : 0);
                    wg6Var.M0 = this.a;
                    wg6Var.G0(messageObject);
                    this.a.presentFragment(wg6Var);
                    return;
                }
                TLRPC.Chat chat2 = cw1Var4.e;
                if (chat2 != null && !oe2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                wg6 wg6Var2 = new wg6(i4);
                wg6Var2.M0 = this.a;
                wg6Var2.G0(messageObject);
                this.a.presentFragment(wg6Var2);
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
                qe4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                z3 = true;
                File O = qe4.O(message4, false, true);
                if (O.exists()) {
                    file = O;
                }
            } else {
                z3 = true;
            }
            vtb u = wtb.u(file, messageObject.J0(), null, z3);
            cw1 cw1Var5 = this.a;
            if (u != null) {
                cw1Var5.presentFragment(new mwb(u));
                return;
            }
            cw1Var5.N4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            cw1 cw1Var6 = this.a;
            r0.T1(null, cw1Var6, cw1Var6.Da);
            PhotoViewer r02 = PhotoViewer.r0();
            cw1 cw1Var7 = this.a;
            if (messageObject.D != 0) {
                j = cw1Var7.l6;
                j2 = cw1Var7.d7;
                j3 = cw1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            u87Var = messageObject;
            r02.l1(u87Var, cw1Var7, j, j2, j3, this.a.fb);
            z2 = true;
        } else {
            u87Var = messageObject;
            z2 = false;
        }
        Pattern pattern = cp6.a;
        String R0 = u87Var.R0();
        if (!"md".equalsIgnoreCase(R0) && !"mkd".equalsIgnoreCase(R0) && !"mdwn".equalsIgnoreCase(R0) && !"mkdn".equalsIgnoreCase(R0) && !"mdown".equalsIgnoreCase(R0) && !"markdown".equalsIgnoreCase(R0)) {
            String u1 = u87Var.u1();
            if (u1 != null) {
                String lowerCase = u1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!cp6.g(u87Var)) {
                u87Var2 = u87Var;
                if (z2) {
                    try {
                        pl.t2(u87Var2, this.a.getParentActivity(), this.a.Da, false);
                        return;
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                        this.a.F4(u87Var2);
                        return;
                    }
                }
                return;
            }
        }
        u87Var2 = u87Var;
        cw1 cw1Var8 = this.a;
        if (cw1Var8.getParentActivity() != null) {
            qd qdVar = new qd(3, cw1Var8.Da, cw1Var8.getParentActivity());
            qdVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            qdVar.setOnCancelListener(new dp1(zArr, (byte) 0));
            qdVar.q(150L);
            new Thread(new dd7(cw1Var8, u87Var2, qdVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // gd2
    public final void q1(md2 md2Var, int i) {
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
        u87 messageObject = md2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            k11 k11Var = this.a.tc;
            if (k11Var != null) {
                k11Var.a(true);
            }
            this.a.tc = md2Var.getMessageObject() != null ? new fv1(this, md2Var, (byte) 2) : null;
            cw1 cw1Var = this.a;
            final k11 k11Var2 = cw1Var.tc;
            final Activity parentActivity = cw1Var.getParentActivity();
            final stb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            k11Var2.d();
            k11Var2.b = new sn0(atomicBoolean, (byte) 0);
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
            final String b2 = wn0.b(messageObject);
            TLRPC.Chat M0 = ah7.s1(ygc.t0).M0(Long.valueOf(-messageObject.a1()));
            final boolean z = M0 != null && oe2.V(M0);
            final long j = messageObject.k.date * 1000;
            mo0.e(messageObject, new qic(atomicBoolean, k11Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: tn0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ k11 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ stb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // qic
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
                    stb stbVar = this.g;
                    if (z2) {
                        wn0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, stbVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        wn0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, stbVar);
                    }
                }
            }, new ln0(atomicBoolean, k11Var2, (byte) 0));
            return;
        }
        byte b3 = 21;
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = e21.a;
            org.telegram.messenger.a.q();
            l11.u(this.a.getParentActivity(), e21.g);
            return;
        }
        if (i == 84) {
            this.a.Ka(md2Var);
            return;
        }
        if (i == 80) {
            cw1 cw1Var2 = this.a;
            dn dnVar = bo8.H1;
            if (cw1Var2.getParentActivity() != null) {
                cw1Var2.showDialog(new bo8(cw1Var2.getContext(), cw1Var2.getCurrentAccount(), messageObject, cw1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            u02 u02Var = this.a.c4;
            if (u02Var != null) {
                String str = webPage.url;
                ed4 ed4Var = u02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(ed4Var.a) || uptimeMillis - ed4Var.b >= 1000) {
                    ed4Var.a = str;
                    ed4Var.b = uptimeMillis;
                    u02Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = ah7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            cw1 cw1Var3 = this.a;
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
                cw1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File h1 = pl.h1();
                    h1.mkdirs();
                    file = new File(h1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                cw1Var3.showDialog(new rc8(cw1Var3, null, user2, null, file, fc8.i(str2, false), str4, str5, cw1Var3.Da));
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new cw1(x07.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = ah7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    f = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = u87.o1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? fc8.g().f(str6) : qf6.M0(2131747546, null);
                } else {
                    f = zzb.k(new StringBuilder("+"), user.phone, fc8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new zv2(bundle2));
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
            k11 k11Var3 = this.a.tc;
            if (k11Var3 != null) {
                k11Var3.a(true);
            }
            this.a.tc = md2Var.getMessageObject() != null ? new fv1(this, md2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (iw6.d0(i2).q0(group) == null) {
                    this.a.tc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.tc.b = new he(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new r91(b, this, z3)), b3);
                    return;
                }
            }
            l11.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.tc, null, false, true, false, false);
            return;
        }
        if (messageObject.r4()) {
            this.a.Y9(messageObject, false, false);
            if (messageObject.T0 != null) {
                k11 k11Var4 = this.a.tc;
                if (k11Var4 != null) {
                    k11Var4.a(true);
                }
                this.a.tc = md2Var.getMessageObject() != null ? new fv1(this, md2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                cw1 cw1Var4 = this.a;
                l11.t(parentActivity2, parse, true, false, false, cw1Var4.tc, null, false, cw1Var4.getMessagesController().n4.K2.f, false, false);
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
                        storyItem.dialogId = vh3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, fcb.a(this.a.A0));
                        return;
                    }
                }
            }
            if (this.a.ta(webPage3.url, md2Var, null, messageObject.f1(), 2)) {
                return;
            }
            k11 k11Var5 = this.a.tc;
            if (k11Var5 != null) {
                k11Var5.a(true);
            }
            this.a.tc = md2Var.getMessageObject() != null ? new fv1(this, md2Var, b4) : null;
            l11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.tc, null, false, true, false, false);
        }
    }

    @Override // gd2
    public final void r() {
        this.a.Cc();
    }

    @Override // gd2
    public final void r0() {
        md2 md2Var;
        u87 messageObject;
        tm m;
        cw1 cw1Var = this.a;
        if (cw1Var.A3 || mka.v0 || cw1Var.A0 == null || cw1Var.getParentActivity() == null || cw1Var.fragmentView == null) {
            return;
        }
        gk5 gk5Var = cw1Var.I2;
        if (gk5Var == null) {
            int indexOfChild = cw1Var.m1.indexOfChild(cw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            gk5 x4 = cw1Var.x4(250.0f, 3, indexOfChild + 1, false);
            cw1Var.I2 = x4;
            x4.d = 10000L;
            x4.m(cw1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            cw1Var.I2.u(qf6.M0(2131753747, null));
        } else if (gk5Var.W) {
            return;
        }
        int childCount = cw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = cw1Var.A0.getChildAt(i);
            if ((childAt instanceof md2) && (messageObject = (md2Var = (md2) childAt).getMessageObject()) != null && u87.L4(messageObject.k) && (m = md2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !cw1Var.I2.W) {
                ImageReceiver photoImage = md2Var.getPhotoImage();
                float w7 = cw1Var.w7(md2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) md2Var.getParent();
                float w72 = cw1Var.w7(md2Var, -md2Var.getTop());
                if (w7 <= pl.M(80.0f)) {
                    continue;
                } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    cw1Var.ac = md2Var;
                    gk5 gk5Var2 = cw1Var.I2;
                    gk5Var2.r0 = new no1(cw1Var, (byte) 9);
                    gk5Var2.x(cw1Var.v7(md2Var, md2Var.getNoSoundIconCenterX()), w7, true);
                    mka.C(true);
                    return;
                }
            }
        }
    }

    @Override // gd2
    public final void r1(md2 md2Var, boolean z, boolean z2) {
        f(md2Var, z, false, z2);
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
    
        if (oe2.p0(r5.e) == false) goto L184;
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
    @Override // gd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        pn8 pn8Var;
        TLRPC.PollAnswer pollAnswer2;
        pn8 pn8Var2;
        cw1 cw1Var;
        mn8 mn8Var;
        jm0 jm0Var;
        u87 u87Var;
        boolean z;
        boolean z2;
        boolean z3;
        pn8 pn8Var3;
        u87 u87Var2;
        dy5 dy5Var;
        cw1 cw1Var2;
        boolean z4;
        im1 im1Var;
        int size;
        int i;
        ViewGroup viewGroup;
        pn8 pn8Var4;
        boolean z5;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        boolean z6;
        byte[] bArr;
        mn8 mn8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z7;
        pn8 pn8Var5;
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
        cw1 cw1Var3 = this.a;
        if (cw1Var3.getParentActivity() != null && cw1Var3.getParentActivity() != null) {
            gk5 gk5Var = cw1Var3.M1;
            if (gk5Var != null && gk5Var.W) {
                gk5Var.f(true);
            }
            au1 au1Var = cw1Var3.Q1;
            if (au1Var != null && au1Var.W) {
                au1Var.f(true);
            }
            u87 primaryMessageObject = md2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia n1 = u87.n1(primaryMessageObject);
            if (primaryMessageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
                cw1Var3.v5 = primaryMessageObject;
                cw1Var3.w5 = null;
                pn8 pn8Var6 = new pn8(cw1Var3.getParentActivity(), cw1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                pn8Var6.M = md2Var;
                pn8Var6.Q = bArr3;
                u87 messageObject = md2Var.getMessageObject();
                pn8Var6.I = messageObject;
                pn8Var6.J = messageObject != null && messageObject.P3();
                md2 md2Var2 = pn8Var6.M;
                mn8 mn8Var3 = pn8Var6.d;
                if (md2Var2 != null) {
                    pn8Var6.N = cw1Var3.R9 - pl.M(4.0f);
                    pn8Var6.O = md2Var.n;
                    if (md2Var.getParent() instanceof View) {
                        View view = (View) md2Var.getParent();
                        pn8Var6.N = view.getY() + pn8Var6.N;
                        pn8Var6.O = view.getY() + pn8Var6.O;
                    }
                    int width = pn8Var6.M.getWidth();
                    int height = pn8Var6.M.getHeight();
                    pn8Var6.M.getHeight();
                    nn8 nn8Var = new nn8(pn8Var6, pn8Var6.getContext(), ygc.t0, pn8Var6.M.getResourcesProvider(), bArr3, width, height);
                    pn8Var = pn8Var6;
                    pn8Var.K = nn8Var;
                    pn8Var.M.s0(nn8Var);
                    pn8Var.K.t0(pn8Var.M);
                    pn8Var.K.setDelegate(new qdf((byte) 23));
                    nn8 nn8Var2 = pn8Var.K;
                    u87 u87Var3 = pn8Var.I;
                    p87 currentMessagesGroup = pn8Var.M.getCurrentMessagesGroup();
                    md2 md2Var3 = pn8Var.M;
                    nn8Var2.z3(u87Var3, currentMessagesGroup, md2Var3.G, md2Var3.F, md2Var3.H, false);
                    nn8 nn8Var3 = pn8Var.K;
                    nn8Var3.h6 = bArr3;
                    mn8Var3.addView(nn8Var3, new FrameLayout.LayoutParams(pn8Var.M.getWidth(), height, 51));
                    on8 on8Var = new on8(pn8Var.getContext(), ygc.t0, pn8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    pn8Var.L = on8Var;
                    pn8Var.M.u0(on8Var);
                    pn8Var.M.s0(pn8Var.L);
                    pn8Var.L.t0(pn8Var.M);
                    pn8Var.L.setDelegate(new qaf((byte) 23));
                    on8 on8Var2 = pn8Var.L;
                    u87 u87Var4 = pn8Var.I;
                    p87 currentMessagesGroup2 = pn8Var.M.getCurrentMessagesGroup();
                    md2 md2Var4 = pn8Var.M;
                    on8Var2.z3(u87Var4, currentMessagesGroup2, md2Var4.G, md2Var4.F, md2Var4.H, false);
                    mn8Var3.addView(pn8Var.L, new FrameLayout.LayoutParams(pn8Var.M.getWidth(), height, 51));
                } else {
                    pn8Var = pn8Var6;
                }
                js1 js1Var = pn8Var.f;
                js1Var.bringToFront();
                mn8 mn8Var4 = pn8Var.e;
                mn8Var4.bringToFront();
                pn8Var.n.bringToFront();
                js1Var.v(false);
                Activity activity = pn8Var.a;
                View view2 = new View(activity);
                stb stbVar = pn8Var.b;
                dy5 J = dy5.J(mn8Var3, stbVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll5 = (TLRPC.TL_messageMediaPoll) u87.n1(pn8Var.I);
                pn8Var.W = u87.W4(tL_messageMediaPoll5);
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
                jm0 jm0Var2 = pn8Var.H;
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
                        mn8Var2 = mn8Var3;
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
                            mn8 mn8Var5 = mn8Var3;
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
                            mn8Var3 = mn8Var5;
                            i3 = i4;
                            bArr3 = bArr4;
                            tL_messageMediaPoll5 = tL_messageMediaPoll4;
                        }
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        bArr = bArr3;
                        mn8Var2 = mn8Var3;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !u87.A(tL_messageMediaPoll)) {
                        pn8Var5 = pn8Var;
                        arrayList = arrayList3;
                        u87Var = primaryMessageObject;
                        mn8Var = mn8Var2;
                        bArr2 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                    } else {
                        bb9 bb9Var = new bb9(cw1Var3.getCurrentAccount(), stbVar, activity);
                        dy5 M = J.M();
                        M.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                        zl0 k = h0e.k(stbVar);
                        View view3 = M.G;
                        byte b = 0;
                        if (view3 != null) {
                            hm0 c = jm0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, qf6.M0(2131753741, null), new jo1(J, b), false);
                        M.k();
                        pn8Var5 = pn8Var;
                        u87Var = primaryMessageObject;
                        arrayList = arrayList3;
                        mn8Var = mn8Var2;
                        byte[] bArr5 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        View a = bb9Var.a(cw1Var3, u87.B0(pn8Var.I.k), pn8Var.I.f1(), bArr5, pollAnswerVoters.voters, new v65(pn8Var, cw1Var3, (byte) 20));
                        cw1Var3 = cw1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        bb9Var.setMinimumHeight(pl.M(48.0f));
                        bb9Var.setText(qf6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        bb9Var.a.d(pollAnswerVoters.recent_voters, false);
                        bb9Var.setLayoutParams(sye.o(-1, 48));
                        int i8 = wtb.I5;
                        fg0 Y = wtb.Y(wtb.w0(null, i8, false), 12, 0);
                        qub M2 = uub.M(i8);
                        bb9Var.setBackground(Y);
                        uub.j(bb9Var, Y, null, M2, null);
                        bb9Var.setOnClickListener(new sz5(J, M, (byte) 24));
                        J.q(bb9Var);
                        J.k();
                    }
                    if (!z10) {
                        pn8Var2 = pn8Var5;
                        cw1Var = cw1Var3;
                        pollAnswer3 = pollAnswer2;
                        str = null;
                        z8 = false;
                    } else if (z7) {
                        str = null;
                        CharSequence M0 = qf6.M0(2131743463, null);
                        pn8Var2 = pn8Var5;
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        Runnable jn8Var = new jn8(pn8Var2, z6, cw1Var3, arrayList, pollAnswer6);
                        cw1Var = cw1Var3;
                        pollAnswer3 = pollAnswer6;
                        z8 = false;
                        J.b(R.drawable.msg_unvote, M0, jn8Var, false);
                    } else {
                        pn8Var2 = pn8Var5;
                        cw1Var = cw1Var3;
                        pollAnswer3 = pollAnswer2;
                        ArrayList arrayList6 = arrayList;
                        str = null;
                        z8 = false;
                        if (tn8.a(pn8Var2.I) == 0) {
                            J.b(R.drawable.msg_select, qf6.M0(2131746870, null), new jn8(pn8Var2, z6, pollAnswer3, cw1Var, arrayList6), false);
                        }
                    }
                    if (cw1Var.N4()) {
                        J.b(R.drawable.menu_reply, qf6.M0(2131746884, str), new bb8((Object) pn8Var2, (Object) cw1Var, (Object) pollAnswer3, (byte) 8), z8);
                    }
                    if (u87.B0(pn8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        str2 = null;
                        z9 = false;
                    } else {
                        ah7 s1 = ah7.s1(pn8Var2.I.K1);
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        String q = vh3.q(s1.b2(u87.B0(pn8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-u87.B0(pn8Var2.I.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(pn8Var2.I.f1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        String sb2 = sb.toString();
                        str2 = null;
                        z9 = false;
                        J.b(R.drawable.msg_link, qf6.M0(2131751719, null), new d78(pn8Var2, sb2, (byte) 20), false);
                    }
                    J.b(R.drawable.msg_copy, qf6.M0(2131751724, str2), new d78(pn8Var2, pollAnswer3, (byte) 21), z9);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = vh3.n(peer);
                        long e = ygc.h(pn8Var2.I.K1).e();
                        jm0Var = jm0Var2;
                        long currentTime = ConnectionsManager.getInstance(pn8Var2.I.K1).getCurrentTime();
                        cw1 cw1Var4 = cw1Var;
                        long g = ah7.s1(pn8Var2.I.K1).n4.W.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!u87.m3(pn8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll3.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, qf6.M0(2131751555, null), new d78(pn8Var2, bArr2, (byte) 22), true);
                            }
                        }
                        J.k();
                        TLObject b2 = ah7.s1(pn8Var2.I.K1).b2(n);
                        SpannableStringBuilder T2 = pl.T2(qf6.V(null, null, 2131746895, vh3.t(b2), qf6.x(pollAnswer3.date, true)));
                        cw1Var = cw1Var4;
                        au6 au6Var = new au6((Object) pn8Var2, n, (Object) cw1Var, (byte) 23);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = wtb.i6;
                        stb stbVar2 = J.d;
                        fg0 Y2 = wtb.Y(wtb.v0(i9, stbVar2), 0, 12);
                        qub M3 = uub.M(i9);
                        frameLayout.setBackground(Y2);
                        uub.j(frameLayout, Y2, null, M3, stbVar2);
                        bf0 bf0Var = new bf0(context);
                        bf0Var.setRoundRadius(pl.M(17.0f));
                        pc0 pc0Var = new pc0((stb) null);
                        pc0Var.k(b2);
                        bf0Var.g(b2, pc0Var);
                        frameLayout.addView(bf0Var, sye.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        uub.X(textView, wtb.j5, stbVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(T2);
                        textView.setMaxWidth(pl.M(150.0f));
                        textView.setLineSpacing(pl.M(3.0f), 1.0f);
                        frameLayout.addView(textView, sye.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new jg3(J, au6Var, (byte) 29));
                        J.r(frameLayout, sye.o(-1, -2));
                    } else {
                        jm0Var = jm0Var2;
                    }
                } else {
                    pn8Var2 = pn8Var;
                    cw1Var = cw1Var3;
                    mn8Var = mn8Var3;
                    jm0Var = jm0Var2;
                    u87Var = primaryMessageObject;
                }
                J.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                J.T(jm0Var, h0e.k(stbVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.F;
                pn8Var2.S = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                pn8Var2.S.setPivotY(0.0f);
                mn8Var4.addView(pn8Var2.S, sye.e(-2, -2, 51));
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                cw1Var.I6(u87Var, arrayList7, arrayList8, arrayList9);
                im1 im1Var2 = new im1(cw1Var, (byte) 10);
                u87 u87Var5 = pn8Var2.I;
                ArrayList arrayList10 = cw1Var.getMediaDataController().n;
                boolean z12 = (cw1Var.y() || cw1Var.W7() || cw1Var.f != null || !u87Var5.x2() || (oe2.T(cw1Var.e) && !cw1Var.e.megagroup) || oe2.p0(cw1Var.e) || arrayList10.isEmpty() || !u87Var5.k.reactions.can_see_list || u87Var5.l4()) ? false : true;
                if (u87Var5.l3()) {
                    TLRPC.ChatFull N0 = cw1Var.getMessagesController().N0(-u87Var5.a1());
                    if (N0 != null) {
                        if (!cw1Var.y()) {
                            if (cw1Var.g4 != 5) {
                                if (!cw1Var.W7()) {
                                    if (u87Var5.d4()) {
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
                    if (!u87Var5.l4() && cw1Var.g4 != 5 && !cw1Var.y() && !cw1Var.W7() && u87Var5.d4()) {
                        if ((r7 = cw1Var.s8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z13 = z;
                boolean z14 = (z12 || cw1Var.W7() || cw1Var.e == null || !u87Var5.P3() || !u87Var5.q4() || u87Var5.Z2() || u87Var5.o4() || u87Var5.n4() || u87Var5.k.media_unread || u87Var5.F4() || ConnectionsManager.getInstance(cw1Var.getCurrentAccount()).getCurrentTime() - u87Var5.k.date >= cw1Var.getMessagesController().n4.Y0.f() || (!oe2.n0(cw1Var.e) && oe2.T(cw1Var.e)) || (chatFull = cw1Var.s8) == null || chatFull.participants_count > cw1Var.getMessagesController().n4.X0.f() || (u87Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || cw1Var.g4 == 3 || !u87Var5.z() || oe2.p0(cw1Var.e)) ? false : true;
                if (cw1Var.e != null && !u87Var5.O3() && oe2.p0(cw1Var.e) && oe2.A(cw1Var.getCurrentAccount(), cw1Var.e, 24)) {
                    long j = cw1Var.e.linked_monoforum_id;
                    u87Var5.a1();
                }
                if (!z12 && cw1Var.e == null && cw1Var.h == null && (user = cw1Var.f) != null && !mhc.D(user) && !mhc.B(cw1Var.f) && !mhc.u(cw1Var.f)) {
                    TLRPC.User user2 = cw1Var.f;
                    if (!user2.bot && !mhc.C(user2.id) && (((userFull = cw1Var.t8) == null || !userFull.read_dates_private) && !cw1Var.W7() && u87Var5.P3() && u87Var5.q4() && !u87Var5.Z2() && !u87Var5.o4() && !u87Var5.n4() && !u87Var5.k.media_unread && !u87Var5.F4() && cw1Var.getConnectionsManager().getCurrentTime() - u87Var5.k.date < cw1Var.getMessagesController().n4.Z0.f() && !(u87Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = cw1Var.f;
                        boolean z15 = ((user3 == null && (mhc.B(user3) || mhc.u(cw1Var.f))) || cw1Var.W7() || !u87Var5.Y2() || (u87Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        z3 = z14;
                        dy5 J2 = dy5.J(mn8Var, cw1Var.getResourceProvider(), null, !z12 || z14);
                        if (z3) {
                            pn8Var3 = pn8Var2;
                            u87Var2 = u87Var5;
                            dy5Var = J2;
                            cw1Var2 = cw1Var;
                            z4 = z13;
                            im1Var = im1Var2;
                            if (z2) {
                                dy5Var.r(new y97(pn8Var3.getContext(), 0, u87Var2, new hn8(pn8Var3, (byte) 1), pn8Var3.b), sye.o(-1, 36));
                                dy5Var.k();
                            } else if (z15) {
                                dy5Var.r(new y97(pn8Var3.getContext(), 1, u87Var2, new hn8(pn8Var3, (byte) 2), pn8Var3.b), sye.o(-1, 36));
                                dy5Var.k();
                            }
                        } else {
                            ea7 ea7Var = new ea7(pn8Var2.getContext(), cw1Var.getCurrentAccount(), u87Var5, cw1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(pn8Var2.getContext());
                            frameLayout2.addView(ea7Var, sye.c(36.0f, -1));
                            dy5 M4 = J2.M();
                            a8 a8Var = new a8(0, pn8Var2.b, pn8Var2.getContext(), true, false);
                            a8Var.setItemHeight(44);
                            pn8 pn8Var7 = pn8Var2;
                            a8Var.j(qf6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                            u87Var2 = u87Var5;
                            a8Var.getTextView().setPadding(qf6.a0 ? 0 : pl.M(40.0f), 0, qf6.a0 ? pl.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(pn8Var7.getContext());
                            LinearLayout linearLayout = new LinearLayout(pn8Var7.getContext());
                            uub.h(wtb.G8, stbVar, linearLayout);
                            linearLayout.setOrientation(1);
                            cw1 cw1Var5 = cw1Var;
                            mc9 a2 = ea7Var.a();
                            frameLayout3.addView(a8Var);
                            linearLayout.addView(frameLayout3);
                            z4 = z13;
                            linearLayout.addView(new j8(pn8Var7.getContext(), stbVar), sye.o(-1, 8));
                            frameLayout3.setOnClickListener(new kn8(J2, (byte) 0));
                            im1Var = im1Var2;
                            ln8 ln8Var = new ln8(pn8Var7, ea7Var, cw1Var5, a2, linearLayout, J2, M4);
                            cw1Var2 = cw1Var5;
                            pn8Var3 = pn8Var7;
                            dy5Var = J2;
                            ea7Var.setOnClickListener(ln8Var);
                            linearLayout.addView(a2, sye.o(-1, -2));
                            M4.q(linearLayout);
                            dy5Var.q(frameLayout2);
                            dy5Var.k();
                        }
                        size = arrayList7.size();
                        for (i = 0; i < size; i++) {
                            dy5Var.b(((Integer) arrayList7.get(i)).intValue(), (CharSequence) arrayList8.get(i), new fa5((Object) pn8Var3, (Object) im1Var, ((Integer) arrayList9.get(i)).intValue(), (byte) 26), false);
                        }
                        dy5Var.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                        dy5Var.T(jm0Var, h0e.k(stbVar), false);
                        dy5Var.b0();
                        ViewGroup viewGroup3 = dy5Var.F;
                        pn8Var3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        pn8Var3.U.setPivotY(0.0f);
                        mn8Var4.addView(pn8Var3.U, sye.e(-2, -2, 51));
                        viewGroup = pn8Var3.U;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new i48(pn8Var3, (byte) 11));
                            pn8Var3.U.setOnTouchListener(new a7(pn8Var3, (byte) 14));
                        }
                        if (z4) {
                            pn8Var4 = pn8Var3;
                            z5 = true;
                        } else {
                            pn8 pn8Var8 = pn8Var3;
                            cw1 cw1Var6 = cw1Var2;
                            s99 s99Var = new s99((cw1Var2.getUserConfig().e() > cw1Var2.a() ? 1 : (cw1Var2.getUserConfig().e() == cw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, cw1Var2.getCurrentAccount(), pn8Var3.b, pn8Var3.getContext(), cw1Var6);
                            s99Var.a = true;
                            s99Var.setPadding(pl.M(4.0f) + (qf6.a0 ? 0 : 24), pl.M(4.0f), pl.M(4.0f) + (qf6.a0 ? 24 : 0), pl.M(22.0f));
                            pn8Var4 = pn8Var8;
                            u87 u87Var6 = u87Var2;
                            s99Var.setDelegate(new d5d(pn8Var4, cw1Var6, u87Var6, s99Var, false, (byte) 12));
                            pn8Var4.R = s99Var;
                            mn8Var4.addView(s99Var, sye.e(-2, (int) ((s99Var.getTopOffset() / pl.p) + 52.0f + 22.0f), 51));
                            TLRPC.ChatFull chatFull2 = cw1Var6.s8;
                            z5 = true;
                            s99Var.m(u87Var6, chatFull2, true);
                            pn8Var4.R.setTransitionProgress(1.0f);
                        }
                        pn8Var4.e();
                        pn8Var4.f0 = new vu1(this, (byte) 0);
                        pn8Var4.show();
                        return z5;
                    }
                }
                z2 = false;
                TLRPC.User user32 = cw1Var.f;
                if (user32 == null) {
                }
                z3 = z14;
                dy5 J22 = dy5.J(mn8Var, cw1Var.getResourceProvider(), null, !z12 || z14);
                if (z3) {
                }
                size = arrayList7.size();
                while (i < size) {
                }
                dy5Var.W(wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar)));
                dy5Var.T(jm0Var, h0e.k(stbVar), false);
                dy5Var.b0();
                ViewGroup viewGroup32 = dy5Var.F;
                pn8Var3.U = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                pn8Var3.U.setPivotY(0.0f);
                mn8Var4.addView(pn8Var3.U, sye.e(-2, -2, 51));
                viewGroup = pn8Var3.U;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z4) {
                }
                pn8Var4.e();
                pn8Var4.f0 = new vu1(this, (byte) 0);
                pn8Var4.show();
                return z5;
            }
        }
        return false;
    }

    @Override // gd2
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            cw1 cw1Var = this.a;
            mx3.D0(cw1Var, u87Var, cw1Var.fb, str2, str3, str4, str, i, i2, -1, cw1Var.X7());
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override // gd2
    public final String u(long j) {
        TLRPC.Peer peer;
        String C0;
        cw1 cw1Var = this.a;
        if (!mhc.w(cw1Var.f)) {
            TLRPC.Chat chat = cw1Var.e;
            if (chat != null && !oe2.V(chat) && (C0 = cw1Var.getMessagesController().C0(cw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = cw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return qf6.M0(2131743661, null);
            }
        }
        return null;
    }

    @Override // gd2
    public final void u0(md2 md2Var, long j) {
        Bundle k = x07.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, md2Var.getMessageObject(), null)) {
            eVar.presentFragment(new cw1(k));
        }
    }

    @Override // gd2
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !l11.j(str, false, false)) ? z : true;
        cw1 cw1Var = this.a;
        u02 u02Var = cw1Var.c4;
        if (u02Var != null) {
            u02Var.b(md2Var.getMessageObject(), str);
        }
        k11 k11Var = cw1Var.tc;
        if (k11Var != null) {
            k11Var.a(true);
        }
        cw1Var.tc = md2Var.getMessageObject() == null ? null : new iv1(this, md2Var);
        if (z2 || l11.g(parse, false, null)) {
            l11.t(cw1Var.getParentActivity(), parse, true, true, false, cw1Var.tc, null, false, true, false, false);
        } else {
            rj.o0(cw1Var, str, true, true, true, !z2, cw1Var.tc, webPage, cw1Var.Da);
        }
    }

    @Override // gd2
    public final void v(md2 md2Var, float f, float f2) {
        cw1 cw1Var = this.a;
        cw1Var.Y5(md2Var, false, false, f, f2, true, false, false);
        cw1Var.A0.getClass();
        cw1Var.Ec(RecyclerView.S(md2Var));
    }

    @Override // gd2
    public final void v1(md2 md2Var) {
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // gd2
    public final boolean w0(md2 md2Var) {
        int i;
        u87 messageObject;
        TLRPC.Message message;
        if (md2Var == null) {
            return false;
        }
        cw1 cw1Var = this.a;
        if (cw1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) cw1Var).currentAccount;
        if (!ah7.s1(i).E4() || (messageObject = md2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(cw1Var.e);
        }
        return false;
    }

    @Override // gd2
    public final boolean w1() {
        cw1 cw1Var = this.a;
        return cw1Var.m1.getKeyboardHeight() + cw1Var.Na >= pl.M(20.0f);
    }

    @Override // gd2
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        cw1 cw1Var = this.a;
        TLRPC.Chat chat = cw1Var.e;
        if (chat == null || oe2.V(chat)) {
            return false;
        }
        ah7 messagesController = cw1Var.getMessagesController();
        long j2 = cw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        bm6 bm6Var = (bm6) messagesController.s1.f(j2);
        if (bm6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) bm6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // gd2
    public final void y1(md2 md2Var, gr0 gr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = gr0Var.a;
        byte b2 = 4;
        cw1 cw1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    cw1Var.Y5(md2Var, true, false, md2Var.getLastTouchX(), md2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        cw1Var.g2.k(messageObject.Z1(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) cw1Var).currentAccount;
                boolean A = oe2.A(i, cw1Var.e, 24);
                if (A) {
                    i2 = ((e) cw1Var).currentAccount;
                    oe2.A(i2, cw1Var.e, 5);
                }
                tg tgVar = new tg((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                cw1Var.s5(tgVar, wj.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = vh3.n(message.from_id);
        y0 y0Var = new y0(this, message, (byte) 28);
        Pattern pattern = rj.a;
        Activity parentActivity = cw1Var.getParentActivity();
        byte b3 = 0;
        vd vdVar = new vd(0, null, parentActivity);
        String M0 = qf6.M0(2131744024, null);
        qd qdVar = vdVar.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(qf6.a0(null, null, 2131744023, ah7.s1(ygc.t0).A1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        uub.X(editText, wtb.G6, null);
        editText.setHint(qf6.M0(2131744022, null));
        uub.D(editText, wtb.H6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(wtb.T(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new ij(parentActivity)});
        editText.setPadding(qf6.a0 ? pl.M(24.0f) : 0, pl.M(8.0f), qf6.a0 ? 0 : pl.M(24.0f), pl.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        vdVar.n(frameLayout);
        vdVar.j(qf6.M0(2131751561, null), new o(y0Var, editText, b2));
        vdVar.g(qf6.M0(2131752562, null), null);
        qdVar.O = new ef(editText, b3);
        frameLayout.addView(editText, sye.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        pl.f3(new c1(editText, (byte) 11), 100L);
        cw1Var.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, null);
        }
    }

    @Override // gd2
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        er5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        cw1 cw1Var = this.a;
        if (!isEmpty) {
            l11.u(cw1Var.getParentActivity(), "https://" + cw1Var.getMessagesController().P2 + "/nft/" + str);
            return;
        }
        i = ((e) cw1Var).currentAccount;
        qq8 qq8Var = new qq8(cw1Var, i, user, null, null, cw1Var.Da);
        md2Var.getLocationOnScreen(new int[2]);
        qq8Var.m2 = md2Var.getNameStatusX();
        qq8Var.n2 = md2Var.getNameStatusY();
        qq8Var.q2 = md2Var.getScaleX();
        qq8Var.o2 = md2Var.getLeft();
        qq8Var.p2 = md2Var.getTop();
        qq8Var.r2 = md2Var;
        int f = mhc.f(user);
        if (f < 7) {
            qq8Var.l2 = Integer.valueOf(cw1Var.getThemedColor(wtb.r8[f]));
        } else {
            i2 = ((e) cw1Var).currentAccount;
            rg7 rg7Var = ah7.s1(i2).H3;
            qg7 d = rg7Var != null ? rg7Var.d(f) : null;
            qq8Var.l2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        cm cmVar = md2Var.Ga;
        if (cmVar != null && (cmVar.f[0] instanceof em)) {
            qq8Var.q2 *= 0.95f;
            if (document != null) {
                bf0 bf0Var = new bf0(cw1Var.getParentActivity());
                cmb d2 = nr3.d(document.thumbs, wtb.m6, 0.2f, false);
                TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = er5.b(document);
                    if (d2 != null) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && u87.L2(document, false)) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    b = er5.b(document);
                    str2 = "160_160";
                }
                er5 er5Var = b;
                String str3 = str2;
                bf0Var.setLayerNum(7);
                bf0Var.setRoundRadius(pl.M(4.0f));
                bf0Var.k(er5Var, str3, er5.c(x, document), "140_140", d2, document);
                if (u87.C4(document)) {
                    Integer num = qq8Var.l2;
                    bf0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : cw1Var.getThemedColor(wtb.v6), PorterDuff.Mode.SRC_IN));
                    qq8Var.t2 = u87.j1(document);
                } else {
                    qq8Var.t2 = u87.j1(document);
                }
                qq8Var.s2 = bf0Var;
                qq8Var.v2 = true;
            }
        }
        cw1Var.showDialog(qq8Var);
    }

    @Override // gd2
    public final void z1() {
        stb stbVar;
        cw1 cw1Var = this.a;
        if (cw1Var.m1 == null || cw1Var.getParentActivity() == null) {
            return;
        }
        Context context = cw1Var.m1.getContext();
        stbVar = ((e) cw1Var).resourceProvider;
        sh5.U0(context, cw1Var, stbVar, null);
    }
}
