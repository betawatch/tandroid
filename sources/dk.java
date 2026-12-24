// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.LongFunction;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.tlgen.TLMethod_account_saveSecureValue;
import org.telegram.tlgen.TLMethod_channels_createChannel;
import org.telegram.tlgen.TLMethod_channels_editAdmin;
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.tlgen.TLMethod_channels_joinChannel;
import org.telegram.tlgen.TLMethod_ephemeral_deleteMessage;
import org.telegram.tlgen.TLMethod_ephemeral_deleteWelcomeMessage;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
import org.telegram.tlgen.TLMethod_messages_addChatUser;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImport;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImportPeer;
import org.telegram.tlgen.TLMethod_messages_createChat;
import org.telegram.tlgen.TLMethod_messages_editChatAdmin;
import org.telegram.tlgen.TLMethod_messages_editChatDefaultBannedRights;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.tlgen.TLMethod_messages_getFutureChatCreatorAfterLeave;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;
import org.telegram.tlgen.TLMethod_messages_migrateChat;
import org.telegram.tlgen.TLMethod_messages_sendInlineBotResult;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
import org.telegram.tlgen.TLMethod_messages_sendScheduledMessages;
import org.telegram.tlgen.TLMethod_messages_startBot;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class dk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static de A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder W2 = bm.W2(wi6.M0(2131746897, null));
        de deVar = alertDialog$Builder.a;
        deVar.U = W2;
        int i = p0c.F5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, p0c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(wi6.M0(2131746893, null), new jf(activity, (byte) 0));
        alertDialog$Builder.g(wi6.M0(2131751728, null), null);
        return deVar;
    }

    public static de B(Activity activity, boolean z, TLRPC.User user, xm7 xm7Var, k0c k0cVar) {
        int[] iArr = new int[1];
        String[] strArr = {wi6.M0(2131745201, null), wi6.M0(2131745200, null), wi6.M0(2131745199, null), wi6.M0(2131745198, null)};
        LinearLayout k = xu2.k(activity, 1);
        k.setPadding(0, 0, 0, bm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(wi6.M0(2131748513, null));
        } else if (user != null) {
            textView.setText(wi6.a0(null, null, 2131748510, moc.k(user, true)));
        } else {
            textView.setText(wi6.M0(2131748511, null));
        }
        r1c.X(textView, p0c.d5, k0cVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((wi6.a0 ? 5 : 3) | 48);
        k.addView(textView, n6f.t(-2, -2, (wi6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            kd9 kd9Var = new kd9(activity, k0cVar);
            kd9Var.d = (byte) 42;
            kd9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            kd9Var.setTag(Integer.valueOf(i));
            a(kd9Var, p0c.a7, p0c.y5, k0cVar);
            kd9Var.b(strArr[i], iArr[0] == i);
            k.addView(kd9Var);
            kd9Var.setOnClickListener(new hg(iArr, k));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = wi6.M0(2131748512, null);
        } else {
            int i2 = p0c.F5;
            int f = k0cVar != null ? k0cVar.f(i2) : p0c.v0(null, i2, false);
            deVar.c0 = new xpa(activity, 0);
            deVar.d0 = f;
            deVar.e0 = -1;
            if (k0cVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(wi6.M0(2131745043, null), new o(iArr, xm7Var, (byte) 7));
        alertDialog$Builder.h(wi6.M0(2131752564, null), null);
        return deVar;
    }

    public static ry0 C(final long j, final long j2, final k0c k0cVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        ry0 j3 = vu8.j(eVar.getParentActivity(), false, 1, k0cVar);
        j3.O = wi6.M0(2131747517, null);
        j3.P = true;
        CharSequence[] charSequenceArr = {wi6.a0("MuteFor", null, 2131747974, wi6.G(1, "Hours", new Object[0])), wi6.a0("MuteFor", null, 2131747974, wi6.G(8, "Hours", new Object[0])), wi6.a0("MuteFor", null, 2131747974, wi6.G(2, "Days", new Object[0])), wi6.M0(2131747975, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: nh
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                int i2;
                if (i == 0) {
                    i2 = 0;
                } else {
                    int i3 = 1;
                    if (i != 1) {
                        i3 = 2;
                        if (i != 2) {
                            i3 = 3;
                        }
                    }
                    i2 = i3;
                }
                vy7.n(znc.t0).T(j, i2, j2);
                e eVar2 = eVar;
                if (j41.a(eVar2)) {
                    j41.z(eVar2, i2, 0, k0cVar).j();
                }
            }
        };
        j3.L = charSequenceArr;
        j3.K = onClickListener;
        return j3;
    }

    public static void D(Context context, k0c k0cVar, bk bkVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = p0c.d5;
        if (k0cVar != null) {
            v0 = k0cVar.f(i);
            v02 = k0cVar.f(p0c.b5);
            k0cVar.f(p0c.sj);
            k0cVar.f(p0c.wj);
            k0cVar.f(p0c.y8);
            k0cVar.f(p0c.A8);
            k0cVar.f(p0c.c6);
            v03 = k0cVar.f(p0c.Bi);
            v04 = k0cVar.f(p0c.xi);
            v05 = k0cVar.f(p0c.zi);
        } else {
            v0 = p0c.v0(null, i, false);
            v02 = p0c.v0(null, p0c.b5, false);
            p0c.v0(null, p0c.sj, false);
            p0c.v0(null, p0c.wj, false);
            p0c.v0(null, p0c.y8, false);
            p0c.v0(null, p0c.A8, false);
            p0c.v0(null, p0c.c6, false);
            v03 = p0c.v0(null, p0c.Bi, false);
            v04 = p0c.v0(null, p0c.xi, false);
            v05 = p0c.v0(null, p0c.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        mnd mndVar = new mnd(context, k0cVar);
        Object obj = mndVar.b;
        ((ry0) obj).u0 = false;
        int[] iArr = {30, 60, xw7.E1, xw7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        qj qjVar = new qj(context, k0cVar, iArr);
        qjVar.setMinValue(0);
        qjVar.setMaxValue(20);
        qjVar.setTextColor(v0);
        qjVar.setValue(0);
        byte b = 1;
        qjVar.setFormatter(new jh(iArr, b));
        lj ljVar = new lj(context, qjVar, b);
        ljVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ljVar.addView(frameLayout, n6f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131747972, null));
        textView.setTextColor(v0);
        xu2.r(textView, 1, 20.0f);
        frameLayout.addView(textView, n6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ljVar.addView(linearLayout, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(qjVar, n6f.l(1.0f, 0, xw7.s4));
        qjVar.setOnValueChangedListener(new vg((byte) 18));
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        int M = bm.M(8.0f);
        acVar.setBackgroundDrawable(p0c.h0(M, M, M, M, i2, i3, i3));
        acVar.setText(wi6.M0(2131753852, null));
        ljVar.addView(acVar, n6f.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new wg((Object) iArr, (Object) qjVar, (Object) bkVar, (Object) mndVar, (byte) 2));
        ry0 ry0Var = (ry0) obj;
        ry0Var.N = ljVar;
        ry0Var.show();
        ry0Var.p0(v02);
        ry0Var.G(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        HashMap hashMap = new HashMap();
        int i = p0c.F5;
        hashMap.put("info1", Integer.valueOf(p0c.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(p0c.v0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, p0c.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        deVar.X = true;
        alertDialog$Builder.j(wi6.M0(2131751997, null), null);
        deVar.U = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static de F(Activity activity, long j, final long j2, int i, final Runnable runnable, k0c k0cVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = pk7.u1(znc.t0).Z3;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{wi6.M0(2131747473, null), wi6.M0(2131747475, null), wi6.M0(2131747474, null), wi6.M0(2131747476, null), wi6.M0(2131747472, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = wi6.M0(2131747475, null);
                charSequenceArr2[1] = wi6.M0(2131747474, null);
                charSequenceArr2[c] = wi6.M0(2131747476, null);
                charSequenceArr2[3] = wi6.M0(2131747472, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = wi6.M0(2131747475, null);
            charSequenceArr22[1] = wi6.M0(2131747474, null);
            charSequenceArr22[c] = wi6.M0(2131747476, null);
            charSequenceArr22[3] = wi6.M0(2131747472, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout k = xu2.k(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, k0cVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            kd9 kd9Var = new kd9(activity, k0cVar);
            kd9Var.setPadding(bm.M(4.0f), i7, bm.M(4.0f), i7);
            kd9Var.setTag(Integer.valueOf(i8));
            a(kd9Var, p0c.a7, p0c.y5, k0cVar);
            kd9Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            k.addView(kd9Var);
            kd9Var.setOnClickListener(new View.OnClickListener() { // from class: sg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = pk7.u1(znc.t0).Z3.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i10 = iArr2[0];
                        if (i10 == 0) {
                            i9 = 3;
                        } else if (i10 == 1) {
                            i9 = 4;
                        } else if (i10 == 2) {
                            i9 = 5;
                        } else if (i10 != 3) {
                            i9 = 1;
                        }
                        edit.putInt("priority_" + j4, i9);
                        vy7.n(znc.t0).f(j4, j2);
                    } else {
                        int i11 = iArr2[0];
                        int i12 = i11 == 0 ? 4 : i11 == 1 ? 5 : i11 == 2 ? 0 : 1;
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        vy7.n(znc.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = wi6.M0(2131747499, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(wi6.M0(2131752564, null), null);
        return deVar;
    }

    public static void G(int i, long j, n83 n83Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            hh hhVar = new hh(i, j, n83Var, context, photo);
            ry0 ry0Var = new ry0(1, (k0c) n83Var, context, true);
            ry0Var.F();
            ry0Var.O = wi6.M0(2131745802, null);
            ry0Var.P = true;
            CharSequence[] charSequenceArr = {wi6.M0(2131745811, null), wi6.M0(2131745817, null), wi6.M0(2131745810, null), wi6.M0(2131745819, null), wi6.M0(2131745816, null), wi6.M0(2131745814, null), wi6.M0(2131745813, null), wi6.M0(2131745815, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            ih ihVar = new ih(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, n83Var, hhVar, (byte) 0);
            ry0Var.L = charSequenceArr;
            ry0Var.M = iArr;
            ry0Var.K = ihVar;
            ry0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ui] */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r2v20, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, android.widget.TextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v7, types: [android.view.View] */
    public static mnd H(final Context context, final long j, long j2, int i, boolean z, final bk bkVar, Runnable runnable, ak akVar, k0c k0cVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        ?? r8;
        ViewGroup viewGroup2;
        boolean[] zArr;
        t7 t7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        og7 og7Var;
        int[] iArr2;
        final xi xiVar;
        t7 t7Var2;
        int i2;
        fd9 fd9Var;
        int i3;
        String[] strArr2;
        cd9 cd9Var;
        og7 og7Var2;
        ?? r4;
        int i4;
        final ry0 ry0Var;
        TLRPC.User Z1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = znc.h(znc.t0).e();
        final mnd mndVar = new mnd(context, k0cVar);
        Object obj2 = mndVar.b;
        ((ry0) obj2).u0 = false;
        final uz7 uz7Var = new uz7(context, k0cVar);
        int i5 = akVar.a;
        int i6 = akVar.c;
        int i7 = akVar.b;
        uz7Var.setTextColor(i5);
        uz7Var.setTextOffset(bm.M(10.0f));
        uz7Var.setItemCount(5);
        final xi xiVar2 = new xi(context, k0cVar);
        xiVar2.setWrapSelectorWheel(true);
        xiVar2.setAllItemsCount(24);
        xiVar2.setItemCount(5);
        xiVar2.setTextColor(i5);
        xiVar2.setTextOffset(-bm.M(10.0f));
        final yi yiVar = new yi(context, k0cVar);
        yiVar.setWrapSelectorWheel(true);
        yiVar.setAllItemsCount(60);
        yiVar.setItemCount(5);
        yiVar.setTextColor(i5);
        yiVar.setTextOffset(-bm.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        ?? uiVar = new ui(context, uz7Var, xiVar2, yiVar, (byte) 1);
        uiVar.setClipToPadding(false);
        uiVar.setClipChildren(false);
        uiVar.setOrientation(1);
        frameLayout2.addView(uiVar, n6f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        uiVar.addView(frameLayout4, n6f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(wi6.M0(2131745098, null));
        } else {
            r22 = 0;
            textView.setText(wi6.M0(2131745449, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        frameLayout4.addView(textView, n6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!qi3.D(j) || j == e || (Z1 = pk7.u1(znc.t0).Z1(Long.valueOf(j))) == null || Z1.bot || (userStatus = Z1.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            r8 = uiVar;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = moc.k(Z1, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            viewGroup = frameLayout2;
            obj = obj2;
            frameLayout = frameLayout3;
            r8 = uiVar;
            c = 2;
            zArr = zArr2;
            j3 = e;
            viewGroup2 = frameLayout4;
            t7Var = new t7(context, null, 0, akVar.a, false, k0cVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(R.drawable.ic_ab_other);
            t7Var.setBackground(p0c.d0(i6, 1, -1));
            viewGroup2.addView(t7Var, n6f.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, wi6.a0(null, null, 2131745440, str));
            t7Var.setContentDescription(wi6.M0(2131754834, null));
        }
        byte b = 13;
        if (t7Var != null) {
            t7Var.setOnClickListener(new t(t7Var, akVar, b));
            t7Var.setDelegate(new cf((Object) bkVar, (Object) zArr, (Object) mndVar, (byte) 0));
        }
        fd9 fd9Var2 = new fd9(context2);
        cd9 cd9Var2 = new cd9(R.raw.notify_toggle, bm.M(24.0f), bm.M(24.0f), true, null);
        cd9Var2.F(true);
        cd9Var2.h = true;
        cd9Var2.start();
        cd9Var2.I(40);
        cd9Var2.L(40);
        fd9Var2.setScaleType(ImageView.ScaleType.CENTER);
        fd9Var2.setAnimation(cd9Var2);
        fd9Var2.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        fd9Var2.setBackground(p0c.d0(i6, 1, -1));
        viewGroup2.addView(fd9Var2, n6f.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        r8.addView(linearLayout, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(uz7Var, n6f.l(0.5f, 0, xw7.s4));
        uz7Var.setMinValue(0);
        uz7Var.setMaxValue(365);
        uz7Var.setWrapSelectorWheel(false);
        uz7Var.setFormatter(new e((byte) 18));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        sz7 sz7Var = new sz7() { // from class: sf
            @Override // sz7
            public final void e(uz7 uz7Var2, int i8) {
                dk.g(ac.this, null, 0L, 0L, j4 == j ? 1 : 0, uz7Var, xiVar2, yiVar);
            }
        };
        uz7Var.setOnValueChangedListener(sz7Var);
        xiVar2.setMinValue(0);
        xiVar2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(xiVar2, n6f.l(0.2f, 0, xw7.s4));
        xiVar2.setFormatter(new e((byte) 20));
        xiVar2.setOnValueChangedListener(sz7Var);
        yiVar.setMinValue(0);
        yiVar.setMaxValue(59);
        yiVar.setValue(0);
        yiVar.setFormatter(new e((byte) 21));
        linearLayout.addView(yiVar, n6f.l(0.3f, 0, xw7.s4));
        yiVar.setOnValueChangedListener(sz7Var);
        if (j2 <= 0 || j2 == 2147483646) {
            calendar = calendar2;
        } else {
            long j5 = 1000 * j2;
            calendar = calendar2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                yiVar.setValue(calendar.get(12));
                xiVar2.setValue(calendar.get(11));
                uz7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, uz7Var, xiVar2, yiVar);
        if (ConnectionsManager.getInstance(znc.t0).isTestBackend()) {
            iArr = new int[10];
            iArr[0] = 0;
            iArr[1] = 60;
            iArr[c2] = 300;
            iArr[3] = 86400;
            iArr[4] = 604800;
            iArr[5] = 1209600;
            iArr[6] = 2592000;
            iArr[7] = 7862400;
            iArr[8] = 15724800;
            iArr[9] = 31536000;
            strArr = new String[10];
            strArr[0] = wi6.M0(2131748169, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = wi6.M0(2131748171, null);
            strArr[4] = wi6.M0(2131748168, null);
            strArr[5] = wi6.M0(2131748172, null);
            strArr[6] = wi6.M0(2131748170, null);
            strArr[7] = wi6.M0(2131748174, null);
            strArr[8] = wi6.M0(2131748173, null);
            strArr[9] = wi6.M0(2131748167, null);
            og7Var = null;
        } else {
            iArr = new int[8];
            iArr[0] = 0;
            iArr[1] = 86400;
            iArr[c2] = 604800;
            iArr[3] = 1209600;
            iArr[4] = 2592000;
            iArr[5] = 7862400;
            iArr[6] = 15724800;
            iArr[7] = 31536000;
            strArr = new String[8];
            og7Var = null;
            strArr[0] = wi6.M0(2131748169, null);
            strArr[1] = wi6.M0(2131748171, null);
            strArr[c2] = wi6.M0(2131748168, null);
            strArr[3] = wi6.M0(2131748172, null);
            strArr[4] = wi6.M0(2131748170, null);
            strArr[5] = wi6.M0(2131748174, null);
            strArr[6] = wi6.M0(2131748173, null);
            strArr[7] = wi6.M0(2131748167, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            xiVar = xiVar2;
            t7Var2 = t7Var3;
            i2 = i7;
            fd9Var = fd9Var2;
            i3 = 0;
            strArr2 = strArr3;
            cd9Var = cd9Var2;
            og7Var2 = og7Var;
            r4 = og7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = p0c.s(i2, p0c.p1(0.075f, i5));
            int[] iArr4 = iArr;
            int p1 = p0c.p1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            int M = bm.M(14.0f);
            int s2 = p0c.s(s, p1);
            textView2.setBackground(p0c.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            xiVar = xiVar2;
            i3 = 0;
            t7Var2 = t7Var3;
            fd9Var = fd9Var2;
            cd9Var = cd9Var2;
            og7Var2 = new og7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            og7Var2.run();
            frameLayout5.addView(textView2, n6f.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            r8.addView(frameLayout5, n6f.o(-1, -2));
            og7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(bm.M(34.0f), i3, bm.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(akVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        int i8 = akVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(g0c.e(i8, fArr));
        r8.addView(acVar, n6f.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: ng
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr4[0] = false;
                int i10 = j4 == j ? 1 : 0;
                uz7 uz7Var2 = uz7Var;
                xi xiVar3 = xiVar;
                yi yiVar2 = yiVar;
                boolean g = dk.g(null, null, 0L, 0L, i10, uz7Var2, xiVar3, yiVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, uz7Var2.getValue());
                calendar4.set(11, xiVar3.getValue());
                calendar4.set(12, yiVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                bkVar.F((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr3[0]);
                ((ry0) mndVar.b).w0.run();
            }
        });
        ry0 ry0Var2 = (ry0) obj3;
        ry0Var2.N = viewGroup;
        ry0Var2.show();
        ry0Var2.setOnDismissListener(new qg(runnable, zArr4));
        ry0Var2.p0(i9);
        ry0Var2.G(i9);
        if (og7Var != null) {
            i4 = 1;
            ry0Var = ry0Var2;
            og7Var.setOnClickListener(new sh(frameLayout, k0cVar, ry0Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, og7Var2));
        } else {
            i4 = 1;
            ry0Var = ry0Var2;
        }
        final in5[] in5VarArr = new in5[i4];
        final t7 t7Var4 = t7Var2;
        final cd9 cd9Var3 = cd9Var;
        fd9Var.setOnClickListener(new View.OnClickListener() { // from class: re
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr5 = zArr3;
                byte b2 = 0;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                cd9 cd9Var4 = cd9Var3;
                int i10 = cd9Var4.b0;
                if (z3) {
                    if (i10 < 40) {
                        cd9Var4.I(40);
                    }
                    cd9Var4.L(80);
                    cd9Var4.start();
                } else {
                    if (i10 >= 40) {
                        cd9Var4.I(0);
                    }
                    cd9Var4.L(40);
                    cd9Var4.start();
                }
                in5[] in5VarArr2 = in5VarArr;
                in5 in5Var = in5VarArr2[0];
                if (in5Var != null) {
                    in5Var.f(true);
                    in5VarArr2[0] = null;
                }
                pk7 u1 = pk7.u1(znc.t0);
                long j6 = j;
                TLRPC.User Z12 = u1.Z1(Long.valueOf(j6));
                TLRPC.Chat M02 = pk7.u1(znc.t0).M0(Long.valueOf(-j6));
                in5 in5Var2 = new in5(context, 3);
                in5VarArr2[0] = in5Var2;
                in5Var2.s();
                in5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                in5Var2.r(20.0f);
                in5Var2.t(bm.M(12.0f), bm.M(4.0f), p0c.p1(0.25f, -16777216));
                if (bf2.V(M02)) {
                    M0 = wi6.M0(zArr5[0] ? 2131745444 : 2131745448, null);
                } else if (M02 != null || Z12 == null) {
                    M0 = wi6.M0(zArr5[0] ? 2131745442 : 2131745446, null);
                } else if (j6 == j4) {
                    M0 = wi6.M0(zArr5[0] ? 2131745441 : 2131745445, null);
                } else {
                    M0 = wi6.a0(null, null, zArr5[0] ? 2131745443 : 2131745447, moc.l(Z12));
                }
                in5Var2.u(M0);
                in5Var2.d = 5000L;
                in5Var2.o(1.0f, -((t7Var4 != null ? 42 : -8) + 20));
                in5Var2.r0 = new oh(in5Var2, b2);
                ry0 ry0Var3 = ry0Var;
                ry0Var3.b.setClipToPadding(false);
                ry0Var3.b.setClipChildren(false);
                ry0Var3.b.addView(in5Var2, n6f.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                in5Var2.x();
            }
        });
        return mndVar;
    }

    public static mnd I(Context context, long j, bk bkVar, k0c k0cVar) {
        return H(context, j, -1L, 0, false, bkVar, null, new ak(k0cVar), k0cVar);
    }

    public static void J(Context context, long j, bk bkVar) {
        H(context, j, -1L, 0, false, bkVar, null, new ak(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, k0c k0cVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        if (str == null) {
            str = wi6.M0(R.string.AppName, null);
        }
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.j(str3, new oe(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static de M(Context context, k0c k0cVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = charSequence;
        alertDialog$Builder.j(str2, new oe(runnable, (byte) 4));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        return deVar;
    }

    public static o8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view == null) {
            return null;
        }
        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        o8Var.e = true;
        o8Var.c = (short) 220;
        o8Var.setOutsideTouchable(true);
        o8Var.setClippingEnabled(true);
        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
        o8Var.setFocusable(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
        o8Var.setInputMethodMode(2);
        o8Var.getContentView().setFocusableInTouchMode(true);
        float f3 = 0.0f;
        View view2 = view;
        float f4 = 0.0f;
        while (view2 != view.getRootView()) {
            f3 += view2.getX();
            f4 += view2.getY();
            view2 = (View) view2.getParent();
            if (view2 == null) {
                break;
            }
        }
        o8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
        o8Var.b();
        return o8Var;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, k0c k0cVar, cn7 cn7Var) {
        Activity X = bm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        de[] deVarArr = new de[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        ck ckVar = new ck(context);
        ckVar.setTextSize(1, 16.0f);
        int i2 = p0c.d5;
        r1c.X(ckVar, i2, k0cVar);
        r1c.D(ckVar, p0c.Gi, k0cVar);
        ckVar.setHint(str3);
        ckVar.setFocusable(true);
        ckVar.setInputType(147457);
        ckVar.setImeOptions(6);
        ckVar.setMaxLines(10);
        ckVar.setPadding(bm.M(16.0f), bm.M(11.0f), bm.M(16.0f), bm.M(11.0f));
        ckVar.setCursorWidth(1.5f);
        ckVar.B(p0c.k6, k0cVar);
        if (str4 != null) {
            ckVar.setText(str4);
        }
        ckVar.setOnEditorActionListener(new vf(ckVar, i, cn7Var, deVarArr, currentFocus, (byte) 0));
        ckVar.addTextChangedListener(new aj(i, ckVar));
        ShapeDrawable Z = p0c.Z(bm.M(22.0f), p0c.p1(0.06f, p0c.u0(i2, k0cVar)));
        n1c K = r1c.K(0.06f, i2);
        ckVar.setBackground(Z);
        r1c.j(ckVar, Z, K, null, k0cVar);
        LinearLayout i3 = nu9.i(context, 1);
        i3.addView(ckVar, n6f.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(i3);
        deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new wf(ckVar, i, cn7Var, b));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new e((byte) 19));
        deVarArr[0] = deVar;
        if (eVar != null) {
            bm.Y2(X, eVar.getClassGuid());
        }
        de deVar2 = deVarArr[0];
        deVar2.k0 = false;
        deVar2.setOnDismissListener(new xf(ckVar, eVar, X, b));
        deVarArr[0].setOnShowListener(new yf(ckVar, b));
        deVarArr[0].show();
        ckVar.setSelection(ckVar.getText().length());
    }

    public static void P(Context context, e eVar, k0c k0cVar, cn7 cn7Var) {
        O(context, eVar, wi6.M0(2131744280, null), wi6.M0(2131744287, null), wi6.M0(2131744261, null), null, 12, wi6.M0(2131751709, null), k0cVar, cn7Var);
    }

    public static mnd Q(Context context, long j, final bk bkVar, k0c k0cVar, int i) {
        int i2;
        int i3;
        int v0 = p0c.v0(null, p0c.d5, false);
        int v02 = p0c.v0(null, p0c.b5, false);
        p0c.v0(null, p0c.sj, false);
        p0c.v0(null, p0c.wj, false);
        p0c.v0(null, p0c.y8, false);
        p0c.v0(null, p0c.A8, false);
        int i4 = p0c.c6;
        p0c.v0(null, i4, false);
        int v03 = p0c.v0(null, p0c.Bi, false);
        int v04 = p0c.v0(null, p0c.xi, false);
        p0c.v0(null, p0c.zi, false);
        if (context == null) {
            return null;
        }
        final mnd mndVar = new mnd(context, k0cVar);
        Object obj = mndVar.b;
        ((ry0) obj).u0 = false;
        final uz7 uz7Var = new uz7(context, k0cVar);
        uz7Var.setTextColor(v0);
        uz7Var.setTextOffset(bm.M(10.0f));
        uz7Var.setItemCount(5);
        final vj vjVar = new vj(context, k0cVar);
        vjVar.setWrapSelectorWheel(true);
        vjVar.setAllItemsCount(24);
        vjVar.setItemCount(5);
        vjVar.setTextColor(v0);
        vjVar.setTextOffset(-bm.M(10.0f));
        final wj wjVar = new wj(context, k0cVar);
        wjVar.setWrapSelectorWheel(true);
        wjVar.setAllItemsCount(60);
        wjVar.setItemCount(5);
        wjVar.setTextColor(v0);
        wjVar.setTextOffset(-bm.M(34.0f));
        ui uiVar = new ui(context, uz7Var, vjVar, wjVar, (byte) 7);
        uiVar.setOrientation(1);
        LinearLayout i5 = nu9.i(context, 1);
        uiVar.addView(i5, n6f.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(i == 1 ? 2131743851 : 2131746687, null));
        textView.setTextColor(v0);
        xu2.r(textView, 1, 20.0f);
        i5.addView(textView, n6f.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        r1c.X(textView2, p0c.t6, k0cVar);
        xu2.p(14.0f, 1, 2131746686, textView2, null);
        i5.addView(textView2, n6f.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        uiVar.addView(linearLayout, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i6 = calendar.get(1);
        cv2 cv2Var = pk7.u1(znc.t0).n4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = cv2Var.g(timeUnit) << 1;
        final long g2 = pk7.u1(znc.t0).n4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(uz7Var, n6f.l(0.5f, 0, xw7.s4));
        uz7Var.setMinValue(0);
        uz7Var.setMaxValue(365);
        uz7Var.setWrapSelectorWheel(false);
        uz7Var.setFormatter(new te(i6, (byte) 1));
        final int i7 = i == 1 ? 5 : 3;
        sz7 sz7Var = new sz7() { // from class: og
            @Override // sz7
            public final void e(uz7 uz7Var2, int i8) {
                dk.g(ac.this, null, g, g2, i7, uz7Var, vjVar, wjVar);
            }
        };
        uz7Var.setOnValueChangedListener(sz7Var);
        vjVar.setMinValue(0);
        vjVar.setMaxValue(23);
        linearLayout.addView(vjVar, n6f.l(0.2f, 0, xw7.s4));
        vjVar.setFormatter(new e((byte) 23));
        vjVar.setOnValueChangedListener(sz7Var);
        wjVar.setMinValue(0);
        wjVar.setMaxValue(59);
        wjVar.setValue(0);
        wjVar.setFormatter(new e((byte) 24));
        linearLayout.addView(wjVar, n6f.l(0.3f, 0, xw7.s4));
        wjVar.setOnValueChangedListener(sz7Var);
        if (j <= 0 || j == 2147483646) {
            i2 = v02;
            i3 = i4;
        } else {
            long j2 = 1000 * j;
            i2 = v02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                wjVar.setValue(calendar.get(12));
                vjVar.setValue(calendar.get(11));
                uz7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i7, uz7Var, vjVar, wjVar);
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        acVar.setBackground(g0c.e(v04, 8.0f));
        uiVar.addView(acVar, n6f.t(-1, 48, 83, 16, 15, 16, 4));
        final int i8 = i7;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: pg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j3 = g;
                long j4 = g2;
                byte b = i8;
                uz7 uz7Var2 = uz7Var;
                vj vjVar2 = vjVar;
                wj wjVar2 = wjVar;
                boolean g3 = dk.g(null, null, j3, j4, b, uz7Var2, vjVar2, wjVar2);
                long epochMilli = LocalDate.now().plusDays(uz7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, vjVar2.getValue());
                calendar2.set(12, wjVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                bkVar.F((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((ry0) mndVar.b).w0.run();
            }
        });
        bdf.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar2.setGravity(17);
        acVar2.setText(wi6.M0(i == 1 ? 2131748133 : 2131746684, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = bm.M(8.0f);
        int i9 = p0c.X5;
        int v05 = p0c.v0(null, i9, false);
        int v06 = p0c.v0(null, i3, false);
        tx9 h0 = p0c.h0(M, M, M, M, v05, v06, v06);
        n1c M2 = r1c.M(i9);
        n1c M3 = r1c.M(i3);
        acVar2.setBackground(h0);
        r1c.j(acVar2, h0, M2, M3, null);
        uiVar.addView(acVar2, n6f.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new c0(zArr, bkVar, mndVar, (byte) 3));
        bdf.b(acVar2, 0.02f, 1.2f);
        ry0 ry0Var = (ry0) obj;
        ry0Var.N = uiVar;
        ry0Var.show();
        ry0Var.setOnDismissListener(new h5(zArr));
        ry0Var.p0(i2);
        ry0Var.G(i2);
        return mndVar;
    }

    public static de R(e eVar, k0c k0cVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        ud6 ud6Var = new ud6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(wi6.M0(2131753970, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new pj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        ud6Var.setText(spannableString);
        ud6Var.setTextSize(1, 16.0f);
        r1c.G(ud6Var, p0c.e5, k0cVar);
        r1c.C(ud6Var, p0c.f5, k0cVar);
        ud6Var.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
        ud6Var.setMovementMethod(new xl(b));
        r1c.X(ud6Var, p0c.d5, k0cVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, eVar.getParentActivity());
        alertDialog$Builder.n(ud6Var);
        String M0 = wi6.M0(2131753971, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(wi6.M0(2131753969, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        return deVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, k0c k0cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        alertDialog$Builder.a.S = wi6.M0(2131748256, null);
        uz7 uz7Var = new uz7(context, null);
        uz7Var.setMinValue(0);
        uz7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            uz7Var.setValue(i);
        } else if (i == 30) {
            uz7Var.setValue(16);
        } else if (i == 60) {
            uz7Var.setValue(17);
        } else if (i == 3600) {
            uz7Var.setValue(18);
        } else if (i == 86400) {
            uz7Var.setValue(19);
        } else if (i == 604800) {
            uz7Var.setValue(20);
        } else if (i == 0) {
            uz7Var.setValue(0);
        }
        uz7Var.setFormatter(new vg((byte) 8));
        alertDialog$Builder.n(uz7Var);
        alertDialog$Builder.g(wi6.M0(2131751310, null), new o(encryptedChat, uz7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, o0c o0cVar, n0c n0cVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ck ckVar = new ck(parentActivity);
        String str2 = null;
        ckVar.setBackground(null);
        r1c.F(ckVar, p0c.o5, p0c.p5, p0c.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = wi6.M0(2131747920, null);
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.j(wi6.M0(2131751709, null), new ila((byte) 3));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(bm.W2(wi6.M0(2131751070, null)));
        } else {
            textView.setText(wi6.M0(2131751071, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(bm.M(23.0f), bm.M(12.0f), bm.M(23.0f), bm.M(6.0f));
        int i3 = p0c.d5;
        r1c.X(textView, i3, null);
        linearLayout.addView(textView, n6f.o(-1, -2));
        ckVar.setTextSize(1, 16.0f);
        r1c.X(ckVar, i3, null);
        ckVar.setMaxLines(1);
        ckVar.setLines(1);
        ckVar.setInputType(16385);
        ckVar.setGravity(51);
        ckVar.setSingleLine(true);
        ckVar.setImeOptions(6);
        ckVar.B(p0c.A6, null);
        ckVar.setCursorSize(bm.M(20.0f));
        ckVar.setCursorWidth(1.5f);
        ckVar.setPadding(0, bm.M(4.0f), 0, 0);
        linearLayout.addView(ckVar, n6f.t(-1, 36, 51, 24, 6, 24, 0));
        ckVar.setOnEditorActionListener(new gi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        o40.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        o40.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        o40.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        o40.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        o40.s(16711680, hashMap, "Red", 16711807, "Rose");
        o40.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        o40.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        o40.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        o40.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        o40.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        o40.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        o40.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        o40.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        o40.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        o40.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        o40.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        o40.s(65280, hashMap, "Green", 43115, "Jade");
        o40.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        o40.s(776785, hashMap, "Malachite", 10026904, "Mint");
        o40.s(11394989, hashMap, "Moss", 3234721, "Azure");
        o40.s(xw7.d4, hashMap, "Blue", 18347, "Cobalt");
        o40.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        o40.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        o40.s(128, hashMap, "Navy", 3101086, "Sapphire");
        o40.s(7788522, hashMap, "Sky", 32896, "Teal");
        o40.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        o40.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        o40.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        o40.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        o40.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        o40.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        o40.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        o40.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        o40.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        o40.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        o40.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        o40.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        o40.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        o40.s(15653316, hashMap, "Almond", 16776656, "Cream");
        o40.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        o40.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        o40.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        o40.s(16777215, hashMap, "White", 8421504, "Gray");
        o40.s(0, hashMap, "Black", 15266260, "Chrome");
        o40.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        o40.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        o40.s(2499381, hashMap, "Steel", 5220413, "Apple");
        o40.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        o40.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        n0c i4 = n0cVar == null ? p0c.B0().i(false) : n0cVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = bm.q(p0c.q0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        Iterator it = hashMap.entrySet().iterator();
        int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        while (true) {
            b = 2;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i6 = (red + red2) / 2;
            int i7 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            int i8 = ((green2 << 2) * green2) + ((((i6 + 512) * i7) * i7) >> 8) + ((((767 - i6) * blue2) * blue2) >> 8);
            if (i8 < i5) {
                str2 = (String) entry.getValue();
                i5 = i8;
            }
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = j47.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        ckVar.setText(str);
        ckVar.setSelection(ckVar.length());
        yf yfVar = new yf(ckVar, b);
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(yfVar);
        eVar.showDialog(deVar);
        ckVar.requestFocus();
        deVar.d(-1).setOnClickListener(new hi(eVar, ckVar, n0cVar, o0cVar, deVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, cqc cqcVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int v0 = p0c.v0(null, p0c.d5, false);
        int v02 = p0c.v0(null, p0c.b5, false);
        p0c.v0(null, p0c.sj, false);
        p0c.v0(null, p0c.wj, false);
        p0c.v0(null, p0c.y8, false);
        p0c.v0(null, p0c.A8, false);
        p0c.v0(null, p0c.c6, false);
        p0c.v0(null, p0c.Bi, false);
        p0c.v0(null, p0c.xi, false);
        p0c.v0(null, p0c.zi, false);
        final byte b2 = 1;
        ry0 j = vu8.j(activity, false, 1, null);
        j.u0 = false;
        ti tiVar = new ti(activity, null);
        ui uiVar = new ui(activity, tiVar);
        uiVar.setOrientation(0);
        uiVar.setWeightSum(1.0f);
        tiVar.setAllItemsCount(24);
        tiVar.setItemCount(5);
        tiVar.setTextColor(v0);
        tiVar.setGravity(5);
        tiVar.setTextOffset(-bm.M(12.0f));
        vi viVar = new vi(activity, null);
        viVar.setWrapSelectorWheel(true);
        viVar.setAllItemsCount(60);
        viVar.setItemCount(5);
        viVar.setTextColor(v0);
        viVar.setGravity(3);
        viVar.setTextOffset(bm.M(12.0f));
        final dh dhVar = new dh(i2, i3, tiVar, viVar, i, uiVar);
        uiVar.addView(tiVar, n6f.l(0.5f, 0, xw7.s4));
        tiVar.setFormatter(new vg((byte) 9));
        tiVar.setOnValueChangedListener(new sz7() { // from class: eh
            @Override // sz7
            public final void e(uz7 uz7Var, int i4) {
                byte b3 = b;
                dh dhVar2 = dhVar;
                switch (b3) {
                    case 0:
                        dhVar2.a(Boolean.TRUE);
                        break;
                    default:
                        dhVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        uiVar.addView(viVar, n6f.l(0.5f, 0, xw7.s4));
        viVar.setFormatter(new vg((byte) 10));
        viVar.setOnValueChangedListener(new sz7() { // from class: eh
            @Override // sz7
            public final void e(uz7 uz7Var, int i4) {
                byte b3 = b2;
                dh dhVar2 = dhVar;
                switch (b3) {
                    case 0:
                        dhVar2.a(Boolean.TRUE);
                        break;
                    default:
                        dhVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        dhVar.a(Boolean.FALSE);
        wi wiVar = new wi(activity, tiVar, viVar);
        wiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, n6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        wiVar.addView(frameLayout, n6f.t(-1, -2, 51, 22, 0, 0, 4));
        wiVar.addView(uiVar, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        l61 l61Var = new l61(null, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(wi6.M0(2131745256, null), false, true);
        l61Var.setOnClickListener(new g5(r1, b2));
        wiVar.addView(l61Var, n6f.t(-1, 48, 0, 16, 12, 16, 12));
        j.N = wiVar;
        j.show();
        j.setOnDismissListener(new xf(cqcVar, tiVar, viVar, b2));
        j.p0(v02);
        j.G(v02);
        ry0[] ry0VarArr = {j};
    }

    public static de V(Activity activity, final long j, final long j2, String str, final Runnable runnable, k0c k0cVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = pk7.u1(znc.t0).Z3;
        boolean z = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{wi6.M0(2131743090, null), wi6.M0(2131744950, null), wi6.M0(2131748392, null), wi6.M0(2131743089, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{wi6.M0(2131743089, null), wi6.M0(2131743090, null), wi6.M0(2131744950, null), wi6.M0(2131748392, null), wi6.M0(2131747414, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout k = xu2.k(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            kd9 kd9Var = new kd9(activity, k0cVar);
            kd9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            kd9Var.setTag(Integer.valueOf(i3));
            a(kd9Var, p0c.a7, p0c.y5, k0cVar);
            kd9Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            k.addView(kd9Var);
            kd9Var.setOnClickListener(new View.OnClickListener() { // from class: jg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = pk7.u1(znc.t0).Z3.edit();
                    long j3 = j;
                    String str3 = str2;
                    if (j3 != 0) {
                        int i4 = iArr2[0];
                        if (i4 == 0) {
                            edit.putInt(str3, 0);
                        } else if (i4 == 1) {
                            edit.putInt(str3, 1);
                        } else if (i4 == 2) {
                            edit.putInt(str3, 3);
                        } else if (i4 == 3) {
                            edit.putInt(str3, 2);
                        }
                        vy7.n(znc.t0).f(j3, j2);
                    } else {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str3, 2);
                        } else if (i5 == 1) {
                            edit.putInt(str3, 0);
                        } else if (i5 == 2) {
                            edit.putInt(str3, 1);
                        } else if (i5 == 3) {
                            edit.putInt(str3, 3);
                        } else if (i5 == 4) {
                            edit.putInt(str3, 4);
                        }
                        if (str3.equals("vibrate_channel")) {
                            vy7.n(znc.t0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            vy7.n(znc.t0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = znc.t0;
                            if (equals) {
                                vy7.n(i6).g(4);
                            } else {
                                vy7.n(i6).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z = true;
        }
        String M0 = wi6.M0(2131743091, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(wi6.M0(2131752564, null), null);
        return deVar;
    }

    public static de W(Context context, k0c k0cVar, String[] strArr, int i, String str, String str2, dw2 dw2Var) {
        k0c k0cVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    k0cVar2 = k0cVar;
                    z = true;
                    break;
                }
            }
        }
        k0cVar2 = k0cVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, context);
        int i2 = p0c.F5;
        alertDialog$Builder.l(i, 72, p0c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder W2 = bm.W2(str);
        de deVar = alertDialog$Builder.a;
        deVar.U = W2;
        alertDialog$Builder.j(wi6.M0(z ? 2131746893 : 2131752884, null), new ug(z, (Object) context, (Object) atomicBoolean, (Object) dw2Var, (byte) 0));
        alertDialog$Builder.g(wi6.M0(2131752879, null), new o(atomicBoolean, dw2Var, (byte) 6));
        deVar.setOnDismissListener(new bg(atomicBoolean, dw2Var, b));
        return deVar;
    }

    public static void X(int i, long j, int i2, cqc cqcVar) {
        Y(i, j, i2, cqcVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, cqc cqcVar, long j2) {
        k0c n83Var;
        k0c k0cVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long O1 = pk7.u1(i).O1(j);
        if (O1 <= 0 && j > 0) {
            O1 = qi3.j(pk7.u1(i).Q2(j));
        }
        long j3 = i2 * O1;
        a9b.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            cqcVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = O1;
        final we weVar = new we(i, j3, j, cqcVar, j4, (byte) 1);
        if (j4 <= pk7.u1(i).a4.getLong(vu8.n(j, "ask_paid_message_", "_price"), 0L)) {
            weVar.run();
            return true;
        }
        Activity v0 = bm.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.s0().W0()) {
            if (T == null) {
                k0cVar = null;
                String r = qi3.r(i, j);
                if (bf2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, wi6.M0(2131748223, null), spannableStringBuilder, wi6.M0(2131748236, null), wi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new cqc() { // from class: gf
                    @Override // cqc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = pk7.u1(i4).a4.edit();
                            long j5 = j;
                            edit.putLong(vu8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            a9b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        bm.g3(weVar);
                    }
                }, k0cVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                n83Var = T.getResourceProvider();
                k0cVar = n83Var;
                String r2 = qi3.r(i, j);
                if (bf2.o0(i, j)) {
                    r2 = ps4.h(i, j);
                } else if (T instanceof zv1) {
                    zv1 zv1Var = (zv1) T;
                    if (zv1Var.w4 && zv1Var.a() == j && (chat = zv1Var.v4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = qi3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) bm.W2(wi6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) bm.W2(wi6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) bm.W2(wi6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) bm.W2(wi6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, wi6.M0(2131748223, null), spannableStringBuilder2, wi6.M0(2131748236, null), wi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new cqc() { // from class: gf
                            @Override // cqc
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = pk7.u1(i4).a4.edit();
                                    long j5 = j;
                                    edit.putLong(vu8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    a9b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                bm.g3(weVar);
                            }
                        }, k0cVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) bm.W2(wi6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, wi6.M0(2131748223, null), spannableStringBuilder22, wi6.M0(2131748236, null), wi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new cqc() { // from class: gf
                    @Override // cqc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = pk7.u1(i4).a4.edit();
                            long j5 = j;
                            edit.putLong(vu8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            a9b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        bm.g3(weVar);
                    }
                }, k0cVar, true);
                return true;
            }
        }
        n83Var = new n83();
        k0cVar = n83Var;
        String r22 = qi3.r(i, j);
        if (bf2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) bm.W2(wi6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, wi6.M0(2131748223, null), spannableStringBuilder222, wi6.M0(2131748236, null), wi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new cqc() { // from class: gf
            @Override // cqc
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = pk7.u1(i4).a4.edit();
                    long j5 = j;
                    edit.putLong(vu8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    a9b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                bm.g3(weVar);
            }
        }, k0cVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, cqc cqcVar) {
        k0c n83Var;
        k0c k0cVar;
        if (arrayList.isEmpty()) {
            cqcVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long O1 = pk7.u1(i).O1(longValue);
            if (O1 <= j && longValue > j) {
                O1 = qi3.j(pk7.u1(i).Q2(longValue));
            }
            hashMap.put(l, Long.valueOf(O1));
            j2 += O1;
            long j3 = j;
            a9b.v(i, false).P.put(l, Integer.valueOf(i2));
            if (O1 > j3) {
                i5++;
            }
            if (O1 > j3 && z && pk7.u1(i).a4.getLong(vu8.n(longValue, "ask_paid_message_", "_price"), j3) < O1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            cqcVar.a(hashMap);
            return false;
        }
        Activity v0 = bm.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.s0().W0()) {
            if (T == null) {
                k0cVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', wi6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, wi6.M0(2131748223, null), spannableStringBuilder, wi6.M0(2131748236, null), wi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, k0cVar, cqcVar, v0, arrayList, hashMap), k0cVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                n83Var = T.getResourceProvider();
                k0cVar = n83Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) bm.W2(wi6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) bm.W2(wi6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', wi6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, wi6.M0(2131748223, null), spannableStringBuilder2, wi6.M0(2131748236, null), wi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, k0cVar, cqcVar, v0, arrayList, hashMap), k0cVar, true);
                return true;
            }
        }
        n83Var = new n83();
        k0cVar = n83Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) bm.W2(wi6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) bm.W2(wi6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', wi6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, wi6.M0(2131748223, null), spannableStringBuilder22, wi6.M0(2131748236, null), wi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, k0cVar, cqcVar, v0, arrayList, hashMap), k0cVar, true);
        return true;
    }

    public static void a(kd9 kd9Var, int i, int i2, k0c k0cVar) {
        for (int i3 = 0; i3 < kd9Var.getChildCount(); i3++) {
            View childAt = kd9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                r1c.O((RadioButton) childAt, i, i2, k0cVar);
                return;
            }
        }
        kd9Var.a(p0c.u0(i, k0cVar), p0c.u0(i2, k0cVar));
    }

    public static boolean a0(int i, long j) {
        long O1 = pk7.u1(i).O1(j);
        if (O1 <= 0 && j > 0) {
            O1 = qi3.j(pk7.u1(i).Q2(j));
        }
        return O1 > 0 && O1 > pk7.u1(i).a4.getLong(vu8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = 1;
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i5 = calendar.get(1);
        int i6 = calendar.get(2);
        int i7 = calendar.get(5);
        uz7Var3.setMaxValue(i5);
        uz7Var3.setMinValue(i2);
        int value = uz7Var3.getValue();
        uz7Var2.setMaxValue(value == i5 ? i6 : 11);
        uz7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = uz7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        uz7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        uz7Var.setMinValue(i);
    }

    public static void b0(ck ckVar, de deVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            bm.x1(ckVar);
            String obj = ckVar.getText().toString();
            int i = p0c.a;
            o0c o0cVar = new o0c();
            o0cVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            o0cVar.a = obj;
            p0c.e0 = p0c.a1(p0c.I.j0);
            o0cVar.F = znc.t0;
            p0c.v1(o0cVar, true, true, false);
            xw7.e().k(xw7.w4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), o0cVar);
            deVar.dismiss();
            SharedPreferences e1 = pk7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), wi6.M0(2131751666, null), 1).show();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public static long c(l61 l61Var, uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3, uz7 uz7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((uz7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (uz7Var2.getValue() - 120) % 12);
        uz7Var.setMinValue(1);
        uz7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = uz7Var.getValue();
        int value3 = uz7Var3.getValue();
        int value4 = uz7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (l61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            l61Var.setText(wi6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Dialog c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null && !"SIM_BIND_REQUIRED".equals(str)) {
            if (!"SIM_BIND_LIMITED".equals(tL_error.text)) {
                if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                    final long l = a9b.l(tLObject);
                    if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                        m = qi3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    } else if (tLObject instanceof TLMethod_messages_sendMultiMedia) {
                        m = qi3.m(((TLMethod_messages_sendMultiMedia) tLObject).peer);
                    } else if (tLObject instanceof TLMethod_messages_sendInlineBotResult) {
                        m = qi3.m(((TLMethod_messages_sendInlineBotResult) tLObject).peer);
                    } else if (tLObject instanceof TLMethod_messages_forwardMessages) {
                        m = qi3.m(((TLMethod_messages_forwardMessages) tLObject).to_peer);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                        m = qi3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                    } else {
                        j = 0;
                        if (l > 0) {
                            a9b.v(i, false).n(new Runnable() { // from class: mh
                                @Override // java.lang.Runnable
                                public final void run() {
                                    k0c n83Var;
                                    Activity v0 = bm.v0();
                                    e T = LaunchActivity.T();
                                    if (!PhotoViewer.s0().W0()) {
                                        if (T == null) {
                                            n83Var = null;
                                        } else if (!T.hasShownSheet()) {
                                            n83Var = T.getResourceProvider();
                                        }
                                        k0c k0cVar = n83Var;
                                        int i2 = i;
                                        long j2 = j;
                                        new uab(v0, k0cVar, l, 13, qi3.r(i2, j2), new vc((byte) 10), j2).show();
                                    }
                                    n83Var = new n83();
                                    k0c k0cVar2 = n83Var;
                                    int i22 = i;
                                    long j22 = j;
                                    new uab(v0, k0cVar2, l, 13, qi3.r(i22, j22), new vc((byte) 10), j22).show();
                                }
                            }, true, true);
                            return null;
                        }
                    }
                    j = m;
                    if (l > 0) {
                    }
                } else {
                    if (tL_error.text.equals("JOIN_GUARD_TIMEOUT")) {
                        r0(eVar, wi6.M0(2131749038, null), wi6.M0(2131749039, null), null);
                        return null;
                    }
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                    if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                        long m2 = qi3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                        if (m2 >= 0) {
                            str2 = moc.k(pk7.u1(i).Z1(Long.valueOf(m2)), true);
                        } else {
                            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-m2));
                            str2 = M0 != null ? M0.title : "";
                        }
                        r0(eVar == null ? LaunchActivity.R() : eVar, wi6.M0(2131748208, null), wi6.a0(null, null, 2131748209, str2), null);
                        pk7.u1(i).m2(0, m2);
                        return null;
                    }
                    boolean z2 = tLObject instanceof TLMethod_messages_initHistoryImport;
                    if (z2 || (tLObject instanceof TLMethod_messages_checkHistoryImportPeer) || (tLObject instanceof TLMethod_messages_checkHistoryImport) || (tLObject instanceof TLMethod_messages_startHistoryImport)) {
                        TLRPC.InputPeer inputPeer = z2 ? ((TLMethod_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLMethod_messages_startHistoryImport ? ((TLMethod_messages_startHistoryImport) tLObject).peer : null;
                        e R = eVar == null ? LaunchActivity.R() : eVar;
                        if (tL_error.text.contains("USER_IS_BLOCKED")) {
                            r0(R, wi6.M0(2131748925, null), wi6.M0(2131748924, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                            r0(R, wi6.M0(2131748925, null), wi6.M0(2131748916, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                            if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                                r0(R, wi6.M0(2131748925, null), wi6.M0(2131748930, null), null);
                                return null;
                            }
                            r0(R, wi6.M0(2131748925, null), wi6.M0(2131748931, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                            r0(R, wi6.M0(2131748925, null), wi6.M0(2131748927, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                            r0(R, wi6.M0(2131748925, null), wi6.M0(2131748929, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                            r0(R, wi6.M0(2131748925, null), wi6.M0(2131748926, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                            r0(R, wi6.M0(2131748925, null), wi6.M0(2131748928, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                            r0(R, wi6.M0(2131748925, null), wi6.M0(2131748923, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            j0(tL_error.text, R);
                            return null;
                        }
                        r0(R, wi6.M0(2131748925, null), wi6.M0(2131751061, null) + "\n" + tL_error.text, null);
                    } else {
                        if ((tLObject instanceof TLMethod_account_saveSecureValue) || (tLObject instanceof TLMethod_account_getAuthorizationForm)) {
                            e R2 = eVar == null ? LaunchActivity.R() : eVar;
                            if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                                r0(R2, null, wi6.M0(2131748851, null), null);
                                return null;
                            }
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                r0(R2, null, wi6.M0(2131750638, null), null);
                                return null;
                            }
                            if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                                u0(R2.getParentActivity(), wi6.M0(2131743297, null), true);
                                return null;
                            }
                            r0(R2, null, wi6.M0(2131751061, null) + "\n" + tL_error.text, null);
                            return null;
                        }
                        boolean z3 = tLObject instanceof TLMethod_channels_joinChannel;
                        int i2 = xw7.O0;
                        if (z3 || (tLObject instanceof TLMethod_channels_editAdmin) || (tLObject instanceof TLMethod_channels_inviteToChannel) || (tLObject instanceof TLMethod_messages_addChatUser) || (tLObject instanceof TLMethod_messages_startBot) || (tLObject instanceof TLMethod_channels_editBanned) || (tLObject instanceof TLMethod_messages_editChatDefaultBannedRights) || (tLObject instanceof TLMethod_messages_editChatAdmin) || (tLObject instanceof TLMethod_messages_migrateChat) || (tLObject instanceof TLMethod_phone_inviteToGroupCall)) {
                            String str3 = tL_error.text;
                            if (eVar != null) {
                                if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                    e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                    return null;
                                }
                                if (eVar.getParentActivity() != null) {
                                    eVar.showDialog(new qb6(5, i, null, eVar.getParentActivity(), eVar));
                                    return null;
                                }
                                if (z3 || (tLObject instanceof TLMethod_channels_inviteToChannel)) {
                                    eVar.presentFragment(new cac(0));
                                    return null;
                                }
                                eVar.presentFragment(new cac(1));
                                return null;
                            }
                            if (str3.equals("PEER_FLOOD")) {
                                xw7.f(i).k(i2, 1);
                                return null;
                            }
                        } else {
                            if (tLObject instanceof TLMethod_messages_createChat) {
                                e R3 = eVar == null ? LaunchActivity.R() : eVar;
                                if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R3.getParentActivity() != null) {
                                        R3.showDialog(new qb6(5, i, null, R3.getParentActivity(), R3));
                                        return null;
                                    }
                                    R3.presentFragment(new cac(2));
                                    return null;
                                }
                                e eVar2 = R3;
                                if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                    j0(tL_error.text, eVar2);
                                    return null;
                                }
                                e0(tL_error, eVar2, false, false, tLObject);
                                return null;
                            }
                            if (tLObject instanceof TLMethod_channels_createChannel) {
                                e R4 = eVar == null ? LaunchActivity.R() : eVar;
                                if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R4.getParentActivity() != null) {
                                        R4.showDialog(new qb6(5, i, null, R4.getParentActivity(), R4));
                                        return null;
                                    }
                                    R4.presentFragment(new cac(2));
                                    return null;
                                }
                                e eVar3 = R4;
                                if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                    j0(tL_error.text, eVar3);
                                    return null;
                                }
                                e0(tL_error, eVar3, false, false, tLObject);
                                return null;
                            }
                            if (tLObject instanceof TLMethod_messages_editMessage) {
                                if (!tL_error.text.equals("MESSAGE_NOT_MODIFIED")) {
                                    if (eVar != null) {
                                        r0(eVar, null, wi6.M0(2131751227, null), null);
                                        return null;
                                    }
                                    t0(wi6.M0(2131751227, null), null);
                                    return null;
                                }
                            } else {
                                if (z || (tLObject instanceof TLMethod_ephemeral_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLMethod_messages_sendInlineBotResult) || (tLObject instanceof TLMethod_messages_forwardMessages) || (tLObject instanceof TLMethod_messages_sendMultiMedia) || (tLObject instanceof TLMethod_messages_sendScheduledMessages)) {
                                    long m3 = z ? qi3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? qi3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TLMethod_ephemeral_sendMessage ? qi3.m(((TLMethod_ephemeral_sendMessage) tLObject).peer) : tLObject instanceof TLMethod_messages_sendInlineBotResult ? qi3.m(((TLMethod_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLMethod_messages_forwardMessages ? qi3.m(((TLMethod_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLMethod_messages_sendMultiMedia ? qi3.m(((TLMethod_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLMethod_messages_sendScheduledMessages ? qi3.m(((TLMethod_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                    String str4 = tL_error.text;
                                    if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                        String str5 = tL_error.text;
                                        str5.getClass();
                                        switch (str5) {
                                            case "USER_BANNED_IN_CHANNEL":
                                                xw7.f(i).k(i2, 5);
                                                return null;
                                            case "PEER_FLOOD":
                                                xw7.f(i).k(i2, 0);
                                                return null;
                                            case "SCHEDULE_TOO_MUCH":
                                                t0(wi6.M0(2131748198, null), eVar);
                                                return null;
                                        }
                                    }
                                    String str6 = tL_error.text;
                                    TLRPC.Chat M02 = m3 < 0 ? pk7.u1(i).M0(Long.valueOf(-m3)) : null;
                                    String str7 = tL_error.text;
                                    str7.getClass();
                                    switch (str7.hashCode()) {
                                        case -1813346101:
                                            if (str7.equals("CHAT_SEND_VOICES_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case -1755013292:
                                            if (str7.equals("CHAT_SEND_PLAIN_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case -1463451737:
                                            if (str7.equals("CHAT_SEND_AUDIOS_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case -446466679:
                                            if (str7.equals("CHAT_SEND_POLL_FORBIDDEN")) {
                                                c = 3;
                                                break;
                                            }
                                            break;
                                        case 469767429:
                                            if (str7.equals("CHAT_SEND_DOCS_FORBIDDEN")) {
                                                c = 4;
                                                break;
                                            }
                                            break;
                                        case 788688112:
                                            if (str7.equals("CHAT_SEND_ROUNDVIDEOS_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case 963091938:
                                            if (str7.equals("CHAT_SEND_VIDEOS_FORBIDDEN")) {
                                                c = 6;
                                                break;
                                            }
                                            break;
                                        case 1100757753:
                                            if (str7.equals("CHAT_SEND_GIFS_FORBIDDEN")) {
                                                c = 7;
                                                break;
                                            }
                                            break;
                                        case 1146489803:
                                            if (str7.equals("CHAT_SEND_PHOTOS_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case 1701620704:
                                            if (str7.equals("CHAT_SEND_STICKERS_FORBIDDEN")) {
                                                c = '\t';
                                                break;
                                            }
                                            break;
                                    }
                                    /*  JADX ERROR: Method code generation error
                                        java.lang.NullPointerException: Switch insn not found in header
                                        	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                        	at jadx.core.ProcessClass.process(ProcessClass.java:79)
                                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
                                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
                                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
                                        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
                                        */
                                    /*
                                        Method dump skipped, instructions count: 2654
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: dk.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
                                }

                                public static void d(uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i = 1;
                                    int i2 = calendar.get(1);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(5);
                                    uz7Var3.setMinValue(i2);
                                    int value = uz7Var3.getValue();
                                    uz7Var2.setMinValue(value == i2 ? i3 : 0);
                                    int value2 = uz7Var2.getValue();
                                    if (value == i2 && value2 == i3) {
                                        i = i4;
                                    }
                                    uz7Var.setMinValue(i);
                                }

                                public static void d0(Context context, k0c k0cVar, String str, TLRPC.WebPage webPage, final cqc cqcVar, t72 t72Var) {
                                    Activity X = bm.X(context);
                                    final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                    final de[] deVarArr = new de[1];
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                                    String M0 = wi6.M0(2131746745, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.M0(2131746746, null);
                                    final hj hjVar = new hj(context);
                                    hjVar.setTextSize(1, 16.0f);
                                    int i = p0c.d5;
                                    r1c.X(hjVar, i, k0cVar);
                                    r1c.D(hjVar, p0c.Gi, k0cVar);
                                    hjVar.setHint(wi6.M0(2131746744, null));
                                    hjVar.setInputType(17);
                                    hjVar.setImeOptions(6);
                                    hjVar.setMaxLines(10);
                                    hjVar.setSingleLine(false);
                                    hjVar.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(13.0f));
                                    hjVar.setCursorWidth(1.5f);
                                    hjVar.B(p0c.k6, k0cVar);
                                    if (str != null) {
                                        hjVar.setText(str);
                                        hjVar.setSelection(str.length());
                                    }
                                    hjVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: bh
                                        @Override // android.widget.TextView.OnEditorActionListener
                                        public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                            if (i2 != 6) {
                                                return false;
                                            }
                                            hj hjVar2 = hj.this;
                                            String trim = hjVar2.getText().toString().trim();
                                            if (!(TextUtils.isEmpty(trim) ? false : dk.a.matcher(trim.trim()).matches())) {
                                                bm.D3(hjVar2);
                                                return true;
                                            }
                                            cqcVar.a(trim);
                                            de deVar2 = deVarArr[0];
                                            if (deVar2 != null) {
                                                deVar2.dismiss();
                                            }
                                            View view = currentFocus;
                                            if (view != null) {
                                                view.requestFocus();
                                            }
                                            return true;
                                        }
                                    });
                                    ShapeDrawable Z = p0c.Z(bm.M(22.0f), p0c.p1(0.06f, p0c.u0(i, k0cVar)));
                                    n1c K = r1c.K(0.06f, i);
                                    hjVar.setBackground(Z);
                                    r1c.j(hjVar, Z, K, null, k0cVar);
                                    LinearLayout i2 = nu9.i(context, 1);
                                    i2.addView(hjVar, n6f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                    int i3 = kcd.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        kcd kcdVar = new kcd(context, k0cVar);
                                        kcdVar.setWebPage(webPage);
                                        i2.addView(kcdVar, n6f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.b();
                                    alertDialog$Builder.n(i2);
                                    deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
                                    alertDialog$Builder.j(wi6.M0(2131751310, null), new o(hjVar, cqcVar, (byte) 8));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), new vg((byte) 7));
                                    if (t72Var != null) {
                                        alertDialog$Builder.h(wi6.M0(2131751554, null), new m0(t72Var, (byte) 14));
                                    }
                                    deVarArr[0] = deVar;
                                    deVar.k0 = false;
                                    deVar.setOnDismissListener(new o1(hjVar, (byte) 2));
                                    deVarArr[0].setOnShowListener(new ch(hjVar, b));
                                    deVarArr[0].show();
                                    TextView textView = (TextView) deVarArr[0].d(-3);
                                    if (textView != null) {
                                        r1c.X(textView, p0c.k7, null);
                                    }
                                }

                                public static void e(TextView textView, uz7 uz7Var, fj fjVar, gj gjVar) {
                                    int value = uz7Var.getValue();
                                    int value2 = fjVar.getValue();
                                    int value3 = gjVar.getValue();
                                    Calendar calendar = Calendar.getInstance();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    calendar.setTimeInMillis(currentTimeMillis);
                                    calendar.add(6, value);
                                    calendar.set(11, value2);
                                    calendar.set(12, value3);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
                                    int i = timeInMillis / 86400;
                                    int i2 = (timeInMillis % 86400) / 3600;
                                    int i3 = (timeInMillis % 3600) / 60;
                                    textView.setText(wi6.a0(null, null, 2131746766, wi6.a0(null, null, 2131746765, i > 0 ? wi6.G(i, "Days", new Object[0]) : "", i2 > 0 ? wi6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? wi6.G(i3, "Minutes", new Object[0]) : "").trim()));
                                }

                                public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                    AlertDialog$Builder alertDialog$Builder;
                                    de deVar;
                                    byte b;
                                    if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = wi6.M0(R.string.AppName, null);
                                    deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    String str = tL_error.text;
                                    str.getClass();
                                    b = 1;
                                    switch (str) {
                                        case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                            deVar.U = wi6.M0(2131748427, null);
                                            break;
                                        case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                            deVar.U = wi6.M0(2131746184, null);
                                            break;
                                        case "USERS_TOO_FEW":
                                            deVar.U = wi6.M0(2131751704, null);
                                            break;
                                        case "USER_BLOCKED":
                                        case "USER_BOT":
                                        case "USER_ID_INVALID":
                                            if (!z) {
                                                deVar.U = wi6.M0(2131749061, null);
                                                break;
                                            } else {
                                                deVar.U = wi6.M0(2131752227, null);
                                                break;
                                            }
                                        case "USER_RESTRICTED":
                                            deVar.U = wi6.M0(2131743205, null);
                                            break;
                                        case "PEER_FLOOD":
                                            deVar.U = wi6.M0(2131747723, null);
                                            alertDialog$Builder.g(wi6.M0(2131747993, null), new i6(eVar, b));
                                            break;
                                        case "BOTS_TOO_MUCH":
                                            if (!z) {
                                                deVar.U = wi6.M0(2131749059, null);
                                                break;
                                            } else {
                                                deVar.U = wi6.M0(2131752225, null);
                                                break;
                                            }
                                        case "USER_KICKED":
                                        case "CHAT_ADMIN_BAN_REQUIRED":
                                            if (!(tLObject instanceof TLMethod_channels_inviteToChannel)) {
                                                deVar.U = wi6.M0(2131754470, null);
                                                break;
                                            } else {
                                                deVar.U = wi6.M0(2131754357, null);
                                                break;
                                            }
                                        case "YOU_BLOCKED_USER":
                                            deVar.U = wi6.M0(2131742216, null);
                                            break;
                                        case "USER_ADMIN_INVALID":
                                            deVar.U = wi6.M0(2131754458, null);
                                            break;
                                        case "USERS_TOO_MUCH":
                                            if (!z) {
                                                deVar.U = wi6.M0(2131749062, null);
                                                break;
                                            } else {
                                                deVar.U = wi6.M0(2131752228, null);
                                                break;
                                            }
                                        case "ADMINS_TOO_MUCH":
                                            if (!z) {
                                                deVar.U = wi6.M0(2131749060, null);
                                                break;
                                            } else {
                                                deVar.U = wi6.M0(2131752226, null);
                                                break;
                                            }
                                        case "CHANNELS_TOO_MUCH":
                                            deVar.S = wi6.M0(2131752239, null);
                                            if (!(tLObject instanceof TLMethod_channels_createChannel)) {
                                                deVar.U = wi6.M0(2131752240, null);
                                                break;
                                            } else {
                                                deVar.U = wi6.M0(2131752241, null);
                                                break;
                                            }
                                        case "USER_CHANNELS_TOO_MUCH":
                                            deVar.S = wi6.M0(2131752239, null);
                                            deVar.U = wi6.M0(2131743234, null);
                                            break;
                                        case "USER_NOT_MUTUAL_CONTACT":
                                            if (!z) {
                                                deVar.U = wi6.M0(2131749058, null);
                                                break;
                                            } else {
                                                deVar.U = wi6.M0(2131752224, null);
                                                break;
                                            }
                                        case "CHAT_ADMIN_INVITE_REQUIRED":
                                            deVar.U = wi6.M0(2131754469, null);
                                            break;
                                        case "USER_PRIVACY_RESTRICTED":
                                            if (!z2) {
                                                if (!z) {
                                                    deVar.U = wi6.M0(2131748781, null);
                                                    break;
                                                } else {
                                                    deVar.U = wi6.M0(2131748784, null);
                                                    break;
                                                }
                                            } else {
                                                deVar.U = wi6.M0(2131748783, null);
                                                break;
                                            }
                                        case "USER_ALREADY_PARTICIPANT":
                                            deVar.S = wi6.M0(2131742779, null);
                                            deVar.U = wi6.M0(2131742849, null);
                                            break;
                                        default:
                                            deVar.U = wi6.M0(2131751061, null) + "\n" + tL_error.text;
                                            break;
                                    }
                                    o40.v(null, 2131747424, alertDialog$Builder, null);
                                }

                                public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
                                    TLRPC.User user;
                                    if (tL_messages_invitedUsers == null || tL_messages_invitedUsers.missing_invitees.isEmpty() || chat == null) {
                                        return;
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                                        i2++;
                                        TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                                        if (tL_messages_invitedUsers.updates != null) {
                                            for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                                                user = tL_messages_invitedUsers.updates.users.get(i3);
                                                if (user.id == tL_missingInvitee2.user_id) {
                                                    break;
                                                }
                                            }
                                        }
                                        user = null;
                                        if (user == null) {
                                            user = pk7.u1(i).Z1(Long.valueOf(tL_missingInvitee2.user_id));
                                        }
                                        if (user != null) {
                                            arrayList.add(user);
                                            if (tL_missingInvitee2.premium_required_for_pm) {
                                                arrayList2.add(Long.valueOf(user.id));
                                            }
                                            if (tL_missingInvitee2.premium_would_allow_invite) {
                                                arrayList3.add(Long.valueOf(user.id));
                                            }
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        return;
                                    }
                                    bm.h3(new ef7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                                }

                                public static de f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, cqc cqcVar, k0c k0cVar, boolean z) {
                                    if (activity == null) {
                                        cqcVar.a(Boolean.FALSE);
                                        return null;
                                    }
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
                                    byte b2 = 1;
                                    dj2[] dj2VarArr = new dj2[1];
                                    boolean[] zArr = {false};
                                    ac acVar = new ac(activity, (byte) 10);
                                    xw7.i(acVar);
                                    r1c.X(acVar, p0c.d5, k0cVar);
                                    acVar.setTextSize(1, 16.0f);
                                    acVar.setGravity((wi6.a0 ? 5 : 3) | 48);
                                    acVar.setText(charSequence);
                                    mi miVar = new mi(activity, dj2VarArr, b2);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.H = (byte) 6;
                                    alertDialog$Builder.n(miVar);
                                    TextView textView = new TextView(activity);
                                    xu2.s(textView, p0c.y8, k0cVar, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((wi6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(str);
                                    miVar.addView(textView, n6f.d(-1, -2.0f, (wi6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                    miVar.addView(acVar, n6f.d(-2, -2.0f, (wi6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                    if (!TextUtils.isEmpty(charSequence2)) {
                                        dj2 dj2Var = new dj2(1, k0cVar, activity);
                                        dj2VarArr[0] = dj2Var;
                                        int i = p0c.c6;
                                        tx9 d0 = p0c.d0(p0c.u0(i, k0cVar), 7, bm.M(12.0f));
                                        n1c M = r1c.M(i);
                                        dj2Var.setBackground(d0);
                                        r1c.j(dj2Var, d0, null, M, k0cVar);
                                        dj2VarArr[0].setMultiline(true);
                                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2VarArr[0].getCheckBoxView().getLayoutParams();
                                        layoutParams.topMargin = 0;
                                        layoutParams.gravity = (wi6.a0 ? 5 : 3) | 16;
                                        dj2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                        dj2VarArr[0].e(charSequence2, "", false, false, false);
                                        dj2VarArr[0].setPadding(wi6.a0 ? bm.M(4.0f) : 0, bm.M(12.0f), wi6.a0 ? 0 : bm.M(4.0f), bm.M(12.0f));
                                        miVar.addView(dj2VarArr[0], n6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                        dj2VarArr[0].setOnClickListener(new xe(zArr, b));
                                    }
                                    alertDialog$Builder.j(str2, new ye(b, cqcVar, zArr));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    if (z) {
                                        deVar.V0 = true;
                                    }
                                    deVar.show();
                                    return deVar;
                                }

                                public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3) {
                                    long j3;
                                    int i2;
                                    long j4;
                                    int i3;
                                    int i4;
                                    int i5;
                                    boolean z;
                                    boolean z2;
                                    String G;
                                    int value = uz7Var.getValue();
                                    int value2 = uz7Var2.getValue();
                                    int value3 = uz7Var3.getValue();
                                    Calendar calendar = Calendar.getInstance();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    calendar.setTimeInMillis(currentTimeMillis);
                                    int i6 = calendar.get(1);
                                    calendar.get(6);
                                    if (j2 > 0) {
                                        i2 = i6;
                                        calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
                                        calendar.set(11, 23);
                                        calendar.set(12, 59);
                                        calendar.set(13, 59);
                                        calendar.set(14, 0);
                                        j3 = currentTimeMillis;
                                        i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
                                        j4 = calendar.getTimeInMillis();
                                        i4 = 23;
                                        i5 = 59;
                                    } else {
                                        j3 = currentTimeMillis;
                                        i2 = i6;
                                        j4 = j2;
                                        i3 = 0;
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    int i7 = i5;
                                    long millis = j > 0 ? TimeUnit.SECONDS.toMillis(j) : 60000L;
                                    long j5 = j3 + millis;
                                    calendar.setTimeInMillis(j5);
                                    int i8 = calendar.get(11);
                                    int i9 = calendar.get(12);
                                    long j6 = j4;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.add(6, value);
                                    calendar.set(11, value2);
                                    calendar.set(12, value3);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    long timeInMillis = calendar.getTimeInMillis();
                                    uz7Var.setMinValue(0);
                                    if (j6 > 0) {
                                        uz7Var.setMaxValue(i3);
                                    }
                                    int value4 = uz7Var.getValue();
                                    uz7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                    if (j6 > 0) {
                                        uz7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                    }
                                    int value5 = uz7Var2.getValue();
                                    uz7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                    if (j6 > 0) {
                                        uz7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                    }
                                    int value6 = uz7Var3.getValue();
                                    if (timeInMillis <= j5) {
                                        calendar.setTimeInMillis(j5);
                                    } else if (j6 > 0 && timeInMillis > j6) {
                                        calendar.setTimeInMillis(j6);
                                    }
                                    int i10 = calendar.get(1);
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.add(6, value4);
                                    calendar.set(11, value5);
                                    calendar.set(12, value6);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    long timeInMillis2 = calendar.getTimeInMillis();
                                    if (textView != null) {
                                        textView.setText(wi6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                    }
                                    if (textView2 != null) {
                                        int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                        if (i11 > 86400) {
                                            z2 = false;
                                            G = wi6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                        } else {
                                            z2 = false;
                                            z2 = false;
                                            z2 = false;
                                            G = i11 >= 3600 ? wi6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? wi6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : wi6.G(i11, "SecondsSchedule", new Object[0]);
                                        }
                                        if (textView2.getTag() != null) {
                                            z = true;
                                            Object[] objArr = new Object[1];
                                            objArr[z2 ? 1 : 0] = G;
                                            textView2.setText(wi6.a0("VoipChannelScheduleInfo", null, 2131742936, objArr));
                                        } else {
                                            z = true;
                                            Object[] objArr2 = new Object[1];
                                            objArr2[z2 ? 1 : 0] = G;
                                            textView2.setText(wi6.a0("VoipGroupScheduleInfo", null, 2131742815, objArr2));
                                        }
                                    } else {
                                        z = true;
                                        z2 = false;
                                    }
                                    return timeInMillis - j3 > millis ? z : z2;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
                                /* JADX WARN: Removed duplicated region for block: B:36:0x01c1  */
                                /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:40:0x012b  */
                                /* JADX WARN: Type inference failed for: r0v36, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r0v37, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r0v38, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r10v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
                                /* JADX WARN: Type inference failed for: r13v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
                                /* JADX WARN: Type inference failed for: r14v15 */
                                /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, k0c, vd] */
                                /* JADX WARN: Type inference failed for: r14v7 */
                                /* JADX WARN: Type inference failed for: r16v1 */
                                /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                                /* JADX WARN: Type inference failed for: r16v3 */
                                /* JADX WARN: Type inference failed for: r17v0, types: [dj2] */
                                /* JADX WARN: Type inference failed for: r23v0, types: [dj2] */
                                /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                                /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r9v0 */
                                /* JADX WARN: Type inference failed for: r9v1 */
                                /* JADX WARN: Type inference failed for: r9v5, types: [dj2[]] */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final xm7 xm7Var, k0c k0cVar) {
                                    long j2;
                                    boolean z2;
                                    String str;
                                    String M0;
                                    ?? r9;
                                    ?? r14;
                                    TextView textView;
                                    String str2;
                                    if (eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    final k5 accountInstance = eVar.getAccountInstance();
                                    ?? alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, eVar.getParentActivity());
                                    SharedPreferences sharedPreferences = pk7.u1(eVar.getCurrentAccount()).Z3;
                                    int i = 1;
                                    if (encryptedChat == null) {
                                        j2 = j;
                                        if (!j47.v("dialog_bar_report", j2, sharedPreferences, false)) {
                                            z2 = false;
                                            de deVar = alertDialog$Builder.a;
                                            if (user == null) {
                                                deVar.S = wi6.a0("BlockUserTitle", null, 2131753671, moc.k(user, true));
                                                deVar.U = bm.W2(wi6.a0("BlockUserAlert", null, 2131753677, moc.k(user, true)));
                                                String M02 = wi6.M0(2131753679, null);
                                                int i2 = 2;
                                                r9 = new dj2[2];
                                                int i3 = 0;
                                                ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                                linearLayout.setOrientation(1);
                                                int i4 = 0;
                                                while (i4 < i2) {
                                                    if (i4 != 0 || z2) {
                                                        dj2 dj2Var = new dj2(i, k0cVar, eVar.getParentActivity());
                                                        r9[i4] = dj2Var;
                                                        dj2Var.setBackgroundDrawable(p0c.L0(i3));
                                                        r9[i4].setTag(Integer.valueOf(i4));
                                                        if (i4 == 0) {
                                                            r9[i4].e(wi6.M0(2131751458, null), "", true, false, false);
                                                            str2 = M02;
                                                        } else {
                                                            str2 = M02;
                                                            r9[i4].e(wi6.a0("DeleteThisChat", null, 2131751438, new Object[i3]), "", true, false, false);
                                                        }
                                                        byte b = 0;
                                                        r9[i4].setPadding(wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                                        linearLayout.addView(r9[i4], n6f.o(-1, -2));
                                                        r9[i4].setOnClickListener(new df(r9, b));
                                                    } else {
                                                        str2 = M02;
                                                    }
                                                    i4++;
                                                    M02 = str2;
                                                    i = 1;
                                                    i2 = 2;
                                                    i3 = 0;
                                                }
                                                alertDialog$Builder.n(linearLayout);
                                                M0 = M02;
                                                r14 = 0;
                                            } else {
                                                if (chat == null || !z) {
                                                    str = null;
                                                    str = null;
                                                    deVar.S = wi6.M0(2131745790, null);
                                                    if (!bf2.T(chat) || chat.megagroup) {
                                                        deVar.U = wi6.M0(2131745794, null);
                                                    } else {
                                                        deVar.U = wi6.M0(2131745795, null);
                                                    }
                                                } else {
                                                    deVar.S = wi6.M0(2131745779, null);
                                                    if (chatFull != null) {
                                                        TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                            str = null;
                                                            deVar.U = bm.W2(wi6.a0("ReportUnrelatedGroupText", null, 2131745778, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                        }
                                                    }
                                                    str = null;
                                                    deVar.U = wi6.M0(2131745777, null);
                                                }
                                                M0 = wi6.M0(2131745820, str);
                                                r9 = str;
                                                r14 = str;
                                            }
                                            final dj2[] dj2VarArr = r9;
                                            final long j3 = j2;
                                            alertDialog$Builder.j(M0, new vd() { // from class: ef
                                                @Override // vd
                                                public final void u(de deVar2, int i5) {
                                                    dj2 dj2Var2;
                                                    TLRPC.User user2 = TLRPC.User.this;
                                                    k5 k5Var = accountInstance;
                                                    if (user2 != null) {
                                                        pk7.u1(k5Var.a).u(user2.id);
                                                    }
                                                    dj2[] dj2VarArr2 = dj2VarArr;
                                                    long j4 = j3;
                                                    TLRPC.Chat chat2 = chat;
                                                    if (dj2VarArr2 == null || ((dj2Var2 = dj2VarArr2[0]) != null && dj2Var2.b())) {
                                                        pk7.u1(k5Var.a).C4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                    }
                                                    xm7 xm7Var2 = xm7Var;
                                                    if (dj2VarArr2 != null && !dj2VarArr2[1].b()) {
                                                        xm7Var2.a(0);
                                                        return;
                                                    }
                                                    if (chat2 == null) {
                                                        pk7.u1(k5Var.a).V(0, j4, false);
                                                    } else if (bf2.r0(chat2)) {
                                                        pk7.u1(k5Var.a).V(0, j4, false);
                                                    } else {
                                                        int i6 = k5Var.a;
                                                        pk7.u1(i6).d0(-j4, pk7.u1(i6).Z1(Long.valueOf(znc.h(i6).e())));
                                                    }
                                                    xm7Var2.a(1);
                                                }
                                            });
                                            alertDialog$Builder.g(wi6.M0(2131752564, r14), r14);
                                            eVar.showDialog(deVar);
                                            textView = (TextView) deVar.d(-1);
                                            if (textView == null) {
                                                r1c.X(textView, p0c.k7, r14);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        j2 = j;
                                    }
                                    z2 = true;
                                    de deVar2 = alertDialog$Builder.a;
                                    if (user == null) {
                                    }
                                    final dj2[] dj2VarArr2 = r9;
                                    final long j32 = j2;
                                    alertDialog$Builder.j(M0, new vd() { // from class: ef
                                        @Override // vd
                                        public final void u(de deVar22, int i5) {
                                            dj2 dj2Var2;
                                            TLRPC.User user2 = TLRPC.User.this;
                                            k5 k5Var = accountInstance;
                                            if (user2 != null) {
                                                pk7.u1(k5Var.a).u(user2.id);
                                            }
                                            dj2[] dj2VarArr22 = dj2VarArr2;
                                            long j4 = j32;
                                            TLRPC.Chat chat2 = chat;
                                            if (dj2VarArr22 == null || ((dj2Var2 = dj2VarArr22[0]) != null && dj2Var2.b())) {
                                                pk7.u1(k5Var.a).C4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                            }
                                            xm7 xm7Var2 = xm7Var;
                                            if (dj2VarArr22 != null && !dj2VarArr22[1].b()) {
                                                xm7Var2.a(0);
                                                return;
                                            }
                                            if (chat2 == null) {
                                                pk7.u1(k5Var.a).V(0, j4, false);
                                            } else if (bf2.r0(chat2)) {
                                                pk7.u1(k5Var.a).V(0, j4, false);
                                            } else {
                                                int i6 = k5Var.a;
                                                pk7.u1(i6).d0(-j4, pk7.u1(i6).Z1(Long.valueOf(znc.h(i6).e())));
                                            }
                                            xm7Var2.a(1);
                                        }
                                    });
                                    alertDialog$Builder.g(wi6.M0(2131752564, r14), r14);
                                    eVar.showDialog(deVar2);
                                    textView = (TextView) deVar2.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static boolean h(Context context, int i, long j, boolean z) {
                                    TLRPC.Chat M0;
                                    if (!qi3.y(j) || (M0 = pk7.u1(i).M0(Long.valueOf(-j))) == null || !M0.slowmode_enabled || bf2.N(M0)) {
                                        return false;
                                    }
                                    if (!z) {
                                        TLRPC.ChatFull N0 = pk7.u1(i).N0(M0.id);
                                        if (N0 == null) {
                                            N0 = en7.a0(i).H0(M0.id, bf2.T(M0), new CountDownLatch(1), false, false, 0);
                                        }
                                        if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                            z = true;
                                        }
                                    }
                                    if (!z) {
                                        return false;
                                    }
                                    K(context, M0.title, wi6.M0(2131744857, null)).o();
                                    return true;
                                }

                                public static void h0(zv1 zv1Var, fc7 fc7Var, long j, k0c k0cVar, an1 an1Var) {
                                    if (zv1Var.getParentActivity() == null || fc7Var == null) {
                                        return;
                                    }
                                    k5 accountInstance = zv1Var.getAccountInstance();
                                    TLRPC.User Z1 = j > 0 ? pk7.u1(accountInstance.a).Z1(Long.valueOf(j)) : null;
                                    TLRPC.Chat M0 = j < 0 ? pk7.u1(accountInstance.a).M0(Long.valueOf(-j)) : null;
                                    if (Z1 == null && M0 == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, zv1Var.getParentActivity());
                                    de deVar = alertDialog$Builder.a;
                                    deVar.N0 = false;
                                    deVar.O = new o1(an1Var, (byte) 3);
                                    deVar.S = wi6.M0(2131753678, null);
                                    byte b = 1;
                                    if (Z1 != null) {
                                        deVar.U = bm.W2(wi6.a0("BlockUserReplyAlert", null, 2131753672, moc.k(Z1, true)));
                                    } else {
                                        deVar.U = bm.W2(wi6.a0("BlockUserReplyAlert", null, 2131753672, M0.title));
                                    }
                                    LinearLayout linearLayout = new LinearLayout(zv1Var.getParentActivity());
                                    linearLayout.setOrientation(1);
                                    dj2[] dj2VarArr = {new dj2(1, k0cVar, zv1Var.getParentActivity())};
                                    dj2VarArr[0].setBackgroundDrawable(p0c.L0(false));
                                    dj2VarArr[0].setTag(0);
                                    dj2VarArr[0].e(wi6.M0(2131751458, null), "", true, false, false);
                                    dj2VarArr[0].setPadding(wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                    linearLayout.addView(dj2VarArr[0], n6f.o(-1, -2));
                                    dj2VarArr[0].setOnClickListener(new df(dj2VarArr, b));
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(wi6.M0(2131753681, null), new ei(Z1, accountInstance, zv1Var, M0, fc7Var, dj2VarArr, k0cVar));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    zv1Var.showDialog(deVar);
                                    TextView textView = (TextView) deVar.d(-1);
                                    if (textView != null) {
                                        r1c.X(textView, p0c.k7, null);
                                    }
                                }

                                public static de i(Activity activity, zj zjVar) {
                                    if (znc.c() < 2) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    de deVar = alertDialog$Builder.a;
                                    fd fdVar = deVar.J0;
                                    de[] deVarArr = new de[1];
                                    LinearLayout k = xu2.k(activity, 1);
                                    int i = 0;
                                    while (true) {
                                        byte b = 4;
                                        if (i >= 4) {
                                            deVar.S = wi6.M0(2131745255, null);
                                            alertDialog$Builder.n(k);
                                            alertDialog$Builder.j(wi6.M0(2131752564, null), null);
                                            deVarArr[0] = deVar;
                                            return deVar;
                                        }
                                        if (znc.h(i).f() != null) {
                                            l5 l5Var = new l5(activity, false);
                                            l5Var.f = i;
                                            TLRPC.User f = znc.h(i).f();
                                            ad0 ad0Var = l5Var.e;
                                            ad0Var.q(f);
                                            l5Var.a.l(yx2.m(0, f.first_name, f.last_name), false);
                                            mf0 mf0Var = l5Var.c;
                                            mf0Var.getImageReceiver().d = i;
                                            mf0Var.g(f, ad0Var);
                                            l5Var.d.setVisibility(4);
                                            l5Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                                            l5Var.setBackgroundDrawable(p0c.L0(false));
                                            k.addView(l5Var, n6f.o(-1, 50));
                                            l5Var.setOnClickListener(new c0(deVarArr, fdVar, zjVar, b));
                                        }
                                        i++;
                                    }
                                }

                                public static void i0(Context context, int i, long j) {
                                    ry0 g = nu9.g(1, null, context, false);
                                    LinearLayout i2 = nu9.i(context, 1);
                                    i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setClipChildren(false);
                                    frameLayout.setClipToPadding(false);
                                    i2.addView(frameLayout, n6f.t(-1, 92, 17, 0, 0, 0, 0));
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    ImageView imageView = new ImageView(context);
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    imageView.setImageResource(R.drawable.story_link);
                                    imageView.setScaleX(2.0f);
                                    imageView.setScaleY(2.0f);
                                    frameLayout2.addView(imageView, n6f.e(-1, -1, 17));
                                    int M = bm.M(80.0f);
                                    int i3 = p0c.xi;
                                    ShapeDrawable I = p0c.I(M, p0c.v0(null, i3, false));
                                    n1c M2 = r1c.M(i3);
                                    frameLayout2.setBackground(I);
                                    r1c.j(frameLayout2, I, M2, null, null);
                                    frameLayout.addView(frameLayout2, n6f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                    TextView textView = new TextView(context);
                                    int i4 = p0c.A6;
                                    xu2.s(textView, i4, null, 1, 20.0f);
                                    textView.setText(wi6.M0(2131752599, null));
                                    textView.setGravity(17);
                                    TextView j2 = nu9.j(i2, textView, n6f.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                    r1c.X(j2, i4, null);
                                    j2.setTextSize(1, 14.0f);
                                    nu9.r(null, null, 2131752600, new Object[]{qi3.k(i, j)}, j2);
                                    j2.setGravity(17);
                                    i2.addView(j2, n6f.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                    l61 l61Var = new l61(null, context, true);
                                    l61Var.i(wi6.M0(2131752601, null), false, true);
                                    i2.addView(l61Var, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                    g.N = i2;
                                    l61Var.setOnClickListener(new di(i, l61Var, g, j));
                                    g.F();
                                    g.show();
                                }

                                public static de j(Context context, k0c k0cVar) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                                    String M0 = wi6.M0(2131754228, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.U = M0;
                                    int i = p0c.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, p0c.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.j(wi6.M0(2131746893, null), new kh(context, (byte) 0));
                                    alertDialog$Builder.g(wi6.M0(2131751728, null), null);
                                    return deVar;
                                }

                                public static void j0(String str, e eVar) {
                                    if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    int intValue = Utilities.z(str).intValue();
                                    String G = intValue < 60 ? wi6.G(intValue, "Seconds", new Object[0]) : wi6.G(intValue / 60, "Minutes", new Object[0]);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = wi6.M0(R.string.AppName, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.a0("FloodWaitTime", null, 2131750637, G);
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    eVar.showDialog(deVar, true, null);
                                }

                                public static void k(Context context, k0c k0cVar, bk bkVar) {
                                    int v0;
                                    int v02;
                                    int v03;
                                    int v04;
                                    int v05;
                                    if (context == null) {
                                        return;
                                    }
                                    int i = p0c.d5;
                                    if (k0cVar != null) {
                                        v0 = k0cVar.f(i);
                                        v02 = k0cVar.f(p0c.b5);
                                        k0cVar.f(p0c.sj);
                                        k0cVar.f(p0c.wj);
                                        k0cVar.f(p0c.y8);
                                        k0cVar.f(p0c.A8);
                                        k0cVar.f(p0c.c6);
                                        v03 = k0cVar.f(p0c.Bi);
                                        v04 = k0cVar.f(p0c.xi);
                                        v05 = k0cVar.f(p0c.zi);
                                    } else {
                                        v0 = p0c.v0(null, i, false);
                                        v02 = p0c.v0(null, p0c.b5, false);
                                        p0c.v0(null, p0c.sj, false);
                                        p0c.v0(null, p0c.wj, false);
                                        p0c.v0(null, p0c.y8, false);
                                        p0c.v0(null, p0c.A8, false);
                                        p0c.v0(null, p0c.c6, false);
                                        v03 = p0c.v0(null, p0c.Bi, false);
                                        v04 = p0c.v0(null, p0c.xi, false);
                                        v05 = p0c.v0(null, p0c.zi, false);
                                    }
                                    int i2 = v04;
                                    int i3 = v05;
                                    int i4 = v02;
                                    int i5 = v03;
                                    mnd mndVar = new mnd(context, k0cVar);
                                    Object obj = mndVar.b;
                                    ((ry0) obj).u0 = false;
                                    int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                    kj kjVar = new kj(context, k0cVar, iArr);
                                    kjVar.setMinValue(0);
                                    kjVar.setMaxValue(16);
                                    kjVar.setTextColor(v0);
                                    kjVar.setValue(0);
                                    byte b = 0;
                                    kjVar.setFormatter(new jh(iArr, b));
                                    lj ljVar = new lj(context, kjVar, b);
                                    boolean z = true;
                                    ljVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    ljVar.addView(frameLayout, n6f.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(wi6.M0(2131753863, null));
                                    textView.setTextColor(v0);
                                    xu2.r(textView, 1, 20.0f);
                                    frameLayout.addView(textView, n6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 9));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    ljVar.addView(linearLayout, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    mj mjVar = new mj(context, z, z, false, (byte) 0);
                                    linearLayout.addView(kjVar, n6f.l(1.0f, 0, xw7.s4));
                                    mjVar.setPadding(0, 0, 0, 0);
                                    mjVar.setGravity(17);
                                    mjVar.setTextColor(i5);
                                    mjVar.setTextSize(bm.M(14.0f));
                                    mjVar.setTypeface(bm.o());
                                    int M = bm.M(8.0f);
                                    mjVar.setBackgroundDrawable(p0c.h0(M, M, M, M, i2, i3, i3));
                                    ljVar.addView(mjVar, n6f.t(-1, 48, 83, 16, 15, 16, 16));
                                    mjVar.setText(wi6.M0(2131751390, null));
                                    kjVar.setOnValueChangedListener(new m0(mjVar, (byte) 15));
                                    mjVar.setOnClickListener(new wg((Object) iArr, (Object) kjVar, (Object) bkVar, (Object) mndVar, (byte) 1));
                                    ry0 ry0Var = (ry0) obj;
                                    ry0Var.N = ljVar;
                                    ry0Var.show();
                                    ry0Var.p0(i4);
                                    ry0Var.G(i4);
                                }

                                public static void k0(Context context, k0c k0cVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                    TLObject d2 = pk7.u1(i).d2(j);
                                    LinearLayout i2 = nu9.i(context, 1);
                                    i2.addView(new o5b(context, starGift, d2), n6f.t(-1, -2, 48, 0, -4, 0, 0));
                                    TextView textView = new TextView(context);
                                    r1c.X(textView, p0c.d5, k0cVar);
                                    textView.setTextSize(1, 16.0f);
                                    nu9.r(null, null, 2131749295, new Object[]{qi3.G(null, null, d2)}, textView);
                                    i2.addView(textView, n6f.t(-1, -2, 48, 24, 0, 24, 4));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                                    alertDialog$Builder.n(i2);
                                    alertDialog$Builder.j(wi6.M0(2131749296, null), new oe(runnable, (byte) 1));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    alertDialog$Builder.o();
                                }

                                public static mnd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, cqc cqcVar, Runnable runnable, boolean z, boolean z2, k0c k0cVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    mnd mndVar = new mnd(context, k0cVar);
                                    Object obj = mndVar.b;
                                    byte b = 0;
                                    ((ry0) obj).u0 = false;
                                    uz7 uz7Var = new uz7(context, k0cVar);
                                    uz7Var.setTextOffset(bm.M(10.0f));
                                    uz7Var.setItemCount(5);
                                    uz7 uz7Var2 = new uz7(context, k0cVar);
                                    uz7Var2.setItemCount(5);
                                    uz7Var2.setTextOffset(-bm.M(10.0f));
                                    uz7 uz7Var3 = new uz7(context, k0cVar);
                                    uz7Var3.setItemCount(5);
                                    uz7Var3.setTextOffset(-bm.M(24.0f));
                                    cj cjVar = new cj(context, uz7Var, uz7Var2, uz7Var3);
                                    cjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    cjVar.addView(frameLayout, n6f.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    xu2.s(textView, p0c.d5, k0cVar, 1, 20.0f);
                                    frameLayout.addView(textView, n6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 1));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setGravity(17);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    cjVar.addView(linearLayout, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    int i = calendar.get(1) - 149;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(5);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(1);
                                    int i5 = i4 + 1;
                                    se seVar = new se(uz7Var3, i5, uz7Var, uz7Var2, i4, i3, i2);
                                    System.currentTimeMillis();
                                    dj djVar = new dj(context);
                                    linearLayout.addView(uz7Var, n6f.l(0.25f, 0, xw7.s4));
                                    uz7Var.setMinValue(1);
                                    uz7Var.setMaxValue(31);
                                    uz7Var.setWrapSelectorWheel(false);
                                    uz7Var.setFormatter(new e((byte) 16));
                                    m0 m0Var = new m0(seVar, (byte) 9);
                                    uz7Var.setOnScrollListener(m0Var);
                                    uz7Var2.setMinValue(0);
                                    uz7Var2.setMaxValue(11);
                                    uz7Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(uz7Var2, n6f.l(0.5f, 0, xw7.s4));
                                    uz7Var2.setFormatter(new e((byte) 17));
                                    uz7Var2.setOnScrollListener(m0Var);
                                    uz7Var3.setMinValue(i);
                                    uz7Var3.setMaxValue(i5);
                                    uz7Var3.setWrapSelectorWheel(false);
                                    uz7Var3.setFormatter(new te(i5, b));
                                    linearLayout.addView(uz7Var3, n6f.l(0.25f, 0, xw7.s4));
                                    uz7Var3.setOnScrollListener(m0Var);
                                    if (tL_birthday != null) {
                                        uz7Var.setValue(tL_birthday.day);
                                        uz7Var2.setValue(tL_birthday.month - 1);
                                        if ((tL_birthday.flags & 1) != 0) {
                                            uz7Var3.setValue(tL_birthday.year);
                                        } else {
                                            uz7Var3.setValue(i5);
                                        }
                                    } else {
                                        uz7Var.setValue(calendar.get(5));
                                        uz7Var2.setValue(calendar.get(2));
                                        uz7Var3.setValue(i5);
                                    }
                                    seVar.run();
                                    if (runnable != null) {
                                        FrameLayout frameLayout2 = new FrameLayout(context);
                                        ud6 ud6Var = new ud6(context, null);
                                        ud6Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                                        ud6Var.setTextSize(1, 13.0f);
                                        r1c.X(ud6Var, p0c.k5, k0cVar);
                                        r1c.G(ud6Var, p0c.Rc, k0cVar);
                                        ud6Var.setGravity(17);
                                        frameLayout2.addView(ud6Var, n6f.e(-2, -2, 17));
                                        cjVar.addView(frameLayout2, n6f.o(-1, -2));
                                        int i6 = znc.t0;
                                        be beVar = new be(i6, (Object) ud6Var, (byte) 1);
                                        beVar.run();
                                        xw7.f(i6).h(frameLayout2, xw7.m0, new ah2(beVar, (byte) 3));
                                        yx2.r(i6).D(false);
                                    }
                                    if (z) {
                                        l61 l61Var = new l61(k0cVar, context, false);
                                        l61Var.i(wi6.M0(2131751626, null), false, true);
                                        l61Var.setOnClickListener(new ue(uz7Var3, i5, seVar, b));
                                        cjVar.addView(l61Var, n6f.t(-1, 48, 83, 16, 15, 16, 4));
                                    }
                                    djVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                    djVar.setGravity(17);
                                    r1c.X(djVar, p0c.Bi, k0cVar);
                                    djVar.setTextSize(1, 14.0f);
                                    djVar.setTypeface(bm.o());
                                    djVar.setText(str2);
                                    int M = bm.M(24.0f);
                                    int i7 = p0c.xi;
                                    int u0 = p0c.u0(i7, k0cVar);
                                    int i8 = p0c.zi;
                                    int u02 = p0c.u0(i8, k0cVar);
                                    tx9 h0 = p0c.h0(M, M, M, M, u0, u02, u02);
                                    n1c M2 = r1c.M(i7);
                                    n1c M3 = r1c.M(i8);
                                    djVar.setBackground(h0);
                                    r1c.j(djVar, h0, M2, M3, k0cVar);
                                    bdf.b(djVar, 0.02f, 1.2f);
                                    cjVar.addView(djVar, n6f.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                    djVar.setOnClickListener(new ve(uz7Var, uz7Var2, uz7Var3, i5, mndVar, cqcVar));
                                    if (z2) {
                                        l61 l61Var2 = new l61(k0cVar, context, false);
                                        l61Var2.i(wi6.M0(2131753701, null), false, true);
                                        l61Var2.f();
                                        l61Var2.setOnClickListener(new t(mndVar, cqcVar, (byte) 12));
                                        cjVar.addView(l61Var2, n6f.t(-1, 48, 83, 16, 4, 16, 16));
                                    }
                                    ((ry0) obj).N = cjVar;
                                    return mndVar;
                                }

                                public static void l0(Context context, k0c k0cVar, String str, boolean z, final vpc vpcVar) {
                                    if (bm.G1(context)) {
                                        final byte b = 1;
                                        final de[] deVarArr = new de[1];
                                        final byte b2 = 0;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                                        String M0 = wi6.M0(2131747372, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(str);
                                        textView.setTextSize(1, 14.0f);
                                        int i = p0c.d5;
                                        r1c.X(textView, i, k0cVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
                                        ShapeDrawable Z = p0c.Z(bm.M(22.0f), p0c.p1(0.06f, p0c.u0(i, k0cVar)));
                                        n1c K = r1c.K(0.06f, i);
                                        textView.setBackground(Z);
                                        r1c.j(textView, Z, K, null, k0cVar);
                                        final dj2 dj2Var = new dj2(1, k0cVar, context);
                                        dj2Var.setMultiline(true);
                                        dj2Var.getTextView().getLayoutParams().width = -1;
                                        dj2Var.getTextView().setSingleLine(false);
                                        dj2Var.getTextView().setMaxLines(3);
                                        dj2Var.getTextView().setTextSize(1, 16.0f);
                                        dj2Var.e(wi6.M0(z ? 2131752852 : 2131752851, null), "", false, false, false);
                                        dj2Var.setOnClickListener(new le(dj2Var, b2));
                                        LinearLayout linearLayout = new LinearLayout(context);
                                        linearLayout.setOrientation(1);
                                        linearLayout.addView(textView, n6f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        linearLayout.addView(dj2Var, n6f.t(-1, -2, 3, 8, 6, 8, 4));
                                        alertDialog$Builder.n(linearLayout);
                                        deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
                                        alertDialog$Builder.j(wi6.M0(2131747410, null), new vd() { // from class: me
                                            @Override // vd
                                            public final void u(de deVar2, int i2) {
                                                byte b3 = b2;
                                                de[] deVarArr2 = deVarArr;
                                                dj2 dj2Var2 = dj2Var;
                                                vpc vpcVar2 = vpcVar;
                                                switch (b3) {
                                                    case 0:
                                                        vpcVar2.a(Boolean.TRUE, Boolean.valueOf(dj2Var2.b()));
                                                        de deVar3 = deVarArr2[0];
                                                        if (deVar3 != null) {
                                                            deVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vpcVar2.a(Boolean.FALSE, Boolean.valueOf(dj2Var2.b()));
                                                        de deVar4 = deVarArr2[0];
                                                        if (deVar4 != null) {
                                                            deVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), new vd() { // from class: me
                                            @Override // vd
                                            public final void u(de deVar2, int i2) {
                                                byte b3 = b;
                                                de[] deVarArr2 = deVarArr;
                                                dj2 dj2Var2 = dj2Var;
                                                vpc vpcVar2 = vpcVar;
                                                switch (b3) {
                                                    case 0:
                                                        vpcVar2.a(Boolean.TRUE, Boolean.valueOf(dj2Var2.b()));
                                                        de deVar3 = deVarArr2[0];
                                                        if (deVar3 != null) {
                                                            deVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vpcVar2.a(Boolean.FALSE, Boolean.valueOf(dj2Var2.b()));
                                                        de deVar4 = deVarArr2[0];
                                                        if (deVar4 != null) {
                                                            deVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        deVarArr[0] = alertDialog$Builder.o();
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:20:0x0100  */
                                /* JADX WARN: Removed duplicated region for block: B:23:0x014f  */
                                /* JADX WARN: Removed duplicated region for block: B:26:0x015a  */
                                /* JADX WARN: Removed duplicated region for block: B:29:0x0160  */
                                /* JADX WARN: Removed duplicated region for block: B:32:0x017b  */
                                /* JADX WARN: Removed duplicated region for block: B:35:0x0182  */
                                /* JADX WARN: Removed duplicated region for block: B:38:0x0188  */
                                /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
                                /* JADX WARN: Removed duplicated region for block: B:44:0x01cd  */
                                /* JADX WARN: Removed duplicated region for block: B:47:0x020c  */
                                /* JADX WARN: Removed duplicated region for block: B:50:0x0219  */
                                /* JADX WARN: Removed duplicated region for block: B:54:0x0256  */
                                /* JADX WARN: Removed duplicated region for block: B:57:0x0265  */
                                /* JADX WARN: Removed duplicated region for block: B:58:0x021f  */
                                /* JADX WARN: Removed duplicated region for block: B:59:0x0211  */
                                /* JADX WARN: Removed duplicated region for block: B:60:0x01a3  */
                                /* JADX WARN: Removed duplicated region for block: B:61:0x0184  */
                                /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
                                /* JADX WARN: Removed duplicated region for block: B:63:0x0162  */
                                /* JADX WARN: Removed duplicated region for block: B:64:0x015c  */
                                /* JADX WARN: Removed duplicated region for block: B:65:0x0151  */
                                /* JADX WARN: Removed duplicated region for block: B:66:0x0102  */
                                /* JADX WARN: Type inference failed for: r8v7 */
                                /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String, k0c, vd] */
                                /* JADX WARN: Type inference failed for: r8v9 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                    dj2[] dj2VarArr;
                                    dj2 dj2Var;
                                    ?? r8;
                                    if (eVar == null) {
                                        return;
                                    }
                                    Context context = eVar.getContext();
                                    dj2[] dj2VarArr2 = new dj2[1];
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    xj xjVar = new xj(context, null);
                                    xw7.i(xjVar);
                                    r1c.X(xjVar, p0c.d5, null);
                                    r1c.G(xjVar, p0c.Rc, null);
                                    xjVar.setTextSize(1, 16.0f);
                                    xjVar.setGravity((wi6.a0 ? 5 : 3) | 48);
                                    yj yjVar = new yj(context, dj2VarArr2);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.H = (byte) 6;
                                    alertDialog$Builder.n(yjVar);
                                    ad0 ad0Var = new ad0((k0c) null);
                                    ad0Var.s(bm.M(18.0f));
                                    mf0 mf0Var = new mf0(context);
                                    mf0Var.setRoundRadius(bm.M(20.0f));
                                    yjVar.addView(mf0Var, n6f.d(40, 40.0f, (wi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    xxa xxaVar = new xxa(context);
                                    r1c.W(xxaVar, p0c.y8, null);
                                    xxaVar.setTextSize(20);
                                    xxaVar.setTypeface(bm.o());
                                    xxaVar.setGravity((wi6.a0 ? 5 : 3) | 16);
                                    xxaVar.setEllipsizeByGradient(true);
                                    xxaVar.l(user.first_name, false);
                                    if (user.scam) {
                                        xxaVar.i(p0c.d1);
                                    } else if (user.fake) {
                                        xxaVar.i(p0c.e1);
                                    } else if (user.verified) {
                                        Drawable e = o40.e(context, R.drawable.verified_area);
                                        int i = p0c.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        r1c.x(xxaVar, e, i, null, mode);
                                        Drawable e2 = o40.e(context, R.drawable.verified_check);
                                        dj2VarArr = dj2VarArr2;
                                        r1c.x(xxaVar, e2, p0c.u9, null, mode);
                                        xxaVar.i(new jp2(e, e2));
                                        TextView textView = new TextView(context);
                                        r1c.X(textView, p0c.g5, null);
                                        byte b = 1;
                                        vu8.x(textView, 1, 14.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((!wi6.a0 ? 5 : 3) | 16);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setOnClickListener(new ne(user, eVar, alertDialog$Builder, b));
                                        SpannableString valueOf = SpannableString.valueOf(wi6.M0(2131747997, null).concat("  "));
                                        gp2 gp2Var = new gp2(R.drawable.attach_arrow_right, 0);
                                        gp2Var.n = 1;
                                        gp2Var.c(bm.M(10.0f));
                                        valueOf.setSpan(gp2Var, valueOf.length() - 1, valueOf.length(), 33);
                                        textView.setText(valueOf);
                                        boolean z = wi6.a0;
                                        yjVar.addView(xxaVar, n6f.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                        boolean z2 = wi6.a0;
                                        yjVar.addView(textView, n6f.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                        yjVar.addView(xjVar, n6f.d(-2, -2.0f, (!wi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                        atomicBoolean.set(true);
                                        dj2Var = new dj2(1, eVar.getResourceProvider(), context);
                                        dj2VarArr[0] = dj2Var;
                                        if (!dj2Var.I) {
                                            dg1 dg1Var = dj2Var.c;
                                            dg1Var.setLines(3);
                                            dg1Var.setMaxLines(3);
                                            dg1Var.setSingleLine(false);
                                        }
                                        dj2VarArr[0].setBackgroundDrawable(p0c.L0(false));
                                        dj2VarArr[0].e(bm.W2(wi6.a0(null, null, 2131747373, moc.r(user))), "", true, false, false);
                                        dj2VarArr[0].setPadding(!wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, !wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                        dj2VarArr[0].c(true, false);
                                        yjVar.addView(dj2VarArr[0], n6f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        dj2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 9));
                                        if (moc.B(user)) {
                                            r8 = 0;
                                            ad0Var.p = 1.0f;
                                            eVar.getCurrentAccount();
                                            ad0Var.q(user);
                                            mf0Var.g(user, ad0Var);
                                        } else {
                                            ad0Var.p = 0.8f;
                                            ad0Var.f(12);
                                            r8 = 0;
                                            mf0Var.n(null, null, ad0Var, user);
                                        }
                                        alertDialog$Builder.j(wi6.M0(2131744396, r8), new oe(runnable, (byte) 2));
                                        alertDialog$Builder.g(wi6.M0(2131752564, r8), r8);
                                        eVar.showDialog(deVar);
                                        xjVar.setText(bm.R2(wi6.M0(2131752871, r8), -1, 0, new qe(deVar, context, (byte) 1), r8));
                                    }
                                    dj2VarArr = dj2VarArr2;
                                    TextView textView2 = new TextView(context);
                                    r1c.X(textView2, p0c.g5, null);
                                    byte b2 = 1;
                                    vu8.x(textView2, 1, 14.0f, 1, 1);
                                    textView2.setSingleLine(true);
                                    textView2.setGravity((!wi6.a0 ? 5 : 3) | 16);
                                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                                    textView2.setOnClickListener(new ne(user, eVar, alertDialog$Builder, b2));
                                    SpannableString valueOf2 = SpannableString.valueOf(wi6.M0(2131747997, null).concat("  "));
                                    gp2 gp2Var2 = new gp2(R.drawable.attach_arrow_right, 0);
                                    gp2Var2.n = 1;
                                    gp2Var2.c(bm.M(10.0f));
                                    valueOf2.setSpan(gp2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                    textView2.setText(valueOf2);
                                    boolean z3 = wi6.a0;
                                    yjVar.addView(xxaVar, n6f.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                    boolean z22 = wi6.a0;
                                    yjVar.addView(textView2, n6f.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                    yjVar.addView(xjVar, n6f.d(-2, -2.0f, (!wi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    dj2Var = new dj2(1, eVar.getResourceProvider(), context);
                                    dj2VarArr[0] = dj2Var;
                                    if (!dj2Var.I) {
                                    }
                                    dj2VarArr[0].setBackgroundDrawable(p0c.L0(false));
                                    dj2VarArr[0].e(bm.W2(wi6.a0(null, null, 2131747373, moc.r(user))), "", true, false, false);
                                    dj2VarArr[0].setPadding(!wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, !wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                    dj2VarArr[0].c(true, false);
                                    yjVar.addView(dj2VarArr[0], n6f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    dj2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 9));
                                    if (moc.B(user)) {
                                    }
                                    alertDialog$Builder.j(wi6.M0(2131744396, r8), new oe(runnable, (byte) 2));
                                    alertDialog$Builder.g(wi6.M0(2131752564, r8), r8);
                                    eVar.showDialog(deVar);
                                    xjVar.setText(bm.R2(wi6.M0(2131752871, r8), -1, 0, new qe(deVar, context, (byte) 1), r8));
                                }

                                public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, r11 r11Var, TLRPC.WebPage webPage, k0c k0cVar) {
                                    if (bm.G1(context)) {
                                        String scheme = str == null ? null : Uri.parse(str).getScheme();
                                        if (s11.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                            s11.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), r11Var, null, false, true, false, false);
                                            return;
                                        }
                                        String d = s11.d(str, z);
                                        yg2 yg2Var = new yg2(context, str, j, z2, r11Var);
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                                        String M0 = wi6.M0(2131747372, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(d);
                                        textView.setTextSize(1, 14.0f);
                                        int i = p0c.d5;
                                        r1c.X(textView, i, k0cVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
                                        ShapeDrawable Z = p0c.Z(bm.M(22.0f), p0c.p1(0.06f, p0c.u0(i, k0cVar)));
                                        n1c K = r1c.K(0.06f, i);
                                        textView.setBackground(Z);
                                        r1c.j(textView, Z, K, null, k0cVar);
                                        LinearLayout i2 = nu9.i(context, 1);
                                        i2.addView(textView, n6f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        int i3 = kcd.f;
                                        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                            kcd kcdVar = new kcd(context, k0cVar);
                                            kcdVar.setWebPage(webPage);
                                            i2.addView(kcdVar, n6f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                        }
                                        alertDialog$Builder.n(i2);
                                        deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
                                        alertDialog$Builder.j(wi6.M0(2131747410, null), new m0(yg2Var, (byte) 16));
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                        alertDialog$Builder.o();
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r5v17 */
                                /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String, k0c, vd] */
                                /* JADX WARN: Type inference failed for: r5v21 */
                                public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                    ?? r5;
                                    Context context = eVar.getContext();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    tj tjVar = new tj(context, null);
                                    xw7.i(tjVar);
                                    r1c.X(tjVar, p0c.d5, null);
                                    r1c.G(tjVar, p0c.Rc, null);
                                    tjVar.setTextSize(1, 16.0f);
                                    tjVar.setGravity((wi6.a0 ? 5 : 3) | 48);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.H = (byte) 6;
                                    alertDialog$Builder.n(frameLayout);
                                    ad0 ad0Var = new ad0((k0c) null);
                                    ad0Var.s(bm.M(18.0f));
                                    mf0 mf0Var = new mf0(context);
                                    mf0Var.setRoundRadius(bm.M(20.0f));
                                    frameLayout.addView(mf0Var, n6f.d(40, 40.0f, (wi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    xxa xxaVar = new xxa(context);
                                    r1c.W(xxaVar, p0c.y8, null);
                                    xxaVar.setTextSize(20);
                                    xxaVar.setTypeface(bm.o());
                                    xxaVar.setGravity((wi6.a0 ? 5 : 3) | 16);
                                    xxaVar.setEllipsizeByGradient(true);
                                    xxaVar.l(user.first_name, false);
                                    if (user.scam) {
                                        xxaVar.i(p0c.d1);
                                    } else if (user.fake) {
                                        xxaVar.i(p0c.e1);
                                    } else if (user.verified) {
                                        Drawable e = o40.e(context, R.drawable.verified_area);
                                        int i = p0c.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        r1c.x(xxaVar, e, i, null, mode);
                                        Drawable e2 = o40.e(context, R.drawable.verified_check);
                                        r1c.x(xxaVar, e2, p0c.u9, null, mode);
                                        xxaVar.i(new jp2(e, e2));
                                    }
                                    TextView textView = new TextView(context);
                                    r1c.X(textView, p0c.g5, null);
                                    vu8.x(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((wi6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new ne(user, eVar, alertDialog$Builder, (byte) 0));
                                    SpannableString valueOf = SpannableString.valueOf(wi6.M0(2131747997, null).concat("  "));
                                    gp2 gp2Var = new gp2(R.drawable.attach_arrow_right, 0);
                                    gp2Var.n = 1;
                                    gp2Var.c(bm.M(10.0f));
                                    valueOf.setSpan(gp2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = wi6.a0;
                                    frameLayout.addView(xxaVar, n6f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                    boolean z2 = wi6.a0;
                                    frameLayout.addView(textView, n6f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(tjVar, n6f.d(-2, -2.0f, (wi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    if (moc.B(user)) {
                                        ad0Var.p = 0.8f;
                                        ad0Var.f(12);
                                        r5 = 0;
                                        mf0Var.n(null, null, ad0Var, user);
                                    } else {
                                        r5 = 0;
                                        ad0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        ad0Var.q(user);
                                        mf0Var.g(user, ad0Var);
                                    }
                                    byte b = 0;
                                    alertDialog$Builder.j(wi6.M0(2131744396, r5), new oe(runnable, b));
                                    alertDialog$Builder.g(wi6.M0(2131752564, r5), r5);
                                    eVar.showDialog(deVar, false, new pe(runnable2, b));
                                    tjVar.setText(bm.R2(wi6.M0(2131752871, r5), -1, 0, new qe(deVar, context, b), r5));
                                }

                                public static void n0(e eVar, String str, boolean z, boolean z2) {
                                    o0(eVar, str, z, true, z2, false, null, null, null);
                                }

                                public static mnd o(Activity activity, xm7 xm7Var, k0c k0cVar) {
                                    if (activity == null) {
                                        return null;
                                    }
                                    mnd mndVar = new mnd(activity, k0cVar);
                                    Object obj = mndVar.b;
                                    ((ry0) obj).u0 = false;
                                    uz7 uz7Var = new uz7(activity, k0cVar);
                                    uz7Var.setTextOffset(bm.M(10.0f));
                                    uz7Var.setItemCount(5);
                                    uz7 uz7Var2 = new uz7(activity, k0cVar);
                                    uz7Var2.setItemCount(5);
                                    uz7Var2.setTextOffset(-bm.M(10.0f));
                                    uz7 uz7Var3 = new uz7(activity, k0cVar);
                                    uz7Var3.setItemCount(5);
                                    uz7Var3.setTextOffset(-bm.M(24.0f));
                                    ui uiVar = new ui(activity, uz7Var, uz7Var2, uz7Var3, (byte) 6);
                                    uiVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(activity);
                                    uiVar.addView(frameLayout, n6f.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(activity);
                                    textView.setText(wi6.M0(2131752088, null));
                                    xu2.s(textView, p0c.d5, k0cVar, 1, 20.0f);
                                    frameLayout.addView(textView, n6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 10));
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    uiVar.addView(linearLayout, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    System.currentTimeMillis();
                                    ac acVar = new ac(activity, (byte) 7);
                                    linearLayout.addView(uz7Var, n6f.l(0.25f, 0, xw7.s4));
                                    uz7Var.setMinValue(1);
                                    uz7Var.setMaxValue(31);
                                    uz7Var.setWrapSelectorWheel(false);
                                    uz7Var.setFormatter(new vg((byte) 11));
                                    lg lgVar = new lg(uz7Var, uz7Var2, uz7Var3, (byte) 2);
                                    uz7Var.setOnValueChangedListener(lgVar);
                                    uz7Var2.setMinValue(0);
                                    uz7Var2.setMaxValue(11);
                                    uz7Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(uz7Var2, n6f.l(0.5f, 0, xw7.s4));
                                    uz7Var2.setFormatter(new vg((byte) 12));
                                    uz7Var2.setOnValueChangedListener(lgVar);
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(1375315200000L);
                                    int i = calendar.get(1);
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(1);
                                    uz7Var3.setMinValue(i);
                                    uz7Var3.setMaxValue(i2);
                                    uz7Var3.setWrapSelectorWheel(false);
                                    uz7Var3.setFormatter(new vg((byte) 13));
                                    linearLayout.addView(uz7Var3, n6f.l(0.25f, 0, xw7.s4));
                                    uz7Var3.setOnValueChangedListener(lgVar);
                                    uz7Var.setValue(31);
                                    uz7Var2.setValue(12);
                                    uz7Var3.setValue(i2);
                                    b(uz7Var, uz7Var2, uz7Var3);
                                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    r1c.X(acVar, p0c.Bi, k0cVar);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(bm.o());
                                    acVar.setText(wi6.M0(2131748737, null));
                                    int M = bm.M(8.0f);
                                    int i3 = p0c.xi;
                                    int u0 = p0c.u0(i3, k0cVar);
                                    int i4 = p0c.zi;
                                    int u02 = p0c.u0(i4, k0cVar);
                                    tx9 h0 = p0c.h0(M, M, M, M, u0, u02, u02);
                                    n1c M2 = r1c.M(i3);
                                    n1c M3 = r1c.M(i4);
                                    acVar.setBackground(h0);
                                    r1c.j(acVar, h0, M2, M3, k0cVar);
                                    uiVar.addView(acVar, n6f.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new rg(uz7Var, uz7Var2, uz7Var3, calendar, xm7Var, mndVar, (byte) 2));
                                    ((ry0) obj).N = uiVar;
                                    return mndVar;
                                }

                                public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, r11 r11Var, TLRPC.WebPage webPage, k0c k0cVar) {
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof zv1 ? ((zv1) eVar).A8 : 0L, r11Var, webPage, k0cVar);
                                }

                                public static void p(e eVar, TLRPC.User user, boolean z) {
                                    String M0;
                                    String a0;
                                    if (eVar.getParentActivity() == null || user == null || moc.z(user) || znc.h(eVar.getCurrentAccount()).e() == user.id) {
                                        return;
                                    }
                                    eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                    byte b = 0;
                                    if (z) {
                                        M0 = wi6.M0(2131743086, null);
                                        a0 = wi6.a0("VideoCallAlert", null, 2131743087, moc.r(user));
                                    } else {
                                        M0 = wi6.M0(2131752606, null);
                                        a0 = wi6.a0("CallAlert", null, 2131752607, moc.r(user));
                                    }
                                    pi piVar = new pi(parentActivity);
                                    xw7.i(piVar);
                                    r1c.X(piVar, p0c.d5, null);
                                    piVar.setTextSize(1, 16.0f);
                                    piVar.setGravity((wi6.a0 ? 5 : 3) | 48);
                                    piVar.setText(bm.W2(a0));
                                    ad0 ad0Var = new ad0((k0c) null);
                                    ad0Var.s(bm.M(12.0f));
                                    ad0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    ad0Var.q(user);
                                    mf0 mf0Var = new mf0(parentActivity);
                                    mf0Var.setRoundRadius(bm.M(20.0f));
                                    mf0Var.g(user, ad0Var);
                                    frameLayout.addView(mf0Var, n6f.d(40, 40.0f, (wi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    TextView textView = new TextView(parentActivity);
                                    xu2.s(textView, p0c.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((wi6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(M0);
                                    boolean z2 = wi6.a0;
                                    frameLayout.addView(textView, n6f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(piVar, n6f.d(-2, -2.0f, (wi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                    alertDialog$Builder.n(frameLayout);
                                    alertDialog$Builder.j(wi6.M0(2131752609, null), new vh(eVar, user, z, b));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    eVar.showDialog(alertDialog$Builder.a);
                                }

                                public static void p0(Activity activity, int i, Runnable runnable, boolean z, k0c k0cVar) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    int i2 = pk7.u1(i).i3;
                                    if ((i2 & 1) != 0) {
                                        o40.t(null, 2131748355, arrayList, 0, arrayList2);
                                    }
                                    if ((i2 & 2) != 0) {
                                        o40.t(null, 2131748357, arrayList, 1, arrayList2);
                                    }
                                    if ((i2 & 4) != 0) {
                                        o40.t(null, 2131748353, arrayList, 3, arrayList2);
                                    }
                                    arrayList.add(wi6.M0(2131748356, null));
                                    byte b = 2;
                                    arrayList2.add(2);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
                                    alertDialog$Builder.a.S = wi6.M0(2131748354, null);
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                        kd9 kd9Var = new kd9(activity, k0cVar);
                                        kd9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                                        kd9Var.setTag(Integer.valueOf(i3));
                                        a(kd9Var, p0c.a7, p0c.y5, null);
                                        kd9Var.b((CharSequence) arrayList.get(i3), hqa.j0 == ((Integer) arrayList2.get(i3)).intValue());
                                        int i4 = p0c.c6;
                                        tx9 d0 = p0c.d0(p0c.v0(null, i4, false), 2, -1);
                                        n1c M = r1c.M(i4);
                                        kd9Var.setBackground(d0);
                                        r1c.j(kd9Var, d0, null, M, null);
                                        linearLayout.addView(kd9Var);
                                        kd9Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, b));
                                    }
                                    if (!z) {
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    }
                                    de o = alertDialog$Builder.o();
                                    if (z) {
                                        o.setCanceledOnTouchOutside(false);
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                                
                                    if (bf2.p0(r35) == false) goto L60;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                                
                                    r8 = new dj2(1, r38, r6);
                                    r11[0] = r8;
                                    r8.setBackgroundDrawable(p0c.L0(false));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                                
                                    if (r35 == null) goto L63;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                                
                                    r11[0].e(wi6.M0(2131751480, null), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                                
                                    r2 = r11[0];
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                                
                                    if (wi6.a0 == false) goto L67;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                                
                                    r4 = bm.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                                
                                    if (wi6.a0 == false) goto L72;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                                
                                    r5 = bm.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                                
                                    r2.setPadding(r4, 0, r5, 0);
                                    r15.addView(r11[0], n6f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    r11[0].c(false, false);
                                    r11[0].setOnClickListener(new xe(r1, 2));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                                
                                    r5 = bm.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                                
                                    r4 = bm.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                                
                                    r11[0].e(wi6.a0("DeleteMessagesOptionAlso", null, 2131751481, moc.k(r34, true)), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                                
                                    if (bf2.p0(r35) == false) goto L60;
                                 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, vm7 vm7Var, k0c k0cVar) {
                                    boolean z2;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (user == null && chat == null) {
                                        return;
                                    }
                                    int currentAccount = eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, parentActivity);
                                    long e = znc.h(currentAccount).e();
                                    dj2[] dj2VarArr = new dj2[1];
                                    ni niVar = new ni(parentActivity);
                                    xw7.i(niVar);
                                    r1c.X(niVar, p0c.d5, null);
                                    niVar.setTextSize(1, 16.0f);
                                    niVar.setGravity((wi6.a0 ? 5 : 3) | 48);
                                    oi oiVar = new oi(parentActivity, dj2VarArr);
                                    alertDialog$Builder.n(oiVar);
                                    TextView textView = new TextView(parentActivity);
                                    xu2.s(textView, p0c.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((wi6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    oiVar.addView(textView, n6f.d(-1, -2.0f, (wi6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                    oiVar.addView(niVar, n6f.d(-2, -2.0f, (wi6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                    if (i == -1) {
                                        textView.setText(wi6.a0("ClearHistory", null, 2131752045, new Object[0]));
                                        if (user != null) {
                                            niVar.setText(bm.W2(wi6.a0("AreYouSureClearHistoryWithUser", null, 2131754092, moc.r(user))));
                                        } else if (z) {
                                            if (bf2.V(chat)) {
                                                niVar.setText(bm.W2(wi6.a0("AreYouSureClearHistoryWithChannel", null, 2131754095, chat.title)));
                                                z2 = false;
                                            } else {
                                                niVar.setText(bm.W2(wi6.a0("AreYouSureClearHistoryWithChat", null, 2131754094, chat.title)));
                                            }
                                        } else if (chat.megagroup) {
                                            niVar.setText(wi6.M0(2131754097, null));
                                        } else {
                                            niVar.setText(wi6.M0(2131754099, null));
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                        textView.setText(wi6.G(i, "DeleteDays", new Object[0]));
                                        niVar.setText(wi6.M0(2131751491, null));
                                    }
                                    boolean[] zArr = new boolean[1];
                                    zArr[z2 ? 1 : 0] = z2;
                                    if (chat != null && z && bf2.t0(chat)) {
                                        zArr[z2 ? 1 : 0] = true;
                                    }
                                    if (user != null) {
                                        long j = user.id;
                                        if (j != e) {
                                            if (j != 489000) {
                                            }
                                        }
                                    }
                                    if (chat != null) {
                                        if (z) {
                                            if (!bf2.t0(chat)) {
                                                if (!bf2.V(chat)) {
                                                }
                                            }
                                        }
                                    }
                                    CharSequence M0 = wi6.M0(2131751554, null);
                                    if (chat != null && z && bf2.t0(chat) && !bf2.V(chat)) {
                                        M0 = wi6.M0(2131752047, null);
                                    }
                                    alertDialog$Builder.j(M0, new o(vm7Var, zArr, (byte) 10));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    de deVar = alertDialog$Builder.a;
                                    eVar.showDialog(deVar);
                                    TextView textView2 = (TextView) deVar.d(-1);
                                    if (textView2 != null) {
                                        r1c.X(textView2, p0c.k7, null);
                                    }
                                }

                                public static void q0(int i, k0c k0cVar, e eVar) {
                                    if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, eVar.getParentActivity());
                                    String M0 = wi6.M0(2131743393, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    if (i == 1) {
                                        deVar.U = wi6.M0(2131751043, null);
                                    } else if (i == 2) {
                                        deVar.U = wi6.M0(2131751055, null);
                                    } else if (i == 3) {
                                        deVar.U = wi6.M0(2131751049, null);
                                    } else if (i == 4) {
                                        deVar.U = wi6.M0(2131751042, null);
                                    } else if (i == 5) {
                                        deVar.U = wi6.M0(2131751054, null);
                                    } else if (i == 6) {
                                        deVar.U = wi6.M0(2131751048, null);
                                    } else if (i == 7) {
                                        deVar.U = wi6.M0(2131751046, null);
                                    } else if (i == 8) {
                                        deVar.U = wi6.M0(2131751047, null);
                                    } else if (i == 9) {
                                        deVar.U = wi6.M0(2131751038, null);
                                    } else if (i == 10) {
                                        deVar.U = wi6.M0(2131751050, null);
                                    } else if (i == 11) {
                                        deVar.U = wi6.M0(2131751039, null);
                                    } else if (i == 12) {
                                        deVar.U = wi6.M0(2131751051, null);
                                    } else if (i == 13) {
                                        deVar.U = wi6.M0(2131751036, null);
                                    } else if (i == 14) {
                                        deVar.U = wi6.M0(2131751037, null);
                                    } else if (i == 15) {
                                        deVar.U = wi6.M0(2131751044, null);
                                    } else if (i == 16) {
                                        deVar.U = wi6.M0(2131751045, null);
                                    } else if (i == 17) {
                                        deVar.U = wi6.M0(2131751056, null);
                                    } else if (i == 18) {
                                        deVar.U = wi6.M0(2131751057, null);
                                    } else if (i == 19) {
                                        deVar.U = wi6.M0(2131751052, null);
                                    } else if (i == 20) {
                                        deVar.U = wi6.M0(2131751053, null);
                                    } else if (i == 21) {
                                        deVar.U = wi6.M0(2131751040, null);
                                    } else if (i == 22) {
                                        deVar.U = wi6.M0(2131751041, null);
                                    }
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    eVar.showDialog(deVar, true, null);
                                }

                                public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, vm7 vm7Var) {
                                    s(eVar, z, false, chat, user, z2, z3, z4, z5, vm7Var, eVar != null ? eVar.getResourceProvider() : null);
                                }

                                public static de r0(e eVar, String str, String str2, k0c k0cVar) {
                                    if (eVar == null) {
                                        eVar = LaunchActivity.T();
                                    }
                                    if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                        return null;
                                    }
                                    de deVar = L(eVar.getParentActivity(), str, str2, null, null, k0cVar).a;
                                    eVar.showDialog(deVar);
                                    return deVar;
                                }

                                /* JADX WARN: Removed duplicated region for block: B:101:0x069e  */
                                /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:104:0x0609  */
                                /* JADX WARN: Removed duplicated region for block: B:133:0x0486  */
                                /* JADX WARN: Removed duplicated region for block: B:184:0x042a  */
                                /* JADX WARN: Removed duplicated region for block: B:205:0x030e  */
                                /* JADX WARN: Removed duplicated region for block: B:213:0x038f  */
                                /* JADX WARN: Removed duplicated region for block: B:216:0x03a0  */
                                /* JADX WARN: Removed duplicated region for block: B:220:0x03e2  */
                                /* JADX WARN: Removed duplicated region for block: B:222:0x03a9  */
                                /* JADX WARN: Removed duplicated region for block: B:223:0x0394  */
                                /* JADX WARN: Removed duplicated region for block: B:225:0x0345  */
                                /* JADX WARN: Removed duplicated region for block: B:236:0x03ef  */
                                /* JADX WARN: Removed duplicated region for block: B:90:0x03f4  */
                                /* JADX WARN: Removed duplicated region for block: B:94:0x0441  */
                                /* JADX WARN: Removed duplicated region for block: B:98:0x0601  */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final vm7 vm7Var, final k0c k0cVar) {
                                    long j;
                                    boolean z7;
                                    ad0 ad0Var;
                                    TLRPC.Chat chat2;
                                    dj2[] dj2VarArr;
                                    ji jiVar;
                                    ArrayList arrayList;
                                    de deVar;
                                    ad0 ad0Var2;
                                    float f;
                                    float f2;
                                    boolean z8;
                                    ad0 ad0Var3;
                                    boolean z9;
                                    boolean z10;
                                    String str;
                                    CharSequence M0;
                                    TextView textView;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (chat == null && user == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    final Activity parentActivity = eVar.getParentActivity();
                                    final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, parentActivity);
                                    long e = znc.h(currentAccount).e();
                                    dj2[] dj2VarArr2 = new dj2[1];
                                    ji jiVar2 = new ji(parentActivity);
                                    xw7.i(jiVar2);
                                    r1c.X(jiVar2, p0c.d5, null);
                                    jiVar2.setTextSize(1, 16.0f);
                                    jiVar2.setGravity((wi6.a0 ? 5 : 3) | 48);
                                    if (!z6 && bf2.T(chat) && bf2.t0(chat)) {
                                        j = e;
                                        z7 = true;
                                    } else {
                                        j = e;
                                        z7 = false;
                                    }
                                    ki kiVar = new ki(parentActivity, dj2VarArr2);
                                    de deVar2 = alertDialog$Builder.a;
                                    deVar2.H = (byte) 6;
                                    alertDialog$Builder.n(kiVar);
                                    ad0 ad0Var4 = new ad0((k0c) null);
                                    ad0Var4.s(bm.M(18.0f));
                                    mf0 mf0Var = new mf0(parentActivity);
                                    mf0Var.setRoundRadius(bm.M(15.0f));
                                    kiVar.addView(mf0Var, n6f.d(30, 30.0f, (wi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    jo joVar = new jo(parentActivity, false, false, false);
                                    r1c.U(joVar, p0c.y8, null);
                                    joVar.setTextSize(bm.M(20.0f));
                                    joVar.setTypeface(bm.o());
                                    joVar.setGravity((wi6.a0 ? 5 : 3) | 16);
                                    joVar.setEllipsizeByGradient(true);
                                    final boolean z11 = z7;
                                    if (z) {
                                        if (z7) {
                                            joVar.setText(wi6.M0(2131752044, null));
                                        } else {
                                            joVar.setText(wi6.M0(2131752045, null));
                                        }
                                    } else if (chat == null) {
                                        joVar.setText(wi6.M0(2131751509, null));
                                    } else if (bf2.Y(chat)) {
                                        joVar.setText(wi6.M0(2131751890, null));
                                    } else if (!bf2.T(chat)) {
                                        joVar.setText(wi6.M0(2131748660, null));
                                    } else if (chat.monoforum) {
                                        joVar.setText(wi6.M0(2131748664, null));
                                    } else if (chat.megagroup) {
                                        joVar.setText(wi6.M0(2131748660, null));
                                    } else {
                                        joVar.setText(wi6.M0(2131748673, null));
                                    }
                                    boolean z12 = wi6.a0;
                                    kiVar.addView(joVar, n6f.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                    kiVar.addView(jiVar2, n6f.d(-2, -2.0f, (wi6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                    if (bf2.p0(chat)) {
                                        ad0Var = ad0Var4;
                                        chat2 = eVar.getMessagesController().w1(chat.id);
                                    } else {
                                        ad0Var = ad0Var4;
                                        chat2 = null;
                                    }
                                    boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && pk7.u1(currentAccount).X2) && (user != null ? pk7.u1(currentAccount).W2 : pk7.u1(currentAccount).V2) == Integer.MAX_VALUE;
                                    final boolean[] zArr = new boolean[1];
                                    if (user != null) {
                                        dj2VarArr = dj2VarArr2;
                                        jiVar = jiVar2;
                                        arrayList = (ArrayList) pk7.u1(currentAccount).U.f(user.id);
                                    } else {
                                        dj2VarArr = dj2VarArr2;
                                        jiVar = jiVar2;
                                        arrayList = null;
                                    }
                                    boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((fc7) arrayList.get(0)).k == null || (!(((fc7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((fc7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                    if (user != null) {
                                        f = 10.0f;
                                        if (user.bot) {
                                            ad0Var2 = ad0Var;
                                            f2 = 8.0f;
                                            if (user.id != 489000) {
                                                dj2 dj2Var = new dj2(1, k0cVar, parentActivity);
                                                dj2VarArr[0] = dj2Var;
                                                dj2Var.setBackground(p0c.L0(false));
                                                dj2VarArr[0].e(wi6.M0(2131753680, null), "", false, false, false);
                                                deVar = deVar2;
                                                dj2VarArr[0].setPadding(wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), bm.M(10.0f), wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), bm.M(10.0f));
                                                dj2 dj2Var2 = dj2VarArr[0];
                                                zArr[0] = true;
                                                dj2Var2.c(true, false);
                                                dj2VarArr[0].setMultiline(true);
                                                kiVar.addView(dj2VarArr[0], n6f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                                dj2VarArr[0].setOnClickListener(new xe(zArr, (byte) 1));
                                                ad0Var3 = ad0Var2;
                                                z9 = false;
                                                if (user == null) {
                                                    ad0 ad0Var5 = ad0Var3;
                                                    if (moc.B(user)) {
                                                        ad0Var5.p = 0.6f;
                                                        ad0Var5.f(12);
                                                        mf0Var.n(null, null, ad0Var5, user);
                                                    } else if (user.id == j) {
                                                        ad0Var5.p = 0.6f;
                                                        ad0Var5.f(1);
                                                        mf0Var.n(null, null, ad0Var5, user);
                                                    } else {
                                                        ad0Var5.p = 1.0f;
                                                        eVar.getCurrentAccount();
                                                        ad0Var5.q(user);
                                                        mf0Var.g(user, ad0Var5);
                                                    }
                                                } else {
                                                    ad0 ad0Var6 = ad0Var3;
                                                    eVar.getCurrentAccount();
                                                    ad0Var6.p(chat2 != null ? chat2 : chat);
                                                    mf0Var.g(chat2 != null ? chat2 : chat, ad0Var6);
                                                }
                                                if (z2) {
                                                    ji jiVar3 = jiVar;
                                                    if (!z) {
                                                        str = null;
                                                        if (user != null) {
                                                            if (z3) {
                                                                jiVar3.setText(bm.W2(wi6.a0(null, null, 2131754072, moc.r(user))));
                                                            } else if (user.id == j) {
                                                                jiVar3.setText(bm.W2(wi6.M0(2131754075, null)));
                                                                str = null;
                                                            } else if (!user.bot || user.support) {
                                                                str = null;
                                                                jiVar3.setText(bm.W2(wi6.a0(null, null, 2131754071, moc.r(user))));
                                                            } else {
                                                                str = null;
                                                                jiVar3.setText(bm.W2(wi6.a0(null, null, 2131754073, moc.r(user))));
                                                            }
                                                        } else if (bf2.T(chat)) {
                                                            String a0 = chat2 != null ? wi6.a0(null, null, 2131748008, chat2.title) : chat.title;
                                                            if (chat.megagroup) {
                                                                jiVar3.setText(bm.W2(wi6.a0(null, null, 2131748312, a0)));
                                                            } else {
                                                                jiVar3.setText(bm.W2(wi6.a0(null, null, 2131752352, a0)));
                                                            }
                                                        } else {
                                                            jiVar3.setText(bm.W2(wi6.a0(null, null, 2131754089, chat.title)));
                                                        }
                                                    } else if (user == null) {
                                                        String a02 = chat2 != null ? wi6.a0(null, null, 2131748008, chat2.title) : chat.title;
                                                        if (!bf2.T(chat) || (chat.megagroup && !bf2.t0(chat))) {
                                                            str = null;
                                                            jiVar3.setText(bm.W2(wi6.a0(null, null, 2131754094, a02)));
                                                        } else if (chat.megagroup) {
                                                            str = null;
                                                            jiVar3.setText(wi6.M0(2131754097, null));
                                                        } else {
                                                            str = null;
                                                            jiVar3.setText(wi6.M0(2131754099, null));
                                                        }
                                                    } else if (z3) {
                                                        str = null;
                                                        jiVar3.setText(bm.W2(wi6.a0(null, null, 2131754093, moc.r(user))));
                                                    } else {
                                                        str = null;
                                                        if (user.id == j) {
                                                            jiVar3.setText(bm.W2(wi6.M0(2131754096, null)));
                                                        } else {
                                                            jiVar3.setText(bm.W2(wi6.a0(null, null, 2131754092, moc.r(user))));
                                                        }
                                                    }
                                                } else if (moc.D(user)) {
                                                    str = null;
                                                    jiVar.setText(bm.W2(wi6.M0(2131751537, null)));
                                                } else {
                                                    ji jiVar4 = jiVar;
                                                    str = null;
                                                    if (chat == null || !bf2.V(chat)) {
                                                        jiVar4.setText(bm.W2(wi6.M0(2131751541, null)));
                                                        str = null;
                                                    } else {
                                                        jiVar4.setText(bm.W2(wi6.M0(2131751540, null)));
                                                    }
                                                }
                                                if (!z2) {
                                                    M0 = wi6.M0(2131751546, str);
                                                } else if (z) {
                                                    M0 = z11 ? wi6.M0(2131752044, str) : wi6.M0(2131752046, str);
                                                } else if (z9 && zArr[0]) {
                                                    M0 = wi6.M0(bf2.V(chat) ? 2131752387 : 2131751486, str);
                                                } else {
                                                    M0 = bf2.T(chat) ? chat.monoforum ? wi6.M0(2131748664, str) : chat.megagroup ? wi6.M0(2131748659, str) : wi6.M0(2131748671, str) : wi6.M0(2131751509, str);
                                                }
                                                de deVar3 = deVar;
                                                alertDialog$Builder.j(M0, new vd() { // from class: gh
                                                    @Override // vd
                                                    public final void u(de deVar4, int i) {
                                                        boolean z15 = z11;
                                                        boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final vm7 vm7Var2 = vm7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = moc.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final k0c k0cVar2 = k0cVar;
                                                            if (D) {
                                                                dk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, vm7Var2, k0cVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                en7 a03 = en7.a0(eVar2.getCurrentAccount());
                                                                a03.a.b(new fm7(a03, user2.id, new xm7() { // from class: ze
                                                                    @Override // xm7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        vm7 vm7Var3 = vm7Var2;
                                                                        if (i2 < 50) {
                                                                            vm7Var3.p(zArr3[0]);
                                                                        } else {
                                                                            dk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, vm7Var3, k0cVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (bf2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                r11 h = alertDialog$Builder.a.h(-1, true, true);
                                                                h.d();
                                                                TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                                tLMethod_messages_getFutureChatCreatorAfterLeave.peer = pk7.n1(chat3);
                                                                int i2 = currentAccount;
                                                                ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new tc((byte) 0), new af(h, vm7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, k0cVar2));
                                                                return;
                                                            }
                                                            vm7Var2 = vm7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        vm7Var2.p(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                                eVar.showDialog(deVar3);
                                                textView = (TextView) deVar3.d(-1);
                                                if (textView == null) {
                                                    r1c.X(textView, p0c.k7, null);
                                                    return;
                                                }
                                                return;
                                            }
                                            deVar = deVar2;
                                            if (!z2 || (((!z3 || z) && !z13) || moc.z(user) || z14)) {
                                                z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                                if (!z8) {
                                                    ad0Var3 = ad0Var2;
                                                    z9 = z8;
                                                    if (user == null) {
                                                    }
                                                    if (z2) {
                                                    }
                                                    if (!z2) {
                                                    }
                                                    de deVar32 = deVar;
                                                    alertDialog$Builder.j(M0, new vd() { // from class: gh
                                                        @Override // vd
                                                        public final void u(de deVar4, int i) {
                                                            boolean z15 = z11;
                                                            boolean z16 = z2;
                                                            final boolean[] zArr2 = zArr;
                                                            final vm7 vm7Var2 = vm7Var;
                                                            boolean z17 = true;
                                                            if (!z15 && !z16 && !z3) {
                                                                final TLRPC.User user2 = user;
                                                                boolean D = moc.D(user2);
                                                                final e eVar2 = eVar;
                                                                final boolean z18 = z;
                                                                final TLRPC.Chat chat3 = chat;
                                                                final boolean z19 = z4;
                                                                final boolean z20 = z6;
                                                                final k0c k0cVar2 = k0cVar;
                                                                if (D) {
                                                                    dk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, vm7Var2, k0cVar2);
                                                                    return;
                                                                }
                                                                if (user2 != null && zArr2[0]) {
                                                                    en7 a03 = en7.a0(eVar2.getCurrentAccount());
                                                                    a03.a.b(new fm7(a03, user2.id, new xm7() { // from class: ze
                                                                        @Override // xm7
                                                                        public final void a(int i2) {
                                                                            boolean[] zArr3 = zArr2;
                                                                            vm7 vm7Var3 = vm7Var2;
                                                                            if (i2 < 50) {
                                                                                vm7Var3.p(zArr3[0]);
                                                                            } else {
                                                                                dk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, vm7Var3, k0cVar2);
                                                                            }
                                                                        }
                                                                    }, (byte) 0));
                                                                    return;
                                                                }
                                                                if (bf2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                    r11 h = alertDialog$Builder.a.h(-1, true, true);
                                                                    h.d();
                                                                    TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                                    tLMethod_messages_getFutureChatCreatorAfterLeave.peer = pk7.n1(chat3);
                                                                    int i2 = currentAccount;
                                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new tc((byte) 0), new af(h, vm7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, k0cVar2));
                                                                    return;
                                                                }
                                                                vm7Var2 = vm7Var2;
                                                            }
                                                            if (!z16 && !zArr2[0]) {
                                                                z17 = false;
                                                            }
                                                            vm7Var2.p(z17);
                                                        }
                                                    });
                                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                                    eVar.showDialog(deVar32);
                                                    textView = (TextView) deVar32.d(-1);
                                                    if (textView == null) {
                                                    }
                                                }
                                            } else {
                                                z8 = false;
                                            }
                                            dj2 dj2Var3 = new dj2(1, k0cVar, parentActivity);
                                            dj2VarArr[0] = dj2Var3;
                                            dj2Var3.setBackground(p0c.L0(false));
                                            if (!z8) {
                                                if (!bf2.T(chat) || chat.megagroup) {
                                                    dj2VarArr[0].e(wi6.M0(2131751492, null), "", false, false, false);
                                                } else {
                                                    dj2VarArr[0].e(wi6.M0(2131751513, null), "", false, false, false);
                                                }
                                                z10 = true;
                                            } else if (z) {
                                                z10 = true;
                                                dj2VarArr[0].e(wi6.a0(null, null, 2131752036, moc.k(user, true)), "", false, false, false);
                                            } else {
                                                z10 = true;
                                                dj2VarArr[0].e(wi6.a0(null, null, 2131751481, moc.k(user, true)), "", false, false, false);
                                            }
                                            dj2VarArr[0].setMultiline(z10);
                                            ad0Var3 = ad0Var2;
                                            dj2VarArr[0].setPadding(!wi6.a0 ? bm.M(16.0f) : bm.M(f2), bm.M(f), !wi6.a0 ? bm.M(f2) : bm.M(16.0f), bm.M(f));
                                            kiVar.addView(dj2VarArr[0], n6f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            fh fhVar = new fh(z8, chat, alertDialog$Builder, zArr);
                                            dj2VarArr[0].setOnClickListener(new t(zArr, fhVar, (byte) 15));
                                            if (z5) {
                                                dj2 dj2Var4 = dj2VarArr[0];
                                                zArr[0] = true;
                                                dj2Var4.c(true, false);
                                                fhVar.run();
                                            }
                                            z9 = z8;
                                            if (user == null) {
                                            }
                                            if (z2) {
                                            }
                                            if (!z2) {
                                            }
                                            de deVar322 = deVar;
                                            alertDialog$Builder.j(M0, new vd() { // from class: gh
                                                @Override // vd
                                                public final void u(de deVar4, int i) {
                                                    boolean z15 = z11;
                                                    boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final vm7 vm7Var2 = vm7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = moc.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final k0c k0cVar2 = k0cVar;
                                                        if (D) {
                                                            dk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, vm7Var2, k0cVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            en7 a03 = en7.a0(eVar2.getCurrentAccount());
                                                            a03.a.b(new fm7(a03, user2.id, new xm7() { // from class: ze
                                                                @Override // xm7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    vm7 vm7Var3 = vm7Var2;
                                                                    if (i2 < 50) {
                                                                        vm7Var3.p(zArr3[0]);
                                                                    } else {
                                                                        dk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, vm7Var3, k0cVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (bf2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            r11 h = alertDialog$Builder.a.h(-1, true, true);
                                                            h.d();
                                                            TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                            tLMethod_messages_getFutureChatCreatorAfterLeave.peer = pk7.n1(chat3);
                                                            int i2 = currentAccount;
                                                            ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new tc((byte) 0), new af(h, vm7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, k0cVar2));
                                                            return;
                                                        }
                                                        vm7Var2 = vm7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    vm7Var2.p(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                            eVar.showDialog(deVar322);
                                            textView = (TextView) deVar322.d(-1);
                                            if (textView == null) {
                                            }
                                        } else {
                                            deVar = deVar2;
                                            ad0Var2 = ad0Var;
                                        }
                                    } else {
                                        deVar = deVar2;
                                        ad0Var2 = ad0Var;
                                        f = 10.0f;
                                    }
                                    f2 = 8.0f;
                                    if (z2) {
                                    }
                                    if (z4) {
                                    }
                                    if (!z8) {
                                    }
                                    dj2 dj2Var32 = new dj2(1, k0cVar, parentActivity);
                                    dj2VarArr[0] = dj2Var32;
                                    dj2Var32.setBackground(p0c.L0(false));
                                    if (!z8) {
                                    }
                                    dj2VarArr[0].setMultiline(z10);
                                    ad0Var3 = ad0Var2;
                                    dj2VarArr[0].setPadding(!wi6.a0 ? bm.M(16.0f) : bm.M(f2), bm.M(f), !wi6.a0 ? bm.M(f2) : bm.M(16.0f), bm.M(f));
                                    kiVar.addView(dj2VarArr[0], n6f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    fh fhVar2 = new fh(z8, chat, alertDialog$Builder, zArr);
                                    dj2VarArr[0].setOnClickListener(new t(zArr, fhVar2, (byte) 15));
                                    if (z5) {
                                    }
                                    z9 = z8;
                                    if (user == null) {
                                    }
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                    de deVar3222 = deVar;
                                    alertDialog$Builder.j(M0, new vd() { // from class: gh
                                        @Override // vd
                                        public final void u(de deVar4, int i) {
                                            boolean z15 = z11;
                                            boolean z16 = z2;
                                            final boolean[] zArr2 = zArr;
                                            final vm7 vm7Var2 = vm7Var;
                                            boolean z17 = true;
                                            if (!z15 && !z16 && !z3) {
                                                final TLRPC.User user2 = user;
                                                boolean D = moc.D(user2);
                                                final e eVar2 = eVar;
                                                final boolean z18 = z;
                                                final TLRPC.Chat chat3 = chat;
                                                final boolean z19 = z4;
                                                final boolean z20 = z6;
                                                final k0c k0cVar2 = k0cVar;
                                                if (D) {
                                                    dk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, vm7Var2, k0cVar2);
                                                    return;
                                                }
                                                if (user2 != null && zArr2[0]) {
                                                    en7 a03 = en7.a0(eVar2.getCurrentAccount());
                                                    a03.a.b(new fm7(a03, user2.id, new xm7() { // from class: ze
                                                        @Override // xm7
                                                        public final void a(int i2) {
                                                            boolean[] zArr3 = zArr2;
                                                            vm7 vm7Var3 = vm7Var2;
                                                            if (i2 < 50) {
                                                                vm7Var3.p(zArr3[0]);
                                                            } else {
                                                                dk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, vm7Var3, k0cVar2);
                                                            }
                                                        }
                                                    }, (byte) 0));
                                                    return;
                                                }
                                                if (bf2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                    r11 h = alertDialog$Builder.a.h(-1, true, true);
                                                    h.d();
                                                    TLMethod_messages_getFutureChatCreatorAfterLeave tLMethod_messages_getFutureChatCreatorAfterLeave = new TLMethod_messages_getFutureChatCreatorAfterLeave();
                                                    tLMethod_messages_getFutureChatCreatorAfterLeave.peer = pk7.n1(chat3);
                                                    int i2 = currentAccount;
                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getFutureChatCreatorAfterLeave, new tc((byte) 0), new af(h, vm7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, k0cVar2));
                                                    return;
                                                }
                                                vm7Var2 = vm7Var2;
                                            }
                                            if (!z16 && !zArr2[0]) {
                                                z17 = false;
                                            }
                                            vm7Var2.p(z17);
                                        }
                                    });
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    eVar.showDialog(deVar3222);
                                    textView = (TextView) deVar3222.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static de s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                    TextView textView;
                                    de M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                    eVar.showDialog(M);
                                    if (z && (textView = (TextView) M.d(-1)) != null) {
                                        r1c.X(textView, p0c.k7, null);
                                    }
                                    return M;
                                }

                                public static de t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, k0c k0cVar) {
                                    int i2;
                                    SharedPreferences sharedPreferences = pk7.u1(znc.t0).Z3;
                                    final String p = vy7.p(j, j2, false);
                                    if (j != 0) {
                                        StringBuilder sb = new StringBuilder("color_");
                                        sb.append(p);
                                        i2 = sharedPreferences.contains(sb.toString()) ? j47.g("color_", p, sharedPreferences, -16776961) : qi3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                    } else {
                                        i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                    }
                                    LinearLayout k = xu2.k(activity, 1);
                                    String[] strArr = {wi6.M0(2131751968, null), wi6.M0(2131751973, null), wi6.M0(2131751962, null), wi6.M0(2131751974, null), wi6.M0(2131751975, null), wi6.M0(2131751976, null), wi6.M0(2131751964, null), wi6.M0(2131751969, null), wi6.M0(2131751963, null)};
                                    final int[] iArr = {i2};
                                    for (int i3 = 0; i3 < 9; i3++) {
                                        kd9 kd9Var = new kd9(activity, k0cVar);
                                        kd9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                                        kd9Var.setTag(Integer.valueOf(i3));
                                        int i4 = mxb.e[i3];
                                        kd9Var.a(i4, i4);
                                        kd9Var.b(strArr[i3], i2 == mxb.f[i3]);
                                        k.addView(kd9Var);
                                        kd9Var.setOnClickListener(new hg(k, iArr));
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
                                    String M0 = wi6.M0(2131748658, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    alertDialog$Builder.n(k);
                                    alertDialog$Builder.j(wi6.M0(2131745134, null), new vd() { // from class: ig
                                        @Override // vd
                                        public final void u(de deVar2, int i5) {
                                            SharedPreferences.Editor edit = pk7.u1(znc.t0).Z3.edit();
                                            long j3 = j;
                                            int[] iArr2 = iArr;
                                            if (j3 != 0) {
                                                edit.putInt(o40.j("color_", p), iArr2[0]);
                                                vy7.n(znc.t0).f(j3, j2);
                                            } else {
                                                int i6 = i;
                                                if (i6 == 1) {
                                                    edit.putInt("MessagesLed", iArr2[0]);
                                                } else if (i6 == 0) {
                                                    edit.putInt("GroupLed", iArr2[0]);
                                                } else if (i6 == 3) {
                                                    edit.putInt("StoriesLed", iArr2[0]);
                                                } else if (i6 == 5 || i6 == 4) {
                                                    edit.putInt("ReactionLed", iArr2[0]);
                                                } else {
                                                    edit.putInt("ChannelLed", iArr2[0]);
                                                }
                                                vy7.n(znc.t0).g(i6);
                                            }
                                            edit.commit();
                                            runnable.run();
                                        }
                                    });
                                    alertDialog$Builder.h(wi6.M0(2131748657, null), new fg(j, i, (Object) runnable, (byte) 1));
                                    if (j != 0) {
                                        alertDialog$Builder.g(wi6.M0(2131751556, null), new o(p, runnable, (byte) 5));
                                    }
                                    return deVar;
                                }

                                public static void t0(String str, e eVar) {
                                    if (str == null) {
                                        return;
                                    }
                                    Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                                }

                                public static void u(e eVar, String str, String str2, String str3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = wi6.M0(2131751744, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.a0("ContactNotRegistered", null, 2131751745, yx2.m(0, str, str2));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(wi6.M0(2131748846, null), new uf((byte) 0, str3, eVar));
                                    eVar.showDialog(deVar);
                                }

                                public static de u0(Context context, String str, boolean z) {
                                    if (context == null || str == null) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    String M0 = wi6.M0(R.string.AppName, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = str;
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    if (z) {
                                        alertDialog$Builder.g(wi6.M0(2131743298, null), new kh(context, (byte) 1));
                                    }
                                    return alertDialog$Builder.o();
                                }

                                public static AlertDialog$Builder v(Activity activity, final xm7 xm7Var) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    int i = p0c.F5;
                                    final byte b = 0;
                                    alertDialog$Builder.l(R.raw.permission_request_contacts, 72, p0c.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.a.U = bm.W2(wi6.M0(2131751730, null));
                                    alertDialog$Builder.j(wi6.M0(2131751729, null), new vd() { // from class: ph
                                        @Override // vd
                                        public final void u(de deVar, int i2) {
                                            byte b2 = b;
                                            xm7 xm7Var2 = xm7Var;
                                            switch (b2) {
                                                case 0:
                                                    xm7Var2.a(1);
                                                    break;
                                                default:
                                                    xm7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    final byte b2 = 1;
                                    alertDialog$Builder.g(wi6.M0(2131751728, null), new vd() { // from class: ph
                                        @Override // vd
                                        public final void u(de deVar, int i2) {
                                            byte b22 = b2;
                                            xm7 xm7Var2 = xm7Var;
                                            switch (b22) {
                                                case 0:
                                                    xm7Var2.a(1);
                                                    break;
                                                default:
                                                    xm7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    return alertDialog$Builder;
                                }

                                public static void v0(uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.set(2, uz7Var2.getValue());
                                    calendar.set(1, uz7Var3.getValue());
                                    uz7Var.setMinValue(1);
                                    uz7Var.setMaxValue(calendar.getActualMaximum(5));
                                }

                                public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, wf wfVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    final uz7 uz7Var = new uz7(context, null);
                                    final uz7 uz7Var2 = new uz7(context, null);
                                    final uz7 uz7Var3 = new uz7(context, null);
                                    linearLayout.addView(uz7Var2, n6f.l(0.3f, 0, -2));
                                    final byte b = 0;
                                    uz7Var2.setOnScrollListener(new rz7() { // from class: kg
                                        @Override // rz7
                                        public final void b(int i7) {
                                            byte b2 = b;
                                            uz7 uz7Var4 = uz7Var3;
                                            uz7 uz7Var5 = uz7Var;
                                            uz7 uz7Var6 = uz7Var2;
                                            boolean z2 = z;
                                            switch (b2) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        dk.d(uz7Var6, uz7Var5, uz7Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        dk.d(uz7Var6, uz7Var5, uz7Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        dk.d(uz7Var6, uz7Var5, uz7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    uz7Var.setMinValue(0);
                                    uz7Var.setMaxValue(11);
                                    linearLayout.addView(uz7Var, n6f.l(0.3f, 0, -2));
                                    uz7Var.setFormatter(new e((byte) 22));
                                    uz7Var.setOnValueChangedListener(new lg(uz7Var2, uz7Var, uz7Var3, (byte) 0));
                                    final byte b2 = 1;
                                    uz7Var.setOnScrollListener(new rz7() { // from class: kg
                                        @Override // rz7
                                        public final void b(int i7) {
                                            byte b22 = b2;
                                            uz7 uz7Var4 = uz7Var3;
                                            uz7 uz7Var5 = uz7Var;
                                            uz7 uz7Var6 = uz7Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        dk.d(uz7Var6, uz7Var5, uz7Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        dk.d(uz7Var6, uz7Var5, uz7Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        dk.d(uz7Var6, uz7Var5, uz7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i7 = calendar.get(1);
                                    uz7Var3.setMinValue(i + i7);
                                    uz7Var3.setMaxValue(i2 + i7);
                                    uz7Var3.setValue(i7 + i3);
                                    linearLayout.addView(uz7Var3, n6f.l(0.4f, 0, -2));
                                    uz7Var3.setOnValueChangedListener(new lg(uz7Var2, uz7Var, uz7Var3, (byte) 1));
                                    final byte b3 = 2;
                                    uz7Var3.setOnScrollListener(new rz7() { // from class: kg
                                        @Override // rz7
                                        public final void b(int i72) {
                                            byte b22 = b3;
                                            uz7 uz7Var4 = uz7Var3;
                                            uz7 uz7Var5 = uz7Var;
                                            uz7 uz7Var6 = uz7Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i72 == 0) {
                                                        dk.d(uz7Var6, uz7Var5, uz7Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i72 == 0) {
                                                        dk.d(uz7Var6, uz7Var5, uz7Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i72 == 0) {
                                                        dk.d(uz7Var6, uz7Var5, uz7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    v0(uz7Var2, uz7Var, uz7Var3);
                                    if (z) {
                                        d(uz7Var2, uz7Var, uz7Var3);
                                    }
                                    if (i4 != -1) {
                                        uz7Var2.setValue(i4);
                                        uz7Var.setValue(i5);
                                        uz7Var3.setValue(i6);
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    alertDialog$Builder.a.S = str;
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(wi6.M0(2131745134, null), new mg(z, uz7Var2, uz7Var, uz7Var3, wfVar));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    return alertDialog$Builder;
                                }

                                public static void x(Context context, String str, String str2, long j, bk bkVar) {
                                    Object obj;
                                    int i;
                                    if (context == null) {
                                        return;
                                    }
                                    int v0 = p0c.v0(null, p0c.d5, false);
                                    int v02 = p0c.v0(null, p0c.b5, false);
                                    p0c.v0(null, p0c.sj, false);
                                    p0c.v0(null, p0c.wj, false);
                                    p0c.v0(null, p0c.y8, false);
                                    p0c.v0(null, p0c.A8, false);
                                    p0c.v0(null, p0c.c6, false);
                                    int v03 = p0c.v0(null, p0c.Bi, false);
                                    int v04 = p0c.v0(null, p0c.xi, false);
                                    int v05 = p0c.v0(null, p0c.zi, false);
                                    mnd mndVar = new mnd(context, (k0c) null);
                                    Object obj2 = mndVar.b;
                                    ((ry0) obj2).u0 = false;
                                    uz7 uz7Var = new uz7(context, null);
                                    uz7Var.setTextColor(v0);
                                    uz7Var.setTextOffset(bm.M(10.0f));
                                    uz7Var.setItemCount(5);
                                    zi ziVar = new zi(context, null);
                                    ziVar.setItemCount(5);
                                    ziVar.setTextColor(v0);
                                    ziVar.setTextOffset(-bm.M(10.0f));
                                    bj bjVar = new bj(context, null);
                                    bjVar.setItemCount(5);
                                    bjVar.setTextColor(v0);
                                    bjVar.setTextOffset(-bm.M(34.0f));
                                    ui uiVar = new ui(context, uz7Var, ziVar, bjVar, (byte) 2);
                                    uiVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    uiVar.addView(frameLayout, n6f.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextColor(v0);
                                    textView.setTextSize(1, 20.0f);
                                    textView.setTypeface(bm.o());
                                    frameLayout.addView(textView, n6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 4));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    uiVar.addView(linearLayout, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    ac acVar = new ac(context, (byte) 2);
                                    linearLayout.addView(uz7Var, n6f.l(0.5f, 0, xw7.s4));
                                    uz7Var.setMinValue(0);
                                    uz7Var.setMaxValue(365);
                                    uz7Var.setWrapSelectorWheel(false);
                                    uz7Var.setFormatter(new e((byte) 25));
                                    cf cfVar = new cf((Object) uz7Var, (Object) ziVar, (Object) bjVar, (byte) 1);
                                    uz7Var.setOnValueChangedListener(cfVar);
                                    ziVar.setMinValue(0);
                                    ziVar.setMaxValue(23);
                                    linearLayout.addView(ziVar, n6f.l(0.2f, 0, xw7.s4));
                                    ziVar.setFormatter(new e((byte) 26));
                                    ziVar.setOnValueChangedListener(cfVar);
                                    bjVar.setMinValue(0);
                                    bjVar.setMaxValue(59);
                                    bjVar.setValue(0);
                                    bjVar.setFormatter(new e((byte) 27));
                                    linearLayout.addView(bjVar, n6f.l(0.3f, 0, xw7.s4));
                                    bjVar.setOnValueChangedListener(cfVar);
                                    if (j <= 0 || j == 2147483646) {
                                        obj = obj2;
                                        i = v04;
                                    } else {
                                        long j2 = 1000 * j;
                                        obj = obj2;
                                        calendar.setTimeInMillis(System.currentTimeMillis());
                                        calendar.set(12, 0);
                                        calendar.set(13, 0);
                                        calendar.set(14, 0);
                                        calendar.set(11, 0);
                                        i = v04;
                                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                                        calendar.setTimeInMillis(j2);
                                        if (timeInMillis >= 0) {
                                            bjVar.setValue(calendar.get(12));
                                            ziVar.setValue(calendar.get(11));
                                            uz7Var.setValue(timeInMillis);
                                        }
                                    }
                                    g(null, null, 0L, 0L, 0, uz7Var, ziVar, bjVar);
                                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    acVar.setTextColor(v03);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(bm.o());
                                    int M = bm.M(8.0f);
                                    acVar.setBackgroundDrawable(p0c.h0(M, M, M, M, i, v05, v05));
                                    acVar.setText(str2);
                                    uiVar.addView(acVar, n6f.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new rg(uz7Var, ziVar, bjVar, calendar, bkVar, mndVar, (byte) 0));
                                    ry0 ry0Var = (ry0) obj;
                                    ry0Var.N = uiVar;
                                    ry0Var.show();
                                    ry0Var.p0(v02);
                                    ry0Var.G(v02);
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:415:0x0205, code lost:
                                
                                    if (java.lang.Math.abs(r11 - r0.k.date) > 86400) goto L92;
                                 */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:154:0x06b0  */
                                /* JADX WARN: Removed duplicated region for block: B:157:0x06fc  */
                                /* JADX WARN: Removed duplicated region for block: B:160:0x07d4  */
                                /* JADX WARN: Removed duplicated region for block: B:171:0x0879  */
                                /* JADX WARN: Removed duplicated region for block: B:175:0x0945  */
                                /* JADX WARN: Removed duplicated region for block: B:178:0x0953  */
                                /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:181:0x08b5  */
                                /* JADX WARN: Removed duplicated region for block: B:194:0x0814  */
                                /* JADX WARN: Removed duplicated region for block: B:222:0x0714  */
                                /* JADX WARN: Removed duplicated region for block: B:258:0x06d7  */
                                /* JADX WARN: Type inference failed for: r8v31 */
                                /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.String, k0c, vd] */
                                /* JADX WARN: Type inference failed for: r8v34 */
                                /* JADX WARN: Type inference failed for: r8v57 */
                                /* JADX WARN: Type inference failed for: r8v58 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final fc7 fc7Var, final SparseArray[] sparseArrayArr, final ac7 ac7Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final an1 an1Var, final k0c k0cVar) {
                                    Activity parentActivity;
                                    boolean z;
                                    long j2;
                                    boolean z2;
                                    boolean z3;
                                    boolean z4;
                                    int i3;
                                    int i4;
                                    boolean z5;
                                    boolean z6;
                                    boolean z7;
                                    boolean z8;
                                    int i5;
                                    de deVar;
                                    int i6;
                                    boolean z9;
                                    boolean z10;
                                    boolean z11;
                                    dj2 dj2Var;
                                    String str;
                                    int i7;
                                    int i8;
                                    TLRPC.MessageAction messageAction;
                                    final boolean z12;
                                    de deVar2;
                                    String str2;
                                    boolean z13;
                                    String str3;
                                    ?? r8;
                                    AlertDialog$Builder alertDialog$Builder;
                                    TextView textView;
                                    TextView textView2;
                                    int i9;
                                    int i10;
                                    boolean z14;
                                    TLRPC.MessageAction messageAction2;
                                    int i11;
                                    int i12;
                                    final int i13;
                                    TLRPC.Message message;
                                    int i14;
                                    fc7 fc7Var2 = fc7Var;
                                    boolean z15 = i2 == 1;
                                    boolean z16 = i2 == 3;
                                    if (eVar == null) {
                                        return;
                                    }
                                    if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, k0cVar, parentActivity);
                                    float f = an1Var != null ? 0.5f : 0.6f;
                                    de deVar3 = alertDialog$Builder2.a;
                                    deVar3.O0 = f;
                                    int size = ac7Var != null ? ac7Var.d.size() : fc7Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                    if (encryptedChat != null) {
                                        z = z16;
                                        j2 = qi3.E(encryptedChat.id);
                                    } else {
                                        z = z16;
                                        j2 = user != null ? user.id : -chat.id;
                                    }
                                    if (z15) {
                                        if (fc7Var2 == null || (message = fc7Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                            if (ac7Var != null) {
                                                ArrayList arrayList = ac7Var.d;
                                                if (!arrayList.isEmpty() && arrayList.get(0) != null && ((fc7) arrayList.get(0)).k != null && ((fc7) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                    int i15 = ((fc7) arrayList.get(0)).k.date;
                                                    i13 = ((fc7) arrayList.get(0)).k.schedule_repeat_period;
                                                    i12 = i15;
                                                }
                                            }
                                            i12 = 0;
                                            i13 = 0;
                                        } else {
                                            i12 = message.date;
                                            i13 = i14;
                                        }
                                        if (i12 > 0 && i13 > 0) {
                                            String a0 = wi6.a0(null, null, 2131748186, Integer.valueOf(i13));
                                            if (i13 == 31536000) {
                                                a0 = wi6.M0(2131748182, null);
                                            } else if (i13 >= 2592000) {
                                                a0 = wi6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                            } else if (i13 >= 604800) {
                                                a0 = wi6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                            } else if (i13 >= 86400) {
                                                a0 = wi6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                            }
                                            String str4 = a0;
                                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, k0cVar, parentActivity);
                                            String M0 = wi6.M0(2131748180, null);
                                            de deVar4 = alertDialog$Builder3.a;
                                            deVar4.S = M0;
                                            deVar4.U = wi6.M0(2131748181, null);
                                            final int i16 = i12;
                                            alertDialog$Builder3.g(str4, new vd() { // from class: th
                                                @Override // vd
                                                public final void u(de deVar5, int i17) {
                                                    ac7 ac7Var2 = ac7.this;
                                                    int i18 = currentAccount;
                                                    e eVar2 = eVar;
                                                    int i19 = i16;
                                                    int i20 = i13;
                                                    if (ac7Var2 != null) {
                                                        ArrayList arrayList2 = ac7Var2.d;
                                                        if (!arrayList2.isEmpty()) {
                                                            pia.B(i18).t((fc7) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                            return;
                                                        }
                                                    }
                                                    pia.B(i18).t(fc7Var, eVar2, i19 + i20, i20);
                                                }
                                            });
                                            final long j3 = j2;
                                            final boolean z17 = z;
                                            alertDialog$Builder3.h(wi6.M0(2131748193, null), new vd() { // from class: xh
                                                @Override // vd
                                                public final void u(de deVar5, int i17) {
                                                    SparseArray[] sparseArrayArr2;
                                                    ArrayList arrayList2;
                                                    int i18;
                                                    long j4;
                                                    ArrayList arrayList3;
                                                    TLRPC.Peer peer;
                                                    int i19;
                                                    long j5;
                                                    ArrayList arrayList4;
                                                    boolean z18 = z17;
                                                    int i20 = currentAccount;
                                                    long e = z18 ? znc.h(i20).e() : j3;
                                                    fc7 fc7Var3 = fc7Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j6 = j;
                                                    int i21 = i;
                                                    int i22 = i2;
                                                    ArrayList arrayList5 = null;
                                                    if (fc7Var3 != null) {
                                                        ArrayList arrayList6 = new ArrayList();
                                                        ac7 ac7Var2 = ac7Var;
                                                        if (ac7Var2 != null) {
                                                            ArrayList arrayList7 = ac7Var2.d;
                                                            int i23 = 0;
                                                            while (i23 < arrayList7.size()) {
                                                                fc7 fc7Var4 = (fc7) arrayList7.get(i23);
                                                                arrayList6.add(Integer.valueOf(fc7Var4.i1()));
                                                                if (encryptedChat2 != null) {
                                                                    arrayList4 = arrayList6;
                                                                    if (fc7Var4.k.random_id == 0 || fc7Var4.D == 10) {
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                    } else {
                                                                        if (arrayList5 == null) {
                                                                            arrayList5 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList8 = arrayList5;
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                        arrayList8.add(Long.valueOf(fc7Var4.k.random_id));
                                                                        arrayList5 = arrayList8;
                                                                    }
                                                                } else {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList4 = arrayList6;
                                                                }
                                                                i23++;
                                                                arrayList6 = arrayList4;
                                                                i20 = i19;
                                                                e = j5;
                                                            }
                                                            i18 = i20;
                                                            j4 = e;
                                                        } else {
                                                            i18 = i20;
                                                            j4 = e;
                                                            arrayList6.add(Integer.valueOf(fc7Var3.i1()));
                                                            if (encryptedChat2 != null && fc7Var3.k.random_id != 0 && fc7Var3.D != 10) {
                                                                ArrayList arrayList9 = new ArrayList();
                                                                arrayList9.add(Long.valueOf(fc7Var3.k.random_id));
                                                                arrayList3 = arrayList9;
                                                                pk7.u1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = fc7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                            }
                                                        }
                                                        arrayList3 = arrayList5;
                                                        pk7.u1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = fc7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                    } else {
                                                        long j7 = e;
                                                        int i24 = 1;
                                                        while (i24 >= 0) {
                                                            ArrayList arrayList10 = new ArrayList();
                                                            int i25 = 0;
                                                            while (true) {
                                                                sparseArrayArr2 = sparseArrayArr;
                                                                if (i25 >= sparseArrayArr2[i24].size()) {
                                                                    break;
                                                                }
                                                                arrayList10.add(Integer.valueOf(sparseArrayArr2[i24].keyAt(i25)));
                                                                i25++;
                                                            }
                                                            if (encryptedChat2 != null) {
                                                                ArrayList arrayList11 = new ArrayList();
                                                                for (int i26 = 0; i26 < sparseArrayArr2[i24].size(); i26++) {
                                                                    fc7 fc7Var5 = (fc7) sparseArrayArr2[i24].valueAt(i26);
                                                                    long j8 = fc7Var5.k.random_id;
                                                                    if (j8 != 0 && fc7Var5.D != 10) {
                                                                        arrayList11.add(Long.valueOf(j8));
                                                                    }
                                                                }
                                                                arrayList2 = arrayList11;
                                                            } else {
                                                                arrayList2 = null;
                                                            }
                                                            pk7.u1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                            sparseArrayArr2[i24].clear();
                                                            i24--;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            });
                                            alertDialog$Builder3.j(wi6.M0(2131752564, null), null);
                                            alertDialog$Builder3.c(-2);
                                            alertDialog$Builder3.c(-3);
                                            final byte b = 2;
                                            deVar4.O = new DialogInterface.OnDismissListener() { // from class: uh
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b2 = b;
                                                    an1 an1Var2 = an1Var;
                                                    switch (b2) {
                                                        case 0:
                                                            an1Var2.run();
                                                            break;
                                                        case 1:
                                                            if (an1Var2 != null) {
                                                                an1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (an1Var2 != null) {
                                                                an1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            alertDialog$Builder3.o();
                                            return;
                                        }
                                        fc7Var2 = fc7Var;
                                    }
                                    final an1 an1Var2 = an1Var;
                                    final int i17 = currentAccount;
                                    int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                    pk7.u1(i17).n4.h.g(TimeUnit.SECONDS);
                                    if (fc7Var2 != null) {
                                        z3 = !fc7Var2.d3() || Math.abs(currentTime - fc7Var2.k.date) > 86400;
                                        if (fc7Var2.Z3()) {
                                            TLRPC.Message message2 = fc7Var2.k;
                                            z4 = message2.paid_suggested_post_stars;
                                            z2 = message2.paid_suggested_post_ton;
                                        } else {
                                            z4 = false;
                                            z2 = false;
                                        }
                                    } else {
                                        int i18 = 0;
                                        z2 = false;
                                        boolean z18 = false;
                                        boolean z19 = false;
                                        while (i18 < 2) {
                                            int i19 = 0;
                                            while (true) {
                                                i3 = i18;
                                                if (i19 < sparseArrayArr[i18].size()) {
                                                    fc7 fc7Var3 = (fc7) sparseArrayArr[i3].valueAt(i19);
                                                    if (fc7Var3.d3()) {
                                                        i4 = i19;
                                                    } else {
                                                        i4 = i19;
                                                    }
                                                    z18 = true;
                                                    if (fc7Var3.Z3()) {
                                                        TLRPC.Message message3 = fc7Var3.k;
                                                        z19 |= message3.paid_suggested_post_stars;
                                                        z2 |= message3.paid_suggested_post_ton;
                                                    }
                                                    i19 = i4 + 1;
                                                    i18 = i3;
                                                }
                                            }
                                            i18 = i3 + 1;
                                        }
                                        z3 = z18;
                                        z4 = z19;
                                    }
                                    if (ac7Var != null) {
                                        ArrayList arrayList2 = ac7Var.d;
                                        z6 = z4;
                                        z5 = z3;
                                        int i20 = 0;
                                        while (i20 < arrayList2.size()) {
                                            fc7 fc7Var4 = (fc7) arrayList2.get(i20);
                                            if (fc7Var4.Z3()) {
                                                TLRPC.Message message4 = fc7Var4.k;
                                                i11 = i20;
                                                z6 |= message4.paid_suggested_post_stars;
                                                z2 |= message4.paid_suggested_post_ton;
                                            } else {
                                                i11 = i20;
                                            }
                                            i20 = i11 + 1;
                                        }
                                    } else {
                                        z5 = z3;
                                        z6 = z4;
                                    }
                                    final boolean[] zArr = new boolean[1];
                                    boolean z20 = user != null && pk7.u1(i17).X2;
                                    int i21 = user != null ? pk7.u1(i17).W2 : pk7.u1(i17).V2;
                                    if (encryptedChat == null && user != null && z20) {
                                        z7 = z20;
                                        if (i21 == Integer.MAX_VALUE) {
                                            z8 = true;
                                            if (chat != null || !chat.megagroup || z15 || z) {
                                                i5 = i17;
                                                if (!z15 || z || bf2.T(chat) || encryptedChat != null) {
                                                    deVar = deVar3;
                                                    i6 = 0;
                                                    z9 = false;
                                                } else {
                                                    if ((user == null || user.id == znc.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                        i6 = 0;
                                                        z11 = false;
                                                    } else if (fc7Var2 != null) {
                                                        i6 = (fc7Var2.w4() || !((messageAction = fc7Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(fc7Var2.X3() || z7 || bf2.N(chat)) || currentTime - fc7Var2.k.date > i21)) ? 0 : 1;
                                                        z11 = !fc7Var2.X3();
                                                    } else {
                                                        int i22 = 1;
                                                        z11 = false;
                                                        int i23 = 0;
                                                        while (i22 >= 0) {
                                                            int i24 = 0;
                                                            while (true) {
                                                                i8 = i22;
                                                                if (i24 < sparseArrayArr[i22].size()) {
                                                                    fc7 fc7Var5 = (fc7) sparseArrayArr[i8].valueAt(i24);
                                                                    int i25 = i24;
                                                                    TLRPC.MessageAction messageAction3 = fc7Var5.k.action;
                                                                    boolean z21 = z11;
                                                                    if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((fc7Var5.X3() || z7 || (chat != null && bf2.w(2, chat))) && currentTime - fc7Var5.k.date <= i21)) {
                                                                        i23++;
                                                                        if (!z21 && !fc7Var5.X3()) {
                                                                            z11 = true;
                                                                            i24 = i25 + 1;
                                                                            i22 = i8;
                                                                        }
                                                                    }
                                                                    z11 = z21;
                                                                    i24 = i25 + 1;
                                                                    i22 = i8;
                                                                }
                                                            }
                                                            i22 = i8 - 1;
                                                        }
                                                        i6 = i23;
                                                    }
                                                    if (i6 <= 0 || !z5 || (user != null && moc.z(user))) {
                                                        deVar = deVar3;
                                                        z9 = z11;
                                                    } else {
                                                        FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                        dj2 dj2Var2 = new dj2(1, k0cVar, parentActivity);
                                                        dj2Var2.setBackgroundDrawable(p0c.L0(false));
                                                        if (z8) {
                                                            dj2Var = dj2Var2;
                                                            dj2Var.e(wi6.a0("DeleteMessagesOptionAlso", null, 2131751481, moc.k(user, true)), "", false, false, false);
                                                        } else {
                                                            dj2Var = dj2Var2;
                                                            if (chat == null) {
                                                                str = null;
                                                                i7 = 2131751482;
                                                            } else if (z11 || i6 == size) {
                                                                dj2Var.e(wi6.M0(2131751496, null), "", false, false, false);
                                                            } else {
                                                                i7 = 2131751482;
                                                                str = null;
                                                            }
                                                            dj2Var.e(wi6.M0(i7, str), "", false, false, false);
                                                        }
                                                        dj2 dj2Var3 = dj2Var;
                                                        dj2Var3.setPadding(wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                                        frameLayout.addView(dj2Var3, n6f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                        dj2Var3.setOnClickListener(new xe(zArr, (byte) 4));
                                                        alertDialog$Builder2.n(frameLayout);
                                                        deVar3.H = (byte) 9;
                                                        deVar = deVar3;
                                                        z9 = z11;
                                                        z10 = true;
                                                    }
                                                }
                                                z10 = false;
                                            } else {
                                                ArrayList arrayList3 = new ArrayList();
                                                if (fc7Var2 != null) {
                                                    TLRPC.MessageAction messageAction4 = fc7Var2.k.action;
                                                    if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                        if (ac7Var != null) {
                                                            arrayList3.addAll(ac7Var.d);
                                                        } else {
                                                            arrayList3.add(fc7Var2);
                                                        }
                                                    }
                                                    i9 = (!fc7Var2.w4() && fc7.E0(fc7Var2.k) == j && ((messageAction2 = fc7Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && fc7Var2.X3() && currentTime - fc7Var2.k.date <= i21) ? 1 : 0;
                                                } else {
                                                    int i26 = 1;
                                                    int i27 = 0;
                                                    while (i26 >= 0) {
                                                        int i28 = i27;
                                                        int i29 = 0;
                                                        while (i29 < sparseArrayArr[i26].size()) {
                                                            fc7 fc7Var6 = (fc7) sparseArrayArr[i26].valueAt(i29);
                                                            int i30 = i29;
                                                            if (i26 == 1 && fc7Var6.X3()) {
                                                                TLRPC.Message message5 = fc7Var6.k;
                                                                i10 = i26;
                                                                if (message5.action == null && currentTime - message5.date <= i21) {
                                                                    i28++;
                                                                }
                                                            } else {
                                                                i10 = i26;
                                                            }
                                                            arrayList3.add(fc7Var6);
                                                            i29 = i30 + 1;
                                                            i26 = i10;
                                                        }
                                                        i26--;
                                                        i27 = i28;
                                                    }
                                                    i9 = i27;
                                                }
                                                int i31 = i9;
                                                byte b2 = 0;
                                                ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new yh(b2)).mapToLong(new zh(b2)).distinct().mapToObj(new LongFunction() { // from class: ai
                                                    @Override // java.util.function.LongFunction
                                                    public final Object apply(long j4) {
                                                        int i32 = i17;
                                                        return j4 > 0 ? pk7.u1(i32).Z1(Long.valueOf(j4)) : pk7.u1(i32).M0(Long.valueOf(-j4));
                                                    }
                                                }).filter(new yh((byte) 1)).filter(new bi((byte) 0, znc.h(i17).e())).collect(Collectors.toCollection(new en1((byte) 0)));
                                                if (!arrayList4.isEmpty()) {
                                                    if (channelParticipantArr != null) {
                                                        eh3 eh3Var = new eh3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                        if (an1Var2 != null) {
                                                            final byte b3 = 0;
                                                            eh3Var.G0 = new DialogInterface.OnDismissListener() { // from class: uh
                                                                @Override // android.content.DialogInterface.OnDismissListener
                                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                                    byte b22 = b3;
                                                                    an1 an1Var22 = an1Var2;
                                                                    switch (b22) {
                                                                        case 0:
                                                                            an1Var22.run();
                                                                            break;
                                                                        case 1:
                                                                            if (an1Var22 != null) {
                                                                                an1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            if (an1Var22 != null) {
                                                                                an1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                        }
                                                        eh3Var.show();
                                                        return;
                                                    }
                                                    final de[] deVarArr = {new de(3, null, parentActivity)};
                                                    final int size2 = arrayList4.size();
                                                    final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                    int[] iArr = new int[size2];
                                                    int[] iArr2 = new int[1];
                                                    final int i32 = 0;
                                                    while (i32 < size2) {
                                                        TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                                                        tLMethod_channels_getParticipant.channel = pk7.i1(chat);
                                                        tLMethod_channels_getParticipant.participant = pk7.m1((TLObject) arrayList4.get(i32));
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                        ArrayList arrayList5 = arrayList4;
                                                        final int[] iArr3 = iArr2;
                                                        final int[] iArr4 = iArr;
                                                        final an1 an1Var3 = an1Var2;
                                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: ci
                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                                final int[] iArr5 = iArr3;
                                                                final int[] iArr6 = iArr4;
                                                                final int i33 = i32;
                                                                final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                                final int i34 = size2;
                                                                final de[] deVarArr2 = deVarArr;
                                                                final e eVar2 = eVar;
                                                                final TLRPC.User user2 = user;
                                                                final TLRPC.Chat chat2 = chat;
                                                                final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                                final TLRPC.ChatFull chatFull2 = chatFull;
                                                                final long j4 = j;
                                                                final fc7 fc7Var7 = fc7Var;
                                                                final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                                final ac7 ac7Var2 = ac7Var;
                                                                final int i35 = i;
                                                                final int i36 = i2;
                                                                final Runnable runnable2 = runnable;
                                                                final an1 an1Var4 = an1Var3;
                                                                final k0c k0cVar2 = k0cVar;
                                                                bm.g3(new Runnable() { // from class: kf
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        de[] deVarArr3 = deVarArr2;
                                                                        int[] iArr7 = iArr5;
                                                                        iArr7[0] = iArr7[0] + 1;
                                                                        int[] iArr8 = iArr6;
                                                                        int i37 = i33;
                                                                        iArr8[i37] = 0;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.ChannelParticipant[] channelParticipantArr4 = channelParticipantArr3;
                                                                        if (tLObject2 != null) {
                                                                            channelParticipantArr4[i37] = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                                        }
                                                                        if (iArr7[0] == i34) {
                                                                            try {
                                                                                deVarArr3[0].dismiss();
                                                                            } catch (Throwable unused) {
                                                                            }
                                                                            deVarArr3[0] = null;
                                                                            dk.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, fc7Var7, sparseArrayArr2, ac7Var2, i35, i36, channelParticipantArr4, runnable2, an1Var4, k0cVar2);
                                                                        }
                                                                    }
                                                                });
                                                            }
                                                        };
                                                        int i33 = i32;
                                                        iArr4[i33] = connectionsManager.sendRequest(tLMethod_channels_getParticipant, requestDelegate);
                                                        an1Var2 = an1Var;
                                                        size2 = size2;
                                                        iArr = iArr4;
                                                        iArr2 = iArr3;
                                                        i32 = i33 + 1;
                                                        i17 = i17;
                                                        arrayList4 = arrayList5;
                                                    }
                                                    bm.h3(new ef7((Object) deVarArr, (Object) iArr, i17, (Object) an1Var, (Object) eVar, (byte) 3), 1000L);
                                                    return;
                                                }
                                                i5 = i17;
                                                if (i31 <= 0 || !z5) {
                                                    z14 = false;
                                                } else {
                                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                    dj2 dj2Var4 = new dj2(1, k0cVar, parentActivity);
                                                    dj2Var4.setBackgroundDrawable(p0c.L0(false));
                                                    dj2Var4.e(wi6.M0(2131751482, null), "", false, false, false);
                                                    dj2Var4.setPadding(wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                                    frameLayout2.addView(dj2Var4, n6f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    dj2Var4.setOnClickListener(new xe(zArr, (byte) 3));
                                                    alertDialog$Builder2.n(frameLayout2);
                                                    deVar3.H = (byte) 9;
                                                    z14 = true;
                                                }
                                                deVar = deVar3;
                                                z10 = z14;
                                                i6 = i31;
                                                z9 = false;
                                            }
                                            de deVar5 = deVar;
                                            int i34 = i6;
                                            final long j4 = j2;
                                            int i35 = size;
                                            boolean z22 = z2;
                                            z12 = z;
                                            final int i36 = i5;
                                            final byte b4 = 1;
                                            vd vdVar = new vd() { // from class: wh
                                                /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                                /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                                /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                                /* JADX WARN: Type inference failed for: r3v13 */
                                                /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                                /* JADX WARN: Type inference failed for: r3v15 */
                                                @Override // vd
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public final void u(de deVar6, int i37) {
                                                    SparseArray[] sparseArrayArr2;
                                                    ArrayList arrayList6;
                                                    int i38;
                                                    long j5;
                                                    char c;
                                                    ArrayList arrayList7;
                                                    ?? r3;
                                                    ArrayList arrayList8;
                                                    long j6;
                                                    int i39;
                                                    int size3;
                                                    int i40;
                                                    long j7;
                                                    TLRPC.Peer peer;
                                                    long j8;
                                                    boolean z23 = z12;
                                                    int i41 = i36;
                                                    long e = z23 ? znc.h(i41).e() : j4;
                                                    fc7 fc7Var7 = fc7Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j9 = j;
                                                    int i42 = i;
                                                    boolean[] zArr2 = zArr;
                                                    int i43 = i2;
                                                    ArrayList arrayList9 = null;
                                                    if (fc7Var7 != null) {
                                                        ArrayList arrayList10 = new ArrayList();
                                                        ArrayList arrayList11 = new ArrayList();
                                                        ac7 ac7Var2 = ac7Var;
                                                        if (ac7Var2 != null) {
                                                            ArrayList arrayList12 = ac7Var2.d;
                                                            c = 0;
                                                            int i44 = 0;
                                                            while (i44 < arrayList12.size()) {
                                                                fc7 fc7Var8 = (fc7) arrayList12.get(i44);
                                                                int i45 = i41;
                                                                if (fc7.m3(fc7Var8.k)) {
                                                                    arrayList10.add(fc7Var8);
                                                                } else {
                                                                    arrayList11.add(Integer.valueOf(fc7Var8.i1()));
                                                                    if (encryptedChat2 != null) {
                                                                        j8 = e;
                                                                        if (fc7Var8.k.random_id != 0 && fc7Var8.D != 10) {
                                                                            if (arrayList9 == null) {
                                                                                arrayList9 = new ArrayList();
                                                                            }
                                                                            ArrayList arrayList13 = arrayList9;
                                                                            arrayList13.add(Long.valueOf(fc7Var8.k.random_id));
                                                                            arrayList9 = arrayList13;
                                                                        }
                                                                        i44++;
                                                                        e = j8;
                                                                        i41 = i45;
                                                                    }
                                                                }
                                                                j8 = e;
                                                                i44++;
                                                                e = j8;
                                                                i41 = i45;
                                                            }
                                                            i38 = i41;
                                                            j5 = e;
                                                        } else {
                                                            i38 = i41;
                                                            j5 = e;
                                                            c = 0;
                                                            if (fc7.m3(fc7Var7.k)) {
                                                                arrayList10.add(fc7Var7);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(fc7Var7.i1()));
                                                                if (encryptedChat2 != null && fc7Var7.k.random_id != 0 && fc7Var7.D != 10) {
                                                                    ArrayList arrayList14 = new ArrayList();
                                                                    arrayList14.add(Long.valueOf(fc7Var7.k.random_id));
                                                                    arrayList7 = arrayList14;
                                                                    long j10 = (j9 == 0 && (peer = fc7Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                    if (arrayList11.isEmpty()) {
                                                                        r3 = c;
                                                                        arrayList8 = arrayList10;
                                                                        j6 = j10;
                                                                        i39 = 1;
                                                                        pk7.u1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
                                                                    } else {
                                                                        r3 = c;
                                                                        arrayList8 = arrayList10;
                                                                        j6 = j10;
                                                                        i39 = 1;
                                                                    }
                                                                    size3 = arrayList8.size();
                                                                    i40 = r3;
                                                                    while (i40 < size3) {
                                                                        Object obj = arrayList8.get(i40);
                                                                        i40++;
                                                                        fc7 fc7Var9 = (fc7) obj;
                                                                        pk7 u1 = pk7.u1(i38);
                                                                        ArrayList arrayList15 = new ArrayList();
                                                                        arrayList15.add(Integer.valueOf(fc7Var9.i1()));
                                                                        if (j6 == 0 || !qi3.y(j6)) {
                                                                            j7 = 0;
                                                                        } else {
                                                                            TLRPC.Chat M02 = u1.M0(Long.valueOf(-j6));
                                                                            j7 = bf2.T(M02) ? M02.id : 0L;
                                                                        }
                                                                        u1.v3(arrayList15, j6);
                                                                        en7 messagesStorage = u1.getMessagesStorage();
                                                                        int T0 = fc7Var9.T0();
                                                                        messagesStorage.getClass();
                                                                        kp6 kp6Var = new kp6(i39);
                                                                        ArrayList arrayList16 = new ArrayList(i39);
                                                                        arrayList16.add(Integer.valueOf(T0));
                                                                        kp6Var.k(j6, arrayList16);
                                                                        messagesStorage.J(new vh7(messagesStorage, kp6Var, (boolean) r3, (byte) 2));
                                                                        u1.getMessagesStorage().S0(j6, arrayList15, true, true, fc7.n5(fc7Var9.k) ? 9 : r3, i42);
                                                                        u1.getMessagesStorage().W1(j6, j7, arrayList15, null);
                                                                        xw7 notificationCenter = u1.getNotificationCenter();
                                                                        Long valueOf = Long.valueOf(j7);
                                                                        Integer valueOf2 = Integer.valueOf((int) r3);
                                                                        Object[] objArr = new Object[6];
                                                                        objArr[r3] = arrayList15;
                                                                        objArr[i39] = valueOf;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        objArr[2] = bool;
                                                                        objArr[3] = bool;
                                                                        objArr[4] = bool;
                                                                        objArr[5] = valueOf2;
                                                                        notificationCenter.k(xw7.v, objArr);
                                                                        if (!fc7.n5(fc7Var9.k) || fc7Var9.l5()) {
                                                                            TLMethod_ephemeral_deleteMessage tLMethod_ephemeral_deleteMessage = new TLMethod_ephemeral_deleteMessage();
                                                                            tLMethod_ephemeral_deleteMessage.peer = u1.l1(fc7.E0(fc7Var9.k));
                                                                            TLRPC.Message message6 = fc7Var9.k;
                                                                            tLMethod_ephemeral_deleteMessage.receiver_id = u1.q1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                            tLMethod_ephemeral_deleteMessage.id = fc7Var9.T0();
                                                                            u1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteMessage, new wq0(r3));
                                                                        } else {
                                                                            TLMethod_ephemeral_deleteWelcomeMessage tLMethod_ephemeral_deleteWelcomeMessage = new TLMethod_ephemeral_deleteWelcomeMessage();
                                                                            tLMethod_ephemeral_deleteWelcomeMessage.peer = u1.l1(fc7.E0(fc7Var9.k));
                                                                            tLMethod_ephemeral_deleteWelcomeMessage.id = fc7Var9.T0();
                                                                            u1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteWelcomeMessage, new wq0(r3));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        arrayList7 = arrayList9;
                                                        if (j9 == 0) {
                                                        }
                                                        if (arrayList11.isEmpty()) {
                                                        }
                                                        size3 = arrayList8.size();
                                                        i40 = r3;
                                                        while (i40 < size3) {
                                                        }
                                                    } else {
                                                        long j11 = e;
                                                        int i46 = 0;
                                                        int i47 = 1;
                                                        while (i47 >= 0) {
                                                            ArrayList arrayList17 = new ArrayList();
                                                            int i48 = i46;
                                                            while (true) {
                                                                sparseArrayArr2 = sparseArrayArr;
                                                                if (i48 >= sparseArrayArr2[i47].size()) {
                                                                    break;
                                                                }
                                                                arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                                i48++;
                                                            }
                                                            if (encryptedChat2 != null) {
                                                                arrayList6 = new ArrayList();
                                                                int i49 = i46;
                                                                while (i49 < sparseArrayArr2[i47].size()) {
                                                                    fc7 fc7Var10 = (fc7) sparseArrayArr2[i47].valueAt(i49);
                                                                    int i50 = i46;
                                                                    long j12 = fc7Var10.k.random_id;
                                                                    if (j12 != 0 && fc7Var10.D != 10) {
                                                                        arrayList6.add(Long.valueOf(j12));
                                                                    }
                                                                    i49++;
                                                                    i46 = i50;
                                                                }
                                                            } else {
                                                                arrayList6 = null;
                                                            }
                                                            int i51 = i46;
                                                            pk7.u1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                            sparseArrayArr2[i47].clear();
                                                            i47--;
                                                            i46 = i51;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            };
                                            if (z12) {
                                                deVar2 = deVar5;
                                                str2 = null;
                                                if (i35 == 1) {
                                                    deVar2.S = wi6.M0(2131751452, null);
                                                } else {
                                                    deVar2.S = wi6.a0(null, null, 2131751475, wi6.G(i35, "messages", new Object[0]));
                                                }
                                            } else if (i35 == 1) {
                                                str2 = null;
                                                deVar2 = deVar5;
                                                deVar2.S = wi6.M0(2131743313, null);
                                            } else {
                                                deVar2 = deVar5;
                                                str2 = null;
                                                deVar2.S = wi6.a0(null, null, 2131743314, wi6.G(i35, "messages", new Object[0]));
                                            }
                                            if (z12) {
                                                if (chat == null || !z9) {
                                                    if (!z10 || z8 || i34 == i35) {
                                                        if (chat == null || !chat.megagroup || z15) {
                                                            if (i35 == 1) {
                                                                deVar2.U = wi6.M0(2131754078, null);
                                                            } else {
                                                                deVar2.U = wi6.M0(2131754086, null);
                                                            }
                                                        } else if (i35 == 1) {
                                                            deVar2.U = wi6.M0((fc7Var == null || !fc7.m3(fc7Var.k)) ? 2131754077 : 2131754078, null);
                                                        } else {
                                                            deVar2.U = wi6.M0(2131754085, null);
                                                        }
                                                    } else if (chat != null) {
                                                        deVar2.U = wi6.a0("DeleteMessagesTextGroup", null, 2131751477, wi6.G(i34, "messages", new Object[0]));
                                                    } else {
                                                        deVar2.U = bm.W2(wi6.a0("DeleteMessagesText", null, 2131751478, wi6.G(i34, "messages", new Object[0]), moc.k(user, true)));
                                                    }
                                                } else if (z10 && i34 != i35) {
                                                    deVar2.U = wi6.a0(null, null, 2131751476, wi6.G(i34, "messages", new Object[0]));
                                                } else if (i35 == 1) {
                                                    deVar2.U = wi6.M0(2131754078, null);
                                                } else {
                                                    deVar2.U = wi6.M0(2131754086, null);
                                                }
                                            } else if (i35 == 1) {
                                                deVar2.U = wi6.M0(2131754048, str2);
                                            } else {
                                                deVar2.U = wi6.M0(2131754049, str2);
                                            }
                                            if (fc7Var == null) {
                                                z13 = fc7Var.E3() && !fc7.v3(fc7Var.k);
                                                if (z13) {
                                                    long j5 = ((TLRPC.TL_messageMediaGiveaway) fc7Var.k.media).until_date * 1000;
                                                    str3 = wi6.D0().t0().format(new Date(j5));
                                                    z13 = System.currentTimeMillis() < j5;
                                                }
                                                str3 = null;
                                            } else if (i35 == 1) {
                                                boolean z23 = false;
                                                str3 = null;
                                                for (int i37 = 1; i37 >= 0; i37--) {
                                                    for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                        fc7 fc7Var7 = (fc7) sparseArrayArr[i37].valueAt(i38);
                                                        boolean z24 = fc7Var7.E3() && !fc7.v3(fc7Var7.k);
                                                        if (z24) {
                                                            long j6 = ((TLRPC.TL_messageMediaGiveaway) fc7Var7.k.media).until_date * 1000;
                                                            str3 = wi6.D0().t0().format(new Date(j6));
                                                            z23 = System.currentTimeMillis() < j6;
                                                        } else {
                                                            z23 = z24;
                                                        }
                                                    }
                                                }
                                                z13 = z23;
                                            } else {
                                                z13 = false;
                                                str3 = null;
                                            }
                                            TimeUnit timeUnit = TimeUnit.HOURS;
                                            if (z6) {
                                                AlertDialog$Builder alertDialog$Builder4 = alertDialog$Builder2;
                                                r8 = 0;
                                                r8 = 0;
                                                r8 = 0;
                                                if (z22) {
                                                    int g = (int) pk7.u1(i36).n4.h.g(timeUnit);
                                                    deVar2.S = wi6.M0(2131743811, null);
                                                    deVar2.U = bm.W2(wi6.a0(null, null, 2131743810, Integer.valueOf(g)));
                                                    alertDialog$Builder4.j(wi6.M0(2131743813, null), vdVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else if (!z13 || z12) {
                                                    alertDialog$Builder4.j(wi6.M0(z12 ? 2131745913 : 2131751554, null), vdVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else {
                                                    deVar2.S = wi6.M0(2131753466, null);
                                                    deVar2.U = bm.W2(wi6.a0(null, null, 2131753467, str3));
                                                    alertDialog$Builder4.h(wi6.M0(2131751554, null), vdVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                }
                                            } else {
                                                int g2 = (int) pk7.u1(i36).n4.h.g(timeUnit);
                                                r8 = 0;
                                                deVar2.S = wi6.M0(2131743814, null);
                                                deVar2.U = bm.W2(wi6.a0(null, null, 2131743812, Integer.valueOf(g2)));
                                                AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                                alertDialog$Builder5.j(wi6.M0(2131743813, null), vdVar);
                                                alertDialog$Builder = alertDialog$Builder5;
                                            }
                                            alertDialog$Builder.g(wi6.M0(2131752564, r8), r8);
                                            deVar2.O = new DialogInterface.OnDismissListener() { // from class: uh
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b22 = b4;
                                                    an1 an1Var22 = an1Var;
                                                    switch (b22) {
                                                        case 0:
                                                            an1Var22.run();
                                                            break;
                                                        case 1:
                                                            if (an1Var22 != null) {
                                                                an1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (an1Var22 != null) {
                                                                an1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            eVar.showDialog(deVar2);
                                            textView = (TextView) deVar2.d(-1);
                                            if (textView != null) {
                                                r1c.X(textView, p0c.k7, r8);
                                            }
                                            textView2 = (TextView) deVar2.d(-3);
                                            if (textView2 == null) {
                                                deVar2.u0.setPadding(bm.M(12.0f), bm.M(0.0f), bm.M(8.0f), bm.M(12.0f));
                                                ((ViewGroup.MarginLayoutParams) deVar2.u0.getLayoutParams()).topMargin = bm.M(-8.0f);
                                                r1c.X(textView2, p0c.k7, null);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        z7 = z20;
                                    }
                                    z8 = false;
                                    if (chat != null) {
                                    }
                                    i5 = i17;
                                    if (z15) {
                                    }
                                    deVar = deVar3;
                                    i6 = 0;
                                    z9 = false;
                                    z10 = false;
                                    de deVar52 = deVar;
                                    int i342 = i6;
                                    final long j42 = j2;
                                    int i352 = size;
                                    boolean z222 = z2;
                                    z12 = z;
                                    final int i362 = i5;
                                    final byte b42 = 1;
                                    vd vdVar2 = new vd() { // from class: wh
                                        /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                        /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                        /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                        /* JADX WARN: Type inference failed for: r3v13 */
                                        /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                        /* JADX WARN: Type inference failed for: r3v15 */
                                        @Override // vd
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final void u(de deVar6, int i372) {
                                            SparseArray[] sparseArrayArr2;
                                            ArrayList arrayList6;
                                            int i382;
                                            long j52;
                                            char c;
                                            ArrayList arrayList7;
                                            ?? r3;
                                            ArrayList arrayList8;
                                            long j62;
                                            int i39;
                                            int size3;
                                            int i40;
                                            long j7;
                                            TLRPC.Peer peer;
                                            long j8;
                                            boolean z232 = z12;
                                            int i41 = i362;
                                            long e = z232 ? znc.h(i41).e() : j42;
                                            fc7 fc7Var72 = fc7Var;
                                            TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                            long j9 = j;
                                            int i42 = i;
                                            boolean[] zArr2 = zArr;
                                            int i43 = i2;
                                            ArrayList arrayList9 = null;
                                            if (fc7Var72 != null) {
                                                ArrayList arrayList10 = new ArrayList();
                                                ArrayList arrayList11 = new ArrayList();
                                                ac7 ac7Var2 = ac7Var;
                                                if (ac7Var2 != null) {
                                                    ArrayList arrayList12 = ac7Var2.d;
                                                    c = 0;
                                                    int i44 = 0;
                                                    while (i44 < arrayList12.size()) {
                                                        fc7 fc7Var8 = (fc7) arrayList12.get(i44);
                                                        int i45 = i41;
                                                        if (fc7.m3(fc7Var8.k)) {
                                                            arrayList10.add(fc7Var8);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(fc7Var8.i1()));
                                                            if (encryptedChat2 != null) {
                                                                j8 = e;
                                                                if (fc7Var8.k.random_id != 0 && fc7Var8.D != 10) {
                                                                    if (arrayList9 == null) {
                                                                        arrayList9 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList13 = arrayList9;
                                                                    arrayList13.add(Long.valueOf(fc7Var8.k.random_id));
                                                                    arrayList9 = arrayList13;
                                                                }
                                                                i44++;
                                                                e = j8;
                                                                i41 = i45;
                                                            }
                                                        }
                                                        j8 = e;
                                                        i44++;
                                                        e = j8;
                                                        i41 = i45;
                                                    }
                                                    i382 = i41;
                                                    j52 = e;
                                                } else {
                                                    i382 = i41;
                                                    j52 = e;
                                                    c = 0;
                                                    if (fc7.m3(fc7Var72.k)) {
                                                        arrayList10.add(fc7Var72);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(fc7Var72.i1()));
                                                        if (encryptedChat2 != null && fc7Var72.k.random_id != 0 && fc7Var72.D != 10) {
                                                            ArrayList arrayList14 = new ArrayList();
                                                            arrayList14.add(Long.valueOf(fc7Var72.k.random_id));
                                                            arrayList7 = arrayList14;
                                                            long j10 = (j9 == 0 && (peer = fc7Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                            if (arrayList11.isEmpty()) {
                                                                r3 = c;
                                                                arrayList8 = arrayList10;
                                                                j62 = j10;
                                                                i39 = 1;
                                                                pk7.u1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
                                                            } else {
                                                                r3 = c;
                                                                arrayList8 = arrayList10;
                                                                j62 = j10;
                                                                i39 = 1;
                                                            }
                                                            size3 = arrayList8.size();
                                                            i40 = r3;
                                                            while (i40 < size3) {
                                                                Object obj = arrayList8.get(i40);
                                                                i40++;
                                                                fc7 fc7Var9 = (fc7) obj;
                                                                pk7 u1 = pk7.u1(i382);
                                                                ArrayList arrayList15 = new ArrayList();
                                                                arrayList15.add(Integer.valueOf(fc7Var9.i1()));
                                                                if (j62 == 0 || !qi3.y(j62)) {
                                                                    j7 = 0;
                                                                } else {
                                                                    TLRPC.Chat M02 = u1.M0(Long.valueOf(-j62));
                                                                    j7 = bf2.T(M02) ? M02.id : 0L;
                                                                }
                                                                u1.v3(arrayList15, j62);
                                                                en7 messagesStorage = u1.getMessagesStorage();
                                                                int T0 = fc7Var9.T0();
                                                                messagesStorage.getClass();
                                                                kp6 kp6Var = new kp6(i39);
                                                                ArrayList arrayList16 = new ArrayList(i39);
                                                                arrayList16.add(Integer.valueOf(T0));
                                                                kp6Var.k(j62, arrayList16);
                                                                messagesStorage.J(new vh7(messagesStorage, kp6Var, (boolean) r3, (byte) 2));
                                                                u1.getMessagesStorage().S0(j62, arrayList15, true, true, fc7.n5(fc7Var9.k) ? 9 : r3, i42);
                                                                u1.getMessagesStorage().W1(j62, j7, arrayList15, null);
                                                                xw7 notificationCenter = u1.getNotificationCenter();
                                                                Long valueOf = Long.valueOf(j7);
                                                                Integer valueOf2 = Integer.valueOf((int) r3);
                                                                Object[] objArr = new Object[6];
                                                                objArr[r3] = arrayList15;
                                                                objArr[i39] = valueOf;
                                                                Boolean bool = Boolean.FALSE;
                                                                objArr[2] = bool;
                                                                objArr[3] = bool;
                                                                objArr[4] = bool;
                                                                objArr[5] = valueOf2;
                                                                notificationCenter.k(xw7.v, objArr);
                                                                if (!fc7.n5(fc7Var9.k) || fc7Var9.l5()) {
                                                                    TLMethod_ephemeral_deleteMessage tLMethod_ephemeral_deleteMessage = new TLMethod_ephemeral_deleteMessage();
                                                                    tLMethod_ephemeral_deleteMessage.peer = u1.l1(fc7.E0(fc7Var9.k));
                                                                    TLRPC.Message message6 = fc7Var9.k;
                                                                    tLMethod_ephemeral_deleteMessage.receiver_id = u1.q1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                    tLMethod_ephemeral_deleteMessage.id = fc7Var9.T0();
                                                                    u1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteMessage, new wq0(r3));
                                                                } else {
                                                                    TLMethod_ephemeral_deleteWelcomeMessage tLMethod_ephemeral_deleteWelcomeMessage = new TLMethod_ephemeral_deleteWelcomeMessage();
                                                                    tLMethod_ephemeral_deleteWelcomeMessage.peer = u1.l1(fc7.E0(fc7Var9.k));
                                                                    tLMethod_ephemeral_deleteWelcomeMessage.id = fc7Var9.T0();
                                                                    u1.getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteWelcomeMessage, new wq0(r3));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                arrayList7 = arrayList9;
                                                if (j9 == 0) {
                                                }
                                                if (arrayList11.isEmpty()) {
                                                }
                                                size3 = arrayList8.size();
                                                i40 = r3;
                                                while (i40 < size3) {
                                                }
                                            } else {
                                                long j11 = e;
                                                int i46 = 0;
                                                int i47 = 1;
                                                while (i47 >= 0) {
                                                    ArrayList arrayList17 = new ArrayList();
                                                    int i48 = i46;
                                                    while (true) {
                                                        sparseArrayArr2 = sparseArrayArr;
                                                        if (i48 >= sparseArrayArr2[i47].size()) {
                                                            break;
                                                        }
                                                        arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                        i48++;
                                                    }
                                                    if (encryptedChat2 != null) {
                                                        arrayList6 = new ArrayList();
                                                        int i49 = i46;
                                                        while (i49 < sparseArrayArr2[i47].size()) {
                                                            fc7 fc7Var10 = (fc7) sparseArrayArr2[i47].valueAt(i49);
                                                            int i50 = i46;
                                                            long j12 = fc7Var10.k.random_id;
                                                            if (j12 != 0 && fc7Var10.D != 10) {
                                                                arrayList6.add(Long.valueOf(j12));
                                                            }
                                                            i49++;
                                                            i46 = i50;
                                                        }
                                                    } else {
                                                        arrayList6 = null;
                                                    }
                                                    int i51 = i46;
                                                    pk7.u1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                    sparseArrayArr2[i47].clear();
                                                    i47--;
                                                    i46 = i51;
                                                }
                                            }
                                            runnable.run();
                                        }
                                    };
                                    if (z12) {
                                    }
                                    if (z12) {
                                    }
                                    if (fc7Var == null) {
                                    }
                                    TimeUnit timeUnit2 = TimeUnit.HOURS;
                                    if (z6) {
                                    }
                                    alertDialog$Builder.g(wi6.M0(2131752564, r8), r8);
                                    deVar2.O = new DialogInterface.OnDismissListener() { // from class: uh
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            byte b22 = b42;
                                            an1 an1Var22 = an1Var;
                                            switch (b22) {
                                                case 0:
                                                    an1Var22.run();
                                                    break;
                                                case 1:
                                                    if (an1Var22 != null) {
                                                        an1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (an1Var22 != null) {
                                                        an1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    eVar.showDialog(deVar2);
                                    textView = (TextView) deVar2.d(-1);
                                    if (textView != null) {
                                    }
                                    textView2 = (TextView) deVar2.d(-3);
                                    if (textView2 == null) {
                                    }
                                }

                                public static de z(LaunchActivity launchActivity) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                    String M0 = wi6.M0(2131748386, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.M0(2131748387, null);
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(wi6.M0(2131748389, null), new ke(launchActivity, (byte) 2));
                                    return deVar;
                                }
                            }
