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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lv1 implements fd2 {
    public final /* synthetic */ bw1 a;

    public lv1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
        t87 messageObject;
        if (ld2Var == null || (messageObject = ld2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int e1 = messageObject.e1();
        bw1 bw1Var = this.a;
        if (bw1Var.pc == e1 && bw1Var.qc == 7) {
            return;
        }
        TLRPC.InputPeer j1 = bw1Var.getMessagesController().j1(t87.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = j1;
        getrichmessage.id = e1;
        j11 j11Var = bw1Var.tc;
        if (j11Var != null) {
            j11Var.a(true);
            bw1Var.tc = null;
        }
        int[] iArr = new int[1];
        er1 er1Var = new er1(bw1Var, e1, ld2Var, (byte) 2);
        er1Var.b = new kk1(bw1Var, iArr, (byte) 14);
        bw1Var.tc = er1Var;
        er1Var.d();
        iArr[0] = bw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new pc((byte) 0), new qn1(bw1Var, er1Var, iArr, ld2Var, messageObject, (byte) 2));
    }

    @Override // fd2
    public final void A0(ld2 ld2Var, boolean z) {
        f(ld2Var, z, true, false);
    }

    @Override // fd2
    public final boolean A1(om omVar) {
        TLRPC.InputStickerSet i1;
        int i;
        bw1 bw1Var = this.a;
        if (!bw1Var.getMessagesController().L3() && omVar != null && !omVar.standard) {
            long documentId = omVar.getDocumentId();
            TLRPC.Document document = omVar.document;
            if (document == null) {
                i = ((e) bw1Var).currentAccount;
                document = dm.e(i, documentId);
            }
            if (document != null && (i1 = t87.i1(document)) != null) {
                hw6.d0(ygc.t0).n0(i1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(i1);
                o04 o04Var = new o04(bw1Var, bw1Var.getParentActivity(), bw1Var.Da, arrayList);
                g04 g04Var = o04Var.l1;
                g04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(g04Var);
                g04Var.w = imageReceiver;
                if (g04Var.d) {
                    imageReceiver.I();
                }
                g04Var.x = true;
                g04Var.y.e(true, 1.0f);
                g04Var.w.Z(dr5.b(document), "140_140", dr5.c(qe4.x(document.thumbs, 90, false, null, false), document), "140_140", mr3.d(document.thumbs, xtb.m6, 0.2f, true), 0L, null, null, 0);
                g04Var.w.m0(7);
                ImageReceiver imageReceiver2 = g04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = g04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(g04Var);
                boolean X7 = bw1Var.X7();
                o04Var.g0 = X7;
                o04Var.h = X7;
                bw1Var.showDialog(o04Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(ld2 ld2Var) {
        t87 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        o87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (t87) arrayList.get(0);
                t87 t87Var = messageObject;
                messageReplies = t87Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                bw1 bw1Var = this.a;
                bw1Var.pa(bw1Var.e.id, t87Var, t87Var.e1(), j2, i2, 0, null);
            }
        }
        messageObject = ld2Var.getMessageObject();
        t87 t87Var2 = messageObject;
        messageReplies = t87Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        bw1 bw1Var2 = this.a;
        bw1Var2.pa(bw1Var2.e.id, t87Var2, t87Var2.e1(), j22, i22, 0, null);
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
    
        if (ne2.p0(r6.e) == false) goto L159;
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
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        gzb gzbVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        t87 t87Var;
        String str;
        boolean z;
        final ?? r11;
        bw1 bw1Var;
        gzb gzbVar2;
        int i2;
        im0 im0Var;
        t87 t87Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        im0 im0Var2;
        ViewGroup viewGroup;
        boolean z5;
        t87 t87Var3;
        jzb jzbVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        bw1 bw1Var2;
        hm1 hm1Var;
        cy5 cy5Var;
        boolean z6;
        im0 im0Var3;
        int size;
        int i3;
        ViewGroup viewGroup2;
        jzb jzbVar2;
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
        final bw1 bw1Var3 = this.a;
        if (bw1Var3.getParentActivity() != null && bw1Var3.getParentActivity() != null) {
            fk5 fk5Var = bw1Var3.M1;
            if (fk5Var != null && fk5Var.W) {
                fk5Var.f(true);
            }
            zt1 zt1Var = bw1Var3.Q1;
            if (zt1Var != null && zt1Var.W) {
                zt1Var.f(true);
            }
            t87 primaryMessageObject = ld2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia m1 = t87.m1(primaryMessageObject);
            if (primaryMessageObject != null && (m1 instanceof TLRPC.TL_messageMediaToDo)) {
                bw1Var3.v5 = primaryMessageObject;
                bw1Var3.w5 = null;
                final jzb jzbVar3 = new jzb(bw1Var3.getParentActivity(), bw1Var3.getResourceProvider());
                final int i4 = todoItem.id;
                jzbVar3.L = ld2Var;
                jzbVar3.P = i4;
                t87 messageObject = ld2Var.getMessageObject();
                jzbVar3.H = messageObject;
                jzbVar3.I = messageObject != null && messageObject.O3();
                ld2 ld2Var2 = jzbVar3.L;
                gzb gzbVar3 = jzbVar3.c;
                if (ld2Var2 != null) {
                    jzbVar3.M = bw1Var3.R9 - ol.M(4.0f);
                    jzbVar3.N = ld2Var.n;
                    if (ld2Var.getParent() instanceof View) {
                        View view = (View) ld2Var.getParent();
                        jzbVar3.M = view.getY() + jzbVar3.M;
                        jzbVar3.N = view.getY() + jzbVar3.N;
                    }
                    int width = jzbVar3.L.getWidth();
                    int height = jzbVar3.L.getHeight();
                    jzbVar3.L.getHeight();
                    hzb hzbVar = new hzb(jzbVar3, jzbVar3.getContext(), ygc.t0, jzbVar3.L.getResourcesProvider(), i4, width, height);
                    jzbVar3.J = hzbVar;
                    jzbVar3.L.s0(hzbVar);
                    jzbVar3.J.t0(jzbVar3.L);
                    jzbVar3.J.setDelegate(new izb(jzbVar3));
                    hzb hzbVar2 = jzbVar3.J;
                    t87 t87Var4 = jzbVar3.H;
                    o87 currentMessagesGroup = jzbVar3.L.getCurrentMessagesGroup();
                    ld2 ld2Var3 = jzbVar3.L;
                    hzbVar2.z3(t87Var4, currentMessagesGroup, ld2Var3.G, ld2Var3.F, ld2Var3.H, false);
                    gzbVar3.addView(jzbVar3.J, new FrameLayout.LayoutParams(jzbVar3.L.getWidth(), height, 51));
                    on8 on8Var = new on8(jzbVar3.getContext(), ygc.t0, jzbVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    jzbVar3.K = on8Var;
                    jzbVar3.L.u0(on8Var);
                    jzbVar3.L.s0(jzbVar3.K);
                    jzbVar3.K.t0(jzbVar3.L);
                    jzbVar3.K.setDelegate(new mpf((byte) 27));
                    on8 on8Var2 = jzbVar3.K;
                    t87 t87Var5 = jzbVar3.H;
                    o87 currentMessagesGroup2 = jzbVar3.L.getCurrentMessagesGroup();
                    ld2 ld2Var4 = jzbVar3.L;
                    on8Var2.z3(t87Var5, currentMessagesGroup2, ld2Var4.G, ld2Var4.F, ld2Var4.H, false);
                    gzbVar3.addView(jzbVar3.K, new FrameLayout.LayoutParams(jzbVar3.L.getWidth(), height, 51));
                }
                is1 is1Var = jzbVar3.e;
                is1Var.bringToFront();
                gzb gzbVar4 = jzbVar3.d;
                gzbVar4.bringToFront();
                jzbVar3.h.bringToFront();
                is1Var.v(false);
                stb stbVar = jzbVar3.a;
                cy5 I = cy5.I(gzbVar3, stbVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) t87.m1(jzbVar3.H);
                int i5 = 0;
                while (true) {
                    gzbVar = gzbVar3;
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
                    gzbVar3 = gzbVar;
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
                if (!jzbVar3.H.q()) {
                    t87Var = primaryMessageObject;
                    str = null;
                    z = false;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        t87Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        t87Var = primaryMessageObject;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i10) ? pf6.a0(null, null, 2131743720, pf6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? pf6.a0(null, null, 2131743719, pf6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? pf6.a0(null, null, 2131743721, pf6.D0().p0().format(new Date(j)), pf6.D0().o0().format(new Date(j))) : pf6.a0(null, null, 2131743721, pf6.D0().B0().format(new Date(j)), pf6.D0().o0().format(new Date(j)));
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
                        I.b(R.drawable.msg_cancel, pf6.M0(2131743691, null), new Runnable() { // from class: czb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i4;
                                bw1 bw1Var4 = bw1Var3;
                                jzb jzbVar4 = jzbVar3;
                                switch (b2) {
                                    case 0:
                                        cn8 cn8Var = new cn8(bw1Var4);
                                        cn8Var.s0(t87.m1(jzbVar4.H), false, i11);
                                        cn8Var.f0 = new k2a(jzbVar4, bw1Var4, (byte) 13);
                                        bw1Var4.presentFragment(cn8Var);
                                        jzbVar4.b(false);
                                        break;
                                    case 1:
                                        if (bw1Var4.W7()) {
                                            Toast.makeText(jzbVar4.getContext(), pf6.M0(2131748236, null), 1).show();
                                        } else {
                                            hzb hzbVar3 = jzbVar4.J;
                                            hzbVar3.Q3(hzbVar3.e2(i11), false);
                                        }
                                        jzbVar4.b(true);
                                        break;
                                    default:
                                        if (bw1Var4.W7()) {
                                            Toast.makeText(jzbVar4.getContext(), pf6.M0(2131748236, null), 1).show();
                                        } else {
                                            hzb hzbVar4 = jzbVar4.J;
                                            hzbVar4.Q3(hzbVar4.e2(i11), false);
                                        }
                                        jzbVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        if (todoItem2 == null) {
                        }
                        if (jzbVar3.H.u(bw1Var3.e)) {
                        }
                        bw1Var = bw1Var3;
                        gzbVar2 = gzbVar;
                        i2 = 51;
                        I.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                        lm0 k = i0e.k(stbVar);
                        im0Var = jzbVar3.G;
                        I.T(im0Var, k, r11);
                        I.b0();
                        ViewGroup viewGroup3 = I.F;
                        jzbVar3.R = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        jzbVar3.R.setPivotY(0.0f);
                        gzbVar4.addView(jzbVar3.R, tye.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        bw1Var.I6(t87Var, arrayList3, arrayList4, arrayList5);
                        hm1 hm1Var2 = new hm1(bw1Var, (byte) 10);
                        t87Var2 = jzbVar3.H;
                        ArrayList arrayList6 = bw1Var.getMediaDataController().n;
                        if (bw1Var.y()) {
                        }
                        if (t87Var2.k3()) {
                        }
                        boolean z9 = z3;
                        if (!z2) {
                        }
                        if (bw1Var.e == null) {
                        }
                        im0Var2 = im0Var;
                        viewGroup = gzbVar4;
                        if (!z2) {
                        }
                        z5 = false;
                        TLRPC.User user3 = bw1Var.f;
                        if (user3 == null) {
                        }
                        boolean z10 = z5;
                        cy5 J = cy5.J(gzbVar2, bw1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList3.size();
                        while (i3 < size) {
                        }
                        cy5Var.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                        cy5Var.T(im0Var3, i0e.k(stbVar), false);
                        cy5Var.b0();
                        ViewGroup viewGroup4 = cy5Var.F;
                        jzbVar.T = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        jzbVar.T.setPivotY(0.0f);
                        viewGroup.addView(jzbVar.T, tye.e(-2, -2, 51));
                        viewGroup2 = jzbVar.T;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        jzbVar2.e();
                        jzbVar2.d0 = new uu1(this, (byte) 5);
                        jzbVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, pf6.M0(2131743691, null), new Runnable() { // from class: czb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            int i11 = i4;
                            bw1 bw1Var4 = bw1Var3;
                            jzb jzbVar4 = jzbVar3;
                            switch (b2) {
                                case 0:
                                    cn8 cn8Var = new cn8(bw1Var4);
                                    cn8Var.s0(t87.m1(jzbVar4.H), false, i11);
                                    cn8Var.f0 = new k2a(jzbVar4, bw1Var4, (byte) 13);
                                    bw1Var4.presentFragment(cn8Var);
                                    jzbVar4.b(false);
                                    break;
                                case 1:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(jzbVar4.getContext(), pf6.M0(2131748236, null), 1).show();
                                    } else {
                                        hzb hzbVar3 = jzbVar4.J;
                                        hzbVar3.Q3(hzbVar3.e2(i11), false);
                                    }
                                    jzbVar4.b(true);
                                    break;
                                default:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(jzbVar4.getContext(), pf6.M0(2131748236, null), 1).show();
                                    } else {
                                        hzb hzbVar4 = jzbVar4.J;
                                        hzbVar4.Q3(hzbVar4.e2(i11), false);
                                    }
                                    jzbVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    t87Var = primaryMessageObject;
                    str = null;
                    z = false;
                    final byte b2 = 2;
                    I.b(R.drawable.msg_select, pf6.M0(2131743728, null), new Runnable() { // from class: czb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            int i11 = i4;
                            bw1 bw1Var4 = bw1Var3;
                            jzb jzbVar4 = jzbVar3;
                            switch (b22) {
                                case 0:
                                    cn8 cn8Var = new cn8(bw1Var4);
                                    cn8Var.s0(t87.m1(jzbVar4.H), false, i11);
                                    cn8Var.f0 = new k2a(jzbVar4, bw1Var4, (byte) 13);
                                    bw1Var4.presentFragment(cn8Var);
                                    jzbVar4.b(false);
                                    break;
                                case 1:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(jzbVar4.getContext(), pf6.M0(2131748236, null), 1).show();
                                    } else {
                                        hzb hzbVar3 = jzbVar4.J;
                                        hzbVar3.Q3(hzbVar3.e2(i11), false);
                                    }
                                    jzbVar4.b(true);
                                    break;
                                default:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(jzbVar4.getContext(), pf6.M0(2131748236, null), 1).show();
                                    } else {
                                        hzb hzbVar4 = jzbVar4.J;
                                        hzbVar4.Q3(hzbVar4.e2(i11), false);
                                    }
                                    jzbVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                if (todoItem2 == null) {
                    I.b(R.drawable.menu_reply, pf6.M0(2131743712, str), new uyb((Object) jzbVar3, (Object) bw1Var3, (Object) todoItem2, (byte) 1), z);
                    if (t87.B0(jzbVar3.H.k) < 0) {
                        zg7 s1 = zg7.s1(jzbVar3.H.K1);
                        String q = uh3.q(s1.b2(t87.B0(jzbVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.N2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-t87.B0(jzbVar3.H.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(jzbVar3.H.e1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, pf6.M0(2131751719, null), new ieb((Object) jzbVar3, (Object) sb2, (byte) 18), false);
                    } else {
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, pf6.M0(2131751724, str2), new ieb((Object) jzbVar3, (Object) todoItem2, (byte) 19), z8);
                    r11 = z8;
                } else {
                    r11 = z;
                }
                if (jzbVar3.H.u(bw1Var3.e)) {
                    I.b(R.drawable.msg_edit, pf6.M0(2131743715, null), new Runnable() { // from class: czb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = r11;
                            int i11 = i;
                            bw1 bw1Var4 = bw1Var3;
                            jzb jzbVar4 = jzbVar3;
                            switch (b22) {
                                case 0:
                                    cn8 cn8Var = new cn8(bw1Var4);
                                    cn8Var.s0(t87.m1(jzbVar4.H), false, i11);
                                    cn8Var.f0 = new k2a(jzbVar4, bw1Var4, (byte) 13);
                                    bw1Var4.presentFragment(cn8Var);
                                    jzbVar4.b(false);
                                    break;
                                case 1:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(jzbVar4.getContext(), pf6.M0(2131748236, null), 1).show();
                                    } else {
                                        hzb hzbVar3 = jzbVar4.J;
                                        hzbVar3.Q3(hzbVar3.e2(i11), false);
                                    }
                                    jzbVar4.b(true);
                                    break;
                                default:
                                    if (bw1Var4.W7()) {
                                        Toast.makeText(jzbVar4.getContext(), pf6.M0(2131748236, null), 1).show();
                                    } else {
                                        hzb hzbVar4 = jzbVar4.J;
                                        hzbVar4.Q3(hzbVar4.e2(i11), false);
                                    }
                                    jzbVar4.b(true);
                                    break;
                            }
                        }
                    }, r11);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        bw1Var = bw1Var3;
                        gzbVar2 = gzbVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, pf6.M0(2131743716, null), new tka((Object) jzbVar3, (Object) tL_messageMediaToDo, i4, (Object) bw1Var, (byte) 12), r11);
                        I.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                        lm0 k2 = i0e.k(stbVar);
                        im0Var = jzbVar3.G;
                        I.T(im0Var, k2, r11);
                        I.b0();
                        ViewGroup viewGroup32 = I.F;
                        jzbVar3.R = viewGroup32;
                        viewGroup32.setPivotX(0.0f);
                        jzbVar3.R.setPivotY(0.0f);
                        gzbVar4.addView(jzbVar3.R, tye.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        bw1Var.I6(t87Var, arrayList32, arrayList42, arrayList52);
                        hm1 hm1Var22 = new hm1(bw1Var, (byte) 10);
                        t87Var2 = jzbVar3.H;
                        ArrayList arrayList62 = bw1Var.getMediaDataController().n;
                        z2 = bw1Var.y() && !bw1Var.W7() && bw1Var.f == null && t87Var2.w2() && !((ne2.T(bw1Var.e) && !bw1Var.e.megagroup) || ne2.p0(bw1Var.e) || arrayList62.isEmpty() || !t87Var2.k.reactions.can_see_list || t87Var2.k4());
                        if (t87Var2.k3()) {
                            TLRPC.ChatFull N0 = bw1Var.getMessagesController().N0(-t87Var2.Z0());
                            if (N0 != null) {
                                if (bw1Var.y()) {
                                    if (bw1Var.g4 == 5) {
                                        if (bw1Var.W7()) {
                                            if (!t87Var2.c4()) {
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
                            if (!t87Var2.k4() && bw1Var.g4 != 5 && !bw1Var.y() && !bw1Var.W7() && t87Var2.c4()) {
                                if ((r8 = bw1Var.s8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z92 = z3;
                        z4 = (!z2 || bw1Var.W7() || bw1Var.e == null || !t87Var2.O3() || !t87Var2.p4() || t87Var2.Y2() || t87Var2.n4() || t87Var2.m4() || t87Var2.k.media_unread || t87Var2.E4() || ConnectionsManager.getInstance(bw1Var.getCurrentAccount()).getCurrentTime() - t87Var2.k.date >= bw1Var.getMessagesController().l4.X0.f() || (!ne2.n0(bw1Var.e) && ne2.T(bw1Var.e)) || (chatFull = bw1Var.s8) == null || chatFull.participants_count > bw1Var.getMessagesController().l4.W0.f() || (t87Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || bw1Var.g4 == 3 || !t87Var2.z() || ne2.p0(bw1Var.e)) ? false : true;
                        if (bw1Var.e == null && !t87Var2.N3() && ne2.p0(bw1Var.e)) {
                            im0Var2 = im0Var;
                            if (ne2.A(bw1Var.getCurrentAccount(), bw1Var.e, 24)) {
                                viewGroup = gzbVar4;
                                long j2 = bw1Var.e.linked_monoforum_id;
                                t87Var2.Z0();
                                if (!z2 && bw1Var.e == null && bw1Var.h == null && (user = bw1Var.f) != null && !mhc.D(user) && !mhc.B(bw1Var.f) && !mhc.u(bw1Var.f)) {
                                    user2 = bw1Var.f;
                                    if (!user2.bot && !mhc.C(user2.id) && (((userFull = bw1Var.t8) == null || !userFull.read_dates_private) && !bw1Var.W7() && t87Var2.O3() && t87Var2.p4() && !t87Var2.Y2() && !t87Var2.n4() && !t87Var2.m4() && !t87Var2.k.media_unread && !t87Var2.E4() && bw1Var.getConnectionsManager().getCurrentTime() - t87Var2.k.date < bw1Var.getMessagesController().l4.Y0.f() && !(t87Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                        z5 = true;
                                        TLRPC.User user32 = bw1Var.f;
                                        boolean z11 = ((user32 == null && (mhc.B(user32) || mhc.u(bw1Var.f))) || bw1Var.W7() || !t87Var2.X2() || (t87Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                        boolean z102 = z5;
                                        cy5 J2 = cy5.J(gzbVar2, bw1Var.getResourceProvider(), null, !z2 || z4);
                                        if (z4) {
                                            t87Var3 = t87Var2;
                                            jzbVar = jzbVar3;
                                            arrayList = arrayList42;
                                            arrayList2 = arrayList52;
                                            bw1Var2 = bw1Var;
                                            hm1Var = hm1Var22;
                                            cy5Var = J2;
                                            z6 = z92;
                                            im0Var3 = im0Var2;
                                            if (z102) {
                                                cy5Var.r(new x97(jzbVar.getContext(), 0, t87Var3, new bzb(jzbVar, (byte) 0), jzbVar.a), tye.o(-1, 36));
                                                cy5Var.k();
                                            } else if (z11) {
                                                cy5Var.r(new x97(jzbVar.getContext(), 1, t87Var3, new bzb(jzbVar, (byte) 2), jzbVar.a), tye.o(-1, 36));
                                                cy5Var.k();
                                            }
                                        } else {
                                            da7 da7Var = new da7(jzbVar3.getContext(), bw1Var.getCurrentAccount(), t87Var2, bw1Var.e);
                                            FrameLayout frameLayout = new FrameLayout(jzbVar3.getContext());
                                            frameLayout.addView(da7Var, tye.c(36.0f, -1));
                                            cy5 M = J2.M();
                                            a8 a8Var = new a8(0, jzbVar3.a, jzbVar3.getContext(), true, false);
                                            a8Var.setItemHeight(44);
                                            t87Var3 = t87Var2;
                                            a8Var.j(pf6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                                            a8Var.getTextView().setPadding(pf6.a0 ? 0 : ol.M(40.0f), 0, pf6.a0 ? ol.M(40.0f) : 0, 0);
                                            FrameLayout frameLayout2 = new FrameLayout(jzbVar3.getContext());
                                            LinearLayout linearLayout = new LinearLayout(jzbVar3.getContext());
                                            vub.h(xtb.G8, stbVar, linearLayout);
                                            linearLayout.setOrientation(1);
                                            arrayList2 = arrayList52;
                                            bw1Var2 = bw1Var;
                                            mc9 a = da7Var.a();
                                            frameLayout2.addView(a8Var);
                                            linearLayout.addView(frameLayout2);
                                            z6 = z92;
                                            linearLayout.addView(new j8(jzbVar3.getContext(), stbVar), tye.o(-1, 8));
                                            frameLayout2.setOnClickListener(new kn8(J2, (byte) 1));
                                            hm1Var = hm1Var22;
                                            arrayList = arrayList42;
                                            im0Var3 = im0Var2;
                                            fzb fzbVar = new fzb(jzbVar3, da7Var, bw1Var2, a, linearLayout, J2, M);
                                            cy5Var = J2;
                                            jzbVar = jzbVar3;
                                            da7Var.setOnClickListener(fzbVar);
                                            linearLayout.addView(a, tye.o(-1, -2));
                                            M.q(linearLayout);
                                            cy5Var.q(frameLayout);
                                            cy5Var.k();
                                        }
                                        size = arrayList32.size();
                                        for (i3 = 0; i3 < size; i3++) {
                                            cy5Var.b(((Integer) arrayList32.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new q49((Object) jzbVar, (Object) hm1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 28), false);
                                        }
                                        cy5Var.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                                        cy5Var.T(im0Var3, i0e.k(stbVar), false);
                                        cy5Var.b0();
                                        ViewGroup viewGroup42 = cy5Var.F;
                                        jzbVar.T = viewGroup42;
                                        viewGroup42.setPivotX(0.0f);
                                        jzbVar.T.setPivotY(0.0f);
                                        viewGroup.addView(jzbVar.T, tye.e(-2, -2, 51));
                                        viewGroup2 = jzbVar.T;
                                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new ezb(jzbVar, (byte) 0));
                                            jzbVar.T.setOnTouchListener(new a7(jzbVar, (byte) 17));
                                        }
                                        if (z6) {
                                            jzbVar2 = jzbVar;
                                            z7 = true;
                                        } else {
                                            bw1 bw1Var4 = bw1Var2;
                                            r99 r99Var = new r99((bw1Var2.getUserConfig().e() > bw1Var2.a() ? 1 : (bw1Var2.getUserConfig().e() == bw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, bw1Var2.getCurrentAccount(), jzbVar.a, jzbVar.getContext(), bw1Var4);
                                            r99Var.a = true;
                                            r99Var.setPadding(ol.M(4.0f) + (pf6.a0 ? 0 : 24), ol.M(4.0f), ol.M(4.0f) + (pf6.a0 ? 24 : 0), ol.M(22.0f));
                                            jzbVar2 = jzbVar;
                                            t87 t87Var6 = t87Var3;
                                            r99Var.setDelegate(new d5d(jzbVar2, bw1Var4, t87Var6, r99Var, false, (byte) 16));
                                            jzbVar2.Q = r99Var;
                                            viewGroup.addView(r99Var, tye.e(-2, (int) ((r99Var.getTopOffset() / ol.p) + 52.0f + 22.0f), 51));
                                            z7 = true;
                                            r99Var.m(t87Var6, bw1Var4.s8, true);
                                            jzbVar2.Q.setTransitionProgress(1.0f);
                                        }
                                        jzbVar2.e();
                                        jzbVar2.d0 = new uu1(this, (byte) 5);
                                        jzbVar2.show();
                                        return z7;
                                    }
                                }
                                z5 = false;
                                TLRPC.User user322 = bw1Var.f;
                                if (user322 == null) {
                                }
                                boolean z1022 = z5;
                                cy5 J22 = cy5.J(gzbVar2, bw1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                }
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                cy5Var.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                                cy5Var.T(im0Var3, i0e.k(stbVar), false);
                                cy5Var.b0();
                                ViewGroup viewGroup422 = cy5Var.F;
                                jzbVar.T = viewGroup422;
                                viewGroup422.setPivotX(0.0f);
                                jzbVar.T.setPivotY(0.0f);
                                viewGroup.addView(jzbVar.T, tye.e(-2, -2, 51));
                                viewGroup2 = jzbVar.T;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z6) {
                                }
                                jzbVar2.e();
                                jzbVar2.d0 = new uu1(this, (byte) 5);
                                jzbVar2.show();
                                return z7;
                            }
                        } else {
                            im0Var2 = im0Var;
                        }
                        viewGroup = gzbVar4;
                        if (!z2) {
                            user2 = bw1Var.f;
                            if (!user2.bot) {
                                z5 = true;
                                TLRPC.User user3222 = bw1Var.f;
                                if (user3222 == null) {
                                }
                                boolean z10222 = z5;
                                cy5 J222 = cy5.J(gzbVar2, bw1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                }
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                cy5Var.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                                cy5Var.T(im0Var3, i0e.k(stbVar), false);
                                cy5Var.b0();
                                ViewGroup viewGroup4222 = cy5Var.F;
                                jzbVar.T = viewGroup4222;
                                viewGroup4222.setPivotX(0.0f);
                                jzbVar.T.setPivotY(0.0f);
                                viewGroup.addView(jzbVar.T, tye.e(-2, -2, 51));
                                viewGroup2 = jzbVar.T;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z6) {
                                }
                                jzbVar2.e();
                                jzbVar2.d0 = new uu1(this, (byte) 5);
                                jzbVar2.show();
                                return z7;
                            }
                        }
                        z5 = false;
                        TLRPC.User user32222 = bw1Var.f;
                        if (user32222 == null) {
                        }
                        boolean z102222 = z5;
                        cy5 J2222 = cy5.J(gzbVar2, bw1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        cy5Var.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                        cy5Var.T(im0Var3, i0e.k(stbVar), false);
                        cy5Var.b0();
                        ViewGroup viewGroup42222 = cy5Var.F;
                        jzbVar.T = viewGroup42222;
                        viewGroup42222.setPivotX(0.0f);
                        jzbVar.T.setPivotY(0.0f);
                        viewGroup.addView(jzbVar.T, tye.e(-2, -2, 51));
                        viewGroup2 = jzbVar.T;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        jzbVar2.e();
                        jzbVar2.d0 = new uu1(this, (byte) 5);
                        jzbVar2.show();
                        return z7;
                    }
                }
                bw1Var = bw1Var3;
                gzbVar2 = gzbVar;
                i2 = 51;
                I.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                lm0 k22 = i0e.k(stbVar);
                im0Var = jzbVar3.G;
                I.T(im0Var, k22, r11);
                I.b0();
                ViewGroup viewGroup322 = I.F;
                jzbVar3.R = viewGroup322;
                viewGroup322.setPivotX(0.0f);
                jzbVar3.R.setPivotY(0.0f);
                gzbVar4.addView(jzbVar3.R, tye.e(-2, -2, i2));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                bw1Var.I6(t87Var, arrayList322, arrayList422, arrayList522);
                hm1 hm1Var222 = new hm1(bw1Var, (byte) 10);
                t87Var2 = jzbVar3.H;
                ArrayList arrayList622 = bw1Var.getMediaDataController().n;
                if (bw1Var.y()) {
                }
                if (t87Var2.k3()) {
                }
                boolean z922 = z3;
                if (!z2) {
                }
                if (bw1Var.e == null) {
                }
                im0Var2 = im0Var;
                viewGroup = gzbVar4;
                if (!z2) {
                }
                z5 = false;
                TLRPC.User user322222 = bw1Var.f;
                if (user322222 == null) {
                }
                boolean z1022222 = z5;
                cy5 J22222 = cy5.J(gzbVar2, bw1Var.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList322.size();
                while (i3 < size) {
                }
                cy5Var.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                cy5Var.T(im0Var3, i0e.k(stbVar), false);
                cy5Var.b0();
                ViewGroup viewGroup422222 = cy5Var.F;
                jzbVar.T = viewGroup422222;
                viewGroup422222.setPivotX(0.0f);
                jzbVar.T.setPivotY(0.0f);
                viewGroup.addView(jzbVar.T, tye.e(-2, -2, 51));
                viewGroup2 = jzbVar.T;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                jzbVar2.e();
                jzbVar2.d0 = new uu1(this, (byte) 5);
                jzbVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
        if (ld2Var == null || document == null) {
            return;
        }
        bw1 bw1Var = this.a;
        if (bw1Var.getParentLayout() == null || !W1(ld2Var)) {
            return;
        }
        boolean J3 = t87.J3(document);
        ld2Var.setScrimBlockBounds(rectF);
        cy5 K = cy5.K(bw1Var, ld2Var);
        K.b(R.drawable.msg_download, pf6.M0(J3 ? 2131745626 : 2131745646, null), new po1(this, ld2Var, document, (byte) 6), false);
        K.p = new wu1(ld2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // fd2
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
        ro5 ro5Var;
        int i;
        int i2;
        ro5 ro5Var2;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        ro5Var = ((e) bw1Var).parentLayout;
        if (ro5Var != null) {
            ro5Var2 = ((e) bw1Var).parentLayout;
            if (((ActionBarLayout) ro5Var2).w()) {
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
            if (ne2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) bw1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) bw1Var).currentAccount;
                zc4 zc4Var = new zc4(j, j2, 0, "open_channel", null, "channel_rec", null, wc4.g(i2), Utilities.b.nextLong());
                String i3 = wc4.i(i);
                if (i3 != null) {
                    wc4.e.postRunnable(new pc4(i3, zc4Var, b));
                }
            }
            bw1Var.presentFragment(new bw1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, bw1Var.getResourceProvider(), bw1Var.getParentActivity());
        vub.h(xtb.G8, bw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        a8 a8Var = new a8(bw1Var.getParentActivity(), false, false);
        a8Var.j(pf6.M0(2131747525, null), R.drawable.msg_channel, null);
        a8Var.setMinimumWidth(es7.p2);
        a8Var.setOnClickListener(new r91(this, (byte) 9));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(bw1Var.getParentActivity(), false, false);
        a8Var2.j(pf6.M0(2131746376, null), R.drawable.msg_addbot, null);
        a8Var2.setMinimumWidth(es7.p2);
        a8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, ld2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        bw1 bw1Var2 = new bw1(bundle);
        bw1Var2.ia = true;
        bw1Var.presentFragmentAsPreviewWithMenu(bw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        bw1Var.p5();
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
        t87 messageObject = ld2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.g6(true);
        bw1 bw1Var = this.a;
        bw1Var.getMessagesStorage().Z1(t87.B0(messageObject.k), messageObject.k);
        bw1Var.getMessagesController().j4.g(messageObject, true, false);
        f(ld2Var, true, false, true);
    }

    @Override // fd2
    public final boolean G0(ld2 ld2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean l3 = t87.l3(ld2Var.getMessageObject().k);
        bw1 bw1Var = this.a;
        if (l3) {
            TLRPC.Message message = ld2Var.getMessageObject().k;
            long n = uh3.n(message != null ? message.from_id : null);
            b41 b0 = b41.b0(bw1Var);
            i2 = ((e) bw1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, ol.T2(pf6.a0(null, null, 2131743726, uh3.k(i2, n)))).k(true);
            return false;
        }
        if (!ld2Var.getMessageObject().q()) {
            TLRPC.Message message2 = ld2Var.getMessageObject().k;
            long n2 = uh3.n(message2 != null ? message2.from_id : null);
            b41 b02 = b41.b0(bw1Var);
            i = ((e) bw1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, ol.T2(pf6.a0(null, null, 2131743727, uh3.k(i, n2)))).k(true);
            return false;
        }
        if (!bw1Var.getUserConfig().p()) {
            b41.b0(bw1Var).Q(R.raw.star_premium_2, 36, ol.O2(pf6.M0(2131743703, null), -1, 2, new uu1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = ne2.M(bw1Var.e, bw1Var.s8, true);
        final dda sendMessagesHelper = bw1Var.getSendMessagesHelper();
        final t87 messageObject = ld2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(t87.B0(messageObject.k)), Integer.valueOf(messageObject.e1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.e1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(t87.B0(messageObject.k));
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
                    t87 t87Var = messageObject;
                    final long B0 = t87.B0(t87Var.k);
                    final int e1 = t87Var.e1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    uq3 uq3Var = messagesStorage.a;
                    final long j = M;
                    uq3Var.c(new Runnable() { // from class: ui7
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
                            int i4 = e1;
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
                                            t87.Z5(pj7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = pj7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                t87.q5(TLdeserialize);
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
                                            t87.Z5(pj7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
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
                    ddaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                }
                ol.d3(new u84((Object) ddaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [lv1] */
    @Override // fd2
    public final void G1(ld2 ld2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = ld2Var.getCurrentUser();
        bw1 bw1Var = this.a;
        if (!ol.D1(bw1Var.getParentActivity()) || (chat = bw1Var.e) == null || currentUser == null || ne2.V(chat)) {
            return;
        }
        zg7 messagesController = bw1Var.getMessagesController();
        long j = bw1Var.e.id;
        long j2 = currentUser.id;
        am6 am6Var = (am6) messagesController.q1.f(j);
        if (am6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) am6Var.f(j2);
        e(ld2Var, chatParticipant);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (uh3.n(r5) != r8.l6) goto L77;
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
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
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
        t87 t87Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        bw1 bw1Var = this.a;
        if (!b && !z) {
            aVar = ((e) bw1Var).actionBar;
            if ((aVar.B() || bw1Var.b8()) && !bw1Var.w9.y(ld2Var.getMessageObject())) {
                bw1Var.Ra(ld2Var, f, f2, !ld2Var.E2(f));
                return;
            }
            return;
        }
        if (mhc.B(bw1Var.f)) {
            Z0(ld2Var);
            return;
        }
        t87 messageObject = ld2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.e4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    wt2.v(null, 2131744246, b41.b0(bw1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = uh3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.e1();
                storyItem.messageType = 3;
                ncb.b(storyItem, bw1Var.f);
                bw1Var.getOrCreateStoryViewer().J(bw1Var.getParentActivity(), storyItem, fcb.a(bw1Var.A0));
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
                long j2 = bw1Var.l6;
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
                                    j2 = uh3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = uh3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = uh3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? bw1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == bw1Var.l6 || M0 == null || ne2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == bw1Var.l6 && (!ne2.c0(bw1Var.e) || !z3)) || j == Long.MAX_VALUE) && (bw1Var.g4 != 3 || ((t87Var = messageObject.C) != null && t87Var.P1() == bw1Var.c()))) {
                                        int i2 = bw1Var.g4;
                                        if (i2 == 2 || i2 == 1) {
                                            bw1Var.p9.j(i);
                                            bw1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            bw1Var.k8 = bArr;
                                        } else if (num != null) {
                                            bw1Var.j8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                bw1Var.g8 = true;
                                                bw1Var.i8 = messageReplyHeader5.quote_text;
                                                bw1Var.l8 = r9;
                                                bw1Var.f8 = true;
                                            }
                                        }
                                        ob7 ob7Var = new ob7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!bw1Var.D0.O) {
                                            ob7Var.run();
                                            return;
                                        }
                                        bw1Var.G3 = false;
                                        bw1Var.Kb(false, true, false);
                                        bw1Var.nd(bw1Var.getMediaDataController().e0(), bw1Var.getMediaDataController().f1, bw1Var.getMediaDataController().k0());
                                        ol.e3(ob7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.H1 != null) {
                                        j11 j11Var = bw1Var.tc;
                                        if (j11Var != null) {
                                            j11Var.a(false);
                                            bw1Var.tc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        final hu huVar = new hu(this, messageObject, ld2Var);
                                        bw1Var.tc = huVar;
                                        int e1 = messageObject.e1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (M02 = zg7.s1(launchActivity.P).M0(Long.valueOf(-j))) != null && ne2.c0(M02)) {
                                            huVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: n46
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    hu huVar2 = huVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.C1;
                                                            huVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.C1;
                                                            huVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, e1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        huVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = zg7.s1(launchActivity.P).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: n46
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        hu huVar2 = huVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.C1;
                                                                huVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.C1;
                                                                huVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, e1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) z00.g(1, arrayList) : null;
                                        if (eVar == null || zg7.s1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            ol.d3(new a46(launchActivity, bundle, bArr3, i, num2, str5, i3, j, huVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.P5()) {
                                TLRPC.Message message6 = messageObject.k;
                                b41.b0(bw1Var).Q(R.raw.error, 36, pf6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ne2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745970 : !ne2.T(M0) ? 2131745971 : 2131745972, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                bw1Var.Yc(messageObject, true);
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
                    b41.b0(bw1Var).Q(R.raw.error, 36, pf6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ne2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745970 : !ne2.T(M0) ? 2131745971 : 2131745972, null)).k(true);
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
                b41.b0(bw1Var).Q(R.raw.error, 36, pf6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ne2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745970 : !ne2.T(M0) ? 2131745971 : 2131745972, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = bw1Var.l6;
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
            b41.b0(bw1Var).Q(R.raw.error, 36, pf6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ne2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745970 : !ne2.T(M0) ? 2131745971 : 2131745972, null)).k(true);
        }
    }

    @Override // fd2
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        bw1 bw1Var = this.a;
        if (bw1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (bw1Var.getParentActivity() != null) {
            if (bw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ns1 ns1Var = bw1Var.a0;
                t87 messageObject = ld2Var.getMessageObject();
                t87 messageObject2 = ld2Var.getMessageObject();
                dr1 dr1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                j11 j11Var = bw1Var.tc;
                if (j11Var != null) {
                    j11Var.a(true);
                    bw1Var.tc = null;
                }
                if (str == null || ld2Var.getMessageObject() == null) {
                    bw1Var.tc = null;
                } else {
                    dr1Var = new dr1(bw1Var, ld2Var.getMessageObject().e1(), str, ld2Var, (byte) 1);
                    bw1Var.tc = dr1Var;
                }
                ns1Var.v0(keyboardButtonProto, messageObject, messageObject2, dr1Var);
            }
        }
    }

    @Override // fd2
    public final void I1(ld2 ld2Var) {
        t87 messageObject = ld2Var.getMessageObject();
        bw1 bw1Var = this.a;
        bw1Var.v5 = messageObject;
        bw1Var.C7();
    }

    @Override // fd2
    public final void J0(ld2 ld2Var) {
        int i;
        int i2;
        zr1 zr1Var;
        t87 primaryMessageObject = ld2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            bw1 bw1Var = this.a;
            wr1 wr1Var = bw1Var.A0;
            if (wr1Var != null && (zr1Var = bw1Var.C0) != null && zr1Var.y < 0) {
                for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = bw1Var.A0.getChildAt(childCount);
                    bw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (!(childAt instanceof ld2)) {
                            if (childAt instanceof em1) {
                                i2 = bw1Var.h7(childAt);
                                break;
                            }
                        } else {
                            if (((ld2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = bw1Var.h7(childAt);
                                break;
                            }
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            bw1Var.Zc(primaryMessageObject, false);
            fk5 fk5Var = bw1Var.P1;
            if (fk5Var != null) {
                fk5Var.f(true);
            }
            if (i < 0 || ld2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            bw1Var.C0.g1(i, i2);
        }
    }

    @Override // fd2
    public final ij8 J1() {
        return this.a.Va;
    }

    @Override // fd2
    public final boolean K() {
        SparseArray[] sparseArrayArr = this.a.o6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // fd2
    public final void K0(ld2 ld2Var, float f, float f2) {
        this.a.Y5(ld2Var, true, false, f, f2, false, false, false);
    }

    @Override // fd2
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new zl2(str2, str, false), 0, spannableString.length(), 33);
        ol.g(spannableString);
        b41.b0(this.a).i(pf6.M0(2131751979, null)).j();
    }

    @Override // fd2
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
        t02 t02Var;
        bw1 bw1Var = this.a;
        if (!z && (t02Var = bw1Var.c4) != null) {
            t02Var.b(ld2Var.getMessageObject(), characterStyle instanceof jec ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof gr4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        bw1Var.m6(characterStyle, z, ld2Var.getMessageObject(), ld2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L1(long j) {
        TLRPC.ChatFull N0;
        bw1 bw1Var = this.a;
        TLRPC.Chat chat = bw1Var.e;
        if (chat != null && !ne2.V(chat)) {
            zg7 messagesController = bw1Var.getMessagesController();
            long j2 = bw1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            am6 am6Var = (am6) messagesController.q1.f(j2);
            if (am6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) am6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // fd2
    public final boolean M() {
        bw1 bw1Var = this.a;
        return mhc.B(bw1Var.f) || mhc.D(bw1Var.f);
    }

    @Override // fd2
    public final String M0(ld2 ld2Var) {
        bw1 bw1Var;
        int i;
        if (ld2Var.getMessageObject() == null || (i = (bw1Var = this.a).pc) == 0 || i != ld2Var.getMessageObject().e1() || bw1Var.qc != 3) {
            return null;
        }
        return bw1Var.sc;
    }

    @Override // fd2
    public final void M1(ld2 ld2Var, r88 r88Var) {
        TLRPC.Message message;
        if (ld2Var == null) {
            r88Var.run();
            return;
        }
        t87 messageObject = ld2Var.getMessageObject();
        if (messageObject == null || ((messageObject.n4() && !messageObject.Y2()) || (message = messageObject.k) == null || message.rich_message == null)) {
            r88Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // fd2
    public final int N() {
        return this.a.g4;
    }

    @Override // fd2
    public final void N0(ld2 ld2Var) {
        float M;
        if (ld2Var.getMessageObject().y3()) {
            Q0();
            return;
        }
        bw1 bw1Var = this.a;
        if (bw1Var.A3 || bw1Var.A0 == null || bw1Var.getParentActivity() == null || bw1Var.fragmentView == null) {
            return;
        }
        if (bw1Var.J2 == null) {
            int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            fk5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
            bw1Var.J2 = x4;
            x4.u(pf6.M0(2131749075, null));
        }
        t87 messageObject = ld2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = ld2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = ol.M(22.0f);
                M = (messageObject.O3() || !ld2Var.z9 || ld2Var.k9 == null) ? M2 : ol.M(20.0f) + M2;
            } else {
                M = (ld2Var.getMeasuredHeight() - Math.max(0, ld2Var.getBottom() - ((View) ld2Var.getParent()).getMeasuredHeight())) - ol.M(50.0f);
            }
            if (bw1Var.w7(ld2Var, M) > ol.M(80.0f)) {
                bw1Var.J2.x(bw1Var.v7(ld2Var, ld2Var.getForwardNameCenterX()), bw1Var.w7(ld2Var, M) - ol.M(4.0f), true);
            }
        }
    }

    @Override // fd2
    public final void N1(ld2 ld2Var) {
        t87 messageObject = ld2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.Y5();
        messageObject.M1 = true;
        ld2Var.J1();
        ld2Var.requestLayout();
        this.a.D0.M(messageObject, false, false);
    }

    @Override // fd2
    public final void O(ld2 ld2Var) {
        t87 primaryMessageObject = ld2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.Zc(primaryMessageObject, false);
    }

    @Override // fd2
    public final int P(ld2 ld2Var) {
        dm8 dm8Var;
        bw1 bw1Var = this.a;
        if (!bw1Var.wd.f || (dm8Var = bw1Var.Cd) == null || dm8Var.n != ld2Var || dm8Var.a.getWidth() <= 0) {
            return 0;
        }
        return bw1Var.Cd.a.getHeight();
    }

    @Override // fd2
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        t87 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (ld2Var != null && pageBlock != null) {
            bw1 bw1Var = this.a;
            if (bw1Var.getParentActivity() != null && (messageObject = ld2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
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
                    r0.T1(null, bw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new su1(bw1Var, arrayList), null, 0L, 0L, 0L, true, new ru1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // fd2
    public final void Q(ld2 ld2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() != null) {
            if (bw1Var.wa == null) {
                t69 t69Var = new t69(bw1Var.getParentActivity());
                bw1Var.wa = t69Var;
                bw1Var.m1.addView(t69Var, tye.e(-1, -1, 48));
            }
            t69 t69Var2 = bw1Var.wa;
            HashMap hashMap = t69Var2.a;
            ArrayList arrayList = t69Var2.c;
            arrayList.clear();
            int i = t69Var2.d;
            ygc h = ygc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = hw6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && zg7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = zg7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !uh3.B(j3)) {
                        if (uh3.D(dialog.id)) {
                            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(dialog.id));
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
                            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !ne2.r0(M0) && ((!M0.gigagroup || ne2.N(M0)) && (!ne2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = t69.b(ld2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && uh3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                s69 s69Var = new s69(t69Var2, ld2Var, arrayList5, new s49(t69Var2, b, (byte) 10));
                s69Var.setBounds(0, 0, t69Var2.getMeasuredWidth(), t69Var2.getMeasuredHeight());
                s69Var.setCallback(t69Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, s69Var);
            }
        }
    }

    @Override // fd2
    public final void Q0() {
        bw1 bw1Var = this.a;
        bw1Var.i6();
        UndoView undoView = bw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, bw1Var.l6, null);
    }

    @Override // fd2
    public final boolean R1(t87 t87Var) {
        return !this.a.s.containsKey(t87Var);
    }

    @Override // fd2
    public final kw1 S() {
        return this.a.Jc;
    }

    @Override // fd2
    public final void T(t87 t87Var) {
        this.a.s.put(t87Var, Boolean.TRUE);
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        if (!bw1Var.getMessagesController().f5()) {
            pd pdVar = new pd(3, null, bw1Var.getParentActivity());
            pdVar.q(200L);
            bw1Var.getMessagesController().R0(new st(this, pdVar, ld2Var, (byte) 10));
        } else {
            if (ld2Var.getMessageObject() != null) {
                ld2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            ld2Var.L3();
        }
    }

    @Override // fd2
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        t87 messageObject;
        if (chat == null) {
            return;
        }
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        if (aVar.B() || bw1Var.b8()) {
            bw1Var.Ra(ld2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = ld2Var.getMessageObject()) == null || t87.B0(messageObject.k) == 1271266957) {
            j(ld2Var, chat, i, z);
        } else {
            bw1Var.Ea(uh3.n(messageObject.k.from_id));
        }
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        er1 er1Var;
        int i;
        ni7 ni7Var;
        t87 messageObject = ld2Var.getMessageObject();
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
                        TLRPC.TL_message O5 = bw1.O5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            O5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            O5.attachPath = message.attachPath;
                        }
                        O5.media = tL_messageExtendedMedia.media;
                        O5.noforwards = true;
                        arrayList.add(new t87(messageObject.K1, O5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                bw1 bw1Var = this.a;
                r0.T1(null, bw1Var, bw1Var.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
                return;
            }
            return;
        }
        bw1 bw1Var2 = this.a;
        j11 j11Var = bw1Var2.tc;
        if (j11Var != null) {
            j11Var.a(true);
            bw1Var2.tc = null;
        }
        if (ld2Var.getMessageObject() == null) {
            bw1Var2.tc = null;
            er1Var = null;
        } else {
            er1Var = new er1(bw1Var2, ld2Var.getMessageObject().e1(), ld2Var, b);
            bw1Var2.tc = er1Var;
        }
        i = ((e) this.a).currentAccount;
        c3b v = c3b.v(i, false);
        Objects.requireNonNull(er1Var);
        ap1 ap1Var = new ap1(er1Var, (byte) 10);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        stb F = c3b.F();
        if (messageObject == null || context == null) {
            ni7Var = null;
        } else {
            long B0 = t87.B0(messageObject.k);
            int e1 = messageObject.e1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = zg7.s1(v.a).j1(B0);
            tL_inputInvoiceMessage.msg_id = e1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = ux0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            ni7Var = new ni7((Object) v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new yu0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) ap1Var, (byte) 22)), (byte) 20);
        }
        if (ni7Var != null) {
            er1Var.b = ni7Var;
            er1Var.d();
        }
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(ld2Var, reactionCount, z, f, f2);
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        bw1 bw1Var = this.a;
        bw1Var.getSendMessagesHelper().m0(true, ld2Var.getMessageObject(), keyboardInlineButton, null, null, bw1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // fd2
    public final boolean V1(ld2 ld2Var, final TLRPC.User user) {
        char c;
        int i;
        vc0 b;
        int i2;
        rs1 rs1Var;
        qs1 qs1Var;
        final byte b2 = 0;
        if (!i()) {
            return false;
        }
        bw1 bw1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (bw1Var.e == null || ((rs1Var = bw1Var.d1) != null && rs1Var.getVisibility() == 0) || ((qs1Var = bw1Var.T) != null && qs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = bw1Var.e;
        ?? r4 = (chat == null || !(bw1Var.s4 == 0 || bw1Var.x4) || (ne2.T(chat) && !bw1Var.e.megagroup)) ? 0 : 1;
        bd0[] bd0VarArr = new bd0[r2 + 2 + r4];
        bd0VarArr[0] = bd0.d;
        bd0VarArr[1] = bd0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            bd0VarArr[2] = bd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            bd0VarArr[c] = bd0.r;
        }
        TLRPC.UserFull Y1 = bw1Var.getMessagesController().Y1(user.id);
        if (Y1 != null) {
            b = vc0.c(user, Y1, bd0VarArr);
            if (!qk4.i(b)) {
                i2 = ((e) bw1Var).classGuid;
                b = vc0.b(user, i2, bd0VarArr);
            }
        } else {
            i = ((e) bw1Var).classGuid;
            b = vc0.b(user, i, bd0VarArr);
        }
        if (qk4.i(b)) {
            qk4.t().J((ViewGroup) bw1Var.fragmentView, bw1Var.Da, b, new pe((Object) this, (Object) ld2Var, (Object) user, (byte) 15));
            return true;
        }
        cy5 K = cy5.K(bw1Var, ld2Var);
        K.b(R.drawable.msg_openprofile, pf6.M0(2131747500, null), new Runnable(this) { // from class: zu1
            public final /* synthetic */ lv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                lv1 lv1Var = this.b;
                switch (b5) {
                    case 0:
                        lv1Var.n(user2, false);
                        break;
                    case 1:
                        lv1Var.c(user2);
                        break;
                    default:
                        lv1Var.a.Ca(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, pf6.M0(2131745316, null), new po1(this, ld2Var, user, (byte) 7), false);
        K.l(R.drawable.msg_mention, pf6.M0(2131748352, null), new Runnable(this) { // from class: zu1
            public final /* synthetic */ lv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                lv1 lv1Var = this.b;
                switch (b5) {
                    case 0:
                        lv1Var.n(user2, false);
                        break;
                    case 1:
                        lv1Var.c(user2);
                        break;
                    default:
                        lv1Var.a.Ca(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, pf6.M0(2131753743, null), new Runnable(this) { // from class: zu1
            public final /* synthetic */ lv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                lv1 lv1Var = this.b;
                switch (b5) {
                    case 0:
                        lv1Var.n(user2, false);
                        break;
                    case 1:
                        lv1Var.c(user2);
                        break;
                    default:
                        lv1Var.a.Ca(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -ol.M(48.0f));
        K.c0();
        return true;
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        boolean z = true;
        if (aVar.B() || bw1Var.b8()) {
            bw1Var.Ra(ld2Var, f, f2, true);
            return;
        }
        if (ld2Var != null && ld2Var.getMessageObject() != null && ld2Var.getMessageObject().q4()) {
            q1(ld2Var, 10);
            return;
        }
        if (!ne2.c0(bw1Var.e) && !bw1Var.j8()) {
            z = false;
        }
        n(user, z);
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var) {
        t87 messageObject = ld2Var == null ? null : ld2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        bw1 bw1Var = this.a;
        return (bw1Var.g4 == 1 || bw1Var.Z7() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
        int i;
        kg2 kg2Var;
        o87 o87Var;
        int i2;
        bw1 bw1Var = this.a;
        t69 t69Var = bw1Var.wa;
        if (t69Var != null) {
            HashMap hashMap = t69Var.a;
            s69 s69Var = (s69) hashMap.get(t69.b(ld2Var));
            t31 t31Var = null;
            t87 t87Var = s69Var != null ? s69Var.F : null;
            s69 s69Var2 = (s69) bw1Var.wa.a.get(t69.b(ld2Var));
            long j = (s69Var2 == null || (i2 = s69Var2.S) == -1) ? 0L : s69Var2.x[i2].d;
            if (t87Var != null && j != 0) {
                Activity parentActivity = bw1Var.getParentActivity();
                i = ((e) bw1Var).currentAccount;
                if (!qj.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (t87Var.c1() == 0 || (o87Var = (o87) bw1Var.P6.f(t87Var.c1())) == null) ? null : o87Var.d;
                    if (arrayList == null) {
                        arrayList = jg4.t(t87Var);
                    }
                    boolean z = j == ygc.h(ygc.t0).n;
                    long j2 = j;
                    kg2 kg2Var2 = new kg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        kg2Var2.run();
                        kg2Var = null;
                    } else {
                        kg2Var = kg2Var2;
                    }
                    t31Var = b41.v(bw1Var.getParentActivity(), bw1Var, null, 1, j2, 1, bw1Var.getThemedColor(xtb.wj), bw1Var.getThemedColor(xtb.yj), 5000, false, kg2Var);
                    t31Var.k = true;
                    t31Var.k(t31Var.e instanceof e31);
                }
            }
            s69 s69Var3 = (s69) hashMap.get(t69.b(ld2Var));
            if (s69Var3 != null) {
                if (t31Var == null) {
                    s69Var3.S = -1;
                    s69Var3.d();
                    return;
                }
                x21 x21Var = t31Var.e;
                if (!(x21Var instanceof a31)) {
                    s69Var3.d();
                    return;
                }
                a31 a31Var = (a31) x21Var;
                s69Var3.X = a31Var;
                a31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = s69Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(s69Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // fd2
    public final void Y(int i) {
        int i2;
        SpannableStringBuilder T2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        bw1 bw1Var = this.a;
        try {
            if (i == 0) {
                bw1Var.t5();
                mt1 mt1Var = bw1Var.O3;
                if (mt1Var != null) {
                    mt1Var.l(0L, 84, null, new uu1(this, b3));
                    bw1Var.O3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = pf6.x(bw1Var.getMessagesController().I3, true);
                if (bw1Var.getMessagesController().I3 > 0) {
                    i3 = ((e) bw1Var).currentAccount;
                    T2 = ol.T2(pf6.G(s8c.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) bw1Var).currentAccount;
                    T2 = ol.T2(pf6.G(s8c.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                b41.b0(bw1Var).G(R.raw.transcribe, 6, T2).k(true);
                bw1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = pf6.x(bw1Var.getMessagesController().I3, true);
                b41 b0 = b41.b0(bw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) ol.T2(pf6.G(bw1Var.getMessagesController().H3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? ol.O2(pf6.M0(2131743609, null), -1, 0, new uu1(this, b2), null) : bw1Var.getMessagesController().I3 <= 0 ? "" : ol.O2(pf6.a0(null, null, 2131743608, x2), -1, 0, new uu1(this, b), null));
                b0.getClass();
                a31 a31Var = new a31(b0.X(), b0.c);
                a31Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                a31Var.b.setText(append);
                a31Var.b.setSingleLine(false);
                a31Var.b.setMaxLines(6);
                b0.b(a31Var, 7000).k(true);
                vx0.E.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // fd2
    public final boolean Z() {
        return this.a.g4 == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (ne2.t0(r1) != false) goto L82;
     */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(ld2 ld2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        o87 o87Var;
        int i4;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() == null) {
            return;
        }
        j7c j7cVar = bw1Var.g2;
        boolean z = true;
        if (j7cVar != null && bw1Var.s4 == 0 && (ld2Var.o6 || ld2Var.p6)) {
            j7cVar.k(ld2Var.getMessageObject().Y1(), true);
            return;
        }
        if (bw1Var.getMessagesController().w2()) {
            i4 = ((e) bw1Var).currentAccount;
            i5.b(i4);
            return;
        }
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null) {
            ns1Var.V();
        }
        t87 messageObject = ld2Var.getMessageObject();
        int i5 = bw1Var.g4;
        if (i5 == 2) {
            bw1Var.p9.j(messageObject.e1());
            bw1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && bw1Var.d4 == 2) || !((!mhc.B(bw1Var.f) && !mhc.D(bw1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (mhc.B(bw1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                bw1Var.pa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (bw1Var.g4 == 7 && bw1Var.d4 == 2) {
                bw1Var.ua(messageObject);
                return;
            } else {
                bw1Var.va(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.c1() == 0 || (o87Var = (o87) bw1Var.P6.f(messageObject.c1())) == null) ? null : o87Var.d;
        if (arrayList == null) {
            arrayList = jg4.t(messageObject);
        }
        if (bw1Var.getMessagesController().j5()) {
            int i6 = messageObject.K1;
            if (!messageObject.q4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = t87.B0(message2);
                TLRPC.Chat M0 = zg7.s1(i6).M0(Long.valueOf(-B0));
                if (M0 == null || !M0.noforwards) {
                    if (B0 >= 0 || !ne2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = uh3.n(peer);
                            TLRPC.Chat M02 = zg7.s1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (ne2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    bw1Var.showDialog(new fv1(this, bw1Var.getParentActivity(), bw1Var, arrayList, ne2.T(bw1Var.e), z2, bw1Var.Da, z2, messageObject));
                    Activity parentActivity = bw1Var.getParentActivity();
                    i2 = ((e) bw1Var).classGuid;
                    ol.h3(parentActivity, i2);
                    bw1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        bw1Var.showDialog(new fv1(this, bw1Var.getParentActivity(), bw1Var, arrayList, ne2.T(bw1Var.e), z22, bw1Var.Da, z22, messageObject));
        Activity parentActivity2 = bw1Var.getParentActivity();
        i2 = ((e) bw1Var).classGuid;
        ol.h3(parentActivity2, i2);
        bw1Var.fragmentView.requestLayout();
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        bw1 bw1Var = this.a;
        ns1 ns1Var = bw1Var.a0;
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
            String K = ne2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                bw1Var.a0.setFieldText(spannableStringBuilder);
                ol.e3(new uu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        bw1 bw1Var;
        int i;
        if (ld2Var.getMessageObject() == null || (i = (bw1Var = this.a).pc) == 0 || i != ld2Var.getMessageObject().e1() || bw1Var.qc != 1) {
            return null;
        }
        return bw1Var.rc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fd2
    public final void a2(ld2 ld2Var, float f, float f2) {
        t87 messageObject = ld2Var.getMessageObject();
        int i = messageObject.D;
        bw1 bw1Var = this.a;
        if (i != 16) {
            bw1Var.Y5(ld2Var, true, false, f, f2, messageObject.I3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = bw1Var.f;
            if (user != null) {
                boolean I4 = messageObject.I4();
                TLRPC.UserFull userFull = bw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                brc.m(user, I4, i2, bw1Var.getParentActivity(), bw1Var.getMessagesController().Y1(bw1Var.f.id), bw1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(bw1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(uh3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.e1();
        pd pdVar = new pd(3, null, bw1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = bw1Var.getMessagesController().l4.F3.f();
        pdVar.setOnCancelListener(new eu0(this, bw1Var.getConnectionsManager().sendRequest(getgroupcall, new fo0((Object) this, (Object) pdVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        pdVar.q(600L);
    }

    @Override // fd2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) bw1Var).actionBar;
        if (aVar2.B() || bw1Var.b8()) {
            return false;
        }
        z = ((e) bw1Var).inPreviewMode;
        return !z;
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
        t87 messageObject = ld2Var.getMessageObject();
        if (messageObject != null) {
            int a = tn8.a(messageObject);
            boolean a2 = b0e.a(a, 7);
            bw1 bw1Var = this.a;
            if (a2) {
                b41.b0(bw1Var).Q(R.raw.e_hand_2, 36, tn8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                bw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                ld2Var.c0(true);
                return;
            }
            if (bw1Var.getParentActivity() != null) {
                if (bw1Var.C2 == null) {
                    int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    fk5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    bw1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<kd2> pollButtons = ld2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        kd2 kd2Var = pollButtons.get(i4);
                        float y = ((ld2Var.getY() + kd2Var.b) - ol.M(4.0f)) - bw1Var.R9;
                        bw1Var.F2 = ol.M(13.3f) + kd2Var.a;
                        int A = z00.A(6.0f, kd2Var.b, i3);
                        bw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = bw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        bw1Var.A0.A0(0, (int) f, null);
                        bw1Var.E2 = ld2Var;
                        return;
                    }
                }
                bw1Var.qc(ld2Var, i, i2, i3);
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        bw1 bw1Var = this.a;
        ns1 ns1Var = bw1Var.a0;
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
            String p = mhc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(jg4.o(mhc.k(user, false), " "));
                spannableString.setSpan(new jec(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            bw1Var.a0.setFieldText(spannableStringBuilder);
            ol.e3(new uu1(this, (byte) 7), 200L);
        }
    }

    @Override // fd2
    public final boolean c0() {
        boolean z;
        bw1 bw1Var = this.a;
        if (bw1Var.b8()) {
            return false;
        }
        z = ((e) bw1Var).inPreviewMode;
        return !z;
    }

    @Override // fd2
    public final void d() {
        this.a.m1.getClass();
    }

    @Override // fd2
    public final void d0(t87 t87Var) {
        if (t87.K4(t87Var.k)) {
            this.a.Eb(t87Var, true);
        }
    }

    @Override // fd2
    public final void d2() {
        this.a.P7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(ld2 ld2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        stb stbVar;
        TLRPC.User currentUser = ld2Var.getCurrentUser();
        bw1 bw1Var = this.a;
        bw1Var.getUserConfig().f();
        if (!ol.D1(bw1Var.getParentActivity()) || (chat = bw1Var.e) == null || currentUser == null || ne2.V(chat)) {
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
                z = channelParticipant.promoted_by == bw1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == bw1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = bw1Var.getParentActivity();
                i = ((e) bw1Var).currentAccount;
                long j = -bw1Var.e.id;
                stbVar = ((e) bw1Var).resourceProvider;
                ppb.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, stbVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (ne2.T(bw1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    bw1Var.getMessagesController();
                    tL_channels_getParticipant.channel = zg7.i1(bw1Var.e);
                    tL_channels_getParticipant.participant = bw1Var.getMessagesController().j1(currentUser.id);
                    bw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new pc(b), new gg2((Object) this, (Object) ld2Var, (byte) 7));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == bw1Var.getUserConfig().e();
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
        Activity parentActivity2 = bw1Var.getParentActivity();
        i = ((e) bw1Var).currentAccount;
        long j2 = -bw1Var.e.id;
        stbVar = ((e) bw1Var).resourceProvider;
        ppb.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, stbVar);
    }

    @Override // fd2
    public final void e2(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        bw1Var.Wa.k(ld2Var, bw1Var, true);
        bw1Var.A0.M0(false);
    }

    public final void f(ld2 ld2Var, boolean z, boolean z2, boolean z3) {
        t87 primaryMessageObject;
        int i;
        int i2;
        zr1 zr1Var;
        if (ld2Var == null || (primaryMessageObject = ld2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        bw1 bw1Var = this.a;
        wr1 wr1Var = bw1Var.A0;
        if (wr1Var != null && (zr1Var = bw1Var.C0) != null && zr1Var.y < 0) {
            for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = bw1Var.A0.getChildAt(childCount);
                bw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (!(childAt instanceof ld2)) {
                        if (childAt instanceof em1) {
                            i2 = bw1Var.h7(childAt);
                            break;
                        }
                    } else {
                        if (((ld2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = bw1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && ld2Var.getCurrentMessagesGroup() == null) {
            zr1 zr1Var2 = bw1Var.C0;
            if (z3) {
                bw1Var.A0.getClass();
                zr1Var2.h1(RecyclerView.S(ld2Var), ld2Var.getTop() - ((int) bw1Var.R9), false);
            } else {
                zr1Var2.g1(i, i2);
            }
        }
        bw1Var.c1 = z2;
        bw1Var.Zc(primaryMessageObject, false);
        bw1Var.c1 = false;
    }

    @Override // fd2
    public final void f1(ld2 ld2Var, float f, float f2) {
        s69 s69Var;
        t69 t69Var = this.a.wa;
        if (t69Var == null || (s69Var = (s69) t69Var.a.get(t69.b(ld2Var))) == null) {
            return;
        }
        p69[] p69VarArr = s69Var.x;
        RectF rectF = s69Var.r;
        if (s69Var.N) {
            float f3 = (f - rectF.left) + s69Var.V;
            float f4 = (f2 - rectF.top) + s69Var.W;
            int b = (((float) (-ol.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : zze.b((int) Math.floor((f3 - (ol.M(9.0f) - (ol.M(11.0f) / 2.0f))) / ol.M(53.0f)), 0, p69VarArr.length - 1);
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

    @Override // fd2
    public final boolean g() {
        return false;
    }

    @Override // fd2
    public final void g0(String str) {
        bw1 bw1Var = this.a;
        rs1 rs1Var = bw1Var.d1;
        if (rs1Var == null || rs1Var.getVisibility() != 0) {
            qs1 qs1Var = bw1Var.T;
            if ((qs1Var == null || qs1Var.getVisibility() != 0) && bw1Var.a0 != null && str != null && str.length() > 0) {
                bw1Var.a0.setFieldText("@" + str + " ");
                bw1Var.a0.o1();
            }
        }
    }

    @Override // fd2
    public final void h() {
        org.telegram.messenger.a.t();
        boolean z = d21.a;
        org.telegram.messenger.a.q();
        k11.u(this.a.getParentActivity(), d21.g);
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
        boolean z = ld2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        bw1 bw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) ld2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (bw1Var.l6 != j) {
                bw1Var.presentFragment(bw1.ga(j));
            } else {
                bw1Var.p1.e(false, false);
            }
        }
        if (ld2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            bw1Var.presentFragment(ProfileActivity.Q2(((TLRPC.TL_messageMediaGiveawayResults) ld2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // fd2
    public final void h1(ld2 ld2Var) {
        dm8 dm8Var = this.a.Cd;
        if (dm8Var == null || dm8Var.n != ld2Var) {
            return;
        }
        dm8Var.x.getClass();
    }

    @Override // fd2
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
        f(ld2Var, z, true, z2);
    }

    public final boolean i() {
        bw1 bw1Var = this.a;
        if (mhc.D(bw1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = bw1Var.e;
        if (chat != null) {
            return !ne2.T(chat) || bw1Var.e.megagroup;
        }
        return false;
    }

    @Override // fd2
    public final boolean i1() {
        bw1 bw1Var = this.a;
        return bw1Var.m1.getMeasuredWidth() > bw1Var.m1.getMeasuredHeight();
    }

    @Override // fd2
    public final boolean i2(int i) {
        boolean z;
        ro5 ro5Var;
        ro5 ro5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        bw1 bw1Var = this.a;
        z = ((e) bw1Var).inPreviewMode;
        if (!z || !bw1Var.ia) {
            return !b();
        }
        ro5Var = ((e) bw1Var).parentLayout;
        if (ro5Var != null) {
            ro5Var2 = ((e) bw1Var).parentLayout;
            ((ActionBarLayout) ro5Var2).p();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ld2 ld2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        er1 er1Var;
        er1 er1Var2;
        zc4 zc4Var;
        bw1 bw1Var = this.a;
        TLRPC.Chat chat2 = bw1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                rr1 rr1Var = bw1Var.p1;
                if (rr1Var != null && i == 0) {
                    rr1Var.e(false, false);
                    return;
                } else {
                    if (ld2Var.getMessageObject() != null) {
                        bw1Var.k(i, ld2Var.getMessageObject().e1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !bw1Var.j8()) {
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
        t02 t02Var = bw1Var.c4;
        if (t02Var != null) {
            t87 messageObject = ld2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.e1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = t02Var.r.getCurrentAccount();
                    String str = t02Var.y;
                    long B0 = t87.B0(messageObject.k);
                    int e1 = messageObject.e1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = wc4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        zc4Var = null;
                    } else {
                        zc4Var = new zc4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        zc4Var.k = B0;
                        zc4Var.l = e1;
                    }
                    if (zc4Var != null) {
                        aj2 aj2Var = wc4.g;
                        ge geVar = new ge(currentAccount, (Object) zc4Var, (byte) 24);
                        aj2Var.b = bundle;
                        aj2Var.c = geVar;
                    }
                }
            }
        }
        if (z) {
            j11 j11Var = bw1Var.tc;
            if (j11Var != null) {
                j11Var.a(true);
                bw1Var.tc = null;
            }
            if (ld2Var != null && ld2Var.getMessageObject() != null) {
                er1Var2 = new er1(bw1Var, ld2Var.getMessageObject().e1(), ld2Var, (byte) 0);
                bw1Var.tc = er1Var2;
                if (bw1Var.getMessagesController().C(bundle, bw1Var, ld2Var.getMessageObject(), er1Var2)) {
                    return;
                }
                bw1 bw1Var2 = new bw1(bundle);
                if (er1Var2 == null || i2 == 0) {
                    bw1Var.presentFragment(bw1Var2);
                    return;
                }
                er1 er1Var3 = er1Var2;
                ol.e3(new ob7((Object) this, (Object) er1Var3, (Object) chat, i2, (Object) bw1Var2, (byte) 9), 5000L);
                er1Var3.d();
                return;
            }
            er1Var = null;
            bw1Var.tc = null;
        } else {
            er1Var = null;
        }
        er1Var2 = er1Var;
        if (bw1Var.getMessagesController().C(bundle, bw1Var, ld2Var.getMessageObject(), er1Var2)) {
        }
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
        t87 messageObject = ld2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = pf6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = pf6.M0(2131746308, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        t87.d(spannableStringBuilder, false);
        o87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
        bw1 bw1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((l87) arrayList.get(i)).l & 1) != 0) {
                    t87 t87Var = (t87) currentMessagesGroup.d.get(i);
                    if (t87Var != messageObject) {
                        int childCount = bw1Var.A0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = bw1Var.A0.getChildAt(i2);
                            if (childAt instanceof ld2) {
                                ld2 ld2Var2 = (ld2) childAt;
                                if (t87Var.T(ld2Var2.getMessageObject())) {
                                    ld2Var = ld2Var2;
                                }
                            }
                        }
                        messageObject = t87Var;
                    }
                } else {
                    i++;
                }
            }
        }
        bw1Var.lc(messageObject, spannableStringBuilder, 1);
        ld2Var.K3(1, false, true);
    }

    @Override // fd2
    public final boolean j1(t87 t87Var) {
        ku1 ku1Var;
        bw1 bw1Var = this.a;
        if (bw1Var.Ab != 0 && t87Var.e1() == bw1Var.Ab && t87.B0(t87Var.k) == bw1Var.l6 && bw1Var.g4 == 0) {
            return true;
        }
        return (t87.B0(t87Var.k) == 1271266957 || ((ku1Var = bw1Var.D0) != null && ku1Var.O)) && bw1Var.g4 != 7;
    }

    @Override // fd2
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        u3a u3aVar;
        fk5 fk5Var;
        t02 t02Var;
        boolean z;
        long j2;
        t02 t02Var2;
        if (t87Var.R4() || t87Var.f4()) {
            v3a v3aVar = this.a.ya;
            if (v3aVar == null || v3aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!t87Var.O3()) {
                            b41.b0(this.a).w(R.drawable.tooltip_sound, pf6.M0(2131743151, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new v3a(this.a.getParentActivity());
                v3a v3aVar2 = this.a.ya;
                gn1 Eb = !t87Var.O3() ? this.a.Eb(t87Var, true) : null;
                kg2 Db = !t87Var.O3() ? this.a.Db(t87Var) : null;
                Activity activity = v3aVar2.a;
                t3a t3aVar = v3aVar2.c;
                v3aVar2.Y = Eb;
                v3aVar2.Z = Db;
                u3a u3aVar2 = v3aVar2.O;
                if (u3aVar2 != null) {
                    t3aVar.removeView(u3aVar2);
                    v3aVar2.O = null;
                }
                v3aVar2.P = ld2Var;
                t87 messageObject = ld2Var.getMessageObject();
                v3aVar2.N = messageObject;
                v3aVar2.T = messageObject != null && messageObject.g4();
                ld2 ld2Var2 = v3aVar2.P;
                v3aVar2.M = ld2Var2 != null ? ld2Var2.getResourcesProvider() : null;
                if (v3aVar2.P != null) {
                    v3aVar2.U = 0.0f;
                    v3aVar2.V = ld2Var.n;
                    if (ld2Var.getParent() instanceof View) {
                        View view = (View) ld2Var.getParent();
                        v3aVar2.U = view.getY() + v3aVar2.U;
                        v3aVar2.V = view.getY() + v3aVar2.V;
                    }
                    int width = v3aVar2.P.getWidth();
                    int height = v3aVar2.P.getHeight();
                    if (v3aVar2.T) {
                        height = Math.min(ol.M(360.0f), Math.min(width, ol.q.y));
                    }
                    v3aVar2.L = height - v3aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / ol.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = t3aVar;
                    u3a u3aVar3 = new u3a(v3aVar2, v3aVar2.getContext(), ygc.t0, v3aVar2.P.getResourcesProvider(), width, i2);
                    v3aVar2.O = u3aVar3;
                    v3aVar2.P.u0(u3aVar3);
                    v3aVar2.O.t0(v3aVar2.P);
                    v3aVar2.O.setDelegate(new mpf((byte) 25));
                    u3a u3aVar4 = v3aVar2.O;
                    t87 t87Var2 = v3aVar2.N;
                    o87 currentMessagesGroup = v3aVar2.P.getCurrentMessagesGroup();
                    ld2 ld2Var3 = v3aVar2.P;
                    u3aVar4.z3(t87Var2, currentMessagesGroup, ld2Var3.G, ld2Var3.F, false, false);
                    if (!v3aVar2.T) {
                        l50 l50Var = new l50();
                        v3aVar2.W = l50Var;
                        u3a u3aVar5 = v3aVar2.O;
                        l50Var.i = u3aVar5;
                        u3aVar5.Mc = l50Var;
                        if (u3aVar5.getSeekBarWaveform() != null) {
                            i4a seekBarWaveform = v3aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = v3aVar2.s;
                            ld2 ld2Var4 = seekBarWaveform.n;
                            if (ld2Var4 != null) {
                                ld2Var4.invalidate();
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
                    viewGroup.addView(textureView2, 0, tye.c(i, i));
                }
                mlc mlcVar = MediaController.y().j0;
                if (mlcVar != null) {
                    mlcVar.f0();
                }
                mlc mlcVar2 = v3aVar2.x;
                if (mlcVar2 != null) {
                    mlcVar2.f0();
                    v3aVar2.x.l0();
                    v3aVar2.x = null;
                }
                ld2 ld2Var5 = v3aVar2.P;
                if (ld2Var5 != null && ld2Var5.getMessageObject() != null) {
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
                        ev3 ev3Var = v3aVar2.F;
                        if (ev3Var != null) {
                            ev3Var.s = v3aVar2.x;
                            ev3Var.a();
                        }
                    }
                    bw1 bw1Var = this.a;
                    bw1Var.showDialog(bw1Var.ya);
                    return false;
                }
                fk5 fk5Var2 = v3aVar2.y;
                if (fk5Var2 != null) {
                    viewGroup.removeView(fk5Var2);
                    v3aVar2.y = null;
                }
                t87 t87Var3 = v3aVar2.N;
                boolean z2 = t87Var3 != null && t87Var3.O3();
                t87 t87Var4 = v3aVar2.N;
                if (t87Var4 != null && t87.B0(t87Var4.k) != ygc.h(v3aVar2.N.K1).e()) {
                    fk5 fk5Var3 = new fk5(activity, 3);
                    v3aVar2.y = fk5Var3;
                    fk5Var3.q(true);
                    if (z2) {
                        long B0 = t87.B0(v3aVar2.N.k);
                        t87 t87Var5 = v3aVar2.N;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User X1 = zg7.s1(t87Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = mhc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = zg7.s1(t87Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        v3aVar2.y.u(ol.T2(pf6.a0(null, null, v3aVar2.T ? 2131743231 : 2131743152, str)));
                    } else {
                        v3aVar2.y.u(ol.T2(pf6.M0(v3aVar2.T ? 2131743232 : 2131743153, null)));
                    }
                    v3aVar2.y.r(12.0f);
                    v3aVar2.y.setPadding(ol.M((z2 || v3aVar2.P.G) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = v3aVar2.T;
                    fk5 fk5Var4 = v3aVar2.y;
                    if (z3) {
                        fk5Var4.p(0.5f, 0.0f);
                        fk5Var = v3aVar2.y;
                        fk5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        fk5Var4.p(0.0f, ol.M(34.0f));
                        fk5Var = v3aVar2.y;
                        fk5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    fk5Var.v(14.0f);
                    fk5 fk5Var5 = v3aVar2.y;
                    fk5Var5.h = fk5.a(fk5Var5.getText(), v3aVar2.y.getTextPaint());
                    boolean z4 = v3aVar2.T;
                    fk5 fk5Var6 = v3aVar2.y;
                    ld2 ld2Var6 = v3aVar2.P;
                    if (z4) {
                        viewGroup.addView(fk5Var6, tye.d((int) ((ld2Var6.getWidth() / ol.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((v3aVar2.P.getHeight() + v3aVar2.L) / ol.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(fk5Var6, tye.d((int) ((ld2Var6.getWidth() / ol.p) * 0.6f), 150.0f, 17, ((((v3aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + v3aVar2.P.getBoundsLeft()) / ol.p) + 1.0f, ((-75.0f) - ((v3aVar2.P.getHeight() / ol.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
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
                v3aVar2.E.setTypeface(ol.o());
                boolean o = xtb.I.o();
                TextView textView3 = v3aVar2.E;
                if (o) {
                    textView3.setBackground(xtb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(xtb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                v3aVar2.E.setPadding(ol.M(12.0f), ol.M(6.0f), ol.M(12.0f), ol.M(6.0f));
                e5f.a(v3aVar2.E);
                v3aVar2.E.setText(pf6.M0(z2 ? 2131743157 : 2131743154, null));
                v3aVar2.E.setOnClickListener(new r3a(v3aVar2, (byte) 1));
                viewGroup.addView(v3aVar2.E, tye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (u3aVar = v3aVar2.O) != null && u3aVar.getMessageObject() != null && v3aVar2.O.getMessageObject().k != null) {
                    v3aVar2.O.getMessageObject().k.media_unread = false;
                    v3aVar2.O.invalidate();
                }
                bw1 bw1Var2 = this.a;
                bw1Var2.showDialog(bw1Var2.ya);
                return false;
            }
        } else {
            if (t87.Q4(t87Var.k) || t87Var.g4()) {
                boolean U = MediaController.y().U(t87Var);
                MediaController.y().t0(U ? this.a.j6(t87Var, false) : null, false);
                if (U && (t02Var = this.a.c4) != null) {
                    t02Var.a(t87Var, "open_media", wc4.f(t87Var), null, true);
                }
                return U;
            }
            if (t87Var.I3()) {
                MediaController y = MediaController.y();
                ArrayList G = this.a.D0.G();
                bw1 bw1Var3 = this.a;
                long j3 = bw1Var3.d7;
                boolean z5 = !bw1Var3.D0.O;
                if (bw1Var3.x4) {
                    long c = bw1Var3.c();
                    z = z5;
                    j2 = c;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean p0 = y.p0(G, t87Var, j3, z, null, j2);
                if (p0 && (t02Var2 = this.a.c4) != null) {
                    t02Var2.a(t87Var, "open_media", wc4.f(t87Var), null, true);
                }
                return p0;
            }
        }
        return false;
    }

    public final void k(ld2 ld2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, ld2Var.getMessageObject(), null)) {
                eVar.presentFragment(new bw1(bundle));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k0(ld2 ld2Var, boolean z) {
        t87 messageObject;
        o87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (t87) arrayList.get(0);
                if (messageObject != null) {
                    bw1 bw1Var = this.a;
                    boolean z2 = !bw1Var.id && messageObject.e1() == bw1Var.hd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - bw1Var.jd > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = ld2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // fd2
    public final boolean k1(ld2 ld2Var, int i) {
        bw1 bw1Var = this.a;
        return bw1Var.pc != 0 && ld2Var.getMessageObject() != null && bw1Var.pc == ld2Var.getMessageObject().e1() && bw1Var.qc == i;
    }

    @Override // fd2
    public final void k2() {
        bw1 bw1Var = this.a;
        if (!bw1Var.getUserConfig().p()) {
            b41.b0(bw1Var).Q(R.raw.star_premium_2, 36, ol.O2(pf6.H(',', "UnlockSimilarChannelsPremium", bw1Var.getMessagesController().l4.a2.f()), -1, 0, new uu1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", bw1Var.l6);
        bundle.putInt("start_from", 10);
        bw1Var.presentFragment(new dq6(bundle, bw1Var.p1.getSharedMediaPreloader()));
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        bw1Var.getNotificationCenter().k(es7.o3, Long.valueOf(bw1Var.l6), ld2Var);
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        bw1 bw1Var = this.a;
        if (bw1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (bw1Var.getParentActivity() != null) {
            if (bw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        bw1Var.oa(null, tL_inlineButtonTypeUrl.url, true, ld2Var, ld2Var.getMessageObject());
                        try {
                            ld2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                ky0 ky0Var = new ky0(1, (stb) bw1Var.Da, (Context) bw1Var.getParentActivity(), false);
                ky0Var.F();
                ky0Var.O = str;
                ky0Var.P = false;
                ky0Var.Q = true;
                CharSequence[] charSequenceArr = {pf6.M0(2131751724, null)};
                vh vhVar = new vh((Object) bw1Var, (Object) str, (byte) 3);
                ky0Var.L = charSequenceArr;
                ky0Var.K = vhVar;
                bw1Var.showDialog(ky0Var);
            }
        }
    }

    @Override // fd2
    public final void l1(ld2 ld2Var, boolean z) {
        f(ld2Var, z, false, false);
    }

    @Override // fd2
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

    @Override // fd2
    public final void m2(ld2 ld2Var) {
        this.a.La(ld2Var);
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
                bw1 bw1Var = this.a;
                TLRPC.User user2 = bw1Var.f;
                if (user2 != null && user2.id == j && bw1Var.g4 == 0 && bw1Var.p1 != null) {
                    i3 = ((e) bw1Var).currentAccount;
                    if (os0.f0(i3, user.id) != null) {
                        bw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) bw1Var).currentAccount;
                    os0 f0 = os0.f0(i, user.id);
                    if (f0 != null) {
                        bw1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = bw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.y3(i4);
                Activity parentActivity = bw1Var.getParentActivity();
                i2 = ((e) bw1Var).classGuid;
                ol.h3(parentActivity, i2);
                bw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
        t87 messageObject;
        TLRPC.TL_factCheck R0;
        String str;
        bw1 bw1Var = this.a;
        fk5 fk5Var = bw1Var.P1;
        if (fk5Var != null) {
            fk5Var.f(true);
        }
        if (bw1Var.getParentActivity() == null || (messageObject = ld2Var.getMessageObject()) == null || (R0 = messageObject.R0()) == null || R0.country == null) {
            return;
        }
        try {
            str = new Locale("", R0.country).getDisplayCountry(pf6.D0().y);
        } catch (Exception e) {
            ve4.g(e, true);
            str = R0.country;
        }
        fk5 fk5Var2 = new fk5(bw1Var.getParentActivity(), 3);
        fk5Var2.q(true);
        fk5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        fk5Var2.d = -1L;
        fk5Var2.U = true;
        fk5Var2.e = true;
        fk5Var2.r(12.0f);
        bw1Var.P1 = fk5Var2;
        fk5Var2.r0 = new kk1(this, fk5Var2, (byte) 22);
        fk5Var2.u(ol.T2(pf6.a0(null, null, 2131750805, str)));
        bw1Var.P1.l(bw1Var.L);
        bw1Var.m1.addView(bw1Var.P1, tye.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        bw1Var.m1.post(new br1((Object) this, (Object) ld2Var, i2, i, (byte) 2));
    }

    @Override // fd2
    public final void n1(q87 q87Var) {
        StaticLayout staticLayout = q87Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = q87Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new zl2(q87Var.L, charSequence, false), 0, spannableString.length(), 33);
        ol.g(spannableString);
        b41.b0(this.a).i(pf6.M0(2131751979, null)).j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        vc0 vc0Var;
        int i6;
        int i7;
        rs1 rs1Var;
        qs1 qs1Var;
        if (!i()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(ne2.K(chat, false));
        bw1 bw1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || bw1Var.e == null || ((rs1Var = bw1Var.d1) != null && rs1Var.getVisibility() == 0) || ((qs1Var = bw1Var.T) != null && qs1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = bw1Var.e;
        int i9 = (chat2 == null || !(bw1Var.s4 == 0 || bw1Var.x4) || (ne2.T(chat2) && !bw1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = bw1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || bw1Var.j8()) ? 1 : 0;
        bd0[] bd0VarArr = new bd0[i10 + 1 + i8 + i9];
        bd0VarArr[0] = bd0.d;
        if (i10 != 0) {
            bd0VarArr[1] = chat.broadcast ? bd0.e : bd0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            bd0VarArr[i] = bd0.n;
            i++;
        }
        if (i9 != 0) {
            bd0VarArr[i] = bd0.r;
        }
        TLRPC.ChatFull N0 = bw1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            vc0Var = vc0.a(chat, N0, bd0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) bw1Var).classGuid;
            dr5 m = dr5.m(ygc.t0, 0, chat);
            dr5 m2 = dr5.m(ygc.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            vc0Var = new vc0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, bd0VarArr, new uc0(i2, es7.T, chat));
        }
        if (qk4.i(vc0Var)) {
            qk4.t().J((ViewGroup) bw1Var.fragmentView, bw1Var.Da, vc0Var, new pe((Object) this, (Object) chat, (Object) ld2Var, (byte) 16));
            return true;
        }
        cy5 K = cy5.K(bw1Var, ld2Var);
        K.b(R.drawable.msg_openprofile, pf6.M0(2131747500, str), new xu1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747525;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747513;
        }
        K.l(i6, pf6.M0(i7, str), new po1(this, ld2Var, chat, (byte) 8), i3);
        K.l(R.drawable.msg_mention, pf6.M0(2131748352, str), new xu1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, pf6.M0(2131753743, str), new xu1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -ol.M(48.0f));
        K.c0();
        return true;
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        t87 messageObject = ld2Var.getMessageObject();
        TLRPC.MessageMedia m1 = t87.m1(messageObject);
        if (messageMedia == null || messageObject == null || !(m1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            u1(ld2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        bw1 bw1Var = this.a;
        if (geoPoint != null) {
            if (ol.I1(bw1Var)) {
                iv1 iv1Var = new iv1(3);
                stbVar2 = ((e) bw1Var).resourceProvider;
                iv1Var.setResourceProvider(stbVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = bw1Var.getMessagesController().y1(bw1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                iv1Var.V0 = false;
                iv1Var.G0(new t87(ygc.t0, tL_message, false, false));
                bw1Var.presentFragment(iv1Var);
                return;
            }
            return;
        }
        if (t87.N2(messageMedia.document)) {
            oy2.e().m(bw1Var.getParentActivity());
            oy2.e().l(new jv1(this, tL_messageMediaPoll, pollAnswer, ld2Var));
            oy2 e = oy2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = t87.H2(document4) ? 2 : 0;
            t87 messageObject2 = ld2Var.getMessageObject();
            stbVar = ((e) bw1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, stbVar, es7.d3);
            return;
        }
        if (t87.J3(messageMedia.document)) {
            t87 t87Var = MediaController.y().v0;
            if (MediaController.y().G(messageObject) && t87Var != null) {
                if (t87Var.m0 == (i == -3)) {
                    if (MediaController.y().F()) {
                        MediaController.y().U(t87Var);
                        return;
                    } else {
                        MediaController.y().T(t87Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message O5 = bw1.O5(message);
            O5.media = messageMedia;
            O5.attachPath = om8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) bw1Var).currentAccount;
            t87 t87Var2 = new t87(i8, O5, false, true);
            t87Var2.m0 = i == -3;
            arrayList.add(t87Var2);
            if (MediaController.y().G(messageObject)) {
                MediaController.y().m(false, true, false, false);
            }
            MediaController.y().p0(arrayList, t87Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !t87.J4(document5)) {
            i6 = ((e) bw1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            rf4 rf4Var = new rf4(i6, messageObject, document6, om8.c(i, messageObject.k));
            if (rf4Var.g) {
                qe4.H(i6).g(document6);
                rf4Var.a();
                ld2Var.b0();
                return;
            }
            if (!rf4Var.f) {
                qe4.H(i6).Z(document6, messageObject, 2, 0);
                rf4Var.a();
                ld2Var.b0();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message O52 = bw1.O5(message2);
            O52.media = messageMedia;
            O52.attachPath = om8.c(i, message2);
            i7 = ((e) bw1Var).currentAccount;
            kv1 kv1Var = new kv1(i7, O52, false, true);
            if (!t87.y(messageMedia.document)) {
                try {
                    ol.s2(kv1Var, bw1Var.getParentActivity(), bw1Var.Da, false);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    bw1Var.F4(kv1Var);
                    return;
                }
            }
            PhotoViewer.r0().T1(null, bw1Var, bw1Var.Da);
            PhotoViewer r0 = PhotoViewer.r0();
            if (kv1Var.D != 0) {
                j = bw1Var.l6;
                j2 = bw1Var.d7;
                j3 = bw1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.l1(kv1Var, bw1Var, j, j2, j3, bw1Var.fb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || t87.J4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message O53 = bw1.O5(message3);
            O53.media = messageMedia3;
            O53.attachPath = om8.c(-2, message3);
            i5 = ((e) bw1Var).currentAccount;
            arrayList3.add(new bv1(i5, O53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || t87.J4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message O54 = bw1.O5(message3);
            O54.media = messageMedia2;
            O54.attachPath = om8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            O54.message = pollResults2.solution;
            O54.entities = pollResults2.solution_entities;
            i4 = ((e) bw1Var).currentAccount;
            arrayList3.add(new cv1(i4, O54, false, true));
            arrayList2.add(-3);
        }
        zyb.b(tL_messageMediaPoll.poll, bw1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || t87.J4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message O55 = bw1.O5(message3);
                O55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                O55.message = tL_textWithEntities2.text;
                O55.entities = tL_textWithEntities2.entities;
                O55.attachPath = om8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) bw1Var).currentAccount;
                arrayList3.add(new dv1(i3, O55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().T1(null, bw1Var, bw1Var.Da);
        PhotoViewer.r0().n1(arrayList3, i10, bw1Var.a(), 0L, 0L, bw1Var.gb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x066d, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0733, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x077b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(ld2 ld2Var, float f, float f2, boolean z) {
        t02 t02Var;
        int i;
        t87 t87Var;
        boolean z2;
        t87 t87Var2;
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
        t87 messageObject = ld2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = uh3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.e1();
            storyItem.messageType = 2;
            ncb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, fcb.a(this.a.A0));
            return;
        }
        if (t87.K4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (ms3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.m4()) {
            this.a.Y5(ld2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.n4()) {
            return;
        }
        byte b = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            ol.K0(str, false);
            if (this.a.ta(str, ld2Var, null, messageObject.e1(), 2)) {
                return;
            }
            j11 j11Var = this.a.tc;
            if (j11Var != null) {
                j11Var.a(true);
            }
            this.a.tc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, b) : null;
            k11.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.tc, null, false, true, false, false);
            return;
        }
        if (messageObject.T2()) {
            vu1 vu1Var = new vu1(this, messageObject, b);
            TLRPC.MessageMedia n1 = t87.n1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(n1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(n1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                vu1Var.run();
                return;
            }
            zg7 messagesController = this.a.getMessagesController();
            st stVar = new st(this, messageObject, vu1Var, (byte) 11);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.m5;
            if (emojiGameInfo != null) {
                stVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.l5;
            if (arrayList != null) {
                arrayList.add(stVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.l5 = arrayList2;
            arrayList2.add(stVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new pc(b), new ic7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.G2() && (!messageObject.F2() || (this.a.Wa.e.containsKey(wx3.p(t87.U(messageObject.F0()))) && this.a.f != null))) || messageObject.V3()) {
            this.a.ib(ld2Var);
            bw1 bw1Var = this.a;
            bw1Var.Wa.k(ld2Var, bw1Var, true);
            this.a.A0.M0(false);
            return;
        }
        byte b2 = 6;
        if (messageObject.m5()) {
            gn1 Eb = this.a.Eb(messageObject, false);
            kg2 Db = this.a.Db(messageObject);
            ld2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = ygc.t0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new n0a(parentActivity, null);
                a66 a66Var = new a66((byte) 19, parentActivity, d);
                d.d = a66Var;
                a66Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new eu(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, tye.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new bx0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.K0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                u20 u20Var = new u20(b2, parentActivity, d);
                d.G = u20Var;
                u20Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.K(1090519039, false);
                d.G.L(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(ol.M(70.0f));
                d.e.addView(d.G, tye.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new bt8(d, (byte) 12));
                fk5 fk5Var = new fk5(parentActivity, 1);
                d.r = fk5Var;
                fk5Var.o(1.0f, -26.0f);
                d.r.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
                d.e.addView(d.r, tye.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                o3a o3aVar = new o3a(d, parentActivity);
                d.n = o3aVar;
                d.e.addView(o3aVar, tye.d(es7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                yc9 yc9Var = new yc9(d, (byte) 6);
                d.T = new p3a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, tye.e(-1, -1, es7.D1));
                ura uraVar = new ura(d.e.getContext());
                d.R = uraVar;
                uraVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, tye.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                yv8 yv8Var = new yv8((byte) 3, parentActivity, d);
                d.Q = yv8Var;
                ulc ulcVar = new ulc(yv8Var);
                d.P = ulcVar;
                ulcVar.z = ol.M(2.0f);
                ulc ulcVar2 = d.P;
                ulcVar2.k = 872415231;
                ulcVar2.l = 872415231;
                ulcVar2.m = -1;
                ulcVar2.n = -1;
                ulcVar2.A = 1509949439;
                ulcVar2.j = yc9Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, tye.e(-1, 48, 80));
                mg8 mg8Var = new mg8(null, new w73(), (byte) 1);
                d.X = mg8Var;
                mg8Var.j0 = true;
                mg8Var.h0 = false;
                zh8 zh8Var = new zh8(d.e.getContext());
                d.Y = zh8Var;
                zh8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: k3a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new yh8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new mq0(secretMediaViewer, (byte) 3), new j3a());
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
                imageView.setBackground(xtb.K(ol.M(64.0f), 1711276032));
                sk8 sk8Var = new sk8(28);
                d.V = sk8Var;
                sk8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(ol.M(32.0f));
                d.U.setPivotY(ol.M(32.0f));
                d.e.addView(d.U, tye.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                ol.g2();
                imageReceiver.p0(d.e);
                imageReceiver.V0 = true;
                ksb m = d.X.m(d.d.getContext());
                ol.C2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.fb, Eb, Db);
            return;
        }
        if (t87.H2(messageObject.F0()) && t87.i1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(t87.i1(messageObject.F0()));
            bw1 bw1Var2 = this.a;
            o04 o04Var = new o04(bw1Var2, bw1Var2.getParentActivity(), this.a.Da, arrayList3);
            boolean X7 = this.a.X7();
            o04Var.g0 = X7;
            o04Var.h = X7;
            this.a.showDialog(o04Var);
            return;
        }
        if (t87.j1(messageObject.k) != null) {
            nab nabVar = new nab(this.a.getParentActivity(), this.a, t87.j1(messageObject.k), null, (this.a.d1.getVisibility() == 0 || !((chat = this.a.e) == null || ne2.t(chat))) ? null : this.a.a0, this.a.Da);
            boolean X72 = this.a.X7();
            nabVar.g0 = X72;
            nabVar.h = X72;
            this.a.showDialog(nabVar);
            return;
        }
        if (t87.K4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.Z4()) || t87.t3(messageObject.k))) {
            if (messageObject.q4()) {
                if (t87.t3(messageObject.k) || t87.R3(messageObject.k)) {
                    byte b3 = 1;
                    this.a.Y9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        j11 j11Var2 = this.a.tc;
                        if (j11Var2 != null) {
                            j11Var2.a(true);
                        }
                        this.a.tc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, b3) : null;
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        bw1 bw1Var3 = this.a;
                        k11.t(parentActivity2, parse, true, false, false, bw1Var3.tc, null, false, bw1Var3.getMessagesController().l4.J2.f, false, false);
                        return;
                    }
                    return;
                }
                if (t87.K4(messageObject.k)) {
                    this.a.Y9(messageObject, true, false);
                }
            }
            if (messageObject.L0() > 0.0d && messageObject.g2() > 0 && !messageObject.j3) {
                messageObject.c0 = (float) (messageObject.g2() / messageObject.L0());
            }
            if (!this.a.wa(ld2Var, messageObject) || (t02Var = this.a.c4) == null) {
                return;
            }
            t02Var.a(messageObject, "open_media", wc4.f(messageObject), null, false);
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
            if (ol.I1(this.a)) {
                boolean C3 = messageObject.C3();
                bw1 bw1Var4 = this.a;
                if (!C3) {
                    vg6 vg6Var = new vg6(bw1Var4.h == null ? 3 : 0);
                    vg6Var.M0 = this.a;
                    vg6Var.G0(messageObject);
                    this.a.presentFragment(vg6Var);
                    return;
                }
                TLRPC.Chat chat2 = bw1Var4.e;
                if (chat2 != null && !ne2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                vg6 vg6Var2 = new vg6(i4);
                vg6Var2.M0 = this.a;
                vg6Var2.G0(messageObject);
                this.a.presentFragment(vg6Var2);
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
            wtb u = xtb.u(file, messageObject.I0(), null, z3);
            bw1 bw1Var5 = this.a;
            if (u != null) {
                bw1Var5.presentFragment(new nwb(u));
                return;
            }
            bw1Var5.N4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            bw1 bw1Var6 = this.a;
            r0.T1(null, bw1Var6, bw1Var6.Da);
            PhotoViewer r02 = PhotoViewer.r0();
            bw1 bw1Var7 = this.a;
            if (messageObject.D != 0) {
                j = bw1Var7.l6;
                j2 = bw1Var7.d7;
                j3 = bw1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            t87Var = messageObject;
            r02.l1(t87Var, bw1Var7, j, j2, j3, this.a.fb);
            z2 = true;
        } else {
            t87Var = messageObject;
            z2 = false;
        }
        Pattern pattern = bp6.a;
        String Q0 = t87Var.Q0();
        if (!"md".equalsIgnoreCase(Q0) && !"mkd".equalsIgnoreCase(Q0) && !"mdwn".equalsIgnoreCase(Q0) && !"mkdn".equalsIgnoreCase(Q0) && !"mdown".equalsIgnoreCase(Q0) && !"markdown".equalsIgnoreCase(Q0)) {
            String t1 = t87Var.t1();
            if (t1 != null) {
                String lowerCase = t1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!bp6.g(t87Var)) {
                t87Var2 = t87Var;
                if (z2) {
                    try {
                        ol.s2(t87Var2, this.a.getParentActivity(), this.a.Da, false);
                        return;
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                        this.a.F4(t87Var2);
                        return;
                    }
                }
                return;
            }
        }
        t87Var2 = t87Var;
        bw1 bw1Var8 = this.a;
        if (bw1Var8.getParentActivity() != null) {
            pd pdVar = new pd(3, bw1Var8.Da, bw1Var8.getParentActivity());
            pdVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            pdVar.setOnCancelListener(new bp1(zArr, (byte) 0));
            pdVar.q(150L);
            new Thread(new rd7(bw1Var8, t87Var2, pdVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // fd2
    public final void q1(ld2 ld2Var, int i) {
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
        t87 messageObject = ld2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            j11 j11Var = this.a.tc;
            if (j11Var != null) {
                j11Var.a(true);
            }
            this.a.tc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, (byte) 2) : null;
            bw1 bw1Var = this.a;
            final j11 j11Var2 = bw1Var.tc;
            final Activity parentActivity = bw1Var.getParentActivity();
            final stb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            j11Var2.d();
            j11Var2.b = new rn0(atomicBoolean, (byte) 0);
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
            final String b2 = vn0.b(messageObject);
            TLRPC.Chat M0 = zg7.s1(ygc.t0).M0(Long.valueOf(-messageObject.Z0()));
            final boolean z = M0 != null && ne2.V(M0);
            final long j = messageObject.k.date * 1000;
            lo0.e(messageObject, new qic(atomicBoolean, j11Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: sn0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ j11 b;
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
                        vn0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, stbVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        vn0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, stbVar);
                    }
                }
            }, new kn0(atomicBoolean, j11Var2, (byte) 0));
            return;
        }
        byte b3 = 21;
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = d21.a;
            org.telegram.messenger.a.q();
            k11.u(this.a.getParentActivity(), d21.g);
            return;
        }
        if (i == 84) {
            this.a.Ka(ld2Var);
            return;
        }
        if (i == 80) {
            bw1 bw1Var2 = this.a;
            cn cnVar = bo8.H1;
            if (bw1Var2.getParentActivity() != null) {
                bw1Var2.showDialog(new bo8(bw1Var2.getContext(), bw1Var2.getCurrentAccount(), messageObject, bw1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            t02 t02Var = this.a.c4;
            if (t02Var != null) {
                String str = webPage.url;
                ed4 ed4Var = t02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(ed4Var.a) || uptimeMillis - ed4Var.b >= 1000) {
                    ed4Var.a = str;
                    ed4Var.b = uptimeMillis;
                    t02Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = zg7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            bw1 bw1Var3 = this.a;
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
                bw1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File g1 = ol.g1();
                    g1.mkdirs();
                    file = new File(g1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                bw1Var3.showDialog(new rc8(bw1Var3, null, user2, null, file, fc8.h(str2, false), str4, str5, bw1Var3.Da));
                return;
            } catch (Exception e2) {
                ve4.g(e2, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new bw1(ny6.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = zg7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    e = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = t87.n1(messageObject.k).phone_number;
                    e = !TextUtils.isEmpty(str6) ? fc8.f().e(str6) : pf6.M0(2131747546, null);
                } else {
                    e = utb.k(new StringBuilder("+"), user.phone, fc8.f());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", e);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new yv2(bundle2));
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
            j11 j11Var3 = this.a.tc;
            if (j11Var3 != null) {
                j11Var3.a(true);
            }
            this.a.tc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (hw6.d0(i2).q0(group) == null) {
                    this.a.tc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.tc.b = new ge(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new q91(b, this, z3)), b3);
                    return;
                }
            }
            k11.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.tc, null, false, true, false, false);
            return;
        }
        if (messageObject.q4()) {
            this.a.Y9(messageObject, false, false);
            if (messageObject.T0 != null) {
                j11 j11Var4 = this.a.tc;
                if (j11Var4 != null) {
                    j11Var4.a(true);
                }
                this.a.tc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                bw1 bw1Var4 = this.a;
                k11.t(parentActivity2, parse, true, false, false, bw1Var4.tc, null, false, bw1Var4.getMessagesController().l4.J2.f, false, false);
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
                        storyItem.dialogId = uh3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.e1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, fcb.a(this.a.A0));
                        return;
                    }
                }
            }
            if (this.a.ta(webPage3.url, ld2Var, null, messageObject.e1(), 2)) {
                return;
            }
            j11 j11Var5 = this.a.tc;
            if (j11Var5 != null) {
                j11Var5.a(true);
            }
            this.a.tc = ld2Var.getMessageObject() != null ? new ev1(this, ld2Var, b4) : null;
            k11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.tc, null, false, true, false, false);
        }
    }

    @Override // fd2
    public final void r() {
        this.a.Dc();
    }

    @Override // fd2
    public final void r0() {
        ld2 ld2Var;
        t87 messageObject;
        sm m;
        bw1 bw1Var = this.a;
        if (bw1Var.A3 || mka.v0 || bw1Var.A0 == null || bw1Var.getParentActivity() == null || bw1Var.fragmentView == null) {
            return;
        }
        fk5 fk5Var = bw1Var.I2;
        if (fk5Var == null) {
            int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            fk5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
            bw1Var.I2 = x4;
            x4.d = 10000L;
            x4.m(bw1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            bw1Var.I2.u(pf6.M0(2131753747, null));
        } else if (fk5Var.W) {
            return;
        }
        int childCount = bw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bw1Var.A0.getChildAt(i);
            if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && t87.K4(messageObject.k) && (m = ld2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !bw1Var.I2.W) {
                ImageReceiver photoImage = ld2Var.getPhotoImage();
                float w7 = bw1Var.w7(ld2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) ld2Var.getParent();
                float w72 = bw1Var.w7(ld2Var, -ld2Var.getTop());
                if (w7 <= ol.M(80.0f)) {
                    continue;
                } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    bw1Var.ac = ld2Var;
                    fk5 fk5Var2 = bw1Var.I2;
                    fk5Var2.r0 = new ho1(bw1Var, (byte) 9);
                    fk5Var2.x(bw1Var.v7(ld2Var, ld2Var.getNoSoundIconCenterX()), w7, true);
                    mka.C(true);
                    return;
                }
            }
        }
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
        f(ld2Var, z, false, z2);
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
    
        if (ne2.p0(r5.e) == false) goto L184;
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
    @Override // fd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        pn8 pn8Var;
        TLRPC.PollAnswer pollAnswer2;
        pn8 pn8Var2;
        bw1 bw1Var;
        mn8 mn8Var;
        im0 im0Var;
        t87 t87Var;
        boolean z;
        boolean z2;
        boolean z3;
        pn8 pn8Var3;
        t87 t87Var2;
        cy5 cy5Var;
        bw1 bw1Var2;
        boolean z4;
        hm1 hm1Var;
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
        bw1 bw1Var3 = this.a;
        if (bw1Var3.getParentActivity() != null && bw1Var3.getParentActivity() != null) {
            fk5 fk5Var = bw1Var3.M1;
            if (fk5Var != null && fk5Var.W) {
                fk5Var.f(true);
            }
            zt1 zt1Var = bw1Var3.Q1;
            if (zt1Var != null && zt1Var.W) {
                zt1Var.f(true);
            }
            t87 primaryMessageObject = ld2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia m1 = t87.m1(primaryMessageObject);
            if (primaryMessageObject != null && (m1 instanceof TLRPC.TL_messageMediaPoll)) {
                bw1Var3.v5 = primaryMessageObject;
                bw1Var3.w5 = null;
                pn8 pn8Var6 = new pn8(bw1Var3.getParentActivity(), bw1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                pn8Var6.M = ld2Var;
                pn8Var6.Q = bArr3;
                t87 messageObject = ld2Var.getMessageObject();
                pn8Var6.I = messageObject;
                pn8Var6.J = messageObject != null && messageObject.O3();
                ld2 ld2Var2 = pn8Var6.M;
                mn8 mn8Var3 = pn8Var6.d;
                if (ld2Var2 != null) {
                    pn8Var6.N = bw1Var3.R9 - ol.M(4.0f);
                    pn8Var6.O = ld2Var.n;
                    if (ld2Var.getParent() instanceof View) {
                        View view = (View) ld2Var.getParent();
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
                    pn8Var.K.setDelegate(new rdf((byte) 23));
                    nn8 nn8Var2 = pn8Var.K;
                    t87 t87Var3 = pn8Var.I;
                    o87 currentMessagesGroup = pn8Var.M.getCurrentMessagesGroup();
                    ld2 ld2Var3 = pn8Var.M;
                    nn8Var2.z3(t87Var3, currentMessagesGroup, ld2Var3.G, ld2Var3.F, ld2Var3.H, false);
                    nn8 nn8Var3 = pn8Var.K;
                    nn8Var3.h6 = bArr3;
                    mn8Var3.addView(nn8Var3, new FrameLayout.LayoutParams(pn8Var.M.getWidth(), height, 51));
                    on8 on8Var = new on8(pn8Var.getContext(), ygc.t0, pn8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    pn8Var.L = on8Var;
                    pn8Var.M.u0(on8Var);
                    pn8Var.M.s0(pn8Var.L);
                    pn8Var.L.t0(pn8Var.M);
                    pn8Var.L.setDelegate(new raf((byte) 23));
                    on8 on8Var2 = pn8Var.L;
                    t87 t87Var4 = pn8Var.I;
                    o87 currentMessagesGroup2 = pn8Var.M.getCurrentMessagesGroup();
                    ld2 ld2Var4 = pn8Var.M;
                    on8Var2.z3(t87Var4, currentMessagesGroup2, ld2Var4.G, ld2Var4.F, ld2Var4.H, false);
                    mn8Var3.addView(pn8Var.L, new FrameLayout.LayoutParams(pn8Var.M.getWidth(), height, 51));
                } else {
                    pn8Var = pn8Var6;
                }
                is1 is1Var = pn8Var.f;
                is1Var.bringToFront();
                mn8 mn8Var4 = pn8Var.e;
                mn8Var4.bringToFront();
                pn8Var.n.bringToFront();
                is1Var.v(false);
                Activity activity = pn8Var.a;
                View view2 = new View(activity);
                stb stbVar = pn8Var.b;
                cy5 J = cy5.J(mn8Var3, stbVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll5 = (TLRPC.TL_messageMediaPoll) t87.m1(pn8Var.I);
                pn8Var.W = t87.V4(tL_messageMediaPoll5);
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
                im0 im0Var2 = pn8Var.H;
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
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !t87.A(tL_messageMediaPoll)) {
                        pn8Var5 = pn8Var;
                        arrayList = arrayList3;
                        t87Var = primaryMessageObject;
                        mn8Var = mn8Var2;
                        bArr2 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                    } else {
                        bb9 bb9Var = new bb9(bw1Var3.getCurrentAccount(), stbVar, activity);
                        cy5 M = J.M();
                        M.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                        yl0 k = i0e.k(stbVar);
                        View view3 = M.G;
                        byte b = 0;
                        if (view3 != null) {
                            gm0 c = im0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, pf6.M0(2131753741, null), new wo1(J, b), false);
                        M.k();
                        pn8Var5 = pn8Var;
                        t87Var = primaryMessageObject;
                        arrayList = arrayList3;
                        mn8Var = mn8Var2;
                        byte[] bArr5 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        View a = bb9Var.a(bw1Var3, t87.B0(pn8Var.I.k), pn8Var.I.e1(), bArr5, pollAnswerVoters.voters, new u65(pn8Var, bw1Var3, (byte) 20));
                        bw1Var3 = bw1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        bb9Var.setMinimumHeight(ol.M(48.0f));
                        bb9Var.setText(pf6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        bb9Var.a.d(pollAnswerVoters.recent_voters, false);
                        bb9Var.setLayoutParams(tye.o(-1, 48));
                        int i8 = xtb.I5;
                        eg0 Y = xtb.Y(xtb.w0(null, i8, false), 12, 0);
                        rub M2 = vub.M(i8);
                        bb9Var.setBackground(Y);
                        vub.j(bb9Var, Y, null, M2, null);
                        bb9Var.setOnClickListener(new rz5(J, M, (byte) 24));
                        J.q(bb9Var);
                        J.k();
                    }
                    if (!z10) {
                        pn8Var2 = pn8Var5;
                        bw1Var = bw1Var3;
                        pollAnswer3 = pollAnswer2;
                        str = null;
                        z8 = false;
                    } else if (z7) {
                        str = null;
                        CharSequence M0 = pf6.M0(2131743465, null);
                        pn8Var2 = pn8Var5;
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        Runnable jn8Var = new jn8(pn8Var2, z6, bw1Var3, arrayList, pollAnswer6);
                        bw1Var = bw1Var3;
                        pollAnswer3 = pollAnswer6;
                        z8 = false;
                        J.b(R.drawable.msg_unvote, M0, jn8Var, false);
                    } else {
                        pn8Var2 = pn8Var5;
                        bw1Var = bw1Var3;
                        pollAnswer3 = pollAnswer2;
                        ArrayList arrayList6 = arrayList;
                        str = null;
                        z8 = false;
                        if (tn8.a(pn8Var2.I) == 0) {
                            J.b(R.drawable.msg_select, pf6.M0(2131746870, null), new jn8(pn8Var2, z6, pollAnswer3, bw1Var, arrayList6), false);
                        }
                    }
                    if (bw1Var.N4()) {
                        J.b(R.drawable.menu_reply, pf6.M0(2131746884, str), new bb8((Object) pn8Var2, (Object) bw1Var, (Object) pollAnswer3, (byte) 8), z8);
                    }
                    if (t87.B0(pn8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        str2 = null;
                        z9 = false;
                    } else {
                        zg7 s1 = zg7.s1(pn8Var2.I.K1);
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        String q = uh3.q(s1.b2(t87.B0(pn8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.N2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-t87.B0(pn8Var2.I.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(pn8Var2.I.e1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        String sb2 = sb.toString();
                        str2 = null;
                        z9 = false;
                        J.b(R.drawable.msg_link, pf6.M0(2131751719, null), new d78(pn8Var2, sb2, (byte) 20), false);
                    }
                    J.b(R.drawable.msg_copy, pf6.M0(2131751724, str2), new d78(pn8Var2, pollAnswer3, (byte) 21), z9);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = uh3.n(peer);
                        long e = ygc.h(pn8Var2.I.K1).e();
                        im0Var = im0Var2;
                        long currentTime = ConnectionsManager.getInstance(pn8Var2.I.K1).getCurrentTime();
                        bw1 bw1Var4 = bw1Var;
                        long g = zg7.s1(pn8Var2.I.K1).l4.V.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!t87.l3(pn8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll3.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, pf6.M0(2131751555, null), new d78(pn8Var2, bArr2, (byte) 22), true);
                            }
                        }
                        J.k();
                        TLObject b2 = zg7.s1(pn8Var2.I.K1).b2(n);
                        SpannableStringBuilder S2 = ol.S2(pf6.V(null, null, 2131746895, uh3.t(b2), pf6.x(pollAnswer3.date, true)));
                        bw1Var = bw1Var4;
                        zt6 zt6Var = new zt6((Object) pn8Var2, n, (Object) bw1Var, (byte) 23);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = xtb.i6;
                        stb stbVar2 = J.d;
                        eg0 Y2 = xtb.Y(xtb.v0(i9, stbVar2), 0, 12);
                        rub M3 = vub.M(i9);
                        frameLayout.setBackground(Y2);
                        vub.j(frameLayout, Y2, null, M3, stbVar2);
                        af0 af0Var = new af0(context);
                        af0Var.setRoundRadius(ol.M(17.0f));
                        oc0 oc0Var = new oc0((stb) null);
                        oc0Var.k(b2);
                        af0Var.g(b2, oc0Var);
                        frameLayout.addView(af0Var, tye.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        vub.X(textView, xtb.j5, stbVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(S2);
                        textView.setMaxWidth(ol.M(150.0f));
                        textView.setLineSpacing(ol.M(3.0f), 1.0f);
                        frameLayout.addView(textView, tye.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new ig3(J, zt6Var, (byte) 29));
                        J.r(frameLayout, tye.o(-1, -2));
                    } else {
                        im0Var = im0Var2;
                    }
                } else {
                    pn8Var2 = pn8Var;
                    bw1Var = bw1Var3;
                    mn8Var = mn8Var3;
                    im0Var = im0Var2;
                    t87Var = primaryMessageObject;
                }
                J.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                J.T(im0Var, i0e.k(stbVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.F;
                pn8Var2.S = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                pn8Var2.S.setPivotY(0.0f);
                mn8Var4.addView(pn8Var2.S, tye.e(-2, -2, 51));
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                bw1Var.I6(t87Var, arrayList7, arrayList8, arrayList9);
                hm1 hm1Var2 = new hm1(bw1Var, (byte) 10);
                t87 t87Var5 = pn8Var2.I;
                ArrayList arrayList10 = bw1Var.getMediaDataController().n;
                boolean z12 = (bw1Var.y() || bw1Var.W7() || bw1Var.f != null || !t87Var5.w2() || (ne2.T(bw1Var.e) && !bw1Var.e.megagroup) || ne2.p0(bw1Var.e) || arrayList10.isEmpty() || !t87Var5.k.reactions.can_see_list || t87Var5.k4()) ? false : true;
                if (t87Var5.k3()) {
                    TLRPC.ChatFull N0 = bw1Var.getMessagesController().N0(-t87Var5.Z0());
                    if (N0 != null) {
                        if (!bw1Var.y()) {
                            if (bw1Var.g4 != 5) {
                                if (!bw1Var.W7()) {
                                    if (t87Var5.c4()) {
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
                    if (!t87Var5.k4() && bw1Var.g4 != 5 && !bw1Var.y() && !bw1Var.W7() && t87Var5.c4()) {
                        if ((r7 = bw1Var.s8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z13 = z;
                boolean z14 = (z12 || bw1Var.W7() || bw1Var.e == null || !t87Var5.O3() || !t87Var5.p4() || t87Var5.Y2() || t87Var5.n4() || t87Var5.m4() || t87Var5.k.media_unread || t87Var5.E4() || ConnectionsManager.getInstance(bw1Var.getCurrentAccount()).getCurrentTime() - t87Var5.k.date >= bw1Var.getMessagesController().l4.X0.f() || (!ne2.n0(bw1Var.e) && ne2.T(bw1Var.e)) || (chatFull = bw1Var.s8) == null || chatFull.participants_count > bw1Var.getMessagesController().l4.W0.f() || (t87Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || bw1Var.g4 == 3 || !t87Var5.z() || ne2.p0(bw1Var.e)) ? false : true;
                if (bw1Var.e != null && !t87Var5.N3() && ne2.p0(bw1Var.e) && ne2.A(bw1Var.getCurrentAccount(), bw1Var.e, 24)) {
                    long j = bw1Var.e.linked_monoforum_id;
                    t87Var5.Z0();
                }
                if (!z12 && bw1Var.e == null && bw1Var.h == null && (user = bw1Var.f) != null && !mhc.D(user) && !mhc.B(bw1Var.f) && !mhc.u(bw1Var.f)) {
                    TLRPC.User user2 = bw1Var.f;
                    if (!user2.bot && !mhc.C(user2.id) && (((userFull = bw1Var.t8) == null || !userFull.read_dates_private) && !bw1Var.W7() && t87Var5.O3() && t87Var5.p4() && !t87Var5.Y2() && !t87Var5.n4() && !t87Var5.m4() && !t87Var5.k.media_unread && !t87Var5.E4() && bw1Var.getConnectionsManager().getCurrentTime() - t87Var5.k.date < bw1Var.getMessagesController().l4.Y0.f() && !(t87Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = bw1Var.f;
                        boolean z15 = ((user3 == null && (mhc.B(user3) || mhc.u(bw1Var.f))) || bw1Var.W7() || !t87Var5.X2() || (t87Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        z3 = z14;
                        cy5 J2 = cy5.J(mn8Var, bw1Var.getResourceProvider(), null, !z12 || z14);
                        if (z3) {
                            pn8Var3 = pn8Var2;
                            t87Var2 = t87Var5;
                            cy5Var = J2;
                            bw1Var2 = bw1Var;
                            z4 = z13;
                            hm1Var = hm1Var2;
                            if (z2) {
                                cy5Var.r(new x97(pn8Var3.getContext(), 0, t87Var2, new hn8(pn8Var3, (byte) 1), pn8Var3.b), tye.o(-1, 36));
                                cy5Var.k();
                            } else if (z15) {
                                cy5Var.r(new x97(pn8Var3.getContext(), 1, t87Var2, new hn8(pn8Var3, (byte) 2), pn8Var3.b), tye.o(-1, 36));
                                cy5Var.k();
                            }
                        } else {
                            da7 da7Var = new da7(pn8Var2.getContext(), bw1Var.getCurrentAccount(), t87Var5, bw1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(pn8Var2.getContext());
                            frameLayout2.addView(da7Var, tye.c(36.0f, -1));
                            cy5 M4 = J2.M();
                            a8 a8Var = new a8(0, pn8Var2.b, pn8Var2.getContext(), true, false);
                            a8Var.setItemHeight(44);
                            pn8 pn8Var7 = pn8Var2;
                            a8Var.j(pf6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                            t87Var2 = t87Var5;
                            a8Var.getTextView().setPadding(pf6.a0 ? 0 : ol.M(40.0f), 0, pf6.a0 ? ol.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(pn8Var7.getContext());
                            LinearLayout linearLayout = new LinearLayout(pn8Var7.getContext());
                            vub.h(xtb.G8, stbVar, linearLayout);
                            linearLayout.setOrientation(1);
                            bw1 bw1Var5 = bw1Var;
                            mc9 a2 = da7Var.a();
                            frameLayout3.addView(a8Var);
                            linearLayout.addView(frameLayout3);
                            z4 = z13;
                            linearLayout.addView(new j8(pn8Var7.getContext(), stbVar), tye.o(-1, 8));
                            frameLayout3.setOnClickListener(new kn8(J2, (byte) 0));
                            hm1Var = hm1Var2;
                            ln8 ln8Var = new ln8(pn8Var7, da7Var, bw1Var5, a2, linearLayout, J2, M4);
                            bw1Var2 = bw1Var5;
                            pn8Var3 = pn8Var7;
                            cy5Var = J2;
                            da7Var.setOnClickListener(ln8Var);
                            linearLayout.addView(a2, tye.o(-1, -2));
                            M4.q(linearLayout);
                            cy5Var.q(frameLayout2);
                            cy5Var.k();
                        }
                        size = arrayList7.size();
                        for (i = 0; i < size; i++) {
                            cy5Var.b(((Integer) arrayList7.get(i)).intValue(), (CharSequence) arrayList8.get(i), new ea5((Object) pn8Var3, (Object) hm1Var, ((Integer) arrayList9.get(i)).intValue(), (byte) 26), false);
                        }
                        cy5Var.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                        cy5Var.T(im0Var, i0e.k(stbVar), false);
                        cy5Var.b0();
                        ViewGroup viewGroup3 = cy5Var.F;
                        pn8Var3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        pn8Var3.U.setPivotY(0.0f);
                        mn8Var4.addView(pn8Var3.U, tye.e(-2, -2, 51));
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
                            bw1 bw1Var6 = bw1Var2;
                            r99 r99Var = new r99((bw1Var2.getUserConfig().e() > bw1Var2.a() ? 1 : (bw1Var2.getUserConfig().e() == bw1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, bw1Var2.getCurrentAccount(), pn8Var3.b, pn8Var3.getContext(), bw1Var6);
                            r99Var.a = true;
                            r99Var.setPadding(ol.M(4.0f) + (pf6.a0 ? 0 : 24), ol.M(4.0f), ol.M(4.0f) + (pf6.a0 ? 24 : 0), ol.M(22.0f));
                            pn8Var4 = pn8Var8;
                            t87 t87Var6 = t87Var2;
                            r99Var.setDelegate(new d5d(pn8Var4, bw1Var6, t87Var6, r99Var, false, (byte) 12));
                            pn8Var4.R = r99Var;
                            mn8Var4.addView(r99Var, tye.e(-2, (int) ((r99Var.getTopOffset() / ol.p) + 52.0f + 22.0f), 51));
                            TLRPC.ChatFull chatFull2 = bw1Var6.s8;
                            z5 = true;
                            r99Var.m(t87Var6, chatFull2, true);
                            pn8Var4.R.setTransitionProgress(1.0f);
                        }
                        pn8Var4.e();
                        pn8Var4.f0 = new uu1(this, (byte) 0);
                        pn8Var4.show();
                        return z5;
                    }
                }
                z2 = false;
                TLRPC.User user32 = bw1Var.f;
                if (user32 == null) {
                }
                z3 = z14;
                cy5 J22 = cy5.J(mn8Var, bw1Var.getResourceProvider(), null, !z12 || z14);
                if (z3) {
                }
                size = arrayList7.size();
                while (i < size) {
                }
                cy5Var.W(xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar)));
                cy5Var.T(im0Var, i0e.k(stbVar), false);
                cy5Var.b0();
                ViewGroup viewGroup32 = cy5Var.F;
                pn8Var3.U = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                pn8Var3.U.setPivotY(0.0f);
                mn8Var4.addView(pn8Var3.U, tye.e(-2, -2, 51));
                viewGroup = pn8Var3.U;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z4) {
                }
                pn8Var4.e();
                pn8Var4.f0 = new uu1(this, (byte) 0);
                pn8Var4.show();
                return z5;
            }
        }
        return false;
    }

    @Override // fd2
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            bw1 bw1Var = this.a;
            lx3.D0(bw1Var, t87Var, bw1Var.fb, str2, str3, str4, str, i, i2, -1, bw1Var.X7());
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override // fd2
    public final String u(long j) {
        TLRPC.Peer peer;
        String C0;
        bw1 bw1Var = this.a;
        if (!mhc.w(bw1Var.f)) {
            TLRPC.Chat chat = bw1Var.e;
            if (chat != null && !ne2.V(chat) && (C0 = bw1Var.getMessagesController().C0(bw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = bw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return pf6.M0(2131743663, null);
            }
        }
        return null;
    }

    @Override // fd2
    public final void u0(ld2 ld2Var, long j) {
        Bundle k = ny6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, ld2Var.getMessageObject(), null)) {
            eVar.presentFragment(new bw1(k));
        }
    }

    @Override // fd2
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !k11.j(str, false, false)) ? z : true;
        bw1 bw1Var = this.a;
        t02 t02Var = bw1Var.c4;
        if (t02Var != null) {
            t02Var.b(ld2Var.getMessageObject(), str);
        }
        j11 j11Var = bw1Var.tc;
        if (j11Var != null) {
            j11Var.a(true);
        }
        bw1Var.tc = ld2Var.getMessageObject() == null ? null : new hv1(this, ld2Var);
        if (z2 || k11.g(parse, false, null)) {
            k11.t(bw1Var.getParentActivity(), parse, true, true, false, bw1Var.tc, null, false, true, false, false);
        } else {
            qj.o0(bw1Var, str, true, true, true, !z2, bw1Var.tc, webPage, bw1Var.Da);
        }
    }

    @Override // fd2
    public final void v(ld2 ld2Var, float f, float f2) {
        bw1 bw1Var = this.a;
        bw1Var.Y5(ld2Var, false, false, f, f2, true, false, false);
        bw1Var.A0.getClass();
        bw1Var.Fc(RecyclerView.S(ld2Var));
    }

    @Override // fd2
    public final void v1(ld2 ld2Var) {
        t87 messageObject = ld2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // fd2
    public final boolean w0(ld2 ld2Var) {
        int i;
        t87 messageObject;
        TLRPC.Message message;
        if (ld2Var == null) {
            return false;
        }
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) bw1Var).currentAccount;
        if (!zg7.s1(i).C4() || (messageObject = ld2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(bw1Var.e);
        }
        return false;
    }

    @Override // fd2
    public final boolean w1() {
        bw1 bw1Var = this.a;
        return bw1Var.m1.getKeyboardHeight() + bw1Var.Na >= ol.M(20.0f);
    }

    @Override // fd2
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        bw1 bw1Var = this.a;
        TLRPC.Chat chat = bw1Var.e;
        if (chat == null || ne2.V(chat)) {
            return false;
        }
        zg7 messagesController = bw1Var.getMessagesController();
        long j2 = bw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        am6 am6Var = (am6) messagesController.q1.f(j2);
        if (am6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) am6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // fd2
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        t87 messageObject = ld2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = fr0Var.a;
        byte b2 = 4;
        bw1 bw1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    bw1Var.Y5(ld2Var, true, false, ld2Var.getLastTouchX(), ld2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        bw1Var.g2.k(messageObject.Y1(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) bw1Var).currentAccount;
                boolean A = ne2.A(i, bw1Var.e, 24);
                if (A) {
                    i2 = ((e) bw1Var).currentAccount;
                    ne2.A(i2, bw1Var.e, 5);
                }
                sg sgVar = new sg((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                bw1Var.s5(sgVar, vj.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = uh3.n(message.from_id);
        y0 y0Var = new y0(this, message, (byte) 28);
        Pattern pattern = qj.a;
        Activity parentActivity = bw1Var.getParentActivity();
        byte b3 = 0;
        ud udVar = new ud(0, null, parentActivity);
        String M0 = pf6.M0(2131744026, null);
        pd pdVar = udVar.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(pf6.a0(null, null, 2131744025, zg7.s1(ygc.t0).A1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        vub.X(editText, xtb.G6, null);
        editText.setHint(pf6.M0(2131744024, null));
        vub.D(editText, xtb.H6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(xtb.T(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new hj(parentActivity)});
        editText.setPadding(pf6.a0 ? ol.M(24.0f) : 0, ol.M(8.0f), pf6.a0 ? 0 : ol.M(24.0f), ol.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        udVar.n(frameLayout);
        udVar.j(pf6.M0(2131751561, null), new o(y0Var, editText, b2));
        udVar.g(pf6.M0(2131752562, null), null);
        pdVar.O = new df(editText, b3);
        frameLayout.addView(editText, tye.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        ol.e3(new c1(editText, (byte) 11), 100L);
        bw1Var.showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            vub.X(textView, xtb.q7, null);
        }
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        dr5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        bw1 bw1Var = this.a;
        if (!isEmpty) {
            k11.u(bw1Var.getParentActivity(), "https://" + bw1Var.getMessagesController().N2 + "/nft/" + str);
            return;
        }
        i = ((e) bw1Var).currentAccount;
        qq8 qq8Var = new qq8(bw1Var, i, user, null, null, bw1Var.Da);
        ld2Var.getLocationOnScreen(new int[2]);
        qq8Var.m2 = ld2Var.getNameStatusX();
        qq8Var.n2 = ld2Var.getNameStatusY();
        qq8Var.q2 = ld2Var.getScaleX();
        qq8Var.o2 = ld2Var.getLeft();
        qq8Var.p2 = ld2Var.getTop();
        qq8Var.r2 = ld2Var;
        int f = mhc.f(user);
        if (f < 7) {
            qq8Var.l2 = Integer.valueOf(bw1Var.getThemedColor(xtb.r8[f]));
        } else {
            i2 = ((e) bw1Var).currentAccount;
            qg7 qg7Var = zg7.s1(i2).F3;
            pg7 d = qg7Var != null ? qg7Var.d(f) : null;
            qq8Var.l2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        bm bmVar = ld2Var.Ga;
        if (bmVar != null && (bmVar.f[0] instanceof dm)) {
            qq8Var.q2 *= 0.95f;
            if (document != null) {
                af0 af0Var = new af0(bw1Var.getParentActivity());
                cmb d2 = mr3.d(document.thumbs, xtb.m6, 0.2f, false);
                TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = dr5.b(document);
                    if (d2 != null) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && t87.K2(document, false)) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    b = dr5.b(document);
                    str2 = "160_160";
                }
                dr5 dr5Var = b;
                String str3 = str2;
                af0Var.setLayerNum(7);
                af0Var.setRoundRadius(ol.M(4.0f));
                af0Var.k(dr5Var, str3, dr5.c(x, document), "140_140", d2, document);
                if (t87.B4(document)) {
                    Integer num = qq8Var.l2;
                    af0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : bw1Var.getThemedColor(xtb.v6), PorterDuff.Mode.SRC_IN));
                    qq8Var.t2 = t87.i1(document);
                } else {
                    qq8Var.t2 = t87.i1(document);
                }
                qq8Var.s2 = af0Var;
                qq8Var.v2 = true;
            }
        }
        bw1Var.showDialog(qq8Var);
    }

    @Override // fd2
    public final void z1() {
        stb stbVar;
        bw1 bw1Var = this.a;
        if (bw1Var.m1 == null || bw1Var.getParentActivity() == null) {
            return;
        }
        Context context = bw1Var.m1.getContext();
        stbVar = ((e) bw1Var).resourceProvider;
        rh5.U0(context, bw1Var, stbVar, null);
    }
}
