// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipException;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ tba(x34 x34Var, zq4 zq4Var, TLObject tLObject, TLRPC.StickerSet stickerSet, TLRPC.Document document, boolean z) {
        this.a = (byte) 8;
        this.c = x34Var;
        this.e = zq4Var;
        this.d = tLObject;
        this.f = stickerSet;
        this.h = document;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x040a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ArrayList arrayList;
        LongSparseIntArray longSparseIntArray;
        gl6 gl6Var;
        gl6 gl6Var2;
        SparseIntArray sparseIntArray;
        gl6 gl6Var3;
        boolean z;
        int i;
        gl6 gl6Var4;
        ArrayList arrayList2;
        int i2;
        gl6 gl6Var5;
        long j;
        gl6 gl6Var6;
        tba tbaVar = this;
        fg7 fg7Var = (fg7) tbaVar.c;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) tbaVar.d;
        gl6 gl6Var7 = (gl6) tbaVar.e;
        gl6 gl6Var8 = (gl6) tbaVar.f;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) tbaVar.h;
        ArrayList arrayList3 = fg7Var.y;
        SparseIntArray sparseIntArray2 = fg7Var.S1;
        gl6 gl6Var9 = fg7Var.S;
        gl6 gl6Var10 = fg7Var.T;
        SparseArray sparseArray = fg7Var.V;
        dac dacVar = fg7Var.j4;
        gl6 gl6Var11 = fg7Var.R;
        Long l = 0L;
        long j2 = 0;
        fg7Var.j4(tL_messages_dialogs.users, true);
        fg7Var.c4(tL_messages_dialogs.chats, true);
        int i3 = 0;
        while (i3 < gl6Var7.m()) {
            Long l2 = l;
            long j3 = gl6Var7.j(i3);
            if (r11.a) {
                longSparseIntArray = longSparseIntArray2;
                ae4.b("processDialogsUpdate " + j3);
            } else {
                longSparseIntArray = longSparseIntArray2;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) gl6Var7.n(i3);
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) gl6Var11.f(j3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = (ArrayList) gl6Var8.f(dialog.id);
            boolean z2 = tbaVar.b;
            if (dialog2 == null) {
                if (r11.a) {
                    ae4.b("processDialogsUpdate dialog null");
                }
                gl6Var = gl6Var7;
                sparseIntArray2.put(dialog.folder_id, sparseIntArray2.get(dialog.folder_id, 0) + 1);
                gl6Var11.k(j3, dialog);
                gl6Var9.k(j3, arrayList5);
                if (arrayList5 == null || arrayList5.size() <= 0) {
                    gl6Var2 = gl6Var8;
                    if (z2) {
                        fg7Var.J(dialog, null, j2);
                    }
                    if (r11.a) {
                        ae4.b("processDialogsUpdate new message is null");
                    }
                } else {
                    int i4 = 0;
                    while (i4 < arrayList5.size()) {
                        a87 a87Var = (a87) arrayList5.get(i4);
                        if (a87Var != null) {
                            gl6Var6 = gl6Var8;
                            if (a87Var.k.peer_id.channel_id == j2) {
                                sparseArray.put(a87Var.e1(), a87Var);
                                fg7Var.O = Math.min(fg7Var.O, a87Var.k.date);
                                long j4 = a87Var.k.random_id;
                                if (j4 != j2) {
                                    gl6Var10.k(j4, a87Var);
                                }
                            }
                        } else {
                            gl6Var6 = gl6Var8;
                        }
                        i4++;
                        gl6Var8 = gl6Var6;
                    }
                    gl6Var2 = gl6Var8;
                    if (r11.a) {
                        ae4.b("processDialogsUpdate new message not null");
                    }
                }
                if (dacVar.u(j3)) {
                    dacVar.d(j3);
                }
                sparseIntArray = sparseIntArray2;
                gl6Var4 = gl6Var9;
                i = i3;
            } else {
                gl6Var = gl6Var7;
                gl6Var2 = gl6Var8;
                if (r11.a) {
                    ae4.b("processDialogsUpdate dialog not null");
                }
                dialog2.unread_count = dialog.unread_count;
                int i5 = dialog2.unread_mentions_count;
                int i6 = dialog.unread_mentions_count;
                sparseIntArray = sparseIntArray2;
                if (i5 != i6) {
                    dialog2.unread_mentions_count = i6;
                    gl6 gl6Var12 = gl6Var9;
                    if (fg7Var.n0.contains(Long.valueOf(dialog2.id))) {
                        gl6Var3 = gl6Var12;
                        fg7Var.getNotificationCenter().k(nr7.e1, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_mentions_count));
                    } else {
                        gl6Var3 = gl6Var12;
                    }
                } else {
                    gl6Var3 = gl6Var9;
                }
                int i7 = dialog2.unread_reactions_count;
                int i8 = dialog.unread_reactions_count;
                if (i7 != i8) {
                    dialog2.unread_reactions_count = i8;
                    fg7Var.getNotificationCenter().k(nr7.b5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_reactions_count), null);
                }
                int i9 = dialog2.unread_poll_votes_count;
                int i10 = dialog.unread_poll_votes_count;
                if (i9 != i10) {
                    dialog2.unread_poll_votes_count = i10;
                    fg7Var.getNotificationCenter().k(nr7.c5, Long.valueOf(dialog2.id), l2, Integer.valueOf(dialog2.unread_poll_votes_count), null);
                }
                gl6 gl6Var13 = gl6Var3;
                ArrayList arrayList6 = (ArrayList) gl6Var13.f(j3);
                for (int i11 = 0; arrayList6 != null && i11 < arrayList6.size(); i11++) {
                    if (arrayList6.get(i11) != null && ((a87) arrayList6.get(i11)).Z) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (r11.a) {
                    i = i3;
                    StringBuilder sb = new StringBuilder("processDialogsUpdate oldMsgs (count = ");
                    sb.append(arrayList6 == null ? "null" : Integer.valueOf(arrayList6.size()));
                    sb.append(") old top_message = ");
                    sb.append(dialog2.top_message);
                    sb.append(" new top_message = ");
                    sb.append(dialog.top_message);
                    sb.append("  unread_count =");
                    sb.append(dialog2.unread_count);
                    sb.append(" fromCache=");
                    sb.append(z2);
                    ae4.b(sb.toString());
                    ae4.b("processDialogsUpdate oldMsgDeleted " + z);
                } else {
                    i = i3;
                }
                if (arrayList6 == null || dialog2.top_message > 0) {
                    if (!z && dialog.top_message <= dialog2.top_message) {
                        if ((arrayList6 == null) == (arrayList5 == null) && (arrayList6 == null || arrayList5 == null || arrayList6.size() == arrayList5.size())) {
                            gl6Var4 = gl6Var13;
                            if (z2 && arrayList5 == null) {
                                j = 0;
                                fg7Var.J(dialog, null, 0L);
                                if (!r11.a) {
                                    ae4.b("processDialogsUpdate new messages are null");
                                }
                                i3 = i + 1;
                                tbaVar = this;
                                j2 = j;
                                l = l2;
                                longSparseIntArray2 = longSparseIntArray;
                                arrayList3 = arrayList4;
                                gl6Var7 = gl6Var;
                                gl6Var8 = gl6Var2;
                                sparseIntArray2 = sparseIntArray;
                                gl6Var9 = gl6Var4;
                            }
                        }
                    }
                    gl6Var11.k(j3, dialog);
                    gl6Var13.k(j3, arrayList5);
                    int i12 = 0;
                    while (arrayList6 != null && i12 < arrayList6.size()) {
                        a87 a87Var2 = (a87) arrayList6.get(i12);
                        if (a87Var2 != null) {
                            i2 = i12;
                            gl6Var5 = gl6Var13;
                            if (a87Var2.k.peer_id.channel_id == 0) {
                                sparseArray.remove(a87Var2.e1());
                                long j5 = a87Var2.k.random_id;
                                if (j5 != 0) {
                                    gl6Var10.l(j5);
                                }
                            }
                        } else {
                            i2 = i12;
                            gl6Var5 = gl6Var13;
                        }
                        i12 = i2 + 1;
                        gl6Var13 = gl6Var5;
                    }
                    gl6Var4 = gl6Var13;
                    if (arrayList5 != null) {
                        int i13 = 0;
                        while (i13 < arrayList5.size()) {
                            a87 a87Var3 = (a87) arrayList5.get(i13);
                            int i14 = 0;
                            while (arrayList6 != null && i14 < arrayList6.size()) {
                                a87 a87Var4 = (a87) arrayList6.get(i14);
                                if (a87Var4 != null) {
                                    arrayList2 = arrayList6;
                                    if (a87Var4.e1() == a87Var3.e1()) {
                                        a87Var3.Z = a87Var4.Z;
                                        break;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                }
                                i14++;
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            if (a87Var3 != null && a87Var3.k.peer_id.channel_id == 0) {
                                sparseArray.put(a87Var3.e1(), a87Var3);
                                fg7Var.O = Math.min(fg7Var.O, a87Var3.k.date);
                                long j6 = a87Var3.k.random_id;
                                if (j6 != 0) {
                                    gl6Var10.k(j6, a87Var3);
                                }
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                    }
                    if (dacVar.u(j3)) {
                        dacVar.d(j3);
                    }
                    if (z2) {
                        j = 0;
                        fg7Var.J(dialog, null, 0L);
                        if (!r11.a) {
                        }
                        i3 = i + 1;
                        tbaVar = this;
                        j2 = j;
                        l = l2;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList3 = arrayList4;
                        gl6Var7 = gl6Var;
                        gl6Var8 = gl6Var2;
                        sparseIntArray2 = sparseIntArray;
                        gl6Var9 = gl6Var4;
                    }
                } else {
                    if (z || fg7.D3(arrayList5) > fg7.D3(arrayList6)) {
                        gl6Var11.k(j3, dialog);
                        gl6Var13.k(j3, arrayList5);
                        for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                            a87 a87Var5 = (a87) arrayList6.get(i15);
                            if (a87Var5 != null && a87Var5.k.peer_id.channel_id == 0) {
                                sparseArray.remove(a87Var5.e1());
                            }
                        }
                        if (arrayList5 != null) {
                            for (int i16 = 0; i16 < arrayList5.size(); i16++) {
                                a87 a87Var6 = (a87) arrayList5.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList6.size()) {
                                        break;
                                    }
                                    a87 a87Var7 = (a87) arrayList6.get(i17);
                                    if (a87Var7 != null && a87Var7.e1() == a87Var6.e1()) {
                                        a87Var6.Z = a87Var7.Z;
                                        break;
                                    }
                                    i17++;
                                }
                                if (a87Var6 != null && a87Var6.k.peer_id.channel_id == 0) {
                                    sparseArray.put(a87Var6.e1(), a87Var6);
                                    fg7Var.O = Math.min(fg7Var.O, a87Var6.k.date);
                                    long j7 = a87Var6.k.random_id;
                                    if (j7 != 0) {
                                        gl6Var10.k(j7, a87Var6);
                                    }
                                }
                            }
                        }
                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                            long j8 = ((a87) arrayList6.get(i18)).k.random_id;
                            if (j8 != 0) {
                                gl6Var10.l(j8);
                            }
                        }
                        if (dacVar.u(j3)) {
                            dacVar.d(j3);
                        }
                    }
                    gl6Var4 = gl6Var13;
                }
            }
            j = 0;
            i3 = i + 1;
            tbaVar = this;
            j2 = j;
            l = l2;
            longSparseIntArray2 = longSparseIntArray;
            arrayList3 = arrayList4;
            gl6Var7 = gl6Var;
            gl6Var8 = gl6Var2;
            sparseIntArray2 = sparseIntArray;
            gl6Var9 = gl6Var4;
        }
        LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
        ArrayList arrayList7 = arrayList3;
        arrayList7.clear();
        int m = gl6Var11.m();
        int i19 = 0;
        while (i19 < m) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) gl6Var11.n(i19);
            if (fg7Var.u0.h(dialog3.id) >= 0) {
                arrayList = arrayList7;
            } else {
                arrayList = arrayList7;
                arrayList.add(dialog3);
            }
            i19++;
            arrayList7 = arrayList;
        }
        fg7Var.h5(null);
        fg7Var.getNotificationCenter().k(nr7.r, new Object[0]);
        fg7Var.getNotificationsController().J(longSparseIntArray3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0474 A[Catch: all -> 0x047a, TRY_LEAVE, TryCatch #4 {all -> 0x047a, blocks: (B:199:0x046c, B:201:0x0474), top: B:198:0x046c }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0507  */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r2v76 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        File file;
        boolean z;
        boolean E;
        boolean z2;
        ?? r2;
        String str;
        String str2;
        String str3;
        byte b;
        Bitmap bitmap;
        char c;
        char c2 = '\b';
        byte b2 = 3;
        byte b3 = 5;
        byte b4 = 4;
        boolean z3 = true;
        char c3 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                nca ncaVar = (nca) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                ov1 ov1Var = (ov1) this.f;
                String str4 = (String) this.h;
                boolean z4 = this.b;
                if (tLObject == null) {
                    ij.n0(ov1Var, str4, false, z4);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    bv7.b(false, ncaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, null);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    bv7.b(false, ncaVar.currentAccount, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        ij.n0(ov1Var, str4, false, z4);
                        return;
                    }
                    return;
                }
            case 1:
                ((CameraController) this.c).lambda$recordVideo$13(this.d, (CameraController.ICameraView) this.e, (File) this.f, this.b, (Runnable) this.h);
                return;
            case 2:
                wj1 wj1Var = (wj1) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                Activity activity = (Activity) this.h;
                boolean z5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    twoStepVerificationActivity.s0();
                    twoStepVerificationActivity.finishFragment();
                    if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                        y01.u(wj1Var.getContext(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject2).url);
                        if (z5) {
                            wj1Var.I(true);
                        }
                    }
                    wj1Var.K();
                    return;
                }
                if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                    if ("SRP_ID_INVALID".equals(tL_error.text)) {
                        ConnectionsManager.getInstance(wj1Var.o0).sendRequest(new TL_account.getPassword(), new jj1((Object) wj1Var, (Object) twoStepVerificationActivity, z5, (byte) 0), 8);
                        return;
                    }
                    twoStepVerificationActivity.s0();
                    twoStepVerificationActivity.finishFragment();
                    p31.e0(tL_error);
                    return;
                }
                twoStepVerificationActivity.s0();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = ve6.M0(2131751254, null);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                TextView textView = new TextView(activity);
                int i3 = ctb.j5;
                aub.X(textView, i3, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity((ve6.a0 ? 5 : 3) | 48);
                textView.setText(gl.T2(ve6.M0(2131742414, null)));
                linearLayout.addView(textView, uxe.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(0);
                linearLayout.addView(linearLayout2, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.list_circle);
                imageView.setPadding(ve6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), ve6.a0 ? 0 : gl.M(11.0f), 0);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                aub.s(imageView, i3, null, mode);
                TextView textView2 = new TextView(activity);
                aub.X(textView2, i3, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((ve6.a0 ? 5 : 3) | 48);
                textView2.setText(gl.T2(ve6.M0(2131751257, null)));
                if (ve6.a0) {
                    linearLayout2.addView(textView2, uxe.o(-1, -2));
                    linearLayout2.addView(imageView, uxe.r(-2, -2, 5));
                } else {
                    linearLayout2.addView(imageView, uxe.o(-2, -2));
                    linearLayout2.addView(textView2, uxe.o(-1, -2));
                }
                LinearLayout l = of4.l(activity, 0);
                linearLayout.addView(l, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                ImageView imageView2 = new ImageView(activity);
                imageView2.setImageResource(R.drawable.list_circle);
                imageView2.setPadding(ve6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), ve6.a0 ? 0 : gl.M(11.0f), 0);
                aub.s(imageView2, i3, null, mode);
                TextView textView3 = new TextView(activity);
                aub.X(textView3, i3, null);
                textView3.setTextSize(1, 16.0f);
                textView3.setGravity((ve6.a0 ? 5 : 3) | 48);
                textView3.setText(gl.T2(ve6.M0(2131751256, null)));
                if (ve6.a0) {
                    l.addView(textView3, uxe.o(-1, -2));
                    i = 5;
                    l.addView(imageView2, uxe.r(-2, -2, 5));
                } else {
                    i = 5;
                    l.addView(imageView2, uxe.o(-2, -2));
                    l.addView(textView3, uxe.o(-1, -2));
                }
                if ("PASSWORD_MISSING".equals(tL_error.text)) {
                    alertDialog$Builder.j(ve6.M0(2131751248, null), new aj1(wj1Var));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                } else {
                    TextView textView4 = new TextView(activity);
                    aub.X(textView4, i3, null);
                    textView4.setTextSize(1, 16.0f);
                    mm9.p(textView4, (ve6.a0 ? i : 3) | 48, null, 2131751255);
                    linearLayout.addView(textView4, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                    alertDialog$Builder.g(ve6.M0(2131747550, null), null);
                }
                twoStepVerificationActivity.showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ((ov1) this.f).X8((yc2) this.c, this.b, (String) this.h, (TLRPC.User[]) this.d, (CharacterStyle) this.e);
                return;
            case 4:
                ov1 ov1Var2 = (ov1) this.f;
                hd hdVar = (hd) this.c;
                boolean[] zArr = (boolean[]) this.d;
                boolean z6 = this.b;
                a87 a87Var = (a87) this.e;
                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) this.h;
                try {
                    hdVar.dismiss();
                } catch (Throwable unused) {
                }
                if (zArr[0]) {
                    return;
                }
                if (z6) {
                    ov1Var2.createArticleViewer(false).L(a87Var, tL_webPage, null, null);
                    return;
                }
                try {
                    gl.s2(a87Var, ov1Var2.getParentActivity(), ov1Var2.Da, false);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    ov1Var2.E4(a87Var);
                    return;
                }
            case 5:
                ta2 ta2Var = (ta2) this.c;
                TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = (TLRPC.TL_channels_toggleUsername) this.e;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.f;
                boolean z7 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                va2 va2Var = ta2Var.a;
                wa2 wa2Var = va2Var.i3;
                wa2Var.Q.remove(tL_channels_toggleUsername.username);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    va2Var.F1(tL_username, !z7, false);
                } else if (tL_error2 == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error2.text)) {
                    va2Var.F1(tL_username, z7, true);
                    wa2Var.a0();
                } else {
                    gl.d3(new kd7((Object) ta2Var, (Object) tL_username, z7, (byte) 13));
                }
                wa2Var.getMessagesController().H5(wa2Var.Y, tL_username.username, tL_username.active);
                return;
            case 6:
                pw2 pw2Var = (pw2) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                if (z8) {
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        TLRPC.User X1 = pw2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i4)).user_id));
                        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
                            String str5 = X1.phone;
                            mw2 mw2Var = (mw2) hashMap.get(str5.substring(Math.max(0, str5.length() - 7)));
                            if (mw2Var == null) {
                                String a = mw2.a(X1.first_name, X1.last_name);
                                ArrayList arrayList3 = (ArrayList) hashMap2.get(a);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    hashMap2.put(a, arrayList3);
                                    arrayList2.add(a);
                                }
                                arrayList3.add(X1);
                            } else if (mw2Var.m == null) {
                                mw2Var.m = X1;
                            }
                        }
                    }
                }
                Collator u = pw2.u();
                Iterator it = hashMap2.values().iterator();
                while (it.hasNext()) {
                    Collections.sort((ArrayList) it.next(), new vn0(u, b2));
                }
                Collections.sort(arrayList2, new vn0(u, b4));
                gl.d3(new bw2(pw2Var, arrayList2, hashMap, hashMap2));
                return;
            case 7:
                n23 n23Var = (n23) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                o51 o51Var = (o51) this.e;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (!(tLObject4 instanceof TLRPC.Updates)) {
                    if (!(tLObject4 instanceof TL_phone.groupCall)) {
                        if (tL_error3 != null) {
                            yo8.u(n23Var.E, n23Var.H0, tL_error3, false);
                            return;
                        }
                        return;
                    }
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject4;
                    fg7.s1(n23Var.a).j4(groupcall.users, false);
                    fg7.s1(n23Var.a).c4(groupcall.chats, false);
                    if (LaunchActivity.H1 == null) {
                        n23Var.T1 = false;
                        o51Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall = groupcall.call;
                    tL_inputGroupCall.id = groupCall.id;
                    tL_inputGroupCall.access_hash = groupCall.access_hash;
                    n23Var.dismiss();
                    dqc.g(LaunchActivity.H1, n23Var.a, tL_inputGroupCall, z9, groupcall.call, hashSet);
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject4;
                fg7.s1(n23Var.a).j4(updates.users, false);
                fg7.s1(n23Var.a).c4(updates.chats, false);
                ArrayList y0 = fg7.y0(updates, TL_update.TL_updateGroupCall.class);
                int size2 = y0.size();
                int i5 = 0;
                TLRPC.GroupCall groupCall2 = null;
                while (i5 < size2) {
                    Object obj = y0.get(i5);
                    i5++;
                    groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
                }
                Utilities.d.c(new fw2((Object) n23Var, (Object) updates, (byte) 9));
                if (groupCall2 == null || LaunchActivity.H1 == null) {
                    n23Var.T1 = false;
                    o51Var.setLoading(false);
                    return;
                }
                TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                tL_inputGroupCall2.id = groupCall2.id;
                tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                n23Var.dismiss();
                dqc.g(LaunchActivity.H1, n23Var.a, tL_inputGroupCall2, z9, groupCall2, hashSet);
                return;
            case 8:
                ((x34) this.c).J((zq4) this.e, (TLObject) this.d, (TLRPC.StickerSet) this.f, (TLRPC.Document) this.h, this.b, true);
                return;
            case 9:
                fd4 fd4Var = (fd4) this.c;
                File file2 = (File) this.d;
                File file3 = (File) this.e;
                File file4 = (File) this.f;
                File file5 = (File) this.h;
                boolean z10 = this.b;
                if (file2 != null) {
                    file2.delete();
                }
                if (file3 != null) {
                    file3.delete();
                }
                if (file4 != null) {
                    file4.delete();
                }
                if (file5 != null) {
                    if (fd4Var.a1) {
                        try {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file5));
                            vd4.p(gZIPInputStream, fd4Var.K0);
                            gZIPInputStream.close();
                            file5.delete();
                            file = fd4Var.K0;
                            try {
                                fd4Var.a1 = false;
                            } catch (ZipException unused2) {
                                file5 = file;
                                z = false;
                                fd4Var.a1 = z;
                                if (fd4Var.a1) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                Typeface typeface = gl.a;
                                ae4.g(th, !((th instanceof FileNotFoundException) || (th instanceof EOFException)));
                                if (r11.a) {
                                    ae4.d("unable to ungzip temp = " + file5 + " to final = " + fd4Var.L0);
                                }
                                file5 = file;
                                if (fd4Var.a1) {
                                }
                            }
                        } catch (ZipException unused3) {
                            z = false;
                        } catch (Throwable th2) {
                            th = th2;
                            file = file5;
                        }
                        file5 = file;
                    }
                    if (fd4Var.a1) {
                        Utilities.d.c(new vc4(fd4Var, b3));
                        return;
                    }
                    if (fd4Var.p0 instanceof TLRPC.TL_theme) {
                        try {
                            E = gl.E(file5, fd4Var.L0);
                        } catch (Exception e2) {
                            ae4.g(e2, true);
                            z2 = false;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            Utilities.d.c(new ad4(fd4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    } else {
                        try {
                            if (fd4Var.c1 != null) {
                                synchronized (fd4.m1) {
                                    try {
                                        fd4Var.L0 = new File(fd4Var.T0, fd4Var.s);
                                        int i6 = 1;
                                        while (fd4Var.L0.exists()) {
                                            int lastIndexOf = fd4Var.s.lastIndexOf(46);
                                            fd4Var.L0 = new File(fd4Var.T0, lastIndexOf > 0 ? fd4Var.s.substring(0, lastIndexOf) + " (" + i6 + ")" + fd4Var.s.substring(lastIndexOf) : fd4Var.s + " (" + i6 + ")");
                                            i6++;
                                        }
                                    } finally {
                                    }
                                }
                            }
                            E = file5.renameTo(fd4Var.L0);
                        } catch (Exception e3) {
                            ae4.g(e3, true);
                            z2 = false;
                            if (!z2) {
                                try {
                                    z2 = gl.E(file5, fd4Var.L0);
                                    if (z2) {
                                    }
                                } catch (Throwable th3) {
                                    ae4.g(th3, true);
                                }
                            }
                            if (z2) {
                            }
                            Utilities.d.c(new ad4(fd4Var, z10, c3 == true ? 1 : 0));
                            return;
                        }
                    }
                    z2 = E;
                    if (!z2 && fd4Var.m0 == 3) {
                        z2 = gl.E(file5, fd4Var.L0);
                        if (z2) {
                            fd4Var.L0.delete();
                        }
                    }
                    if (z2) {
                        fd4Var.O0 = true;
                        if (fd4Var.c1 != null && fd4Var.L0.exists()) {
                            td4 td4Var = fd4Var.g0;
                            vx vxVar = fd4Var.c1;
                            File file6 = fd4Var.L0;
                            ge4 ge4Var = td4Var.e.d;
                            long j = vxVar.b;
                            int i7 = vxVar.c;
                            byte b5 = vxVar.d;
                            String file7 = file6 != null ? file6.toString() : null;
                            ge4Var.getClass();
                            ge4Var.h(new ee4(ge4Var, j, i7, b5, file7, 0));
                        }
                    } else {
                        if (r11.a) {
                            ae4.d("unable to rename temp = " + file5 + " to final = " + fd4Var.L0 + " retry = " + fd4Var.m0);
                        }
                        int i8 = fd4Var.m0 + 1;
                        fd4Var.m0 = i8;
                        if (i8 < 3) {
                            fd4Var.Y = (byte) 1;
                            Utilities.d.d(new ad4(fd4Var, z10, (byte) 0), 200L);
                            return;
                        } else {
                            fd4Var.L0 = file5;
                            fd4Var.O0 = false;
                        }
                    }
                }
                Utilities.d.c(new ad4(fd4Var, z10, c3 == true ? 1 : 0));
                return;
            case 10:
                j37 j37Var = (j37) this.c;
                Pair pair = (Pair) this.d;
                j37Var.b.i.w(((Integer) pair.first).intValue(), (z27) pair.second, (pd6) this.e, (nw6) this.f, (IOException) this.h, this.b);
                return;
            case 11:
                a();
                return;
            case 12:
                pq7 pq7Var = (pq7) this.c;
                t96 t96Var = (t96) this.d;
                boolean z11 = this.b;
                String str6 = (String) this.h;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                if (pq7Var.a.getParentActivity() != null) {
                    ix5 L = ix5.L(pq7Var.a, t96Var);
                    fz9 e4 = pq7Var.e(L);
                    if (z11 && pq7Var.a().l4.v0.f) {
                        str = null;
                        r2 = 0;
                        L.b(R.drawable.ic_gram, ve6.M0(2131742640, null), new kq7(pq7Var, str6, b4), false);
                    } else {
                        r2 = 0;
                        str = null;
                    }
                    L.b(R.drawable.msg_copy, ve6.M0(2131742795, str), new mq7(pq7Var, e4, str6, r2), r2);
                    if (z11) {
                        L.b(R.drawable.msg_search, ve6.M0(2131742513, str), new kq7(pq7Var, str6, b3), r2);
                        L.k();
                        if (userArr[r2] != null) {
                            L.j(pq7Var.a.getCurrentAccount(), userArr[r2].id, new cp7(pq7Var, userArr, b4));
                        } else {
                            L.p(13, -1, ve6.M0(2131742841, null));
                        }
                    }
                    pq7Var.h(e4, L, t96Var, characterStyle, null);
                    return;
                }
                return;
            case 13:
                wza wzaVar = (wza) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                q75 q75Var = (q75) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) this.h;
                boolean z12 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                long j2 = wzaVar.O1;
                if (wzaVar.getContext() != null) {
                    if (tL_error4 != null && q75Var != null && tL_error4.text.startsWith("TMP_PASSWORD")) {
                        q75Var.a(Boolean.TRUE);
                        return;
                    }
                    if (q75Var != null) {
                        q75Var.a(Boolean.FALSE);
                    }
                    if (tL_error4 != null) {
                        wzaVar.K1(tL_error4, twoStepVerificationActivity2, z12);
                        return;
                    }
                    if (twoStepVerificationActivity2 != null) {
                        twoStepVerificationActivity2.s0();
                        twoStepVerificationActivity2.finishFragment();
                    }
                    if (tLObject5 instanceof TL_stars.starGiftWithdrawalUrl) {
                        y01.w(wzaVar.getContext(), ((TL_stars.starGiftWithdrawalUrl) tLObject5).url, false);
                        return;
                    }
                    if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                        if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                            p31.c0("NULL_ERROR");
                            return;
                        }
                        return;
                    }
                    TL_stars.TL_starGiftUnique v1 = wzaVar.v1();
                    c D = c.D(wzaVar.a);
                    if (v1 != null) {
                        str2 = v1.gift_address;
                        str3 = v1.slug;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    q45 q45Var = D.B;
                    gl.r(q45Var);
                    D.y = str2;
                    D.z = str3;
                    D.A = 0;
                    D.B().d();
                    D.H().h();
                    D.M();
                    int i9 = D.A;
                    long[] jArr = c.U;
                    if (i9 < 7) {
                        D.A = i9 + 1;
                        gl.e3(q45Var, jArr[i9]);
                    }
                    long e5 = bgc.h(wzaVar.a).e();
                    i2b.v(wzaVar.a, false).M(e5);
                    if (j2 != 0 && j2 != e5) {
                        i2b.v(wzaVar.a, false).M(j2);
                    }
                    if (v1 != null && !TextUtils.isEmpty(v1.slug)) {
                        int i10 = wzaVar.a;
                        String str7 = v1.slug;
                        HashMap hashMap3 = px7.a;
                        if (TextUtils.isEmpty(str7)) {
                            b = 0;
                        } else {
                            b = 0;
                            gl.e3(new bp1(i10, b, str7, z3), px7.c[0]);
                        }
                        gl.d3(new pxa(new xj6((byte) 29), v1.getDocument(), ve6.M0(2131750052, null), b));
                    }
                    wzaVar.dismiss();
                    return;
                }
                return;
            default:
                gyc gycVar = (gyc) this.c;
                int[] iArr = (int[]) this.d;
                int[] iArr2 = (int[]) this.e;
                int[] iArr3 = (int[]) this.f;
                int[] iArr4 = (int[]) this.h;
                boolean z13 = this.b;
                bq3 bq3Var = h0d.a;
                int i11 = 0;
                while (true) {
                    int i12 = nr7.J4;
                    if (i11 >= 288) {
                        int i13 = 0;
                        while (i13 < 288) {
                            for (int i14 = i2; i14 < 288; i14++) {
                                iArr4[i14] = iArr3[(i14 * nr7.K4) + i13];
                            }
                            int i15 = i2;
                            while (i15 < 288) {
                                int min = Math.min(i12, i15 + 8);
                                int i16 = 128;
                                for (int max = Math.max(i2, i15 - 8); max <= min; max++) {
                                    int i17 = iArr4[max];
                                    if (i17 < 8) {
                                        int i18 = max - i15;
                                        int i19 = (i18 * i18) + (i17 * i17);
                                        if (i19 < i16) {
                                            i16 = i19;
                                        }
                                    }
                                }
                                iArr3[(i15 * nr7.K4) + i13] = h0d.b[i16];
                                i15++;
                                i12 = nr7.J4;
                                i2 = 0;
                            }
                            i13++;
                            i12 = nr7.J4;
                            i2 = 0;
                        }
                        int i20 = 0;
                        while (i20 < 82944) {
                            int i21 = iArr[i20];
                            int i22 = i21 >>> 24;
                            int max2 = Math.max(iArr3[i20], i22);
                            if (i22 != 255) {
                                if (i22 == 0) {
                                    i21 = 16777215 | (max2 << 24);
                                } else {
                                    int i23 = ((255 - i22) * max2) / nr7.d4;
                                    int i24 = i22 + i23;
                                    int i25 = ((i21 >> 16) & nr7.d4) * i22;
                                    int i26 = i23 * nr7.d4;
                                    c = c2;
                                    i21 = ((((i21 & nr7.d4) * i22) + i26) / i24) | (i24 << 24) | (((i25 + i26) / i24) << 16) | ((((((i21 >> 8) & nr7.d4) * i22) + i26) / i24) << 8);
                                    iArr2[i20] = i21;
                                    i20++;
                                    c2 = c;
                                }
                            }
                            c = c2;
                            iArr2[i20] = i21;
                            i20++;
                            c2 = c;
                        }
                        if (z13) {
                            int i27 = 0;
                            for (int i28 = 0; i28 < 82944; i28 += 7) {
                                if ((iArr2[i28] >>> 24) > 0) {
                                    i27++;
                                }
                            }
                            if (i27 > 592) {
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, nr7.K4, nr7.K4, Bitmap.Config.ARGB_8888);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 128, 128, true);
                                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                                bitmap = Bitmap.createBitmap(nr7.F2, nr7.F2, Bitmap.Config.ALPHA_8);
                                Paint paint = new Paint(1);
                                paint.setMaskFilter(new BlurMaskFilter(5.0f, BlurMaskFilter.Blur.NORMAL));
                                new Canvas(bitmap).drawBitmap(extractAlpha, 24.0f, 24.0f, paint);
                                createBitmap.recycle();
                                createScaledBitmap.recycle();
                                extractAlpha.recycle();
                                gl.d3(new pxc(gycVar, iArr2, bitmap, (byte) 2));
                                return;
                            }
                        }
                        bitmap = null;
                        gl.d3(new pxc(gycVar, iArr2, bitmap, (byte) 2));
                        return;
                    }
                    int i29 = i11 * nr7.K4;
                    int i30 = 8;
                    for (int i31 = 0; i31 < 288; i31++) {
                        int i32 = i29 + i31;
                        i30 = (iArr[i32] >>> 24) >= 128 ? 0 : Math.min(i30 + 1, 8);
                        iArr3[i32] = i30;
                    }
                    int i33 = 8;
                    while (i12 >= 0) {
                        int i34 = i29 + i12;
                        i33 = iArr3[i34] == 0 ? 0 : Math.min(i33 + 1, 8);
                        if (i33 < iArr3[i34]) {
                            iArr3[i34] = i33;
                        }
                        i12--;
                    }
                    i11++;
                }
        }
    }

    public /* synthetic */ tba(ov1 ov1Var, yc2 yc2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 3;
        this.f = ov1Var;
        this.c = yc2Var;
        this.b = z;
        this.h = str;
        this.d = userArr;
        this.e = characterStyle;
    }

    public /* synthetic */ tba(ta2 ta2Var, TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername, TLObject tLObject, TLRPC.TL_username tL_username, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = ta2Var;
        this.e = tL_channels_toggleUsername;
        this.d = tLObject;
        this.f = tL_username;
        this.b = z;
        this.h = tL_error;
    }

    public /* synthetic */ tba(pw2 pw2Var, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 6;
        this.c = pw2Var;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    public /* synthetic */ tba(n23 n23Var, TLObject tLObject, o51 o51Var, boolean z, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.c = n23Var;
        this.d = tLObject;
        this.e = o51Var;
        this.b = z;
        this.f = hashSet;
        this.h = tL_error;
    }

    public /* synthetic */ tba(ov1 ov1Var, hd hdVar, boolean[] zArr, boolean z, a87 a87Var, TLRPC.TL_webPage tL_webPage) {
        this.a = (byte) 4;
        this.f = ov1Var;
        this.c = hdVar;
        this.d = zArr;
        this.b = z;
        this.e = a87Var;
        this.h = tL_webPage;
    }

    public /* synthetic */ tba(pq7 pq7Var, t96 t96Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        this.a = (byte) 12;
        this.c = pq7Var;
        this.d = t96Var;
        this.b = z;
        this.h = str;
        this.e = userArr;
        this.f = characterStyle;
    }

    public /* synthetic */ tba(KeyEvent.Callback callback, TLRPC.TL_error tL_error, Object obj, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.e = tL_error;
        this.f = obj;
        this.h = obj2;
        this.b = z;
        this.d = tLObject;
    }

    public /* synthetic */ tba(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = serializable;
        this.b = z;
    }

    public /* synthetic */ tba(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }
}
