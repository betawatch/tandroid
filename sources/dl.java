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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class dl {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static df A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder X2 = an.X2(qo6.M0(2131746869, null));
        df dfVar = alertDialog$Builder.a;
        dfVar.X = X2;
        int i = ord.F5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, ord.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(qo6.M0(2131746865, null), new jg(activity, (byte) 0));
        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
        return dfVar;
    }

    public static df B(Activity activity, boolean z, TLRPC.User user, ts7 ts7Var, krd krdVar) {
        int[] iArr = new int[1];
        String[] strArr = {qo6.M0(2131745173, null), qo6.M0(2131745172, null), qo6.M0(2131745171, null), qo6.M0(2131745170, null)};
        LinearLayout m = kl4.m(activity, 1);
        m.setPadding(0, 0, 0, an.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(qo6.M0(2131748483, null));
        } else if (user != null) {
            textView.setText(qo6.a0(null, null, 2131748480, zfe.k(user, true)));
        } else {
            textView.setText(qo6.M0(2131748481, null));
        }
        qsd.X(textView, ord.d5, krdVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((qo6.a0 ? 5 : 3) | 48);
        m.addView(textView, tzg.t(-2, -2, (qo6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            yj9 yj9Var = new yj9(activity, krdVar);
            yj9Var.d = (byte) 42;
            yj9Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            yj9Var.setTag(Integer.valueOf(i));
            a(yj9Var, ord.a7, ord.y5, krdVar);
            yj9Var.b(strArr[i], iArr[0] == i);
            m.addView(yj9Var);
            yj9Var.setOnClickListener(new hh(iArr, m));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        df dfVar = alertDialog$Builder.a;
        if (z) {
            dfVar.V = qo6.M0(2131748482, null);
        } else {
            int i2 = ord.F5;
            int f = krdVar != null ? krdVar.f(i2) : ord.v0(null, i2, false);
            dfVar.f0 = new fxa(activity, 0);
            dfVar.g0 = f;
            dfVar.h0 = -1;
            if (krdVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(qo6.M0(2131745015, null), new n(iArr, ts7Var, (byte) 7));
        alertDialog$Builder.h(qo6.M0(2131752532, null), null);
        return dfVar;
    }

    public static d01 C(final long j, final long j2, final krd krdVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        d01 j3 = g19.j(eVar.getParentActivity(), false, 1, krdVar);
        j3.R = qo6.M0(2131747489, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {qo6.a0("MuteFor", null, 2131747946, qo6.G(1, "Hours", new Object[0])), qo6.a0("MuteFor", null, 2131747946, qo6.G(8, "Hours", new Object[0])), qo6.a0("MuteFor", null, 2131747946, qo6.G(2, "Days", new Object[0])), qo6.M0(2131747947, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: ni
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
                c58.n(mfe.w0).T(j, i2, j2);
                e eVar2 = eVar;
                if (x51.a(eVar2)) {
                    x51.z(eVar2, i2, 0, krdVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, krd krdVar, bl blVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = ord.d5;
        if (krdVar != null) {
            v0 = krdVar.f(i);
            v02 = krdVar.f(ord.b5);
            krdVar.f(ord.sj);
            krdVar.f(ord.wj);
            krdVar.f(ord.y8);
            krdVar.f(ord.A8);
            krdVar.f(ord.c6);
            v03 = krdVar.f(ord.Bi);
            v04 = krdVar.f(ord.xi);
            v05 = krdVar.f(ord.zi);
        } else {
            v0 = ord.v0(null, i, false);
            v02 = ord.v0(null, ord.b5, false);
            ord.v0(null, ord.sj, false);
            ord.v0(null, ord.wj, false);
            ord.v0(null, ord.y8, false);
            ord.v0(null, ord.A8, false);
            ord.v0(null, ord.c6, false);
            v03 = ord.v0(null, ord.Bi, false);
            v04 = ord.v0(null, ord.xi, false);
            v05 = ord.v0(null, ord.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        mgf mgfVar = new mgf(context, krdVar);
        Object obj = mgfVar.b;
        ((d01) obj).x0 = false;
        int[] iArr = {30, 60, e38.E1, e38.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        qk qkVar = new qk(context, krdVar, iArr);
        qkVar.setMinValue(0);
        qkVar.setMaxValue(20);
        qkVar.setTextColor(v0);
        qkVar.setValue(0);
        byte b = 1;
        qkVar.setFormatter(new ji(iArr, b));
        lk lkVar = new lk(context, qkVar, b);
        lkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        lkVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131747944, null));
        textView.setTextColor(v0);
        sw2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        lkVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(qkVar, tzg.l(1.0f, 0, e38.s4));
        qkVar.setOnValueChangedListener(new vh((byte) 19));
        acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(an.o());
        int M = an.M(8.0f);
        acVar.setBackgroundDrawable(ord.h0(M, M, M, M, i2, i3, i3));
        acVar.setText(qo6.M0(2131753820, null));
        lkVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new wh((Object) iArr, (Object) qkVar, (Object) blVar, (Object) mgfVar, (byte) 2));
        d01 d01Var = (d01) obj;
        d01Var.Q = lkVar;
        d01Var.show();
        d01Var.p0(v02);
        d01Var.E(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        HashMap hashMap = new HashMap();
        int i = ord.F5;
        hashMap.put("info1", Integer.valueOf(ord.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(ord.v0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, ord.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        dfVar.a0 = true;
        alertDialog$Builder.j(qo6.M0(2131751964, null), null);
        dfVar.X = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static df F(Activity activity, long j, final long j2, int i, final Runnable runnable, krd krdVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = kq7.w1(mfe.w0).c4;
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
            charSequenceArr = new String[]{qo6.M0(2131747445, null), qo6.M0(2131747447, null), qo6.M0(2131747446, null), qo6.M0(2131747448, null), qo6.M0(2131747444, null)};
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
                charSequenceArr2[0] = qo6.M0(2131747447, null);
                charSequenceArr2[1] = qo6.M0(2131747446, null);
                charSequenceArr2[c] = qo6.M0(2131747448, null);
                charSequenceArr2[3] = qo6.M0(2131747444, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = qo6.M0(2131747447, null);
            charSequenceArr22[1] = qo6.M0(2131747446, null);
            charSequenceArr22[c] = qo6.M0(2131747448, null);
            charSequenceArr22[3] = qo6.M0(2131747444, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = kl4.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, krdVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            yj9 yj9Var = new yj9(activity, krdVar);
            yj9Var.setPadding(an.M(4.0f), i7, an.M(4.0f), i7);
            yj9Var.setTag(Integer.valueOf(i8));
            a(yj9Var, ord.a7, ord.y5, krdVar);
            yj9Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            m.addView(yj9Var);
            yj9Var.setOnClickListener(new View.OnClickListener() { // from class: sh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = kq7.w1(mfe.w0).c4.edit();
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
                        c58.n(mfe.w0).f(j4, j2);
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
                        c58.n(mfe.w0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = qo6.M0(2131747471, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(qo6.M0(2131752532, null), null);
        return dfVar;
    }

    public static void G(int i, long j, ua3 ua3Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            hi hiVar = new hi(i, j, ua3Var, context, photo);
            d01 d01Var = new d01(1, (krd) ua3Var, context, true);
            d01Var.D();
            d01Var.R = qo6.M0(2131745774, null);
            d01Var.S = true;
            CharSequence[] charSequenceArr = {qo6.M0(2131745783, null), qo6.M0(2131745789, null), qo6.M0(2131745782, null), qo6.M0(2131745791, null), qo6.M0(2131745788, null), qo6.M0(2131745786, null), qo6.M0(2131745785, null), qo6.M0(2131745787, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            ii iiVar = new ii(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, ua3Var, hiVar, (byte) 0);
            d01Var.O = charSequenceArr;
            d01Var.P = iArr;
            d01Var.N = iiVar;
            d01Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, uj] */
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
    public static mgf H(final Context context, final long j, long j2, int i, boolean z, final bl blVar, Runnable runnable, al alVar, krd krdVar) {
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
        dm7 dm7Var;
        int[] iArr2;
        final xj xjVar;
        t7 t7Var2;
        int i2;
        tj9 tj9Var;
        int i3;
        String[] strArr2;
        qj9 qj9Var;
        dm7 dm7Var2;
        ?? r4;
        int i4;
        final d01 d01Var;
        TLRPC.User b2;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = mfe.h(mfe.w0).e();
        final mgf mgfVar = new mgf(context, krdVar);
        Object obj2 = mgfVar.b;
        ((d01) obj2).x0 = false;
        final c68 c68Var = new c68(context, krdVar);
        int i5 = alVar.a;
        int i6 = alVar.c;
        int i7 = alVar.b;
        c68Var.setTextColor(i5);
        c68Var.setTextOffset(an.M(10.0f));
        c68Var.setItemCount(5);
        final xj xjVar2 = new xj(context, krdVar);
        xjVar2.setWrapSelectorWheel(true);
        xjVar2.setAllItemsCount(24);
        xjVar2.setItemCount(5);
        xjVar2.setTextColor(i5);
        xjVar2.setTextOffset(-an.M(10.0f));
        final yj yjVar = new yj(context, krdVar);
        yjVar.setWrapSelectorWheel(true);
        yjVar.setAllItemsCount(60);
        yjVar.setItemCount(5);
        yjVar.setTextColor(i5);
        yjVar.setTextOffset(-an.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        ?? ujVar = new uj(context, c68Var, xjVar2, yjVar, (byte) 1);
        ujVar.setClipToPadding(false);
        ujVar.setClipChildren(false);
        ujVar.setOrientation(1);
        frameLayout2.addView(ujVar, tzg.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        ujVar.addView(frameLayout4, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(qo6.M0(2131745070, null));
        } else {
            r22 = 0;
            textView.setText(qo6.M0(2131745421, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        frameLayout4.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!dm3.D(j) || j == e || (b2 = kq7.w1(mfe.w0).b2(Long.valueOf(j))) == null || b2.bot || (userStatus = b2.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            r8 = ujVar;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = zfe.k(b2, true);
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
            r8 = ujVar;
            c = 2;
            zArr = zArr2;
            j3 = e;
            viewGroup2 = frameLayout4;
            t7Var = new t7(context, null, 0, alVar.a, false, krdVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(R.drawable.ic_ab_other);
            t7Var.setBackground(ord.d0(i6, 1, -1));
            viewGroup2.addView(t7Var, tzg.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, qo6.a0(null, null, 2131745412, str));
            t7Var.setContentDescription(qo6.M0(2131754834, null));
        }
        byte b = 13;
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, alVar, b));
            t7Var.setDelegate(new dg((Object) blVar, (Object) zArr, (Object) mgfVar, (byte) 0));
        }
        tj9 tj9Var2 = new tj9(context2);
        qj9 qj9Var2 = new qj9(R.raw.notify_toggle, an.M(24.0f), an.M(24.0f), true, null);
        qj9Var2.F(true);
        qj9Var2.h = true;
        qj9Var2.start();
        qj9Var2.I(40);
        qj9Var2.L(40);
        tj9Var2.setScaleType(ImageView.ScaleType.CENTER);
        tj9Var2.setAnimation(qj9Var2);
        tj9Var2.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        tj9Var2.setBackground(ord.d0(i6, 1, -1));
        viewGroup2.addView(tj9Var2, tzg.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        r8.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
        c68Var.setMinValue(0);
        c68Var.setMaxValue(365);
        c68Var.setWrapSelectorWheel(false);
        c68Var.setFormatter(new le3((byte) 19));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        a68 a68Var = new a68() { // from class: tg
            @Override // a68
            public final void f(c68 c68Var2, int i8) {
                dl.g(ac.this, null, 0L, 0L, j4 == j ? 1 : 0, c68Var, xjVar2, yjVar);
            }
        };
        c68Var.setOnValueChangedListener(a68Var);
        xjVar2.setMinValue(0);
        xjVar2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(xjVar2, tzg.l(0.2f, 0, e38.s4));
        xjVar2.setFormatter(new le3((byte) 21));
        xjVar2.setOnValueChangedListener(a68Var);
        yjVar.setMinValue(0);
        yjVar.setMaxValue(59);
        yjVar.setValue(0);
        yjVar.setFormatter(new le3((byte) 22));
        linearLayout.addView(yjVar, tzg.l(0.3f, 0, e38.s4));
        yjVar.setOnValueChangedListener(a68Var);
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
                yjVar.setValue(calendar.get(12));
                xjVar2.setValue(calendar.get(11));
                c68Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, c68Var, xjVar2, yjVar);
        if (ConnectionsManager.getInstance(mfe.w0).isTestBackend()) {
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
            strArr[0] = qo6.M0(2131748139, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = qo6.M0(2131748141, null);
            strArr[4] = qo6.M0(2131748138, null);
            strArr[5] = qo6.M0(2131748142, null);
            strArr[6] = qo6.M0(2131748140, null);
            strArr[7] = qo6.M0(2131748144, null);
            strArr[8] = qo6.M0(2131748143, null);
            strArr[9] = qo6.M0(2131748137, null);
            dm7Var = null;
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
            dm7Var = null;
            strArr[0] = qo6.M0(2131748139, null);
            strArr[1] = qo6.M0(2131748141, null);
            strArr[c2] = qo6.M0(2131748138, null);
            strArr[3] = qo6.M0(2131748142, null);
            strArr[4] = qo6.M0(2131748140, null);
            strArr[5] = qo6.M0(2131748144, null);
            strArr[6] = qo6.M0(2131748143, null);
            strArr[7] = qo6.M0(2131748137, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            xjVar = xjVar2;
            t7Var2 = t7Var3;
            i2 = i7;
            tj9Var = tj9Var2;
            i3 = 0;
            strArr2 = strArr3;
            qj9Var = qj9Var2;
            dm7Var2 = dm7Var;
            r4 = dm7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = ord.s(i2, ord.q1(0.075f, i5));
            int[] iArr4 = iArr;
            int q1 = ord.q1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
            int M = an.M(14.0f);
            int s2 = ord.s(s, q1);
            textView2.setBackground(ord.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            xjVar = xjVar2;
            i3 = 0;
            t7Var2 = t7Var3;
            tj9Var = tj9Var2;
            qj9Var = qj9Var2;
            dm7Var2 = new dm7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            dm7Var2.run();
            frameLayout5.addView(textView2, tzg.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            r8.addView(frameLayout5, tzg.o(-1, -2));
            dm7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(an.M(34.0f), i3, an.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(alVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(an.o());
        int i8 = alVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(grd.e(i8, fArr));
        r8.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: nh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr4[0] = false;
                int i10 = j4 == j ? 1 : 0;
                c68 c68Var2 = c68Var;
                xj xjVar3 = xjVar;
                yj yjVar2 = yjVar;
                boolean g = dl.g(null, null, 0L, 0L, i10, c68Var2, xjVar3, yjVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, c68Var2.getValue());
                calendar4.set(11, xjVar3.getValue());
                calendar4.set(12, yjVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                blVar.D((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr3[0]);
                ((d01) mgfVar.b).z0.run();
            }
        });
        d01 d01Var2 = (d01) obj3;
        d01Var2.Q = viewGroup;
        d01Var2.show();
        d01Var2.setOnDismissListener(new qh(runnable, zArr4));
        d01Var2.p0(i9);
        d01Var2.E(i9);
        if (dm7Var != null) {
            i4 = 1;
            d01Var = d01Var2;
            dm7Var.setOnClickListener(new si(frameLayout, krdVar, d01Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, dm7Var2));
        } else {
            i4 = 1;
            d01Var = d01Var2;
        }
        final ns5[] ns5VarArr = new ns5[i4];
        final t7 t7Var4 = t7Var2;
        final qj9 qj9Var3 = qj9Var;
        tj9Var.setOnClickListener(new View.OnClickListener() { // from class: sf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr5 = zArr3;
                byte b3 = 0;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                qj9 qj9Var4 = qj9Var3;
                int i10 = qj9Var4.e0;
                if (z3) {
                    if (i10 < 40) {
                        qj9Var4.I(40);
                    }
                    qj9Var4.L(80);
                    qj9Var4.start();
                } else {
                    if (i10 >= 40) {
                        qj9Var4.I(0);
                    }
                    qj9Var4.L(40);
                    qj9Var4.start();
                }
                ns5[] ns5VarArr2 = ns5VarArr;
                ns5 ns5Var = ns5VarArr2[0];
                if (ns5Var != null) {
                    ns5Var.f(true);
                    ns5VarArr2[0] = null;
                }
                kq7 w1 = kq7.w1(mfe.w0);
                long j6 = j;
                TLRPC.User b22 = w1.b2(Long.valueOf(j6));
                TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(-j6));
                ns5 ns5Var2 = new ns5(context, 3);
                ns5VarArr2[0] = ns5Var2;
                ns5Var2.t();
                ns5Var2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                ns5Var2.s(20.0f);
                ns5Var2.u(an.M(12.0f), an.M(4.0f), ord.q1(0.25f, -16777216));
                if (yg2.V(O0)) {
                    M0 = qo6.M0(zArr5[0] ? 2131745416 : 2131745420, null);
                } else if (O0 != null || b22 == null) {
                    M0 = qo6.M0(zArr5[0] ? 2131745414 : 2131745418, null);
                } else if (j6 == j4) {
                    M0 = qo6.M0(zArr5[0] ? 2131745413 : 2131745417, null);
                } else {
                    M0 = qo6.a0(null, null, zArr5[0] ? 2131745415 : 2131745419, zfe.l(b22));
                }
                ns5Var2.v(M0);
                ns5Var2.d = 5000L;
                ns5Var2.p(1.0f, -((t7Var4 != null ? 42 : -8) + 20));
                ns5Var2.u0 = new oi(ns5Var2, b3);
                d01 d01Var3 = d01Var;
                d01Var3.b.setClipToPadding(false);
                d01Var3.b.setClipChildren(false);
                d01Var3.b.addView(ns5Var2, tzg.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                ns5Var2.y();
            }
        });
        return mgfVar;
    }

    public static mgf I(Context context, long j, bl blVar, krd krdVar) {
        return H(context, j, -1L, 0, false, blVar, null, new al(krdVar), krdVar);
    }

    public static void J(Context context, long j, bl blVar) {
        H(context, j, -1L, 0, false, blVar, null, new al(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, krd krdVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        if (str == null) {
            str = qo6.M0(R.string.AppName, null);
        }
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new pf(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static df M(Context context, krd krdVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = charSequence;
        alertDialog$Builder.j(str2, new pf(runnable, (byte) 4));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        return dfVar;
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, krd krdVar, ys7 ys7Var) {
        Activity X = an.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        df[] dfVarArr = new df[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        cl clVar = new cl(context);
        clVar.setTextSize(1, 16.0f);
        int i2 = ord.d5;
        qsd.X(clVar, i2, krdVar);
        qsd.D(clVar, ord.Gi, krdVar);
        clVar.setHint(str3);
        clVar.setFocusable(true);
        clVar.setInputType(147457);
        clVar.setImeOptions(6);
        clVar.setMaxLines(10);
        clVar.setPadding(an.M(16.0f), an.M(11.0f), an.M(16.0f), an.M(11.0f));
        clVar.setCursorWidth(1.5f);
        clVar.B(ord.k6, krdVar);
        if (str4 != null) {
            clVar.setText(str4);
        }
        clVar.setOnEditorActionListener(new vg(clVar, i, ys7Var, dfVarArr, currentFocus, (byte) 0));
        clVar.addTextChangedListener(new ak(i, clVar));
        ShapeDrawable Z = ord.Z(an.M(22.0f), ord.q1(0.06f, ord.u0(i2, krdVar)));
        msd K = qsd.K(0.06f, i2);
        clVar.setBackground(Z);
        qsd.j(clVar, Z, K, null, krdVar);
        LinearLayout j = de9.j(context, 1);
        j.addView(clVar, tzg.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        dfVar.a = Math.min(an.M(320.0f), (an.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new wg(clVar, i, ys7Var, b));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new le3((byte) 20));
        dfVarArr[0] = dfVar;
        if (eVar != null) {
            an.Z2(X, eVar.getClassGuid());
        }
        df dfVar2 = dfVarArr[0];
        dfVar2.n0 = false;
        dfVar2.setOnDismissListener(new xg(clVar, eVar, X, b));
        dfVarArr[0].setOnShowListener(new yg(clVar, b));
        dfVarArr[0].show();
        clVar.setSelection(clVar.getText().length());
    }

    public static void P(Context context, e eVar, krd krdVar, ys7 ys7Var) {
        O(context, eVar, qo6.M0(2131744252, null), qo6.M0(2131744259, null), qo6.M0(2131744233, null), null, 12, qo6.M0(2131751676, null), krdVar, ys7Var);
    }

    public static mgf Q(Context context, long j, final bl blVar, krd krdVar, int i) {
        int i2;
        int i3;
        int v0 = ord.v0(null, ord.d5, false);
        int v02 = ord.v0(null, ord.b5, false);
        ord.v0(null, ord.sj, false);
        ord.v0(null, ord.wj, false);
        ord.v0(null, ord.y8, false);
        ord.v0(null, ord.A8, false);
        int i4 = ord.c6;
        ord.v0(null, i4, false);
        int v03 = ord.v0(null, ord.Bi, false);
        int v04 = ord.v0(null, ord.xi, false);
        ord.v0(null, ord.zi, false);
        if (context == null) {
            return null;
        }
        final mgf mgfVar = new mgf(context, krdVar);
        Object obj = mgfVar.b;
        ((d01) obj).x0 = false;
        final c68 c68Var = new c68(context, krdVar);
        c68Var.setTextColor(v0);
        c68Var.setTextOffset(an.M(10.0f));
        c68Var.setItemCount(5);
        final vk vkVar = new vk(context, krdVar);
        vkVar.setWrapSelectorWheel(true);
        vkVar.setAllItemsCount(24);
        vkVar.setItemCount(5);
        vkVar.setTextColor(v0);
        vkVar.setTextOffset(-an.M(10.0f));
        final wk wkVar = new wk(context, krdVar);
        wkVar.setWrapSelectorWheel(true);
        wkVar.setAllItemsCount(60);
        wkVar.setItemCount(5);
        wkVar.setTextColor(v0);
        wkVar.setTextOffset(-an.M(34.0f));
        uj ujVar = new uj(context, c68Var, vkVar, wkVar, (byte) 7);
        ujVar.setOrientation(1);
        LinearLayout j2 = de9.j(context, 1);
        ujVar.addView(j2, tzg.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(i == 1 ? 2131743823 : 2131746659, null));
        textView.setTextColor(v0);
        sw2.t(textView, 1, 20.0f);
        j2.addView(textView, tzg.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        qsd.X(textView2, ord.t6, krdVar);
        sw2.q(14.0f, 1, 2131746658, textView2, null);
        j2.addView(textView2, tzg.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        fx2 fx2Var = kq7.w1(mfe.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = fx2Var.g(timeUnit) << 1;
        final long g2 = kq7.w1(mfe.w0).r4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
        c68Var.setMinValue(0);
        c68Var.setMaxValue(365);
        c68Var.setWrapSelectorWheel(false);
        c68Var.setFormatter(new uf(i5, (byte) 1));
        final int i6 = i == 1 ? 5 : 3;
        a68 a68Var = new a68() { // from class: oh
            @Override // a68
            public final void f(c68 c68Var2, int i7) {
                dl.g(ac.this, null, g, g2, i6, c68Var, vkVar, wkVar);
            }
        };
        c68Var.setOnValueChangedListener(a68Var);
        vkVar.setMinValue(0);
        vkVar.setMaxValue(23);
        linearLayout.addView(vkVar, tzg.l(0.2f, 0, e38.s4));
        vkVar.setFormatter(new le3((byte) 24));
        vkVar.setOnValueChangedListener(a68Var);
        wkVar.setMinValue(0);
        wkVar.setMaxValue(59);
        wkVar.setValue(0);
        wkVar.setFormatter(new le3((byte) 25));
        linearLayout.addView(wkVar, tzg.l(0.3f, 0, e38.s4));
        wkVar.setOnValueChangedListener(a68Var);
        if (j <= 0 || j == 2147483646) {
            i2 = v02;
            i3 = i4;
        } else {
            long j3 = 1000 * j;
            i2 = v02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                wkVar.setValue(calendar.get(12));
                vkVar.setValue(calendar.get(11));
                c68Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i6, c68Var, vkVar, wkVar);
        acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(an.o());
        acVar.setBackground(grd.e(v04, 8.0f));
        ujVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i6;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: ph
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i7;
                c68 c68Var2 = c68Var;
                vk vkVar2 = vkVar;
                wk wkVar2 = wkVar;
                boolean g3 = dl.g(null, null, j4, j5, b, c68Var2, vkVar2, wkVar2);
                long epochMilli = LocalDate.now().plusDays(c68Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, vkVar2.getValue());
                calendar2.set(12, wkVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                blVar.D((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((d01) mgfVar.b).z0.run();
            }
        });
        m6h.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        acVar2.setGravity(17);
        acVar2.setText(qo6.M0(i == 1 ? 2131748105 : 2131746656, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = an.M(8.0f);
        int i8 = ord.X5;
        int v05 = ord.v0(null, i8, false);
        int v06 = ord.v0(null, i3, false);
        e4a h0 = ord.h0(M, M, M, M, v05, v06, v06);
        msd M2 = qsd.M(i8);
        msd M3 = qsd.M(i3);
        acVar2.setBackground(h0);
        qsd.j(acVar2, h0, M2, M3, null);
        ujVar.addView(acVar2, tzg.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, blVar, mgfVar, (byte) 3));
        m6h.b(acVar2, 0.02f, 1.2f);
        d01 d01Var = (d01) obj;
        d01Var.Q = ujVar;
        d01Var.show();
        d01Var.setOnDismissListener(new h5(zArr));
        d01Var.p0(i2);
        d01Var.E(i2);
        return mgfVar;
    }

    public static df R(e eVar, krd krdVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        pj6 pj6Var = new pj6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(qo6.M0(2131753938, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new pk(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        pj6Var.setText(spannableString);
        pj6Var.setTextSize(1, 16.0f);
        qsd.G(pj6Var, ord.e5, krdVar);
        qsd.C(pj6Var, ord.f5, krdVar);
        pj6Var.setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
        pj6Var.setMovementMethod(new wm(b));
        qsd.X(pj6Var, ord.d5, krdVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, eVar.getParentActivity());
        alertDialog$Builder.n(pj6Var);
        String M0 = qo6.M0(2131753939, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.j(qo6.M0(2131753937, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        return dfVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, krd krdVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        alertDialog$Builder.a.V = qo6.M0(2131748226, null);
        c68 c68Var = new c68(context, null);
        c68Var.setMinValue(0);
        c68Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            c68Var.setValue(i);
        } else if (i == 30) {
            c68Var.setValue(16);
        } else if (i == 60) {
            c68Var.setValue(17);
        } else if (i == 3600) {
            c68Var.setValue(18);
        } else if (i == 86400) {
            c68Var.setValue(19);
        } else if (i == 604800) {
            c68Var.setValue(20);
        } else if (i == 0) {
            c68Var.setValue(0);
        }
        byte b = 9;
        c68Var.setFormatter(new vh(b));
        alertDialog$Builder.n(c68Var);
        alertDialog$Builder.g(qo6.M0(2131751277, null), new n(encryptedChat, c68Var, b));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, nrd nrdVar, mrd mrdVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        cl clVar = new cl(parentActivity);
        String str2 = null;
        clVar.setBackground(null);
        qsd.F(clVar, ord.o5, ord.p5, ord.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = qo6.M0(2131747892, null);
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        byte b2 = 8;
        alertDialog$Builder.j(qo6.M0(2131751676, null), new oga(b2));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(an.X2(qo6.M0(2131751037, null)));
        } else {
            textView.setText(qo6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(an.M(23.0f), an.M(12.0f), an.M(23.0f), an.M(6.0f));
        int i3 = ord.d5;
        qsd.X(textView, i3, null);
        linearLayout.addView(textView, tzg.o(-1, -2));
        clVar.setTextSize(1, 16.0f);
        qsd.X(clVar, i3, null);
        clVar.setMaxLines(1);
        clVar.setLines(1);
        clVar.setInputType(16385);
        clVar.setGravity(51);
        clVar.setSingleLine(true);
        clVar.setImeOptions(6);
        clVar.B(ord.A6, null);
        clVar.setCursorSize(an.M(20.0f));
        clVar.setCursorWidth(1.5f);
        clVar.setPadding(0, an.M(4.0f), 0, 0);
        linearLayout.addView(clVar, tzg.t(-1, 36, 51, 24, 6, 24, 0));
        clVar.setOnEditorActionListener(new gj((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        w50.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        w50.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        w50.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        w50.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        w50.s(16711680, hashMap, "Red", 16711807, "Rose");
        w50.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        w50.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        w50.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        w50.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        w50.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        w50.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        w50.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        w50.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        w50.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        w50.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        w50.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        w50.s(65280, hashMap, "Green", 43115, "Jade");
        w50.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        w50.s(776785, hashMap, "Malachite", 10026904, "Mint");
        w50.s(11394989, hashMap, "Moss", 3234721, "Azure");
        w50.s(e38.d4, hashMap, "Blue", 18347, "Cobalt");
        w50.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        w50.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        w50.s(128, hashMap, "Navy", 3101086, "Sapphire");
        w50.s(7788522, hashMap, "Sky", 32896, "Teal");
        w50.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        w50.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        w50.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        w50.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        w50.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        w50.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        w50.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        w50.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        w50.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        w50.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        w50.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        w50.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        w50.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        w50.s(15653316, hashMap, "Almond", 16776656, "Cream");
        w50.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        w50.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        w50.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        w50.s(16777215, hashMap, "White", 8421504, "Gray");
        w50.s(0, hashMap, "Black", 15266260, "Chrome");
        w50.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        w50.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        w50.s(2499381, hashMap, "Steel", 5220413, "Apple");
        w50.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        w50.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        mrd i4 = mrdVar == null ? ord.B0().i(false) : mrdVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = an.q(ord.q0())[0];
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
            byte b3 = b2;
            int i8 = ((green2 << 2) * green2) + ((((i6 + 512) * i7) * i7) >> 8) + ((((767 - i6) * blue2) * blue2) >> 8);
            if (i8 < i5) {
                str2 = (String) entry.getValue();
                i5 = i8;
            }
            b2 = b3;
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = qz6.p((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        clVar.setText(str);
        clVar.setSelection(clVar.length());
        yg ygVar = new yg(clVar, b);
        df dfVar = alertDialog$Builder.a;
        dfVar.setOnShowListener(ygVar);
        eVar.showDialog(dfVar);
        clVar.requestFocus();
        dfVar.d(-1).setOnClickListener(new hj(eVar, clVar, mrdVar, nrdVar, dfVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, qhe qheVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int v0 = ord.v0(null, ord.d5, false);
        int v02 = ord.v0(null, ord.b5, false);
        ord.v0(null, ord.sj, false);
        ord.v0(null, ord.wj, false);
        ord.v0(null, ord.y8, false);
        ord.v0(null, ord.A8, false);
        ord.v0(null, ord.c6, false);
        ord.v0(null, ord.Bi, false);
        ord.v0(null, ord.xi, false);
        ord.v0(null, ord.zi, false);
        final byte b2 = 1;
        d01 j = g19.j(activity, false, 1, null);
        j.x0 = false;
        tj tjVar = new tj(activity, null);
        uj ujVar = new uj(activity, tjVar);
        ujVar.setOrientation(0);
        ujVar.setWeightSum(1.0f);
        tjVar.setAllItemsCount(24);
        tjVar.setItemCount(5);
        tjVar.setTextColor(v0);
        tjVar.setGravity(5);
        tjVar.setTextOffset(-an.M(12.0f));
        vj vjVar = new vj(activity, null);
        vjVar.setWrapSelectorWheel(true);
        vjVar.setAllItemsCount(60);
        vjVar.setItemCount(5);
        vjVar.setTextColor(v0);
        vjVar.setGravity(3);
        vjVar.setTextOffset(an.M(12.0f));
        final di diVar = new di(i2, i3, tjVar, vjVar, i, ujVar);
        ujVar.addView(tjVar, tzg.l(0.5f, 0, e38.s4));
        tjVar.setFormatter(new vh((byte) 10));
        tjVar.setOnValueChangedListener(new a68() { // from class: ei
            @Override // a68
            public final void f(c68 c68Var, int i4) {
                byte b3 = b;
                di diVar2 = diVar;
                switch (b3) {
                    case 0:
                        diVar2.a(Boolean.TRUE);
                        break;
                    default:
                        diVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        ujVar.addView(vjVar, tzg.l(0.5f, 0, e38.s4));
        vjVar.setFormatter(new vh((byte) 11));
        vjVar.setOnValueChangedListener(new a68() { // from class: ei
            @Override // a68
            public final void f(c68 c68Var, int i4) {
                byte b3 = b2;
                di diVar2 = diVar;
                switch (b3) {
                    case 0:
                        diVar2.a(Boolean.TRUE);
                        break;
                    default:
                        diVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        diVar.a(Boolean.FALSE);
        wj wjVar = new wj(activity, tjVar, vjVar);
        wjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        wjVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        wjVar.addView(ujVar, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        z71 z71Var = new z71(null, activity, true);
        z71Var.setRoundRadius(24);
        z71Var.i(qo6.M0(2131745228, null), false, true);
        z71Var.setOnClickListener(new g5(r1, b2));
        wjVar.addView(z71Var, tzg.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = wjVar;
        j.show();
        j.setOnDismissListener(new xg(qheVar, tjVar, vjVar, b2));
        j.p0(v02);
        j.E(v02);
        d01[] d01VarArr = {j};
    }

    public static df V(Activity activity, final long j, final long j2, String str, final Runnable runnable, krd krdVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = kq7.w1(mfe.w0).c4;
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
            strArr = new String[]{qo6.M0(2131743062, null), qo6.M0(2131744922, null), qo6.M0(2131748362, null), qo6.M0(2131743061, null)};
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
            strArr = new String[]{qo6.M0(2131743061, null), qo6.M0(2131743062, null), qo6.M0(2131744922, null), qo6.M0(2131748362, null), qo6.M0(2131747386, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = kl4.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            yj9 yj9Var = new yj9(activity, krdVar);
            yj9Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            yj9Var.setTag(Integer.valueOf(i3));
            a(yj9Var, ord.a7, ord.y5, krdVar);
            yj9Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            m.addView(yj9Var);
            yj9Var.setOnClickListener(new View.OnClickListener() { // from class: jh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = kq7.w1(mfe.w0).c4.edit();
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
                        c58.n(mfe.w0).f(j3, j2);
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
                            c58.n(mfe.w0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            c58.n(mfe.w0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = mfe.w0;
                            if (equals) {
                                c58.n(i6).g(4);
                            } else {
                                c58.n(i6).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z = true;
        }
        String M0 = qo6.M0(2131743063, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(qo6.M0(2131752532, null), null);
        return dfVar;
    }

    public static df W(Context context, krd krdVar, String[] strArr, int i, String str, String str2, gy2 gy2Var) {
        krd krdVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    krdVar2 = krdVar;
                    z = true;
                    break;
                }
            }
        }
        krdVar2 = krdVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, context);
        int i2 = ord.F5;
        alertDialog$Builder.l(i, 72, ord.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder X2 = an.X2(str);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = X2;
        alertDialog$Builder.j(qo6.M0(z ? 2131746865 : 2131752852, null), new uh(z, (Object) context, (Object) atomicBoolean, (Object) gy2Var, (byte) 0));
        alertDialog$Builder.g(qo6.M0(2131752847, null), new n(atomicBoolean, gy2Var, (byte) 6));
        dfVar.setOnDismissListener(new bh(atomicBoolean, gy2Var, b));
        return dfVar;
    }

    public static void X(int i, long j, int i2, qhe qheVar) {
        Y(i, j, i2, qheVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, qhe qheVar, long j2) {
        krd ua3Var;
        krd krdVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long Q1 = kq7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = dm3.j(kq7.w1(i).T2(j));
        }
        long j3 = i2 * Q1;
        sgb.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            qheVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = Q1;
        final xf xfVar = new xf(i, j3, j, qheVar, j4, (byte) 1);
        if (j4 <= kq7.w1(i).d4.getLong(g19.n(j, "ask_paid_message_", "_price"), 0L)) {
            xfVar.run();
            return true;
        }
        Activity v0 = an.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.s0().W0()) {
            if (T == null) {
                krdVar = null;
                String r = dm3.r(i, j);
                if (yg2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) an.X2(qo6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, qo6.M0(2131748193, null), spannableStringBuilder, qo6.M0(2131748206, null), qo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qhe() { // from class: hg
                    @Override // qhe
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = kq7.w1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(g19.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            sgb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        an.h3(xfVar);
                    }
                }, krdVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                ua3Var = T.getResourceProvider();
                krdVar = ua3Var;
                String r2 = dm3.r(i, j);
                if (yg2.o0(i, j)) {
                    r2 = jx4.h(i, j);
                } else if (T instanceof rx1) {
                    rx1 rx1Var = (rx1) T;
                    if (rx1Var.z4 && rx1Var.a() == j && (chat = rx1Var.y4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = dm3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) an.X2(qo6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) an.X2(qo6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) an.X2(qo6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) an.X2(qo6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, qo6.M0(2131748193, null), spannableStringBuilder2, qo6.M0(2131748206, null), qo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qhe() { // from class: hg
                            @Override // qhe
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = kq7.w1(i4).d4.edit();
                                    long j5 = j;
                                    edit.putLong(g19.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    sgb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                an.h3(xfVar);
                            }
                        }, krdVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) an.X2(qo6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, qo6.M0(2131748193, null), spannableStringBuilder22, qo6.M0(2131748206, null), qo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qhe() { // from class: hg
                    @Override // qhe
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = kq7.w1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(g19.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            sgb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        an.h3(xfVar);
                    }
                }, krdVar, true);
                return true;
            }
        }
        ua3Var = new ua3();
        krdVar = ua3Var;
        String r22 = dm3.r(i, j);
        if (yg2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) an.X2(qo6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, qo6.M0(2131748193, null), spannableStringBuilder222, qo6.M0(2131748206, null), qo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qhe() { // from class: hg
            @Override // qhe
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = kq7.w1(i4).d4.edit();
                    long j5 = j;
                    edit.putLong(g19.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    sgb.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                an.h3(xfVar);
            }
        }, krdVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, qhe qheVar) {
        krd ua3Var;
        krd krdVar;
        if (arrayList.isEmpty()) {
            qheVar.a(new HashMap());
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
            long Q1 = kq7.w1(i).Q1(longValue);
            if (Q1 <= j && longValue > j) {
                Q1 = dm3.j(kq7.w1(i).T2(longValue));
            }
            hashMap.put(l, Long.valueOf(Q1));
            j2 += Q1;
            long j3 = j;
            sgb.v(i, false).P.put(l, Integer.valueOf(i2));
            if (Q1 > j3) {
                i5++;
            }
            if (Q1 > j3 && z && kq7.w1(i).d4.getLong(g19.n(longValue, "ask_paid_message_", "_price"), j3) < Q1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            qheVar.a(hashMap);
            return false;
        }
        Activity v0 = an.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.s0().W0()) {
            if (T == null) {
                krdVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) an.X2(qo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) an.X2(qo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, qo6.M0(2131748193, null), spannableStringBuilder, qo6.M0(2131748206, null), qo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gg(i, max, krdVar, qheVar, v0, arrayList, hashMap), krdVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                ua3Var = T.getResourceProvider();
                krdVar = ua3Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) an.X2(qo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) an.X2(qo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, qo6.M0(2131748193, null), spannableStringBuilder2, qo6.M0(2131748206, null), qo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gg(i, max, krdVar, qheVar, v0, arrayList, hashMap), krdVar, true);
                return true;
            }
        }
        ua3Var = new ua3();
        krdVar = ua3Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) an.X2(qo6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) an.X2(qo6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qo6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, qo6.M0(2131748193, null), spannableStringBuilder22, qo6.M0(2131748206, null), qo6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gg(i, max, krdVar, qheVar, v0, arrayList, hashMap), krdVar, true);
        return true;
    }

    public static void a(yj9 yj9Var, int i, int i2, krd krdVar) {
        for (int i3 = 0; i3 < yj9Var.getChildCount(); i3++) {
            View childAt = yj9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                qsd.O((RadioButton) childAt, i, i2, krdVar);
                return;
            }
        }
        yj9Var.a(ord.u0(i, krdVar), ord.u0(i2, krdVar));
    }

    public static boolean a0(int i, long j) {
        long Q1 = kq7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = dm3.j(kq7.w1(i).T2(j));
        }
        return Q1 > 0 && Q1 > kq7.w1(i).d4.getLong(g19.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(c68 c68Var, c68 c68Var2, c68 c68Var3) {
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
        c68Var3.setMaxValue(i5);
        c68Var3.setMinValue(i2);
        int value = c68Var3.getValue();
        c68Var2.setMaxValue(value == i5 ? i6 : 11);
        c68Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = c68Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        c68Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        c68Var.setMinValue(i);
    }

    public static void b0(cl clVar, df dfVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            an.x1(clVar);
            String obj = clVar.getText().toString();
            int i = ord.a;
            nrd nrdVar = new nrd();
            nrdVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            nrdVar.a = obj;
            ord.e0 = ord.b1(ord.I.m0);
            nrdVar.I = mfe.w0;
            ord.w1(nrdVar, true, true, false);
            e38.e().k(e38.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), nrdVar);
            dfVar.dismiss();
            SharedPreferences g1 = kq7.g1();
            if (g1.getBoolean("themehint", false)) {
                return;
            }
            g1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), qo6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public static long c(z71 z71Var, c68 c68Var, c68 c68Var2, c68 c68Var3, c68 c68Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((c68Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (c68Var2.getValue() - 120) % 12);
        c68Var.setMinValue(1);
        c68Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = c68Var.getValue();
        int value3 = c68Var3.getValue();
        int value4 = c68Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (z71Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            z71Var.setText(qo6.D0().w0(i + 9).format(timeInMillis));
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
                    final long l = sgb.l(tLObject);
                    if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                        m = dm3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    } else if (tLObject instanceof abd) {
                        m = dm3.m(((abd) tLObject).peer);
                    } else if (tLObject instanceof zad) {
                        m = dm3.m(((zad) tLObject).peer);
                    } else if (tLObject instanceof e5d) {
                        m = dm3.m(((e5d) tLObject).to_peer);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                        m = dm3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                    } else {
                        j = 0;
                        if (l > 0) {
                            sgb.v(i, false).n(new Runnable() { // from class: mi
                                @Override // java.lang.Runnable
                                public final void run() {
                                    krd ua3Var;
                                    Activity v0 = an.v0();
                                    e T = LaunchActivity.T();
                                    if (!PhotoViewer.s0().W0()) {
                                        if (T == null) {
                                            ua3Var = null;
                                        } else if (!T.hasShownSheet()) {
                                            ua3Var = T.getResourceProvider();
                                        }
                                        krd krdVar = ua3Var;
                                        int i2 = i;
                                        long j2 = j;
                                        new lib(v0, krdVar, l, 13, dm3.r(i2, j2), new wd((byte) 10), j2).show();
                                    }
                                    ua3Var = new ua3();
                                    krd krdVar2 = ua3Var;
                                    int i22 = i;
                                    long j22 = j;
                                    new lib(v0, krdVar2, l, 13, dm3.r(i22, j22), new wd((byte) 10), j22).show();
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
                        r0(eVar, qo6.M0(2131749008, null), qo6.M0(2131749009, null), null);
                        return null;
                    }
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                    if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                        long m2 = dm3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                        if (m2 >= 0) {
                            str2 = zfe.k(kq7.w1(i).b2(Long.valueOf(m2)), true);
                        } else {
                            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-m2));
                            str2 = O0 != null ? O0.title : "";
                        }
                        r0(eVar == null ? LaunchActivity.R() : eVar, qo6.M0(2131748178, null), qo6.a0(null, null, 2131748179, str2), null);
                        kq7.w1(i).o2(0, m2);
                        return null;
                    }
                    boolean z2 = tLObject instanceof y8d;
                    if (z2 || (tLObject instanceof q3d) || (tLObject instanceof p3d) || (tLObject instanceof rbd)) {
                        TLRPC.InputPeer inputPeer = z2 ? ((y8d) tLObject).peer : tLObject instanceof rbd ? ((rbd) tLObject).peer : null;
                        e R = eVar == null ? LaunchActivity.R() : eVar;
                        if (tL_error.text.contains("USER_IS_BLOCKED")) {
                            r0(R, qo6.M0(2131748895, null), qo6.M0(2131748894, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                            r0(R, qo6.M0(2131748895, null), qo6.M0(2131748886, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                            if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                                r0(R, qo6.M0(2131748895, null), qo6.M0(2131748900, null), null);
                                return null;
                            }
                            r0(R, qo6.M0(2131748895, null), qo6.M0(2131748901, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                            r0(R, qo6.M0(2131748895, null), qo6.M0(2131748897, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                            r0(R, qo6.M0(2131748895, null), qo6.M0(2131748899, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                            r0(R, qo6.M0(2131748895, null), qo6.M0(2131748896, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                            r0(R, qo6.M0(2131748895, null), qo6.M0(2131748898, null), null);
                            return null;
                        }
                        if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                            r0(R, qo6.M0(2131748895, null), qo6.M0(2131748893, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            j0(tL_error.text, R);
                            return null;
                        }
                        r0(R, qo6.M0(2131748895, null), qo6.M0(2131751028, null) + "\n" + tL_error.text, null);
                    } else {
                        if ((tLObject instanceof ytc) || (tLObject instanceof csc)) {
                            e R2 = eVar == null ? LaunchActivity.R() : eVar;
                            if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                                r0(R2, null, qo6.M0(2131748821, null), null);
                                return null;
                            }
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                r0(R2, null, qo6.M0(2131750605, null), null);
                                return null;
                            }
                            if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                                u0(R2.getParentActivity(), qo6.M0(2131743269, null), true);
                                return null;
                            }
                            r0(R2, null, qo6.M0(2131751028, null) + "\n" + tL_error.text, null);
                            return null;
                        }
                        boolean z3 = tLObject instanceof zyc;
                        int i2 = e38.O0;
                        if (z3 || (tLObject instanceof gyc) || (tLObject instanceof yyc) || (tLObject instanceof l3d) || (tLObject instanceof qbd) || (tLObject instanceof hyc) || (tLObject instanceof t4d) || (tLObject instanceof s4d) || (tLObject instanceof c9d) || (tLObject instanceof igd)) {
                            String str3 = tL_error.text;
                            if (eVar != null) {
                                if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                    e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                    return null;
                                }
                                if (eVar.getParentActivity() != null) {
                                    eVar.showDialog(new kh6(5, i, null, eVar.getParentActivity(), eVar));
                                    return null;
                                }
                                if (z3 || (tLObject instanceof yyc)) {
                                    eVar.presentFragment(new d1e(0));
                                    return null;
                                }
                                eVar.presentFragment(new d1e(1));
                                return null;
                            }
                            if (str3.equals("PEER_FLOOD")) {
                                e38.f(i).k(i2, 1);
                                return null;
                            }
                        } else {
                            if (tLObject instanceof x3d) {
                                e R3 = eVar == null ? LaunchActivity.R() : eVar;
                                if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R3.getParentActivity() != null) {
                                        R3.showDialog(new kh6(5, i, null, R3.getParentActivity(), R3));
                                        return null;
                                    }
                                    R3.presentFragment(new d1e(2));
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
                            if (tLObject instanceof ayc) {
                                e R4 = eVar == null ? LaunchActivity.R() : eVar;
                                if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R4.getParentActivity() != null) {
                                        R4.showDialog(new kh6(5, i, null, R4.getParentActivity(), R4));
                                        return null;
                                    }
                                    R4.presentFragment(new d1e(2));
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
                            if (tLObject instanceof a5d) {
                                if (!tL_error.text.equals("MESSAGE_NOT_MODIFIED")) {
                                    if (eVar != null) {
                                        r0(eVar, null, qo6.M0(2131751194, null), null);
                                        return null;
                                    }
                                    t0(qo6.M0(2131751194, null), null);
                                    return null;
                                }
                            } else {
                                if (z || (tLObject instanceof y1d) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof zad) || (tLObject instanceof e5d) || (tLObject instanceof abd) || (tLObject instanceof ebd)) {
                                    long m3 = z ? dm3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? dm3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof y1d ? dm3.m(((y1d) tLObject).peer) : tLObject instanceof zad ? dm3.m(((zad) tLObject).peer) : tLObject instanceof e5d ? dm3.m(((e5d) tLObject).to_peer) : tLObject instanceof abd ? dm3.m(((abd) tLObject).peer) : tLObject instanceof ebd ? dm3.m(((ebd) tLObject).peer) : 0L;
                                    String str4 = tL_error.text;
                                    if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                        String str5 = tL_error.text;
                                        str5.getClass();
                                        switch (str5) {
                                            case "USER_BANNED_IN_CHANNEL":
                                                e38.f(i).k(i2, 5);
                                                return null;
                                            case "PEER_FLOOD":
                                                e38.f(i).k(i2, 0);
                                                return null;
                                            case "SCHEDULE_TOO_MUCH":
                                                t0(qo6.M0(2131748168, null), eVar);
                                                return null;
                                        }
                                    }
                                    String str6 = tL_error.text;
                                    TLRPC.Chat O02 = m3 < 0 ? kq7.w1(i).O0(Long.valueOf(-m3)) : null;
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
                                    throw new UnsupportedOperationException("Method not decompiled: dl.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
                                }

                                public static void d(c68 c68Var, c68 c68Var2, c68 c68Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i = 1;
                                    int i2 = calendar.get(1);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(5);
                                    c68Var3.setMinValue(i2);
                                    int value = c68Var3.getValue();
                                    c68Var2.setMinValue(value == i2 ? i3 : 0);
                                    int value2 = c68Var2.getValue();
                                    if (value == i2 && value2 == i3) {
                                        i = i4;
                                    }
                                    c68Var.setMinValue(i);
                                }

                                public static void d0(Context context, krd krdVar, String str, TLRPC.WebPage webPage, final qhe qheVar, r92 r92Var) {
                                    Activity X = an.X(context);
                                    final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                    final df[] dfVarArr = new df[1];
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                                    String M0 = qo6.M0(2131746717, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = qo6.M0(2131746718, null);
                                    final hk hkVar = new hk(context);
                                    hkVar.setTextSize(1, 16.0f);
                                    int i = ord.d5;
                                    qsd.X(hkVar, i, krdVar);
                                    qsd.D(hkVar, ord.Gi, krdVar);
                                    hkVar.setHint(qo6.M0(2131746716, null));
                                    hkVar.setInputType(17);
                                    hkVar.setImeOptions(6);
                                    hkVar.setMaxLines(10);
                                    hkVar.setSingleLine(false);
                                    hkVar.setPadding(an.M(16.0f), an.M(13.0f), an.M(16.0f), an.M(13.0f));
                                    hkVar.setCursorWidth(1.5f);
                                    hkVar.B(ord.k6, krdVar);
                                    if (str != null) {
                                        hkVar.setText(str);
                                        hkVar.setSelection(str.length());
                                    }
                                    hkVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: bi
                                        @Override // android.widget.TextView.OnEditorActionListener
                                        public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                            if (i2 != 6) {
                                                return false;
                                            }
                                            hk hkVar2 = hk.this;
                                            String trim = hkVar2.getText().toString().trim();
                                            if (!(TextUtils.isEmpty(trim) ? false : dl.a.matcher(trim.trim()).matches())) {
                                                an.E3(hkVar2);
                                                return true;
                                            }
                                            qheVar.a(trim);
                                            df dfVar2 = dfVarArr[0];
                                            if (dfVar2 != null) {
                                                dfVar2.dismiss();
                                            }
                                            View view = currentFocus;
                                            if (view != null) {
                                                view.requestFocus();
                                            }
                                            return true;
                                        }
                                    });
                                    ShapeDrawable Z = ord.Z(an.M(22.0f), ord.q1(0.06f, ord.u0(i, krdVar)));
                                    msd K = qsd.K(0.06f, i);
                                    hkVar.setBackground(Z);
                                    qsd.j(hkVar, Z, K, null, krdVar);
                                    LinearLayout j = de9.j(context, 1);
                                    j.addView(hkVar, tzg.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                    int i2 = g5f.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        g5f g5fVar = new g5f(context, krdVar);
                                        g5fVar.setWebPage(webPage);
                                        j.addView(g5fVar, tzg.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.b();
                                    alertDialog$Builder.n(j);
                                    dfVar.a = Math.min(an.M(320.0f), (an.q.x * 85) / 100);
                                    byte b2 = 8;
                                    alertDialog$Builder.j(qo6.M0(2131751277, null), new n(hkVar, qheVar, b2));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), new vh(b2));
                                    if (r92Var != null) {
                                        alertDialog$Builder.h(qo6.M0(2131751521, null), new l0(r92Var, (byte) 16));
                                    }
                                    dfVarArr[0] = dfVar;
                                    dfVar.n0 = false;
                                    dfVar.setOnDismissListener(new n1(hkVar, (byte) 2));
                                    dfVarArr[0].setOnShowListener(new ci(hkVar, b));
                                    dfVarArr[0].show();
                                    TextView textView = (TextView) dfVarArr[0].d(-3);
                                    if (textView != null) {
                                        qsd.X(textView, ord.k7, null);
                                    }
                                }

                                public static void e(TextView textView, c68 c68Var, fk fkVar, gk gkVar) {
                                    int value = c68Var.getValue();
                                    int value2 = fkVar.getValue();
                                    int value3 = gkVar.getValue();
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
                                    textView.setText(qo6.a0(null, null, 2131746738, qo6.a0(null, null, 2131746737, i > 0 ? qo6.G(i, "Days", new Object[0]) : "", i2 > 0 ? qo6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? qo6.G(i3, "Minutes", new Object[0]) : "").trim()));
                                }

                                public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                    AlertDialog$Builder alertDialog$Builder;
                                    df dfVar;
                                    byte b;
                                    if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = qo6.M0(R.string.AppName, null);
                                    dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    String str = tL_error.text;
                                    str.getClass();
                                    b = 1;
                                    switch (str) {
                                        case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                            dfVar.X = qo6.M0(2131748397, null);
                                            break;
                                        case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                            dfVar.X = qo6.M0(2131746156, null);
                                            break;
                                        case "USERS_TOO_FEW":
                                            dfVar.X = qo6.M0(2131751671, null);
                                            break;
                                        case "USER_BLOCKED":
                                        case "USER_BOT":
                                        case "USER_ID_INVALID":
                                            if (!z) {
                                                dfVar.X = qo6.M0(2131749031, null);
                                                break;
                                            } else {
                                                dfVar.X = qo6.M0(2131752195, null);
                                                break;
                                            }
                                        case "USER_RESTRICTED":
                                            dfVar.X = qo6.M0(2131743177, null);
                                            break;
                                        case "PEER_FLOOD":
                                            dfVar.X = qo6.M0(2131747695, null);
                                            alertDialog$Builder.g(qo6.M0(2131747965, null), new i6(eVar, b));
                                            break;
                                        case "BOTS_TOO_MUCH":
                                            if (!z) {
                                                dfVar.X = qo6.M0(2131749029, null);
                                                break;
                                            } else {
                                                dfVar.X = qo6.M0(2131752193, null);
                                                break;
                                            }
                                        case "USER_KICKED":
                                        case "CHAT_ADMIN_BAN_REQUIRED":
                                            if (!(tLObject instanceof yyc)) {
                                                dfVar.X = qo6.M0(2131754470, null);
                                                break;
                                            } else {
                                                dfVar.X = qo6.M0(2131754357, null);
                                                break;
                                            }
                                        case "YOU_BLOCKED_USER":
                                            dfVar.X = qo6.M0(2131742188, null);
                                            break;
                                        case "USER_ADMIN_INVALID":
                                            dfVar.X = qo6.M0(2131754458, null);
                                            break;
                                        case "USERS_TOO_MUCH":
                                            if (!z) {
                                                dfVar.X = qo6.M0(2131749032, null);
                                                break;
                                            } else {
                                                dfVar.X = qo6.M0(2131752196, null);
                                                break;
                                            }
                                        case "ADMINS_TOO_MUCH":
                                            if (!z) {
                                                dfVar.X = qo6.M0(2131749030, null);
                                                break;
                                            } else {
                                                dfVar.X = qo6.M0(2131752194, null);
                                                break;
                                            }
                                        case "CHANNELS_TOO_MUCH":
                                            dfVar.V = qo6.M0(2131752207, null);
                                            if (!(tLObject instanceof ayc)) {
                                                dfVar.X = qo6.M0(2131752208, null);
                                                break;
                                            } else {
                                                dfVar.X = qo6.M0(2131752209, null);
                                                break;
                                            }
                                        case "USER_CHANNELS_TOO_MUCH":
                                            dfVar.V = qo6.M0(2131752207, null);
                                            dfVar.X = qo6.M0(2131743206, null);
                                            break;
                                        case "USER_NOT_MUTUAL_CONTACT":
                                            if (!z) {
                                                dfVar.X = qo6.M0(2131749028, null);
                                                break;
                                            } else {
                                                dfVar.X = qo6.M0(2131752192, null);
                                                break;
                                            }
                                        case "CHAT_ADMIN_INVITE_REQUIRED":
                                            dfVar.X = qo6.M0(2131754469, null);
                                            break;
                                        case "USER_PRIVACY_RESTRICTED":
                                            if (!z2) {
                                                if (!z) {
                                                    dfVar.X = qo6.M0(2131748751, null);
                                                    break;
                                                } else {
                                                    dfVar.X = qo6.M0(2131748754, null);
                                                    break;
                                                }
                                            } else {
                                                dfVar.X = qo6.M0(2131748753, null);
                                                break;
                                            }
                                        case "USER_ALREADY_PARTICIPANT":
                                            dfVar.V = qo6.M0(2131742751, null);
                                            dfVar.X = qo6.M0(2131742821, null);
                                            break;
                                        default:
                                            dfVar.X = qo6.M0(2131751028, null) + "\n" + tL_error.text;
                                            break;
                                    }
                                    w50.v(null, 2131747396, alertDialog$Builder, null);
                                }

                                public static void f(int i, TLRPC.Chat chat, kmc kmcVar) {
                                    TLRPC.User user;
                                    if (kmcVar == null || kmcVar.missing_invitees.isEmpty() || chat == null) {
                                        return;
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList<a6c> arrayList4 = kmcVar.missing_invitees;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        a6c a6cVar = arrayList4.get(i2);
                                        i2++;
                                        a6c a6cVar2 = a6cVar;
                                        if (kmcVar.updates != null) {
                                            for (int i3 = 0; i3 < kmcVar.updates.users.size(); i3++) {
                                                user = kmcVar.updates.users.get(i3);
                                                if (user.id == a6cVar2.user_id) {
                                                    break;
                                                }
                                            }
                                        }
                                        user = null;
                                        if (user == null) {
                                            user = kq7.w1(i).b2(Long.valueOf(a6cVar2.user_id));
                                        }
                                        if (user != null) {
                                            arrayList.add(user);
                                            if (a6cVar2.premium_required_for_pm) {
                                                arrayList2.add(Long.valueOf(user.id));
                                            }
                                            if (a6cVar2.premium_would_allow_invite) {
                                                arrayList3.add(Long.valueOf(user.id));
                                            }
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        return;
                                    }
                                    an.i3(new tk7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                                }

                                public static df f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, qhe qheVar, krd krdVar, boolean z) {
                                    if (activity == null) {
                                        qheVar.a(Boolean.FALSE);
                                        return null;
                                    }
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
                                    byte b2 = 1;
                                    al2[] al2VarArr = new al2[1];
                                    boolean[] zArr = {false};
                                    ac acVar = new ac(activity, (byte) 10);
                                    e38.i(acVar);
                                    qsd.X(acVar, ord.d5, krdVar);
                                    acVar.setTextSize(1, 16.0f);
                                    acVar.setGravity((qo6.a0 ? 5 : 3) | 48);
                                    acVar.setText(charSequence);
                                    mj mjVar = new mj(activity, al2VarArr, b2);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.K = (byte) 6;
                                    alertDialog$Builder.n(mjVar);
                                    TextView textView = new TextView(activity);
                                    kl4.w(textView, ord.y8, krdVar, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((qo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(str);
                                    mjVar.addView(textView, tzg.d(-1, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                    mjVar.addView(acVar, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                    if (!TextUtils.isEmpty(charSequence2)) {
                                        al2 al2Var = new al2(1, krdVar, activity);
                                        al2VarArr[0] = al2Var;
                                        int i = ord.c6;
                                        e4a d0 = ord.d0(ord.u0(i, krdVar), 7, an.M(12.0f));
                                        msd M = qsd.M(i);
                                        al2Var.setBackground(d0);
                                        qsd.j(al2Var, d0, null, M, krdVar);
                                        al2VarArr[0].setMultiline(true);
                                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) al2VarArr[0].getCheckBoxView().getLayoutParams();
                                        layoutParams.topMargin = 0;
                                        layoutParams.gravity = (qo6.a0 ? 5 : 3) | 16;
                                        al2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                        al2VarArr[0].e(charSequence2, "", false, false, false);
                                        al2VarArr[0].setPadding(qo6.a0 ? an.M(4.0f) : 0, an.M(12.0f), qo6.a0 ? 0 : an.M(4.0f), an.M(12.0f));
                                        mjVar.addView(al2VarArr[0], tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                        al2VarArr[0].setOnClickListener(new yf(zArr, b));
                                    }
                                    alertDialog$Builder.j(str2, new zf(b, qheVar, zArr));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    if (z) {
                                        dfVar.Y0 = true;
                                    }
                                    dfVar.show();
                                    return dfVar;
                                }

                                public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, c68 c68Var, c68 c68Var2, c68 c68Var3) {
                                    long j3;
                                    int i2;
                                    long j4;
                                    int i3;
                                    int i4;
                                    int i5;
                                    boolean z;
                                    boolean z2;
                                    String G;
                                    int value = c68Var.getValue();
                                    int value2 = c68Var2.getValue();
                                    int value3 = c68Var3.getValue();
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
                                    c68Var.setMinValue(0);
                                    if (j6 > 0) {
                                        c68Var.setMaxValue(i3);
                                    }
                                    int value4 = c68Var.getValue();
                                    c68Var2.setMinValue(value4 == 0 ? i8 : 0);
                                    if (j6 > 0) {
                                        c68Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                    }
                                    int value5 = c68Var2.getValue();
                                    c68Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                    if (j6 > 0) {
                                        c68Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                    }
                                    int value6 = c68Var3.getValue();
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
                                        textView.setText(qo6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                    }
                                    if (textView2 != null) {
                                        int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                        if (i11 > 86400) {
                                            z2 = false;
                                            G = qo6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                        } else {
                                            z2 = false;
                                            z2 = false;
                                            z2 = false;
                                            G = i11 >= 3600 ? qo6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? qo6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : qo6.G(i11, "SecondsSchedule", new Object[0]);
                                        }
                                        if (textView2.getTag() != null) {
                                            z = true;
                                            Object[] objArr = new Object[1];
                                            objArr[z2 ? 1 : 0] = G;
                                            textView2.setText(qo6.a0("VoipChannelScheduleInfo", null, 2131742908, objArr));
                                        } else {
                                            z = true;
                                            Object[] objArr2 = new Object[1];
                                            objArr2[z2 ? 1 : 0] = G;
                                            textView2.setText(qo6.a0("VoipGroupScheduleInfo", null, 2131742787, objArr2));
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
                                /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, krd, ve] */
                                /* JADX WARN: Type inference failed for: r14v7 */
                                /* JADX WARN: Type inference failed for: r16v1 */
                                /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                                /* JADX WARN: Type inference failed for: r16v3 */
                                /* JADX WARN: Type inference failed for: r17v0, types: [al2] */
                                /* JADX WARN: Type inference failed for: r23v0, types: [al2] */
                                /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                                /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r9v0 */
                                /* JADX WARN: Type inference failed for: r9v1 */
                                /* JADX WARN: Type inference failed for: r9v5, types: [al2[]] */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final ts7 ts7Var, krd krdVar) {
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
                                    ?? alertDialog$Builder = new AlertDialog$Builder(0, krdVar, eVar.getParentActivity());
                                    SharedPreferences sharedPreferences = kq7.w1(eVar.getCurrentAccount()).c4;
                                    int i = 1;
                                    if (encryptedChat == null) {
                                        j2 = j;
                                        if (!qz6.x("dialog_bar_report", j2, sharedPreferences, false)) {
                                            z2 = false;
                                            df dfVar = alertDialog$Builder.a;
                                            if (user == null) {
                                                dfVar.V = qo6.a0("BlockUserTitle", null, 2131753639, zfe.k(user, true));
                                                dfVar.X = an.X2(qo6.a0("BlockUserAlert", null, 2131753645, zfe.k(user, true)));
                                                String M02 = qo6.M0(2131753647, null);
                                                int i2 = 2;
                                                r9 = new al2[2];
                                                int i3 = 0;
                                                ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                                linearLayout.setOrientation(1);
                                                int i4 = 0;
                                                while (i4 < i2) {
                                                    if (i4 != 0 || z2) {
                                                        al2 al2Var = new al2(i, krdVar, eVar.getParentActivity());
                                                        r9[i4] = al2Var;
                                                        al2Var.setBackgroundDrawable(ord.L0(i3));
                                                        r9[i4].setTag(Integer.valueOf(i4));
                                                        if (i4 == 0) {
                                                            r9[i4].e(qo6.M0(2131751425, null), "", true, false, false);
                                                            str2 = M02;
                                                        } else {
                                                            str2 = M02;
                                                            r9[i4].e(qo6.a0("DeleteThisChat", null, 2131751405, new Object[i3]), "", true, false, false);
                                                        }
                                                        byte b = 0;
                                                        r9[i4].setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                                                        linearLayout.addView(r9[i4], tzg.o(-1, -2));
                                                        r9[i4].setOnClickListener(new eg(r9, b));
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
                                                    dfVar.V = qo6.M0(2131745762, null);
                                                    if (!yg2.T(chat) || chat.megagroup) {
                                                        dfVar.X = qo6.M0(2131745766, null);
                                                    } else {
                                                        dfVar.X = qo6.M0(2131745767, null);
                                                    }
                                                } else {
                                                    dfVar.V = qo6.M0(2131745751, null);
                                                    if (chatFull != null) {
                                                        a2c a2cVar = chatFull.location;
                                                        if (a2cVar instanceof b2c) {
                                                            str = null;
                                                            dfVar.X = an.X2(qo6.a0("ReportUnrelatedGroupText", null, 2131745750, ((b2c) a2cVar).address));
                                                        }
                                                    }
                                                    str = null;
                                                    dfVar.X = qo6.M0(2131745749, null);
                                                }
                                                M0 = qo6.M0(2131745792, str);
                                                r9 = str;
                                                r14 = str;
                                            }
                                            final al2[] al2VarArr = r9;
                                            final long j3 = j2;
                                            alertDialog$Builder.j(M0, new ve() { // from class: fg
                                                @Override // ve
                                                public final void o(df dfVar2, int i5) {
                                                    al2 al2Var2;
                                                    TLRPC.User user2 = TLRPC.User.this;
                                                    k5 k5Var = accountInstance;
                                                    if (user2 != null) {
                                                        kq7.w1(k5Var.a).u(user2.id);
                                                    }
                                                    al2[] al2VarArr2 = al2VarArr;
                                                    long j4 = j3;
                                                    TLRPC.Chat chat2 = chat;
                                                    if (al2VarArr2 == null || ((al2Var2 = al2VarArr2[0]) != null && al2Var2.b())) {
                                                        kq7.w1(k5Var.a).G4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                    }
                                                    ts7 ts7Var2 = ts7Var;
                                                    if (al2VarArr2 != null && !al2VarArr2[1].b()) {
                                                        ts7Var2.a(0);
                                                        return;
                                                    }
                                                    if (chat2 == null) {
                                                        kq7.w1(k5Var.a).V(0, j4, false);
                                                    } else if (yg2.r0(chat2)) {
                                                        kq7.w1(k5Var.a).V(0, j4, false);
                                                    } else {
                                                        int i6 = k5Var.a;
                                                        kq7.w1(i6).e0(-j4, kq7.w1(i6).b2(Long.valueOf(mfe.h(i6).e())));
                                                    }
                                                    ts7Var2.a(1);
                                                }
                                            });
                                            alertDialog$Builder.g(qo6.M0(2131752532, r14), r14);
                                            eVar.showDialog(dfVar);
                                            textView = (TextView) dfVar.d(-1);
                                            if (textView == null) {
                                                qsd.X(textView, ord.k7, r14);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        j2 = j;
                                    }
                                    z2 = true;
                                    df dfVar2 = alertDialog$Builder.a;
                                    if (user == null) {
                                    }
                                    final al2[] al2VarArr2 = r9;
                                    final long j32 = j2;
                                    alertDialog$Builder.j(M0, new ve() { // from class: fg
                                        @Override // ve
                                        public final void o(df dfVar22, int i5) {
                                            al2 al2Var2;
                                            TLRPC.User user2 = TLRPC.User.this;
                                            k5 k5Var = accountInstance;
                                            if (user2 != null) {
                                                kq7.w1(k5Var.a).u(user2.id);
                                            }
                                            al2[] al2VarArr22 = al2VarArr2;
                                            long j4 = j32;
                                            TLRPC.Chat chat2 = chat;
                                            if (al2VarArr22 == null || ((al2Var2 = al2VarArr22[0]) != null && al2Var2.b())) {
                                                kq7.w1(k5Var.a).G4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                            }
                                            ts7 ts7Var2 = ts7Var;
                                            if (al2VarArr22 != null && !al2VarArr22[1].b()) {
                                                ts7Var2.a(0);
                                                return;
                                            }
                                            if (chat2 == null) {
                                                kq7.w1(k5Var.a).V(0, j4, false);
                                            } else if (yg2.r0(chat2)) {
                                                kq7.w1(k5Var.a).V(0, j4, false);
                                            } else {
                                                int i6 = k5Var.a;
                                                kq7.w1(i6).e0(-j4, kq7.w1(i6).b2(Long.valueOf(mfe.h(i6).e())));
                                            }
                                            ts7Var2.a(1);
                                        }
                                    });
                                    alertDialog$Builder.g(qo6.M0(2131752532, r14), r14);
                                    eVar.showDialog(dfVar2);
                                    textView = (TextView) dfVar2.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static boolean h(Context context, int i, long j, boolean z) {
                                    TLRPC.Chat O0;
                                    if (!dm3.y(j) || (O0 = kq7.w1(i).O0(Long.valueOf(-j))) == null || !O0.slowmode_enabled || yg2.N(O0)) {
                                        return false;
                                    }
                                    if (!z) {
                                        TLRPC.ChatFull P0 = kq7.w1(i).P0(O0.id);
                                        if (P0 == null) {
                                            P0 = at7.b0(i).I0(O0.id, yg2.T(O0), new CountDownLatch(1), false, false, 0);
                                        }
                                        if (P0 != null && P0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                            z = true;
                                        }
                                    }
                                    if (!z) {
                                        return false;
                                    }
                                    K(context, O0.title, qo6.M0(2131744829, null)).o();
                                    return true;
                                }

                                public static void h0(rx1 rx1Var, vh7 vh7Var, long j, krd krdVar, ro1 ro1Var) {
                                    if (rx1Var.getParentActivity() == null || vh7Var == null) {
                                        return;
                                    }
                                    k5 accountInstance = rx1Var.getAccountInstance();
                                    TLRPC.User b2 = j > 0 ? kq7.w1(accountInstance.a).b2(Long.valueOf(j)) : null;
                                    TLRPC.Chat O0 = j < 0 ? kq7.w1(accountInstance.a).O0(Long.valueOf(-j)) : null;
                                    if (b2 == null && O0 == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, rx1Var.getParentActivity());
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.Q0 = false;
                                    dfVar.R = new n1(ro1Var, (byte) 3);
                                    dfVar.V = qo6.M0(2131753646, null);
                                    byte b = 1;
                                    if (b2 != null) {
                                        dfVar.X = an.X2(qo6.a0("BlockUserReplyAlert", null, 2131753640, zfe.k(b2, true)));
                                    } else {
                                        dfVar.X = an.X2(qo6.a0("BlockUserReplyAlert", null, 2131753640, O0.title));
                                    }
                                    LinearLayout linearLayout = new LinearLayout(rx1Var.getParentActivity());
                                    linearLayout.setOrientation(1);
                                    al2[] al2VarArr = {new al2(1, krdVar, rx1Var.getParentActivity())};
                                    al2VarArr[0].setBackgroundDrawable(ord.L0(false));
                                    al2VarArr[0].setTag(0);
                                    al2VarArr[0].e(qo6.M0(2131751425, null), "", true, false, false);
                                    al2VarArr[0].setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                                    linearLayout.addView(al2VarArr[0], tzg.o(-1, -2));
                                    al2VarArr[0].setOnClickListener(new eg(al2VarArr, b));
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(qo6.M0(2131753649, null), new ej(b2, accountInstance, rx1Var, O0, vh7Var, al2VarArr, krdVar));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    rx1Var.showDialog(dfVar);
                                    TextView textView = (TextView) dfVar.d(-1);
                                    if (textView != null) {
                                        qsd.X(textView, ord.k7, null);
                                    }
                                }

                                public static df i(Activity activity, zk zkVar) {
                                    if (mfe.c() < 2) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    df dfVar = alertDialog$Builder.a;
                                    ge geVar = dfVar.M0;
                                    df[] dfVarArr = new df[1];
                                    LinearLayout m = kl4.m(activity, 1);
                                    int i = 0;
                                    while (true) {
                                        byte b = 4;
                                        if (i >= 4) {
                                            dfVar.V = qo6.M0(2131745227, null);
                                            alertDialog$Builder.n(m);
                                            alertDialog$Builder.j(qo6.M0(2131752532, null), null);
                                            dfVarArr[0] = dfVar;
                                            return dfVar;
                                        }
                                        if (mfe.h(i).f() != null) {
                                            l5 l5Var = new l5(activity, false);
                                            l5Var.f = i;
                                            TLRPC.User f = mfe.h(i).f();
                                            je0 je0Var = l5Var.e;
                                            je0Var.q(f);
                                            l5Var.a.l(b03.m(0, f.first_name, f.last_name), false);
                                            vg0 vg0Var = l5Var.c;
                                            vg0Var.getImageReceiver().d = i;
                                            vg0Var.g(f, je0Var);
                                            l5Var.d.setVisibility(4);
                                            l5Var.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
                                            l5Var.setBackgroundDrawable(ord.L0(false));
                                            m.addView(l5Var, tzg.o(-1, 50));
                                            l5Var.setOnClickListener(new b0(dfVarArr, geVar, zkVar, b));
                                        }
                                        i++;
                                    }
                                }

                                public static void i0(Context context, int i, long j) {
                                    d01 h = de9.h(1, null, context, false);
                                    LinearLayout j2 = de9.j(context, 1);
                                    j2.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(8.0f));
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setClipChildren(false);
                                    frameLayout.setClipToPadding(false);
                                    j2.addView(frameLayout, tzg.t(-1, 92, 17, 0, 0, 0, 0));
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    ImageView imageView = new ImageView(context);
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    imageView.setImageResource(R.drawable.story_link);
                                    imageView.setScaleX(2.0f);
                                    imageView.setScaleY(2.0f);
                                    frameLayout2.addView(imageView, tzg.e(-1, -1, 17));
                                    int M = an.M(80.0f);
                                    int i2 = ord.xi;
                                    ShapeDrawable I = ord.I(M, ord.v0(null, i2, false));
                                    msd M2 = qsd.M(i2);
                                    frameLayout2.setBackground(I);
                                    qsd.j(frameLayout2, I, M2, null, null);
                                    frameLayout.addView(frameLayout2, tzg.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                    TextView textView = new TextView(context);
                                    int i3 = ord.A6;
                                    kl4.w(textView, i3, null, 1, 20.0f);
                                    textView.setText(qo6.M0(2131752567, null));
                                    textView.setGravity(17);
                                    TextView l = de9.l(j2, textView, tzg.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                    qsd.X(l, i3, null);
                                    l.setTextSize(1, 14.0f);
                                    de9.q(null, null, 2131752568, new Object[]{dm3.k(i, j)}, l);
                                    l.setGravity(17);
                                    j2.addView(l, tzg.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                    z71 z71Var = new z71(null, context, true);
                                    z71Var.i(qo6.M0(2131752569, null), false, true);
                                    j2.addView(z71Var, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                    h.Q = j2;
                                    z71Var.setOnClickListener(new dj(i, z71Var, h, j));
                                    h.D();
                                    h.show();
                                }

                                public static df j(Context context, krd krdVar) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                                    String M0 = qo6.M0(2131754196, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.X = M0;
                                    int i = ord.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, ord.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.j(qo6.M0(2131746865, null), new ki(context, (byte) 0));
                                    alertDialog$Builder.g(qo6.M0(2131751695, null), null);
                                    return dfVar;
                                }

                                public static void j0(String str, e eVar) {
                                    if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    int intValue = Utilities.z(str).intValue();
                                    String G = intValue < 60 ? qo6.G(intValue, "Seconds", new Object[0]) : qo6.G(intValue / 60, "Minutes", new Object[0]);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = qo6.M0(R.string.AppName, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = qo6.a0("FloodWaitTime", null, 2131750604, G);
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    eVar.showDialog(dfVar, true, null);
                                }

                                public static void k(Context context, krd krdVar, bl blVar) {
                                    int v0;
                                    int v02;
                                    int v03;
                                    int v04;
                                    int v05;
                                    if (context == null) {
                                        return;
                                    }
                                    int i = ord.d5;
                                    if (krdVar != null) {
                                        v0 = krdVar.f(i);
                                        v02 = krdVar.f(ord.b5);
                                        krdVar.f(ord.sj);
                                        krdVar.f(ord.wj);
                                        krdVar.f(ord.y8);
                                        krdVar.f(ord.A8);
                                        krdVar.f(ord.c6);
                                        v03 = krdVar.f(ord.Bi);
                                        v04 = krdVar.f(ord.xi);
                                        v05 = krdVar.f(ord.zi);
                                    } else {
                                        v0 = ord.v0(null, i, false);
                                        v02 = ord.v0(null, ord.b5, false);
                                        ord.v0(null, ord.sj, false);
                                        ord.v0(null, ord.wj, false);
                                        ord.v0(null, ord.y8, false);
                                        ord.v0(null, ord.A8, false);
                                        ord.v0(null, ord.c6, false);
                                        v03 = ord.v0(null, ord.Bi, false);
                                        v04 = ord.v0(null, ord.xi, false);
                                        v05 = ord.v0(null, ord.zi, false);
                                    }
                                    int i2 = v04;
                                    int i3 = v05;
                                    int i4 = v02;
                                    int i5 = v03;
                                    mgf mgfVar = new mgf(context, krdVar);
                                    Object obj = mgfVar.b;
                                    ((d01) obj).x0 = false;
                                    int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                    kk kkVar = new kk(context, krdVar, iArr);
                                    kkVar.setMinValue(0);
                                    kkVar.setMaxValue(16);
                                    kkVar.setTextColor(v0);
                                    kkVar.setValue(0);
                                    byte b = 0;
                                    kkVar.setFormatter(new ji(iArr, b));
                                    lk lkVar = new lk(context, kkVar, b);
                                    boolean z = true;
                                    lkVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    lkVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(qo6.M0(2131753831, null));
                                    textView.setTextColor(v0);
                                    sw2.t(textView, 1, 20.0f);
                                    frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 9));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    lkVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    mk mkVar = new mk(context, z, z, false, (byte) 0);
                                    linearLayout.addView(kkVar, tzg.l(1.0f, 0, e38.s4));
                                    mkVar.setPadding(0, 0, 0, 0);
                                    mkVar.setGravity(17);
                                    mkVar.setTextColor(i5);
                                    mkVar.setTextSize(an.M(14.0f));
                                    mkVar.setTypeface(an.o());
                                    int M = an.M(8.0f);
                                    mkVar.setBackgroundDrawable(ord.h0(M, M, M, M, i2, i3, i3));
                                    lkVar.addView(mkVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                                    mkVar.setText(qo6.M0(2131751357, null));
                                    kkVar.setOnValueChangedListener(new l0(mkVar, (byte) 17));
                                    mkVar.setOnClickListener(new wh((Object) iArr, (Object) kkVar, (Object) blVar, (Object) mgfVar, (byte) 1));
                                    d01 d01Var = (d01) obj;
                                    d01Var.Q = lkVar;
                                    d01Var.show();
                                    d01Var.p0(i4);
                                    d01Var.E(i4);
                                }

                                public static void k0(Context context, krd krdVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                    TLObject f2 = kq7.w1(i).f2(j);
                                    LinearLayout j2 = de9.j(context, 1);
                                    j2.addView(new gdb(context, starGift, f2), tzg.t(-1, -2, 48, 0, -4, 0, 0));
                                    TextView textView = new TextView(context);
                                    qsd.X(textView, ord.d5, krdVar);
                                    textView.setTextSize(1, 16.0f);
                                    de9.q(null, null, 2131749265, new Object[]{dm3.G(null, null, f2)}, textView);
                                    j2.addView(textView, tzg.t(-1, -2, 48, 24, 0, 24, 4));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                                    alertDialog$Builder.n(j2);
                                    alertDialog$Builder.j(qo6.M0(2131749266, null), new pf(runnable, (byte) 1));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }

                                public static mgf l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, qhe qheVar, Runnable runnable, boolean z, boolean z2, krd krdVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    mgf mgfVar = new mgf(context, krdVar);
                                    Object obj = mgfVar.b;
                                    byte b = 0;
                                    ((d01) obj).x0 = false;
                                    c68 c68Var = new c68(context, krdVar);
                                    c68Var.setTextOffset(an.M(10.0f));
                                    c68Var.setItemCount(5);
                                    c68 c68Var2 = new c68(context, krdVar);
                                    c68Var2.setItemCount(5);
                                    c68Var2.setTextOffset(-an.M(10.0f));
                                    c68 c68Var3 = new c68(context, krdVar);
                                    c68Var3.setItemCount(5);
                                    c68Var3.setTextOffset(-an.M(24.0f));
                                    ck ckVar = new ck(context, c68Var, c68Var2, c68Var3);
                                    ckVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    ckVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    kl4.w(textView, ord.d5, krdVar, 1, 20.0f);
                                    frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 1));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setGravity(17);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    ckVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    int i = calendar.get(1) - 149;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(5);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(1);
                                    int i5 = i4 + 1;
                                    tf tfVar = new tf(c68Var3, i5, c68Var, c68Var2, i4, i3, i2);
                                    System.currentTimeMillis();
                                    dk dkVar = new dk(context);
                                    linearLayout.addView(c68Var, tzg.l(0.25f, 0, e38.s4));
                                    c68Var.setMinValue(1);
                                    c68Var.setMaxValue(31);
                                    c68Var.setWrapSelectorWheel(false);
                                    c68Var.setFormatter(new le3((byte) 17));
                                    l0 l0Var = new l0(tfVar, (byte) 11);
                                    c68Var.setOnScrollListener(l0Var);
                                    c68Var2.setMinValue(0);
                                    c68Var2.setMaxValue(11);
                                    c68Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(c68Var2, tzg.l(0.5f, 0, e38.s4));
                                    c68Var2.setFormatter(new le3((byte) 18));
                                    c68Var2.setOnScrollListener(l0Var);
                                    c68Var3.setMinValue(i);
                                    c68Var3.setMaxValue(i5);
                                    c68Var3.setWrapSelectorWheel(false);
                                    c68Var3.setFormatter(new uf(i5, b));
                                    linearLayout.addView(c68Var3, tzg.l(0.25f, 0, e38.s4));
                                    c68Var3.setOnScrollListener(l0Var);
                                    if (tL_birthday != null) {
                                        c68Var.setValue(tL_birthday.day);
                                        c68Var2.setValue(tL_birthday.month - 1);
                                        if ((tL_birthday.flags & 1) != 0) {
                                            c68Var3.setValue(tL_birthday.year);
                                        } else {
                                            c68Var3.setValue(i5);
                                        }
                                    } else {
                                        c68Var.setValue(calendar.get(5));
                                        c68Var2.setValue(calendar.get(2));
                                        c68Var3.setValue(i5);
                                    }
                                    tfVar.run();
                                    if (runnable != null) {
                                        FrameLayout frameLayout2 = new FrameLayout(context);
                                        pj6 pj6Var = new pj6(context, null);
                                        pj6Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                                        pj6Var.setTextSize(1, 13.0f);
                                        qsd.X(pj6Var, ord.k5, krdVar);
                                        qsd.G(pj6Var, ord.Rc, krdVar);
                                        pj6Var.setGravity(17);
                                        frameLayout2.addView(pj6Var, tzg.e(-2, -2, 17));
                                        ckVar.addView(frameLayout2, tzg.o(-1, -2));
                                        int i6 = mfe.w0;
                                        bf bfVar = new bf(i6, (Object) pj6Var, (byte) 1);
                                        bfVar.run();
                                        e38.f(i6).h(frameLayout2, e38.m0, new yi2(bfVar, (byte) 2));
                                        b03.r(i6).D(false);
                                    }
                                    if (z) {
                                        z71 z71Var = new z71(krdVar, context, false);
                                        z71Var.i(qo6.M0(2131751593, null), false, true);
                                        z71Var.setOnClickListener(new vf(c68Var3, i5, tfVar, b));
                                        ckVar.addView(z71Var, tzg.t(-1, 48, 83, 16, 15, 16, 4));
                                    }
                                    dkVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                    dkVar.setGravity(17);
                                    qsd.X(dkVar, ord.Bi, krdVar);
                                    dkVar.setTextSize(1, 14.0f);
                                    dkVar.setTypeface(an.o());
                                    dkVar.setText(str2);
                                    int M = an.M(24.0f);
                                    int i7 = ord.xi;
                                    int u0 = ord.u0(i7, krdVar);
                                    int i8 = ord.zi;
                                    int u02 = ord.u0(i8, krdVar);
                                    e4a h0 = ord.h0(M, M, M, M, u0, u02, u02);
                                    msd M2 = qsd.M(i7);
                                    msd M3 = qsd.M(i8);
                                    dkVar.setBackground(h0);
                                    qsd.j(dkVar, h0, M2, M3, krdVar);
                                    m6h.b(dkVar, 0.02f, 1.2f);
                                    ckVar.addView(dkVar, tzg.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                    dkVar.setOnClickListener(new wf(c68Var, c68Var2, c68Var3, i5, mgfVar, qheVar));
                                    if (z2) {
                                        z71 z71Var2 = new z71(krdVar, context, false);
                                        z71Var2.i(qo6.M0(2131753669, null), false, true);
                                        z71Var2.f();
                                        z71Var2.setOnClickListener(new s(mgfVar, qheVar, (byte) 12));
                                        ckVar.addView(z71Var2, tzg.t(-1, 48, 83, 16, 4, 16, 16));
                                    }
                                    ((d01) obj).Q = ckVar;
                                    return mgfVar;
                                }

                                public static void l0(Context context, krd krdVar, String str, boolean z, final jhe jheVar) {
                                    if (an.G1(context)) {
                                        final byte b = 1;
                                        final df[] dfVarArr = new df[1];
                                        final byte b2 = 0;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                                        String M0 = qo6.M0(2131747344, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(str);
                                        textView.setTextSize(1, 14.0f);
                                        int i = ord.d5;
                                        qsd.X(textView, i, krdVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(an.M(14.0f), an.M(12.0f), an.M(14.0f), an.M(12.0f));
                                        ShapeDrawable Z = ord.Z(an.M(22.0f), ord.q1(0.06f, ord.u0(i, krdVar)));
                                        msd K = qsd.K(0.06f, i);
                                        textView.setBackground(Z);
                                        qsd.j(textView, Z, K, null, krdVar);
                                        final al2 al2Var = new al2(1, krdVar, context);
                                        al2Var.setMultiline(true);
                                        al2Var.getTextView().getLayoutParams().width = -1;
                                        al2Var.getTextView().setSingleLine(false);
                                        al2Var.getTextView().setMaxLines(3);
                                        al2Var.getTextView().setTextSize(1, 16.0f);
                                        al2Var.e(qo6.M0(z ? 2131752820 : 2131752819, null), "", false, false, false);
                                        al2Var.setOnClickListener(new mf(al2Var, b2));
                                        LinearLayout linearLayout = new LinearLayout(context);
                                        linearLayout.setOrientation(1);
                                        linearLayout.addView(textView, tzg.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        linearLayout.addView(al2Var, tzg.t(-1, -2, 3, 8, 6, 8, 4));
                                        alertDialog$Builder.n(linearLayout);
                                        dfVar.a = Math.min(an.M(320.0f), (an.q.x * 85) / 100);
                                        alertDialog$Builder.j(qo6.M0(2131747382, null), new ve() { // from class: nf
                                            @Override // ve
                                            public final void o(df dfVar2, int i2) {
                                                byte b3 = b2;
                                                df[] dfVarArr2 = dfVarArr;
                                                al2 al2Var2 = al2Var;
                                                jhe jheVar2 = jheVar;
                                                switch (b3) {
                                                    case 0:
                                                        jheVar2.a(Boolean.TRUE, Boolean.valueOf(al2Var2.b()));
                                                        df dfVar3 = dfVarArr2[0];
                                                        if (dfVar3 != null) {
                                                            dfVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        jheVar2.a(Boolean.FALSE, Boolean.valueOf(al2Var2.b()));
                                                        df dfVar4 = dfVarArr2[0];
                                                        if (dfVar4 != null) {
                                                            dfVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), new ve() { // from class: nf
                                            @Override // ve
                                            public final void o(df dfVar2, int i2) {
                                                byte b3 = b;
                                                df[] dfVarArr2 = dfVarArr;
                                                al2 al2Var2 = al2Var;
                                                jhe jheVar2 = jheVar;
                                                switch (b3) {
                                                    case 0:
                                                        jheVar2.a(Boolean.TRUE, Boolean.valueOf(al2Var2.b()));
                                                        df dfVar3 = dfVarArr2[0];
                                                        if (dfVar3 != null) {
                                                            dfVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        jheVar2.a(Boolean.FALSE, Boolean.valueOf(al2Var2.b()));
                                                        df dfVar4 = dfVarArr2[0];
                                                        if (dfVar4 != null) {
                                                            dfVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        dfVarArr[0] = alertDialog$Builder.o();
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
                                /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String, krd, ve] */
                                /* JADX WARN: Type inference failed for: r8v9 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                    al2[] al2VarArr;
                                    al2 al2Var;
                                    ?? r8;
                                    if (eVar == null) {
                                        return;
                                    }
                                    Context context = eVar.getContext();
                                    al2[] al2VarArr2 = new al2[1];
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    xk xkVar = new xk(context, null);
                                    e38.i(xkVar);
                                    qsd.X(xkVar, ord.d5, null);
                                    qsd.G(xkVar, ord.Rc, null);
                                    xkVar.setTextSize(1, 16.0f);
                                    xkVar.setGravity((qo6.a0 ? 5 : 3) | 48);
                                    yk ykVar = new yk(context, al2VarArr2);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.K = (byte) 6;
                                    alertDialog$Builder.n(ykVar);
                                    je0 je0Var = new je0((krd) null);
                                    je0Var.s(an.M(18.0f));
                                    vg0 vg0Var = new vg0(context);
                                    vg0Var.setRoundRadius(an.M(20.0f));
                                    ykVar.addView(vg0Var, tzg.d(40, 40.0f, (qo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    i5b i5bVar = new i5b(context);
                                    qsd.W(i5bVar, ord.y8, null);
                                    i5bVar.setTextSize(20);
                                    i5bVar.setTypeface(an.o());
                                    i5bVar.setGravity((qo6.a0 ? 5 : 3) | 16);
                                    i5bVar.setEllipsizeByGradient(true);
                                    i5bVar.l(user.first_name, false);
                                    if (user.scam) {
                                        i5bVar.i(ord.d1);
                                    } else if (user.fake) {
                                        i5bVar.i(ord.e1);
                                    } else if (user.verified) {
                                        Drawable e = w50.e(context, R.drawable.verified_area);
                                        int i = ord.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        qsd.x(i5bVar, e, i, null, mode);
                                        Drawable e2 = w50.e(context, R.drawable.verified_check);
                                        al2VarArr = al2VarArr2;
                                        qsd.x(i5bVar, e2, ord.u9, null, mode);
                                        i5bVar.i(new kr2(e, e2));
                                        TextView textView = new TextView(context);
                                        qsd.X(textView, ord.g5, null);
                                        byte b = 1;
                                        g19.x(textView, 1, 14.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((!qo6.a0 ? 5 : 3) | 16);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setOnClickListener(new of(user, eVar, alertDialog$Builder, b));
                                        SpannableString valueOf = SpannableString.valueOf(qo6.M0(2131747969, null).concat("  "));
                                        hr2 hr2Var = new hr2(R.drawable.attach_arrow_right, 0);
                                        hr2Var.n = 1;
                                        hr2Var.c(an.M(10.0f));
                                        valueOf.setSpan(hr2Var, valueOf.length() - 1, valueOf.length(), 33);
                                        textView.setText(valueOf);
                                        boolean z = qo6.a0;
                                        ykVar.addView(i5bVar, tzg.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                        boolean z2 = qo6.a0;
                                        ykVar.addView(textView, tzg.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                        ykVar.addView(xkVar, tzg.d(-2, -2.0f, (!qo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                        atomicBoolean.set(true);
                                        al2Var = new al2(1, eVar.getResourceProvider(), context);
                                        al2VarArr[0] = al2Var;
                                        if (!al2Var.L) {
                                            sh1 sh1Var = al2Var.c;
                                            sh1Var.setLines(3);
                                            sh1Var.setMaxLines(3);
                                            sh1Var.setSingleLine(false);
                                        }
                                        al2VarArr[0].setBackgroundDrawable(ord.L0(false));
                                        al2VarArr[0].e(an.X2(qo6.a0(null, null, 2131747345, zfe.r(user))), "", true, false, false);
                                        al2VarArr[0].setPadding(!qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, !qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                                        al2VarArr[0].c(true, false);
                                        ykVar.addView(al2VarArr[0], tzg.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        al2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                        if (zfe.B(user)) {
                                            r8 = 0;
                                            je0Var.p = 1.0f;
                                            eVar.getCurrentAccount();
                                            je0Var.q(user);
                                            vg0Var.g(user, je0Var);
                                        } else {
                                            je0Var.p = 0.8f;
                                            je0Var.f(12);
                                            r8 = 0;
                                            vg0Var.m(null, null, je0Var, user);
                                        }
                                        alertDialog$Builder.j(qo6.M0(2131744368, r8), new pf(runnable, (byte) 2));
                                        alertDialog$Builder.g(qo6.M0(2131752532, r8), r8);
                                        eVar.showDialog(dfVar);
                                        xkVar.setText(an.S2(qo6.M0(2131752839, r8), -1, 0, new rf(dfVar, context, (byte) 1), r8));
                                    }
                                    al2VarArr = al2VarArr2;
                                    TextView textView2 = new TextView(context);
                                    qsd.X(textView2, ord.g5, null);
                                    byte b2 = 1;
                                    g19.x(textView2, 1, 14.0f, 1, 1);
                                    textView2.setSingleLine(true);
                                    textView2.setGravity((!qo6.a0 ? 5 : 3) | 16);
                                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                                    textView2.setOnClickListener(new of(user, eVar, alertDialog$Builder, b2));
                                    SpannableString valueOf2 = SpannableString.valueOf(qo6.M0(2131747969, null).concat("  "));
                                    hr2 hr2Var2 = new hr2(R.drawable.attach_arrow_right, 0);
                                    hr2Var2.n = 1;
                                    hr2Var2.c(an.M(10.0f));
                                    valueOf2.setSpan(hr2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                    textView2.setText(valueOf2);
                                    boolean z3 = qo6.a0;
                                    ykVar.addView(i5bVar, tzg.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                    boolean z22 = qo6.a0;
                                    ykVar.addView(textView2, tzg.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                    ykVar.addView(xkVar, tzg.d(-2, -2.0f, (!qo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    al2Var = new al2(1, eVar.getResourceProvider(), context);
                                    al2VarArr[0] = al2Var;
                                    if (!al2Var.L) {
                                    }
                                    al2VarArr[0].setBackgroundDrawable(ord.L0(false));
                                    al2VarArr[0].e(an.X2(qo6.a0(null, null, 2131747345, zfe.r(user))), "", true, false, false);
                                    al2VarArr[0].setPadding(!qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, !qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                                    al2VarArr[0].c(true, false);
                                    ykVar.addView(al2VarArr[0], tzg.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    al2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                    if (zfe.B(user)) {
                                    }
                                    alertDialog$Builder.j(qo6.M0(2131744368, r8), new pf(runnable, (byte) 2));
                                    alertDialog$Builder.g(qo6.M0(2131752532, r8), r8);
                                    eVar.showDialog(dfVar);
                                    xkVar.setText(an.S2(qo6.M0(2131752839, r8), -1, 0, new rf(dfVar, context, (byte) 1), r8));
                                }

                                public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, f31 f31Var, TLRPC.WebPage webPage, krd krdVar) {
                                    if (an.G1(context)) {
                                        String scheme = str == null ? null : Uri.parse(str).getScheme();
                                        if (g31.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                            g31.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), f31Var, null, false, true, false, false);
                                            return;
                                        }
                                        String d = g31.d(str, z);
                                        wi2 wi2Var = new wi2(context, str, j, z2, f31Var);
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                                        String M0 = qo6.M0(2131747344, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(d);
                                        textView.setTextSize(1, 14.0f);
                                        int i = ord.d5;
                                        qsd.X(textView, i, krdVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(an.M(14.0f), an.M(12.0f), an.M(14.0f), an.M(12.0f));
                                        ShapeDrawable Z = ord.Z(an.M(22.0f), ord.q1(0.06f, ord.u0(i, krdVar)));
                                        msd K = qsd.K(0.06f, i);
                                        textView.setBackground(Z);
                                        qsd.j(textView, Z, K, null, krdVar);
                                        LinearLayout j2 = de9.j(context, 1);
                                        j2.addView(textView, tzg.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        int i2 = g5f.f;
                                        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                            g5f g5fVar = new g5f(context, krdVar);
                                            g5fVar.setWebPage(webPage);
                                            j2.addView(g5fVar, tzg.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                        }
                                        alertDialog$Builder.n(j2);
                                        dfVar.a = Math.min(an.M(320.0f), (an.q.x * 85) / 100);
                                        alertDialog$Builder.j(qo6.M0(2131747382, null), new l0(wi2Var, (byte) 18));
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                        alertDialog$Builder.o();
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r5v17 */
                                /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String, krd, ve] */
                                /* JADX WARN: Type inference failed for: r5v21 */
                                public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                    ?? r5;
                                    Context context = eVar.getContext();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    tk tkVar = new tk(context, null);
                                    e38.i(tkVar);
                                    qsd.X(tkVar, ord.d5, null);
                                    qsd.G(tkVar, ord.Rc, null);
                                    tkVar.setTextSize(1, 16.0f);
                                    tkVar.setGravity((qo6.a0 ? 5 : 3) | 48);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.K = (byte) 6;
                                    alertDialog$Builder.n(frameLayout);
                                    je0 je0Var = new je0((krd) null);
                                    je0Var.s(an.M(18.0f));
                                    vg0 vg0Var = new vg0(context);
                                    vg0Var.setRoundRadius(an.M(20.0f));
                                    frameLayout.addView(vg0Var, tzg.d(40, 40.0f, (qo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    i5b i5bVar = new i5b(context);
                                    qsd.W(i5bVar, ord.y8, null);
                                    i5bVar.setTextSize(20);
                                    i5bVar.setTypeface(an.o());
                                    i5bVar.setGravity((qo6.a0 ? 5 : 3) | 16);
                                    i5bVar.setEllipsizeByGradient(true);
                                    i5bVar.l(user.first_name, false);
                                    if (user.scam) {
                                        i5bVar.i(ord.d1);
                                    } else if (user.fake) {
                                        i5bVar.i(ord.e1);
                                    } else if (user.verified) {
                                        Drawable e = w50.e(context, R.drawable.verified_area);
                                        int i = ord.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        qsd.x(i5bVar, e, i, null, mode);
                                        Drawable e2 = w50.e(context, R.drawable.verified_check);
                                        qsd.x(i5bVar, e2, ord.u9, null, mode);
                                        i5bVar.i(new kr2(e, e2));
                                    }
                                    TextView textView = new TextView(context);
                                    qsd.X(textView, ord.g5, null);
                                    g19.x(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((qo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new of(user, eVar, alertDialog$Builder, (byte) 0));
                                    SpannableString valueOf = SpannableString.valueOf(qo6.M0(2131747969, null).concat("  "));
                                    hr2 hr2Var = new hr2(R.drawable.attach_arrow_right, 0);
                                    hr2Var.n = 1;
                                    hr2Var.c(an.M(10.0f));
                                    valueOf.setSpan(hr2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = qo6.a0;
                                    frameLayout.addView(i5bVar, tzg.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                    boolean z2 = qo6.a0;
                                    frameLayout.addView(textView, tzg.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(tkVar, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    if (zfe.B(user)) {
                                        je0Var.p = 0.8f;
                                        je0Var.f(12);
                                        r5 = 0;
                                        vg0Var.m(null, null, je0Var, user);
                                    } else {
                                        r5 = 0;
                                        je0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        je0Var.q(user);
                                        vg0Var.g(user, je0Var);
                                    }
                                    byte b = 0;
                                    alertDialog$Builder.j(qo6.M0(2131744368, r5), new pf(runnable, b));
                                    alertDialog$Builder.g(qo6.M0(2131752532, r5), r5);
                                    eVar.showDialog(dfVar, false, new qf(runnable2, b));
                                    tkVar.setText(an.S2(qo6.M0(2131752839, r5), -1, 0, new rf(dfVar, context, b), r5));
                                }

                                public static void n0(e eVar, String str, boolean z, boolean z2) {
                                    o0(eVar, str, z, true, z2, false, null, null, null);
                                }

                                public static mgf o(Activity activity, ts7 ts7Var, krd krdVar) {
                                    if (activity == null) {
                                        return null;
                                    }
                                    mgf mgfVar = new mgf(activity, krdVar);
                                    Object obj = mgfVar.b;
                                    ((d01) obj).x0 = false;
                                    c68 c68Var = new c68(activity, krdVar);
                                    c68Var.setTextOffset(an.M(10.0f));
                                    c68Var.setItemCount(5);
                                    c68 c68Var2 = new c68(activity, krdVar);
                                    c68Var2.setItemCount(5);
                                    c68Var2.setTextOffset(-an.M(10.0f));
                                    c68 c68Var3 = new c68(activity, krdVar);
                                    c68Var3.setItemCount(5);
                                    c68Var3.setTextOffset(-an.M(24.0f));
                                    uj ujVar = new uj(activity, c68Var, c68Var2, c68Var3, (byte) 6);
                                    ujVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(activity);
                                    ujVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(activity);
                                    textView.setText(qo6.M0(2131752055, null));
                                    kl4.w(textView, ord.d5, krdVar, 1, 20.0f);
                                    frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 10));
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    System.currentTimeMillis();
                                    ac acVar = new ac(activity, (byte) 7);
                                    linearLayout.addView(c68Var, tzg.l(0.25f, 0, e38.s4));
                                    c68Var.setMinValue(1);
                                    c68Var.setMaxValue(31);
                                    c68Var.setWrapSelectorWheel(false);
                                    c68Var.setFormatter(new vh((byte) 12));
                                    lh lhVar = new lh(c68Var, c68Var2, c68Var3, (byte) 2);
                                    c68Var.setOnValueChangedListener(lhVar);
                                    c68Var2.setMinValue(0);
                                    c68Var2.setMaxValue(11);
                                    c68Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(c68Var2, tzg.l(0.5f, 0, e38.s4));
                                    c68Var2.setFormatter(new vh((byte) 13));
                                    c68Var2.setOnValueChangedListener(lhVar);
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(1375315200000L);
                                    int i = calendar.get(1);
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(1);
                                    c68Var3.setMinValue(i);
                                    c68Var3.setMaxValue(i2);
                                    c68Var3.setWrapSelectorWheel(false);
                                    c68Var3.setFormatter(new vh((byte) 14));
                                    linearLayout.addView(c68Var3, tzg.l(0.25f, 0, e38.s4));
                                    c68Var3.setOnValueChangedListener(lhVar);
                                    c68Var.setValue(31);
                                    c68Var2.setValue(12);
                                    c68Var3.setValue(i2);
                                    b(c68Var, c68Var2, c68Var3);
                                    acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    qsd.X(acVar, ord.Bi, krdVar);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(an.o());
                                    acVar.setText(qo6.M0(2131748707, null));
                                    int M = an.M(8.0f);
                                    int i3 = ord.xi;
                                    int u0 = ord.u0(i3, krdVar);
                                    int i4 = ord.zi;
                                    int u02 = ord.u0(i4, krdVar);
                                    e4a h0 = ord.h0(M, M, M, M, u0, u02, u02);
                                    msd M2 = qsd.M(i3);
                                    msd M3 = qsd.M(i4);
                                    acVar.setBackground(h0);
                                    qsd.j(acVar, h0, M2, M3, krdVar);
                                    ujVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new rh(c68Var, c68Var2, c68Var3, calendar, ts7Var, mgfVar, (byte) 2));
                                    ((d01) obj).Q = ujVar;
                                    return mgfVar;
                                }

                                public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, f31 f31Var, TLRPC.WebPage webPage, krd krdVar) {
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof rx1 ? ((rx1) eVar).E8 : 0L, f31Var, webPage, krdVar);
                                }

                                public static void p(e eVar, TLRPC.User user, boolean z) {
                                    String M0;
                                    String a0;
                                    if (eVar.getParentActivity() == null || user == null || zfe.z(user) || mfe.h(eVar.getCurrentAccount()).e() == user.id) {
                                        return;
                                    }
                                    eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                    byte b = 0;
                                    if (z) {
                                        M0 = qo6.M0(2131743058, null);
                                        a0 = qo6.a0("VideoCallAlert", null, 2131743059, zfe.r(user));
                                    } else {
                                        M0 = qo6.M0(2131752574, null);
                                        a0 = qo6.a0("CallAlert", null, 2131752575, zfe.r(user));
                                    }
                                    pj pjVar = new pj(parentActivity);
                                    e38.i(pjVar);
                                    qsd.X(pjVar, ord.d5, null);
                                    pjVar.setTextSize(1, 16.0f);
                                    pjVar.setGravity((qo6.a0 ? 5 : 3) | 48);
                                    pjVar.setText(an.X2(a0));
                                    je0 je0Var = new je0((krd) null);
                                    je0Var.s(an.M(12.0f));
                                    je0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    je0Var.q(user);
                                    vg0 vg0Var = new vg0(parentActivity);
                                    vg0Var.setRoundRadius(an.M(20.0f));
                                    vg0Var.g(user, je0Var);
                                    frameLayout.addView(vg0Var, tzg.d(40, 40.0f, (qo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    TextView textView = new TextView(parentActivity);
                                    kl4.w(textView, ord.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((qo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(M0);
                                    boolean z2 = qo6.a0;
                                    frameLayout.addView(textView, tzg.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(pjVar, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                    alertDialog$Builder.n(frameLayout);
                                    alertDialog$Builder.j(qo6.M0(2131752577, null), new vi(eVar, user, z, b));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    eVar.showDialog(alertDialog$Builder.a);
                                }

                                public static void p0(Activity activity, int i, Runnable runnable, boolean z, krd krdVar) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    int i2 = kq7.w1(i).l3;
                                    if ((i2 & 1) != 0) {
                                        w50.t(null, 2131748325, arrayList, 0, arrayList2);
                                    }
                                    if ((i2 & 2) != 0) {
                                        w50.t(null, 2131748327, arrayList, 1, arrayList2);
                                    }
                                    if ((i2 & 4) != 0) {
                                        w50.t(null, 2131748323, arrayList, 3, arrayList2);
                                    }
                                    arrayList.add(qo6.M0(2131748326, null));
                                    byte b = 2;
                                    arrayList2.add(2);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
                                    alertDialog$Builder.a.V = qo6.M0(2131748324, null);
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                        yj9 yj9Var = new yj9(activity, krdVar);
                                        yj9Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                                        yj9Var.setTag(Integer.valueOf(i3));
                                        a(yj9Var, ord.a7, ord.y5, null);
                                        yj9Var.b((CharSequence) arrayList.get(i3), pxa.j0 == ((Integer) arrayList2.get(i3)).intValue());
                                        int i4 = ord.c6;
                                        e4a d0 = ord.d0(ord.v0(null, i4, false), 2, -1);
                                        msd M = qsd.M(i4);
                                        yj9Var.setBackground(d0);
                                        qsd.j(yj9Var, d0, null, M, null);
                                        linearLayout.addView(yj9Var);
                                        yj9Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, b));
                                    }
                                    if (!z) {
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    }
                                    df o = alertDialog$Builder.o();
                                    if (z) {
                                        o.setCanceledOnTouchOutside(false);
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                                
                                    if (yg2.p0(r35) == false) goto L60;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                                
                                    r8 = new al2(1, r38, r6);
                                    r11[0] = r8;
                                    r8.setBackgroundDrawable(ord.L0(false));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                                
                                    if (r35 == null) goto L63;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                                
                                    r11[0].e(qo6.M0(2131751447, null), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                                
                                    r2 = r11[0];
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                                
                                    if (qo6.a0 == false) goto L67;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                                
                                    r4 = an.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                                
                                    if (qo6.a0 == false) goto L72;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                                
                                    r5 = an.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                                
                                    r2.setPadding(r4, 0, r5, 0);
                                    r15.addView(r11[0], tzg.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    r11[0].c(false, false);
                                    r11[0].setOnClickListener(new yf(r1, 2));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                                
                                    r5 = an.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                                
                                    r4 = an.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                                
                                    r11[0].e(qo6.a0("DeleteMessagesOptionAlso", null, 2131751448, zfe.k(r34, true)), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                                
                                    if (yg2.p0(r35) == false) goto L60;
                                 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, rs7 rs7Var, krd krdVar) {
                                    boolean z2;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (user == null && chat == null) {
                                        return;
                                    }
                                    int currentAccount = eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, parentActivity);
                                    long e = mfe.h(currentAccount).e();
                                    al2[] al2VarArr = new al2[1];
                                    nj njVar = new nj(parentActivity);
                                    e38.i(njVar);
                                    qsd.X(njVar, ord.d5, null);
                                    njVar.setTextSize(1, 16.0f);
                                    njVar.setGravity((qo6.a0 ? 5 : 3) | 48);
                                    oj ojVar = new oj(parentActivity, al2VarArr);
                                    alertDialog$Builder.n(ojVar);
                                    TextView textView = new TextView(parentActivity);
                                    kl4.w(textView, ord.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((qo6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    ojVar.addView(textView, tzg.d(-1, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                    ojVar.addView(njVar, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                    if (i == -1) {
                                        textView.setText(qo6.a0("ClearHistory", null, 2131752012, new Object[0]));
                                        if (user != null) {
                                            njVar.setText(an.X2(qo6.a0("AreYouSureClearHistoryWithUser", null, 2131754060, zfe.r(user))));
                                        } else if (z) {
                                            if (yg2.V(chat)) {
                                                njVar.setText(an.X2(qo6.a0("AreYouSureClearHistoryWithChannel", null, 2131754063, chat.title)));
                                                z2 = false;
                                            } else {
                                                njVar.setText(an.X2(qo6.a0("AreYouSureClearHistoryWithChat", null, 2131754062, chat.title)));
                                            }
                                        } else if (chat.megagroup) {
                                            njVar.setText(qo6.M0(2131754065, null));
                                        } else {
                                            njVar.setText(qo6.M0(2131754067, null));
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                        textView.setText(qo6.G(i, "DeleteDays", new Object[0]));
                                        njVar.setText(qo6.M0(2131751458, null));
                                    }
                                    boolean[] zArr = new boolean[1];
                                    zArr[z2 ? 1 : 0] = z2;
                                    if (chat != null && z && yg2.t0(chat)) {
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
                                            if (!yg2.t0(chat)) {
                                                if (!yg2.V(chat)) {
                                                }
                                            }
                                        }
                                    }
                                    CharSequence M0 = qo6.M0(2131751521, null);
                                    if (chat != null && z && yg2.t0(chat) && !yg2.V(chat)) {
                                        M0 = qo6.M0(2131752014, null);
                                    }
                                    alertDialog$Builder.j(M0, new n(rs7Var, zArr, (byte) 10));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    df dfVar = alertDialog$Builder.a;
                                    eVar.showDialog(dfVar);
                                    TextView textView2 = (TextView) dfVar.d(-1);
                                    if (textView2 != null) {
                                        qsd.X(textView2, ord.k7, null);
                                    }
                                }

                                public static void q0(int i, krd krdVar, e eVar) {
                                    if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, eVar.getParentActivity());
                                    String M0 = qo6.M0(2131743365, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    if (i == 1) {
                                        dfVar.X = qo6.M0(2131751010, null);
                                    } else if (i == 2) {
                                        dfVar.X = qo6.M0(2131751022, null);
                                    } else if (i == 3) {
                                        dfVar.X = qo6.M0(2131751016, null);
                                    } else if (i == 4) {
                                        dfVar.X = qo6.M0(2131751009, null);
                                    } else if (i == 5) {
                                        dfVar.X = qo6.M0(2131751021, null);
                                    } else if (i == 6) {
                                        dfVar.X = qo6.M0(2131751015, null);
                                    } else if (i == 7) {
                                        dfVar.X = qo6.M0(2131751013, null);
                                    } else if (i == 8) {
                                        dfVar.X = qo6.M0(2131751014, null);
                                    } else if (i == 9) {
                                        dfVar.X = qo6.M0(2131751005, null);
                                    } else if (i == 10) {
                                        dfVar.X = qo6.M0(2131751017, null);
                                    } else if (i == 11) {
                                        dfVar.X = qo6.M0(2131751006, null);
                                    } else if (i == 12) {
                                        dfVar.X = qo6.M0(2131751018, null);
                                    } else if (i == 13) {
                                        dfVar.X = qo6.M0(2131751003, null);
                                    } else if (i == 14) {
                                        dfVar.X = qo6.M0(2131751004, null);
                                    } else if (i == 15) {
                                        dfVar.X = qo6.M0(2131751011, null);
                                    } else if (i == 16) {
                                        dfVar.X = qo6.M0(2131751012, null);
                                    } else if (i == 17) {
                                        dfVar.X = qo6.M0(2131751023, null);
                                    } else if (i == 18) {
                                        dfVar.X = qo6.M0(2131751024, null);
                                    } else if (i == 19) {
                                        dfVar.X = qo6.M0(2131751019, null);
                                    } else if (i == 20) {
                                        dfVar.X = qo6.M0(2131751020, null);
                                    } else if (i == 21) {
                                        dfVar.X = qo6.M0(2131751007, null);
                                    } else if (i == 22) {
                                        dfVar.X = qo6.M0(2131751008, null);
                                    }
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    eVar.showDialog(dfVar, true, null);
                                }

                                public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, rs7 rs7Var) {
                                    s(eVar, z, false, chat, user, z2, z3, z4, z5, rs7Var, eVar != null ? eVar.getResourceProvider() : null);
                                }

                                public static df r0(e eVar, String str, String str2, krd krdVar) {
                                    if (eVar == null) {
                                        eVar = LaunchActivity.T();
                                    }
                                    if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                        return null;
                                    }
                                    df dfVar = L(eVar.getParentActivity(), str, str2, null, null, krdVar).a;
                                    eVar.showDialog(dfVar);
                                    return dfVar;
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
                                public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final rs7 rs7Var, final krd krdVar) {
                                    long j;
                                    boolean z7;
                                    je0 je0Var;
                                    TLRPC.Chat chat2;
                                    al2[] al2VarArr;
                                    jj jjVar;
                                    ArrayList arrayList;
                                    df dfVar;
                                    je0 je0Var2;
                                    float f;
                                    float f2;
                                    boolean z8;
                                    je0 je0Var3;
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
                                    final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, parentActivity);
                                    long e = mfe.h(currentAccount).e();
                                    al2[] al2VarArr2 = new al2[1];
                                    jj jjVar2 = new jj(parentActivity);
                                    e38.i(jjVar2);
                                    qsd.X(jjVar2, ord.d5, null);
                                    jjVar2.setTextSize(1, 16.0f);
                                    jjVar2.setGravity((qo6.a0 ? 5 : 3) | 48);
                                    if (!z6 && yg2.T(chat) && yg2.t0(chat)) {
                                        j = e;
                                        z7 = true;
                                    } else {
                                        j = e;
                                        z7 = false;
                                    }
                                    kj kjVar = new kj(parentActivity, al2VarArr2);
                                    df dfVar2 = alertDialog$Builder.a;
                                    dfVar2.K = (byte) 6;
                                    alertDialog$Builder.n(kjVar);
                                    je0 je0Var4 = new je0((krd) null);
                                    je0Var4.s(an.M(18.0f));
                                    vg0 vg0Var = new vg0(parentActivity);
                                    vg0Var.setRoundRadius(an.M(15.0f));
                                    kjVar.addView(vg0Var, tzg.d(30, 30.0f, (qo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    ip ipVar = new ip(parentActivity, false, false, false);
                                    qsd.U(ipVar, ord.y8, null);
                                    ipVar.setTextSize(an.M(20.0f));
                                    ipVar.setTypeface(an.o());
                                    ipVar.setGravity((qo6.a0 ? 5 : 3) | 16);
                                    ipVar.setEllipsizeByGradient(true);
                                    final boolean z11 = z7;
                                    if (z) {
                                        if (z7) {
                                            ipVar.setText(qo6.M0(2131752011, null));
                                        } else {
                                            ipVar.setText(qo6.M0(2131752012, null));
                                        }
                                    } else if (chat == null) {
                                        ipVar.setText(qo6.M0(2131751476, null));
                                    } else if (yg2.Y(chat)) {
                                        ipVar.setText(qo6.M0(2131751857, null));
                                    } else if (!yg2.T(chat)) {
                                        ipVar.setText(qo6.M0(2131748630, null));
                                    } else if (chat.monoforum) {
                                        ipVar.setText(qo6.M0(2131748634, null));
                                    } else if (chat.megagroup) {
                                        ipVar.setText(qo6.M0(2131748630, null));
                                    } else {
                                        ipVar.setText(qo6.M0(2131748643, null));
                                    }
                                    boolean z12 = qo6.a0;
                                    kjVar.addView(ipVar, tzg.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                    kjVar.addView(jjVar2, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                    if (yg2.p0(chat)) {
                                        je0Var = je0Var4;
                                        chat2 = eVar.getMessagesController().y1(chat.id);
                                    } else {
                                        je0Var = je0Var4;
                                        chat2 = null;
                                    }
                                    boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && kq7.w1(currentAccount).a3) && (user != null ? kq7.w1(currentAccount).Z2 : kq7.w1(currentAccount).Y2) == Integer.MAX_VALUE;
                                    final boolean[] zArr = new boolean[1];
                                    if (user != null) {
                                        al2VarArr = al2VarArr2;
                                        jjVar = jjVar2;
                                        arrayList = (ArrayList) kq7.w1(currentAccount).X.f(user.id);
                                    } else {
                                        al2VarArr = al2VarArr2;
                                        jjVar = jjVar2;
                                        arrayList = null;
                                    }
                                    boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((vh7) arrayList.get(0)).k == null || (!(((vh7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((vh7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                    if (user != null) {
                                        f = 10.0f;
                                        if (user.bot) {
                                            je0Var2 = je0Var;
                                            f2 = 8.0f;
                                            if (user.id != 489000) {
                                                al2 al2Var = new al2(1, krdVar, parentActivity);
                                                al2VarArr[0] = al2Var;
                                                al2Var.setBackground(ord.L0(false));
                                                al2VarArr[0].e(qo6.M0(2131753648, null), "", false, false, false);
                                                dfVar = dfVar2;
                                                al2VarArr[0].setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), an.M(10.0f), qo6.a0 ? an.M(8.0f) : an.M(16.0f), an.M(10.0f));
                                                al2 al2Var2 = al2VarArr[0];
                                                zArr[0] = true;
                                                al2Var2.c(true, false);
                                                al2VarArr[0].setMultiline(true);
                                                kjVar.addView(al2VarArr[0], tzg.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                                al2VarArr[0].setOnClickListener(new yf(zArr, (byte) 1));
                                                je0Var3 = je0Var2;
                                                z9 = false;
                                                if (user == null) {
                                                    je0 je0Var5 = je0Var3;
                                                    if (zfe.B(user)) {
                                                        je0Var5.p = 0.6f;
                                                        je0Var5.f(12);
                                                        vg0Var.m(null, null, je0Var5, user);
                                                    } else if (user.id == j) {
                                                        je0Var5.p = 0.6f;
                                                        je0Var5.f(1);
                                                        vg0Var.m(null, null, je0Var5, user);
                                                    } else {
                                                        je0Var5.p = 1.0f;
                                                        eVar.getCurrentAccount();
                                                        je0Var5.q(user);
                                                        vg0Var.g(user, je0Var5);
                                                    }
                                                } else {
                                                    je0 je0Var6 = je0Var3;
                                                    eVar.getCurrentAccount();
                                                    je0Var6.p(chat2 != null ? chat2 : chat);
                                                    vg0Var.g(chat2 != null ? chat2 : chat, je0Var6);
                                                }
                                                if (z2) {
                                                    jj jjVar3 = jjVar;
                                                    if (!z) {
                                                        str = null;
                                                        if (user != null) {
                                                            if (z3) {
                                                                jjVar3.setText(an.X2(qo6.a0(null, null, 2131754040, zfe.r(user))));
                                                            } else if (user.id == j) {
                                                                jjVar3.setText(an.X2(qo6.M0(2131754043, null)));
                                                                str = null;
                                                            } else if (!user.bot || user.support) {
                                                                str = null;
                                                                jjVar3.setText(an.X2(qo6.a0(null, null, 2131754039, zfe.r(user))));
                                                            } else {
                                                                str = null;
                                                                jjVar3.setText(an.X2(qo6.a0(null, null, 2131754041, zfe.r(user))));
                                                            }
                                                        } else if (yg2.T(chat)) {
                                                            String a0 = chat2 != null ? qo6.a0(null, null, 2131747980, chat2.title) : chat.title;
                                                            if (chat.megagroup) {
                                                                jjVar3.setText(an.X2(qo6.a0(null, null, 2131748282, a0)));
                                                            } else {
                                                                jjVar3.setText(an.X2(qo6.a0(null, null, 2131752320, a0)));
                                                            }
                                                        } else {
                                                            jjVar3.setText(an.X2(qo6.a0(null, null, 2131754057, chat.title)));
                                                        }
                                                    } else if (user == null) {
                                                        String a02 = chat2 != null ? qo6.a0(null, null, 2131747980, chat2.title) : chat.title;
                                                        if (!yg2.T(chat) || (chat.megagroup && !yg2.t0(chat))) {
                                                            str = null;
                                                            jjVar3.setText(an.X2(qo6.a0(null, null, 2131754062, a02)));
                                                        } else if (chat.megagroup) {
                                                            str = null;
                                                            jjVar3.setText(qo6.M0(2131754065, null));
                                                        } else {
                                                            str = null;
                                                            jjVar3.setText(qo6.M0(2131754067, null));
                                                        }
                                                    } else if (z3) {
                                                        str = null;
                                                        jjVar3.setText(an.X2(qo6.a0(null, null, 2131754061, zfe.r(user))));
                                                    } else {
                                                        str = null;
                                                        if (user.id == j) {
                                                            jjVar3.setText(an.X2(qo6.M0(2131754064, null)));
                                                        } else {
                                                            jjVar3.setText(an.X2(qo6.a0(null, null, 2131754060, zfe.r(user))));
                                                        }
                                                    }
                                                } else if (zfe.D(user)) {
                                                    str = null;
                                                    jjVar.setText(an.X2(qo6.M0(2131751504, null)));
                                                } else {
                                                    jj jjVar4 = jjVar;
                                                    str = null;
                                                    if (chat == null || !yg2.V(chat)) {
                                                        jjVar4.setText(an.X2(qo6.M0(2131751508, null)));
                                                        str = null;
                                                    } else {
                                                        jjVar4.setText(an.X2(qo6.M0(2131751507, null)));
                                                    }
                                                }
                                                if (!z2) {
                                                    M0 = qo6.M0(2131751513, str);
                                                } else if (z) {
                                                    M0 = z11 ? qo6.M0(2131752011, str) : qo6.M0(2131752013, str);
                                                } else if (z9 && zArr[0]) {
                                                    M0 = qo6.M0(yg2.V(chat) ? 2131752355 : 2131751453, str);
                                                } else {
                                                    M0 = yg2.T(chat) ? chat.monoforum ? qo6.M0(2131748634, str) : chat.megagroup ? qo6.M0(2131748629, str) : qo6.M0(2131748641, str) : qo6.M0(2131751476, str);
                                                }
                                                df dfVar3 = dfVar;
                                                alertDialog$Builder.j(M0, new ve() { // from class: gi
                                                    @Override // ve
                                                    public final void o(df dfVar4, int i) {
                                                        boolean z15 = z11;
                                                        boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final rs7 rs7Var2 = rs7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = zfe.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final krd krdVar2 = krdVar;
                                                            if (D) {
                                                                dl.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, rs7Var2, krdVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                at7 b0 = at7.b0(eVar2.getCurrentAccount());
                                                                b0.a.b(new as7(b0, user2.id, new ts7() { // from class: ag
                                                                    @Override // ts7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        rs7 rs7Var3 = rs7Var2;
                                                                        if (i2 < 50) {
                                                                            rs7Var3.p(zArr3[0]);
                                                                        } else {
                                                                            dl.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, rs7Var3, krdVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (yg2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                f31 h = alertDialog$Builder.a.h(-1, true, true);
                                                                h.d();
                                                                t6d t6dVar = new t6d();
                                                                t6dVar.peer = kq7.p1(chat3);
                                                                int i2 = currentAccount;
                                                                ConnectionsManager.getInstance(i2).sendRequestTyped(t6dVar, new oc((byte) 0), new bg(h, rs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, krdVar2));
                                                                return;
                                                            }
                                                            rs7Var2 = rs7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        rs7Var2.p(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                                eVar.showDialog(dfVar3);
                                                textView = (TextView) dfVar3.d(-1);
                                                if (textView == null) {
                                                    qsd.X(textView, ord.k7, null);
                                                    return;
                                                }
                                                return;
                                            }
                                            dfVar = dfVar2;
                                            if (!z2 || (((!z3 || z) && !z13) || zfe.z(user) || z14)) {
                                                z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                                if (!z8) {
                                                    je0Var3 = je0Var2;
                                                    z9 = z8;
                                                    if (user == null) {
                                                    }
                                                    if (z2) {
                                                    }
                                                    if (!z2) {
                                                    }
                                                    df dfVar32 = dfVar;
                                                    alertDialog$Builder.j(M0, new ve() { // from class: gi
                                                        @Override // ve
                                                        public final void o(df dfVar4, int i) {
                                                            boolean z15 = z11;
                                                            boolean z16 = z2;
                                                            final boolean[] zArr2 = zArr;
                                                            final rs7 rs7Var2 = rs7Var;
                                                            boolean z17 = true;
                                                            if (!z15 && !z16 && !z3) {
                                                                final TLRPC.User user2 = user;
                                                                boolean D = zfe.D(user2);
                                                                final e eVar2 = eVar;
                                                                final boolean z18 = z;
                                                                final TLRPC.Chat chat3 = chat;
                                                                final boolean z19 = z4;
                                                                final boolean z20 = z6;
                                                                final krd krdVar2 = krdVar;
                                                                if (D) {
                                                                    dl.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, rs7Var2, krdVar2);
                                                                    return;
                                                                }
                                                                if (user2 != null && zArr2[0]) {
                                                                    at7 b0 = at7.b0(eVar2.getCurrentAccount());
                                                                    b0.a.b(new as7(b0, user2.id, new ts7() { // from class: ag
                                                                        @Override // ts7
                                                                        public final void a(int i2) {
                                                                            boolean[] zArr3 = zArr2;
                                                                            rs7 rs7Var3 = rs7Var2;
                                                                            if (i2 < 50) {
                                                                                rs7Var3.p(zArr3[0]);
                                                                            } else {
                                                                                dl.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, rs7Var3, krdVar2);
                                                                            }
                                                                        }
                                                                    }, (byte) 0));
                                                                    return;
                                                                }
                                                                if (yg2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                    f31 h = alertDialog$Builder.a.h(-1, true, true);
                                                                    h.d();
                                                                    t6d t6dVar = new t6d();
                                                                    t6dVar.peer = kq7.p1(chat3);
                                                                    int i2 = currentAccount;
                                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(t6dVar, new oc((byte) 0), new bg(h, rs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, krdVar2));
                                                                    return;
                                                                }
                                                                rs7Var2 = rs7Var2;
                                                            }
                                                            if (!z16 && !zArr2[0]) {
                                                                z17 = false;
                                                            }
                                                            rs7Var2.p(z17);
                                                        }
                                                    });
                                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                                    eVar.showDialog(dfVar32);
                                                    textView = (TextView) dfVar32.d(-1);
                                                    if (textView == null) {
                                                    }
                                                }
                                            } else {
                                                z8 = false;
                                            }
                                            al2 al2Var3 = new al2(1, krdVar, parentActivity);
                                            al2VarArr[0] = al2Var3;
                                            al2Var3.setBackground(ord.L0(false));
                                            if (!z8) {
                                                if (!yg2.T(chat) || chat.megagroup) {
                                                    al2VarArr[0].e(qo6.M0(2131751459, null), "", false, false, false);
                                                } else {
                                                    al2VarArr[0].e(qo6.M0(2131751480, null), "", false, false, false);
                                                }
                                                z10 = true;
                                            } else if (z) {
                                                z10 = true;
                                                al2VarArr[0].e(qo6.a0(null, null, 2131752003, zfe.k(user, true)), "", false, false, false);
                                            } else {
                                                z10 = true;
                                                al2VarArr[0].e(qo6.a0(null, null, 2131751448, zfe.k(user, true)), "", false, false, false);
                                            }
                                            al2VarArr[0].setMultiline(z10);
                                            je0Var3 = je0Var2;
                                            al2VarArr[0].setPadding(!qo6.a0 ? an.M(16.0f) : an.M(f2), an.M(f), !qo6.a0 ? an.M(f2) : an.M(16.0f), an.M(f));
                                            kjVar.addView(al2VarArr[0], tzg.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            fi fiVar = new fi(z8, chat, alertDialog$Builder, zArr);
                                            al2VarArr[0].setOnClickListener(new s(zArr, fiVar, (byte) 15));
                                            if (z5) {
                                                al2 al2Var4 = al2VarArr[0];
                                                zArr[0] = true;
                                                al2Var4.c(true, false);
                                                fiVar.run();
                                            }
                                            z9 = z8;
                                            if (user == null) {
                                            }
                                            if (z2) {
                                            }
                                            if (!z2) {
                                            }
                                            df dfVar322 = dfVar;
                                            alertDialog$Builder.j(M0, new ve() { // from class: gi
                                                @Override // ve
                                                public final void o(df dfVar4, int i) {
                                                    boolean z15 = z11;
                                                    boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final rs7 rs7Var2 = rs7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = zfe.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final krd krdVar2 = krdVar;
                                                        if (D) {
                                                            dl.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, rs7Var2, krdVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            at7 b0 = at7.b0(eVar2.getCurrentAccount());
                                                            b0.a.b(new as7(b0, user2.id, new ts7() { // from class: ag
                                                                @Override // ts7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    rs7 rs7Var3 = rs7Var2;
                                                                    if (i2 < 50) {
                                                                        rs7Var3.p(zArr3[0]);
                                                                    } else {
                                                                        dl.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, rs7Var3, krdVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (yg2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            f31 h = alertDialog$Builder.a.h(-1, true, true);
                                                            h.d();
                                                            t6d t6dVar = new t6d();
                                                            t6dVar.peer = kq7.p1(chat3);
                                                            int i2 = currentAccount;
                                                            ConnectionsManager.getInstance(i2).sendRequestTyped(t6dVar, new oc((byte) 0), new bg(h, rs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, krdVar2));
                                                            return;
                                                        }
                                                        rs7Var2 = rs7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    rs7Var2.p(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                            eVar.showDialog(dfVar322);
                                            textView = (TextView) dfVar322.d(-1);
                                            if (textView == null) {
                                            }
                                        } else {
                                            dfVar = dfVar2;
                                            je0Var2 = je0Var;
                                        }
                                    } else {
                                        dfVar = dfVar2;
                                        je0Var2 = je0Var;
                                        f = 10.0f;
                                    }
                                    f2 = 8.0f;
                                    if (z2) {
                                    }
                                    if (z4) {
                                    }
                                    if (!z8) {
                                    }
                                    al2 al2Var32 = new al2(1, krdVar, parentActivity);
                                    al2VarArr[0] = al2Var32;
                                    al2Var32.setBackground(ord.L0(false));
                                    if (!z8) {
                                    }
                                    al2VarArr[0].setMultiline(z10);
                                    je0Var3 = je0Var2;
                                    al2VarArr[0].setPadding(!qo6.a0 ? an.M(16.0f) : an.M(f2), an.M(f), !qo6.a0 ? an.M(f2) : an.M(16.0f), an.M(f));
                                    kjVar.addView(al2VarArr[0], tzg.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    fi fiVar2 = new fi(z8, chat, alertDialog$Builder, zArr);
                                    al2VarArr[0].setOnClickListener(new s(zArr, fiVar2, (byte) 15));
                                    if (z5) {
                                    }
                                    z9 = z8;
                                    if (user == null) {
                                    }
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                    df dfVar3222 = dfVar;
                                    alertDialog$Builder.j(M0, new ve() { // from class: gi
                                        @Override // ve
                                        public final void o(df dfVar4, int i) {
                                            boolean z15 = z11;
                                            boolean z16 = z2;
                                            final boolean[] zArr2 = zArr;
                                            final rs7 rs7Var2 = rs7Var;
                                            boolean z17 = true;
                                            if (!z15 && !z16 && !z3) {
                                                final TLRPC.User user2 = user;
                                                boolean D = zfe.D(user2);
                                                final e eVar2 = eVar;
                                                final boolean z18 = z;
                                                final TLRPC.Chat chat3 = chat;
                                                final boolean z19 = z4;
                                                final boolean z20 = z6;
                                                final krd krdVar2 = krdVar;
                                                if (D) {
                                                    dl.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, rs7Var2, krdVar2);
                                                    return;
                                                }
                                                if (user2 != null && zArr2[0]) {
                                                    at7 b0 = at7.b0(eVar2.getCurrentAccount());
                                                    b0.a.b(new as7(b0, user2.id, new ts7() { // from class: ag
                                                        @Override // ts7
                                                        public final void a(int i2) {
                                                            boolean[] zArr3 = zArr2;
                                                            rs7 rs7Var3 = rs7Var2;
                                                            if (i2 < 50) {
                                                                rs7Var3.p(zArr3[0]);
                                                            } else {
                                                                dl.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, rs7Var3, krdVar2);
                                                            }
                                                        }
                                                    }, (byte) 0));
                                                    return;
                                                }
                                                if (yg2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                    f31 h = alertDialog$Builder.a.h(-1, true, true);
                                                    h.d();
                                                    t6d t6dVar = new t6d();
                                                    t6dVar.peer = kq7.p1(chat3);
                                                    int i2 = currentAccount;
                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(t6dVar, new oc((byte) 0), new bg(h, rs7Var2, z16, zArr2, eVar2, chat3, parentActivity, i2, krdVar2));
                                                    return;
                                                }
                                                rs7Var2 = rs7Var2;
                                            }
                                            if (!z16 && !zArr2[0]) {
                                                z17 = false;
                                            }
                                            rs7Var2.p(z17);
                                        }
                                    });
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    eVar.showDialog(dfVar3222);
                                    textView = (TextView) dfVar3222.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static df s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                    TextView textView;
                                    df M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                    eVar.showDialog(M);
                                    if (z && (textView = (TextView) M.d(-1)) != null) {
                                        qsd.X(textView, ord.k7, null);
                                    }
                                    return M;
                                }

                                public static df t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, krd krdVar) {
                                    int i2;
                                    SharedPreferences sharedPreferences = kq7.w1(mfe.w0).c4;
                                    final String p = c58.p(j, j2, false);
                                    if (j != 0) {
                                        StringBuilder sb = new StringBuilder("color_");
                                        sb.append(p);
                                        i2 = sharedPreferences.contains(sb.toString()) ? qz6.g("color_", p, sharedPreferences, -16776961) : dm3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                    } else {
                                        i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                    }
                                    LinearLayout m = kl4.m(activity, 1);
                                    String[] strArr = {qo6.M0(2131751935, null), qo6.M0(2131751940, null), qo6.M0(2131751929, null), qo6.M0(2131751941, null), qo6.M0(2131751942, null), qo6.M0(2131751943, null), qo6.M0(2131751931, null), qo6.M0(2131751936, null), qo6.M0(2131751930, null)};
                                    final int[] iArr = {i2};
                                    for (int i3 = 0; i3 < 9; i3++) {
                                        yj9 yj9Var = new yj9(activity, krdVar);
                                        yj9Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                                        yj9Var.setTag(Integer.valueOf(i3));
                                        int i4 = nod.e[i3];
                                        yj9Var.a(i4, i4);
                                        yj9Var.b(strArr[i3], i2 == nod.f[i3]);
                                        m.addView(yj9Var);
                                        yj9Var.setOnClickListener(new hh(m, iArr));
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
                                    String M0 = qo6.M0(2131748628, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    alertDialog$Builder.n(m);
                                    alertDialog$Builder.j(qo6.M0(2131745106, null), new ve() { // from class: ih
                                        @Override // ve
                                        public final void o(df dfVar2, int i5) {
                                            SharedPreferences.Editor edit = kq7.w1(mfe.w0).c4.edit();
                                            long j3 = j;
                                            int[] iArr2 = iArr;
                                            if (j3 != 0) {
                                                edit.putInt(w50.i("color_", p), iArr2[0]);
                                                c58.n(mfe.w0).f(j3, j2);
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
                                                c58.n(mfe.w0).g(i6);
                                            }
                                            edit.commit();
                                            runnable.run();
                                        }
                                    });
                                    alertDialog$Builder.h(qo6.M0(2131748627, null), new fh(j, i, (Object) runnable, (byte) 1));
                                    if (j != 0) {
                                        alertDialog$Builder.g(qo6.M0(2131751523, null), new n(p, runnable, (byte) 5));
                                    }
                                    return dfVar;
                                }

                                public static void t0(String str, e eVar) {
                                    if (str == null) {
                                        return;
                                    }
                                    Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                                }

                                public static void u(e eVar, String str, String str2, String str3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = qo6.M0(2131751711, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = qo6.a0("ContactNotRegistered", null, 2131751712, b03.m(0, str, str2));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(qo6.M0(2131748816, null), new ug((byte) 0, str3, eVar));
                                    eVar.showDialog(dfVar);
                                }

                                public static df u0(Context context, String str, boolean z) {
                                    if (context == null || str == null) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    String M0 = qo6.M0(R.string.AppName, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = str;
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    if (z) {
                                        alertDialog$Builder.g(qo6.M0(2131743270, null), new ki(context, (byte) 1));
                                    }
                                    return alertDialog$Builder.o();
                                }

                                public static AlertDialog$Builder v(Activity activity, final ts7 ts7Var) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    int i = ord.F5;
                                    final byte b = 0;
                                    alertDialog$Builder.l(R.raw.permission_request_contacts, 72, ord.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.a.X = an.X2(qo6.M0(2131751697, null));
                                    alertDialog$Builder.j(qo6.M0(2131751696, null), new ve() { // from class: pi
                                        @Override // ve
                                        public final void o(df dfVar, int i2) {
                                            byte b2 = b;
                                            ts7 ts7Var2 = ts7Var;
                                            switch (b2) {
                                                case 0:
                                                    ts7Var2.a(1);
                                                    break;
                                                default:
                                                    ts7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    final byte b2 = 1;
                                    alertDialog$Builder.g(qo6.M0(2131751695, null), new ve() { // from class: pi
                                        @Override // ve
                                        public final void o(df dfVar, int i2) {
                                            byte b22 = b2;
                                            ts7 ts7Var2 = ts7Var;
                                            switch (b22) {
                                                case 0:
                                                    ts7Var2.a(1);
                                                    break;
                                                default:
                                                    ts7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    return alertDialog$Builder;
                                }

                                public static void v0(c68 c68Var, c68 c68Var2, c68 c68Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.set(2, c68Var2.getValue());
                                    calendar.set(1, c68Var3.getValue());
                                    c68Var.setMinValue(1);
                                    c68Var.setMaxValue(calendar.getActualMaximum(5));
                                }

                                public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, wg wgVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    final c68 c68Var = new c68(context, null);
                                    final c68 c68Var2 = new c68(context, null);
                                    final c68 c68Var3 = new c68(context, null);
                                    linearLayout.addView(c68Var2, tzg.l(0.3f, 0, -2));
                                    final byte b = 0;
                                    c68Var2.setOnScrollListener(new z58() { // from class: kh
                                        @Override // z58
                                        public final void b(int i7) {
                                            byte b2 = b;
                                            c68 c68Var4 = c68Var3;
                                            c68 c68Var5 = c68Var;
                                            c68 c68Var6 = c68Var2;
                                            boolean z2 = z;
                                            switch (b2) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        dl.d(c68Var6, c68Var5, c68Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        dl.d(c68Var6, c68Var5, c68Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        dl.d(c68Var6, c68Var5, c68Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    c68Var.setMinValue(0);
                                    c68Var.setMaxValue(11);
                                    linearLayout.addView(c68Var, tzg.l(0.3f, 0, -2));
                                    c68Var.setFormatter(new le3((byte) 23));
                                    c68Var.setOnValueChangedListener(new lh(c68Var2, c68Var, c68Var3, (byte) 0));
                                    final byte b2 = 1;
                                    c68Var.setOnScrollListener(new z58() { // from class: kh
                                        @Override // z58
                                        public final void b(int i7) {
                                            byte b22 = b2;
                                            c68 c68Var4 = c68Var3;
                                            c68 c68Var5 = c68Var;
                                            c68 c68Var6 = c68Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        dl.d(c68Var6, c68Var5, c68Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        dl.d(c68Var6, c68Var5, c68Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        dl.d(c68Var6, c68Var5, c68Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i7 = calendar.get(1);
                                    c68Var3.setMinValue(i + i7);
                                    c68Var3.setMaxValue(i2 + i7);
                                    c68Var3.setValue(i7 + i3);
                                    linearLayout.addView(c68Var3, tzg.l(0.4f, 0, -2));
                                    c68Var3.setOnValueChangedListener(new lh(c68Var2, c68Var, c68Var3, (byte) 1));
                                    final byte b3 = 2;
                                    c68Var3.setOnScrollListener(new z58() { // from class: kh
                                        @Override // z58
                                        public final void b(int i72) {
                                            byte b22 = b3;
                                            c68 c68Var4 = c68Var3;
                                            c68 c68Var5 = c68Var;
                                            c68 c68Var6 = c68Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i72 == 0) {
                                                        dl.d(c68Var6, c68Var5, c68Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i72 == 0) {
                                                        dl.d(c68Var6, c68Var5, c68Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i72 == 0) {
                                                        dl.d(c68Var6, c68Var5, c68Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    v0(c68Var2, c68Var, c68Var3);
                                    if (z) {
                                        d(c68Var2, c68Var, c68Var3);
                                    }
                                    if (i4 != -1) {
                                        c68Var2.setValue(i4);
                                        c68Var.setValue(i5);
                                        c68Var3.setValue(i6);
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    alertDialog$Builder.a.V = str;
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(qo6.M0(2131745106, null), new mh(z, c68Var2, c68Var, c68Var3, wgVar));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    return alertDialog$Builder;
                                }

                                public static void x(Context context, String str, String str2, long j, bl blVar) {
                                    Object obj;
                                    int i;
                                    if (context == null) {
                                        return;
                                    }
                                    int v0 = ord.v0(null, ord.d5, false);
                                    int v02 = ord.v0(null, ord.b5, false);
                                    ord.v0(null, ord.sj, false);
                                    ord.v0(null, ord.wj, false);
                                    ord.v0(null, ord.y8, false);
                                    ord.v0(null, ord.A8, false);
                                    ord.v0(null, ord.c6, false);
                                    int v03 = ord.v0(null, ord.Bi, false);
                                    int v04 = ord.v0(null, ord.xi, false);
                                    int v05 = ord.v0(null, ord.zi, false);
                                    mgf mgfVar = new mgf(context, (krd) null);
                                    Object obj2 = mgfVar.b;
                                    ((d01) obj2).x0 = false;
                                    c68 c68Var = new c68(context, null);
                                    c68Var.setTextColor(v0);
                                    c68Var.setTextOffset(an.M(10.0f));
                                    c68Var.setItemCount(5);
                                    zj zjVar = new zj(context, null);
                                    zjVar.setItemCount(5);
                                    zjVar.setTextColor(v0);
                                    zjVar.setTextOffset(-an.M(10.0f));
                                    bk bkVar = new bk(context, null);
                                    bkVar.setItemCount(5);
                                    bkVar.setTextColor(v0);
                                    bkVar.setTextOffset(-an.M(34.0f));
                                    uj ujVar = new uj(context, c68Var, zjVar, bkVar, (byte) 2);
                                    ujVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    ujVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextColor(v0);
                                    textView.setTextSize(1, 20.0f);
                                    textView.setTypeface(an.o());
                                    frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 4));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    ac acVar = new ac(context, (byte) 2);
                                    linearLayout.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
                                    c68Var.setMinValue(0);
                                    c68Var.setMaxValue(365);
                                    c68Var.setWrapSelectorWheel(false);
                                    c68Var.setFormatter(new le3((byte) 26));
                                    dg dgVar = new dg((Object) c68Var, (Object) zjVar, (Object) bkVar, (byte) 1);
                                    c68Var.setOnValueChangedListener(dgVar);
                                    zjVar.setMinValue(0);
                                    zjVar.setMaxValue(23);
                                    linearLayout.addView(zjVar, tzg.l(0.2f, 0, e38.s4));
                                    zjVar.setFormatter(new le3((byte) 27));
                                    zjVar.setOnValueChangedListener(dgVar);
                                    bkVar.setMinValue(0);
                                    bkVar.setMaxValue(59);
                                    bkVar.setValue(0);
                                    bkVar.setFormatter(new le3((byte) 28));
                                    linearLayout.addView(bkVar, tzg.l(0.3f, 0, e38.s4));
                                    bkVar.setOnValueChangedListener(dgVar);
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
                                            bkVar.setValue(calendar.get(12));
                                            zjVar.setValue(calendar.get(11));
                                            c68Var.setValue(timeInMillis);
                                        }
                                    }
                                    g(null, null, 0L, 0L, 0, c68Var, zjVar, bkVar);
                                    acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    acVar.setTextColor(v03);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(an.o());
                                    int M = an.M(8.0f);
                                    acVar.setBackgroundDrawable(ord.h0(M, M, M, M, i, v05, v05));
                                    acVar.setText(str2);
                                    ujVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new rh(c68Var, zjVar, bkVar, calendar, blVar, mgfVar, (byte) 0));
                                    d01 d01Var = (d01) obj;
                                    d01Var.Q = ujVar;
                                    d01Var.show();
                                    d01Var.p0(v02);
                                    d01Var.E(v02);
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
                                /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.String, krd, ve] */
                                /* JADX WARN: Type inference failed for: r8v34 */
                                /* JADX WARN: Type inference failed for: r8v57 */
                                /* JADX WARN: Type inference failed for: r8v58 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final vh7 vh7Var, final SparseArray[] sparseArrayArr, final qh7 qh7Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final ro1 ro1Var, final krd krdVar) {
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
                                    df dfVar;
                                    int i6;
                                    boolean z9;
                                    boolean z10;
                                    boolean z11;
                                    al2 al2Var;
                                    String str;
                                    int i7;
                                    int i8;
                                    TLRPC.MessageAction messageAction;
                                    final boolean z12;
                                    df dfVar2;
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
                                    vh7 vh7Var2 = vh7Var;
                                    boolean z15 = i2 == 1;
                                    boolean z16 = i2 == 3;
                                    if (eVar == null) {
                                        return;
                                    }
                                    if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, krdVar, parentActivity);
                                    float f = ro1Var != null ? 0.5f : 0.6f;
                                    df dfVar3 = alertDialog$Builder2.a;
                                    dfVar3.R0 = f;
                                    int size = qh7Var != null ? qh7Var.d.size() : vh7Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                    if (encryptedChat != null) {
                                        z = z16;
                                        j2 = dm3.E(encryptedChat.id);
                                    } else {
                                        z = z16;
                                        j2 = user != null ? user.id : -chat.id;
                                    }
                                    if (z15) {
                                        if (vh7Var2 == null || (message = vh7Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                            if (qh7Var != null) {
                                                ArrayList arrayList = qh7Var.d;
                                                if (!arrayList.isEmpty() && arrayList.get(0) != null && ((vh7) arrayList.get(0)).k != null && ((vh7) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                    int i15 = ((vh7) arrayList.get(0)).k.date;
                                                    i13 = ((vh7) arrayList.get(0)).k.schedule_repeat_period;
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
                                            String a0 = qo6.a0(null, null, 2131748156, Integer.valueOf(i13));
                                            if (i13 == 31536000) {
                                                a0 = qo6.M0(2131748152, null);
                                            } else if (i13 >= 2592000) {
                                                a0 = qo6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                            } else if (i13 >= 604800) {
                                                a0 = qo6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                            } else if (i13 >= 86400) {
                                                a0 = qo6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                            }
                                            String str4 = a0;
                                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, krdVar, parentActivity);
                                            String M0 = qo6.M0(2131748150, null);
                                            df dfVar4 = alertDialog$Builder3.a;
                                            dfVar4.V = M0;
                                            dfVar4.X = qo6.M0(2131748151, null);
                                            final int i16 = i12;
                                            alertDialog$Builder3.g(str4, new ve() { // from class: ti
                                                @Override // ve
                                                public final void o(df dfVar5, int i17) {
                                                    qh7 qh7Var2 = qh7.this;
                                                    int i18 = currentAccount;
                                                    e eVar2 = eVar;
                                                    int i19 = i16;
                                                    int i20 = i13;
                                                    if (qh7Var2 != null) {
                                                        ArrayList arrayList2 = qh7Var2.d;
                                                        if (!arrayList2.isEmpty()) {
                                                            wpa.B(i18).t((vh7) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                            return;
                                                        }
                                                    }
                                                    wpa.B(i18).t(vh7Var, eVar2, i19 + i20, i20);
                                                }
                                            });
                                            final long j3 = j2;
                                            final boolean z17 = z;
                                            alertDialog$Builder3.h(qo6.M0(2131748163, null), new ve() { // from class: xi
                                                @Override // ve
                                                public final void o(df dfVar5, int i17) {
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
                                                    long e = z18 ? mfe.h(i20).e() : j3;
                                                    vh7 vh7Var3 = vh7Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j6 = j;
                                                    int i21 = i;
                                                    int i22 = i2;
                                                    ArrayList arrayList5 = null;
                                                    if (vh7Var3 != null) {
                                                        ArrayList arrayList6 = new ArrayList();
                                                        qh7 qh7Var2 = qh7Var;
                                                        if (qh7Var2 != null) {
                                                            ArrayList arrayList7 = qh7Var2.d;
                                                            int i23 = 0;
                                                            while (i23 < arrayList7.size()) {
                                                                vh7 vh7Var4 = (vh7) arrayList7.get(i23);
                                                                arrayList6.add(Integer.valueOf(vh7Var4.i1()));
                                                                if (encryptedChat2 != null) {
                                                                    arrayList4 = arrayList6;
                                                                    if (vh7Var4.k.random_id == 0 || vh7Var4.D == 10) {
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                    } else {
                                                                        if (arrayList5 == null) {
                                                                            arrayList5 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList8 = arrayList5;
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                        arrayList8.add(Long.valueOf(vh7Var4.k.random_id));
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
                                                            arrayList6.add(Integer.valueOf(vh7Var3.i1()));
                                                            if (encryptedChat2 != null && vh7Var3.k.random_id != 0 && vh7Var3.D != 10) {
                                                                ArrayList arrayList9 = new ArrayList();
                                                                arrayList9.add(Long.valueOf(vh7Var3.k.random_id));
                                                                arrayList3 = arrayList9;
                                                                kq7.w1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = vh7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                            }
                                                        }
                                                        arrayList3 = arrayList5;
                                                        kq7.w1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = vh7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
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
                                                                    vh7 vh7Var5 = (vh7) sparseArrayArr2[i24].valueAt(i26);
                                                                    long j8 = vh7Var5.k.random_id;
                                                                    if (j8 != 0 && vh7Var5.D != 10) {
                                                                        arrayList11.add(Long.valueOf(j8));
                                                                    }
                                                                }
                                                                arrayList2 = arrayList11;
                                                            } else {
                                                                arrayList2 = null;
                                                            }
                                                            kq7.w1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                            sparseArrayArr2[i24].clear();
                                                            i24--;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            });
                                            alertDialog$Builder3.j(qo6.M0(2131752532, null), null);
                                            alertDialog$Builder3.c(-2);
                                            alertDialog$Builder3.c(-3);
                                            final byte b = 2;
                                            dfVar4.R = new DialogInterface.OnDismissListener() { // from class: ui
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b2 = b;
                                                    ro1 ro1Var2 = ro1Var;
                                                    switch (b2) {
                                                        case 0:
                                                            ro1Var2.run();
                                                            break;
                                                        case 1:
                                                            if (ro1Var2 != null) {
                                                                ro1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (ro1Var2 != null) {
                                                                ro1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            alertDialog$Builder3.o();
                                            return;
                                        }
                                        vh7Var2 = vh7Var;
                                    }
                                    final ro1 ro1Var2 = ro1Var;
                                    final int i17 = currentAccount;
                                    int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                    kq7.w1(i17).r4.h.g(TimeUnit.SECONDS);
                                    if (vh7Var2 != null) {
                                        z3 = !vh7Var2.f3() || Math.abs(currentTime - vh7Var2.k.date) > 86400;
                                        if (vh7Var2.b4()) {
                                            TLRPC.Message message2 = vh7Var2.k;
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
                                                    vh7 vh7Var3 = (vh7) sparseArrayArr[i3].valueAt(i19);
                                                    if (vh7Var3.f3()) {
                                                        i4 = i19;
                                                    } else {
                                                        i4 = i19;
                                                    }
                                                    z18 = true;
                                                    if (vh7Var3.b4()) {
                                                        TLRPC.Message message3 = vh7Var3.k;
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
                                    if (qh7Var != null) {
                                        ArrayList arrayList2 = qh7Var.d;
                                        z6 = z4;
                                        z5 = z3;
                                        int i20 = 0;
                                        while (i20 < arrayList2.size()) {
                                            vh7 vh7Var4 = (vh7) arrayList2.get(i20);
                                            if (vh7Var4.b4()) {
                                                TLRPC.Message message4 = vh7Var4.k;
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
                                    boolean z20 = user != null && kq7.w1(i17).a3;
                                    int i21 = user != null ? kq7.w1(i17).Z2 : kq7.w1(i17).Y2;
                                    if (encryptedChat == null && user != null && z20) {
                                        z7 = z20;
                                        if (i21 == Integer.MAX_VALUE) {
                                            z8 = true;
                                            if (chat != null || !chat.megagroup || z15 || z) {
                                                i5 = i17;
                                                if (!z15 || z || yg2.T(chat) || encryptedChat != null) {
                                                    dfVar = dfVar3;
                                                    i6 = 0;
                                                    z9 = false;
                                                } else {
                                                    if ((user == null || user.id == mfe.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                        i6 = 0;
                                                        z11 = false;
                                                    } else if (vh7Var2 != null) {
                                                        i6 = (vh7Var2.y4() || !((messageAction = vh7Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(vh7Var2.Z3() || z7 || yg2.N(chat)) || currentTime - vh7Var2.k.date > i21)) ? 0 : 1;
                                                        z11 = !vh7Var2.Z3();
                                                    } else {
                                                        int i22 = 1;
                                                        z11 = false;
                                                        int i23 = 0;
                                                        while (i22 >= 0) {
                                                            int i24 = 0;
                                                            while (true) {
                                                                i8 = i22;
                                                                if (i24 < sparseArrayArr[i22].size()) {
                                                                    vh7 vh7Var5 = (vh7) sparseArrayArr[i8].valueAt(i24);
                                                                    int i25 = i24;
                                                                    TLRPC.MessageAction messageAction3 = vh7Var5.k.action;
                                                                    boolean z21 = z11;
                                                                    if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((vh7Var5.Z3() || z7 || (chat != null && yg2.w(2, chat))) && currentTime - vh7Var5.k.date <= i21)) {
                                                                        i23++;
                                                                        if (!z21 && !vh7Var5.Z3()) {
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
                                                    if (i6 <= 0 || !z5 || (user != null && zfe.z(user))) {
                                                        dfVar = dfVar3;
                                                        z9 = z11;
                                                    } else {
                                                        FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                        al2 al2Var2 = new al2(1, krdVar, parentActivity);
                                                        al2Var2.setBackgroundDrawable(ord.L0(false));
                                                        if (z8) {
                                                            al2Var = al2Var2;
                                                            al2Var.e(qo6.a0("DeleteMessagesOptionAlso", null, 2131751448, zfe.k(user, true)), "", false, false, false);
                                                        } else {
                                                            al2Var = al2Var2;
                                                            if (chat == null) {
                                                                str = null;
                                                                i7 = 2131751449;
                                                            } else if (z11 || i6 == size) {
                                                                al2Var.e(qo6.M0(2131751463, null), "", false, false, false);
                                                            } else {
                                                                i7 = 2131751449;
                                                                str = null;
                                                            }
                                                            al2Var.e(qo6.M0(i7, str), "", false, false, false);
                                                        }
                                                        al2 al2Var3 = al2Var;
                                                        al2Var3.setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                                                        frameLayout.addView(al2Var3, tzg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                        al2Var3.setOnClickListener(new yf(zArr, (byte) 4));
                                                        alertDialog$Builder2.n(frameLayout);
                                                        dfVar3.K = (byte) 9;
                                                        dfVar = dfVar3;
                                                        z9 = z11;
                                                        z10 = true;
                                                    }
                                                }
                                                z10 = false;
                                            } else {
                                                ArrayList arrayList3 = new ArrayList();
                                                if (vh7Var2 != null) {
                                                    TLRPC.MessageAction messageAction4 = vh7Var2.k.action;
                                                    if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                        if (qh7Var != null) {
                                                            arrayList3.addAll(qh7Var.d);
                                                        } else {
                                                            arrayList3.add(vh7Var2);
                                                        }
                                                    }
                                                    i9 = (!vh7Var2.y4() && vh7.E0(vh7Var2.k) == j && ((messageAction2 = vh7Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && vh7Var2.Z3() && currentTime - vh7Var2.k.date <= i21) ? 1 : 0;
                                                } else {
                                                    int i26 = 1;
                                                    int i27 = 0;
                                                    while (i26 >= 0) {
                                                        int i28 = i27;
                                                        int i29 = 0;
                                                        while (i29 < sparseArrayArr[i26].size()) {
                                                            vh7 vh7Var6 = (vh7) sparseArrayArr[i26].valueAt(i29);
                                                            int i30 = i29;
                                                            if (i26 == 1 && vh7Var6.Z3()) {
                                                                TLRPC.Message message5 = vh7Var6.k;
                                                                i10 = i26;
                                                                if (message5.action == null && currentTime - message5.date <= i21) {
                                                                    i28++;
                                                                }
                                                            } else {
                                                                i10 = i26;
                                                            }
                                                            arrayList3.add(vh7Var6);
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
                                                ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new yi(b2)).mapToLong(new zi(b2)).distinct().mapToObj(new LongFunction() { // from class: aj
                                                    @Override // java.util.function.LongFunction
                                                    public final Object apply(long j4) {
                                                        int i32 = i17;
                                                        return j4 > 0 ? kq7.w1(i32).b2(Long.valueOf(j4)) : kq7.w1(i32).O0(Long.valueOf(-j4));
                                                    }
                                                }).filter(new yi((byte) 1)).filter(new bj((byte) 0, mfe.h(i17).e())).collect(Collectors.toCollection(new vo1((byte) 0)));
                                                if (!arrayList4.isEmpty()) {
                                                    if (channelParticipantArr != null) {
                                                        tk3 tk3Var = new tk3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                        if (ro1Var2 != null) {
                                                            final byte b3 = 0;
                                                            tk3Var.J0 = new DialogInterface.OnDismissListener() { // from class: ui
                                                                @Override // android.content.DialogInterface.OnDismissListener
                                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                                    byte b22 = b3;
                                                                    ro1 ro1Var22 = ro1Var2;
                                                                    switch (b22) {
                                                                        case 0:
                                                                            ro1Var22.run();
                                                                            break;
                                                                        case 1:
                                                                            if (ro1Var22 != null) {
                                                                                ro1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            if (ro1Var22 != null) {
                                                                                ro1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                        }
                                                        tk3Var.show();
                                                        return;
                                                    }
                                                    final df[] dfVarArr = {new df(3, null, parentActivity)};
                                                    final int size2 = arrayList4.size();
                                                    final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                    int[] iArr = new int[size2];
                                                    int[] iArr2 = new int[1];
                                                    final int i32 = 0;
                                                    while (i32 < size2) {
                                                        vyc vycVar = new vyc();
                                                        vycVar.channel = kq7.k1(chat);
                                                        vycVar.participant = kq7.o1((TLObject) arrayList4.get(i32));
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                        ArrayList arrayList5 = arrayList4;
                                                        final int[] iArr3 = iArr2;
                                                        final int[] iArr4 = iArr;
                                                        final ro1 ro1Var3 = ro1Var2;
                                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: cj
                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                                final int[] iArr5 = iArr3;
                                                                final int[] iArr6 = iArr4;
                                                                final int i33 = i32;
                                                                final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                                final int i34 = size2;
                                                                final df[] dfVarArr2 = dfVarArr;
                                                                final e eVar2 = eVar;
                                                                final TLRPC.User user2 = user;
                                                                final TLRPC.Chat chat2 = chat;
                                                                final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                                final TLRPC.ChatFull chatFull2 = chatFull;
                                                                final long j4 = j;
                                                                final vh7 vh7Var7 = vh7Var;
                                                                final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                                final qh7 qh7Var2 = qh7Var;
                                                                final int i35 = i;
                                                                final int i36 = i2;
                                                                final Runnable runnable2 = runnable;
                                                                final ro1 ro1Var4 = ro1Var3;
                                                                final krd krdVar2 = krdVar;
                                                                an.h3(new Runnable() { // from class: kg
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        df[] dfVarArr3 = dfVarArr2;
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
                                                                                dfVarArr3[0].dismiss();
                                                                            } catch (Throwable unused) {
                                                                            }
                                                                            dfVarArr3[0] = null;
                                                                            dl.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, vh7Var7, sparseArrayArr2, qh7Var2, i35, i36, channelParticipantArr4, runnable2, ro1Var4, krdVar2);
                                                                        }
                                                                    }
                                                                });
                                                            }
                                                        };
                                                        int i33 = i32;
                                                        iArr4[i33] = connectionsManager.sendRequest(vycVar, requestDelegate);
                                                        ro1Var2 = ro1Var;
                                                        size2 = size2;
                                                        iArr = iArr4;
                                                        iArr2 = iArr3;
                                                        i32 = i33 + 1;
                                                        i17 = i17;
                                                        arrayList4 = arrayList5;
                                                    }
                                                    an.i3(new tk7((Object) dfVarArr, (Object) iArr, i17, (Object) ro1Var, (Object) eVar, (byte) 3), 1000L);
                                                    return;
                                                }
                                                i5 = i17;
                                                if (i31 <= 0 || !z5) {
                                                    z14 = false;
                                                } else {
                                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                    al2 al2Var4 = new al2(1, krdVar, parentActivity);
                                                    al2Var4.setBackgroundDrawable(ord.L0(false));
                                                    al2Var4.e(qo6.M0(2131751449, null), "", false, false, false);
                                                    al2Var4.setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                                                    frameLayout2.addView(al2Var4, tzg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    al2Var4.setOnClickListener(new yf(zArr, (byte) 3));
                                                    alertDialog$Builder2.n(frameLayout2);
                                                    dfVar3.K = (byte) 9;
                                                    z14 = true;
                                                }
                                                dfVar = dfVar3;
                                                z10 = z14;
                                                i6 = i31;
                                                z9 = false;
                                            }
                                            df dfVar5 = dfVar;
                                            int i34 = i6;
                                            final long j4 = j2;
                                            int i35 = size;
                                            boolean z22 = z2;
                                            z12 = z;
                                            final int i36 = i5;
                                            final byte b4 = 1;
                                            ve veVar = new ve() { // from class: wi
                                                /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                                /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                                /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                                /* JADX WARN: Type inference failed for: r3v13 */
                                                /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                                /* JADX WARN: Type inference failed for: r3v15 */
                                                @Override // ve
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public final void o(df dfVar6, int i37) {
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
                                                    long e = z23 ? mfe.h(i41).e() : j4;
                                                    vh7 vh7Var7 = vh7Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j9 = j;
                                                    int i42 = i;
                                                    boolean[] zArr2 = zArr;
                                                    int i43 = i2;
                                                    ArrayList arrayList9 = null;
                                                    if (vh7Var7 != null) {
                                                        ArrayList arrayList10 = new ArrayList();
                                                        ArrayList arrayList11 = new ArrayList();
                                                        qh7 qh7Var2 = qh7Var;
                                                        if (qh7Var2 != null) {
                                                            ArrayList arrayList12 = qh7Var2.d;
                                                            c = 0;
                                                            int i44 = 0;
                                                            while (i44 < arrayList12.size()) {
                                                                vh7 vh7Var8 = (vh7) arrayList12.get(i44);
                                                                int i45 = i41;
                                                                if (vh7.o3(vh7Var8.k)) {
                                                                    arrayList10.add(vh7Var8);
                                                                } else {
                                                                    arrayList11.add(Integer.valueOf(vh7Var8.i1()));
                                                                    if (encryptedChat2 != null) {
                                                                        j8 = e;
                                                                        if (vh7Var8.k.random_id != 0 && vh7Var8.D != 10) {
                                                                            if (arrayList9 == null) {
                                                                                arrayList9 = new ArrayList();
                                                                            }
                                                                            ArrayList arrayList13 = arrayList9;
                                                                            arrayList13.add(Long.valueOf(vh7Var8.k.random_id));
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
                                                            if (vh7.o3(vh7Var7.k)) {
                                                                arrayList10.add(vh7Var7);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(vh7Var7.i1()));
                                                                if (encryptedChat2 != null && vh7Var7.k.random_id != 0 && vh7Var7.D != 10) {
                                                                    ArrayList arrayList14 = new ArrayList();
                                                                    arrayList14.add(Long.valueOf(vh7Var7.k.random_id));
                                                                    arrayList7 = arrayList14;
                                                                    long j10 = (j9 == 0 && (peer = vh7Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                    if (arrayList11.isEmpty()) {
                                                                        r3 = c;
                                                                        arrayList8 = arrayList10;
                                                                        j6 = j10;
                                                                        i39 = 1;
                                                                        kq7.w1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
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
                                                                        vh7 vh7Var9 = (vh7) obj;
                                                                        kq7 w1 = kq7.w1(i38);
                                                                        ArrayList arrayList15 = new ArrayList();
                                                                        arrayList15.add(Integer.valueOf(vh7Var9.i1()));
                                                                        if (j6 == 0 || !dm3.y(j6)) {
                                                                            j7 = 0;
                                                                        } else {
                                                                            TLRPC.Chat O0 = w1.O0(Long.valueOf(-j6));
                                                                            j7 = yg2.T(O0) ? O0.id : 0L;
                                                                        }
                                                                        w1.y3(arrayList15, j6);
                                                                        at7 messagesStorage = w1.getMessagesStorage();
                                                                        int T0 = vh7Var9.T0();
                                                                        messagesStorage.getClass();
                                                                        fv6 fv6Var = new fv6(i39);
                                                                        ArrayList arrayList16 = new ArrayList(i39);
                                                                        arrayList16.add(Integer.valueOf(T0));
                                                                        fv6Var.k(j6, arrayList16);
                                                                        messagesStorage.K(new pn7(messagesStorage, fv6Var, (boolean) r3, (byte) 2));
                                                                        w1.getMessagesStorage().T0(j6, arrayList15, true, true, vh7.p5(vh7Var9.k) ? 9 : r3, i42);
                                                                        w1.getMessagesStorage().X1(j6, j7, arrayList15, null);
                                                                        e38 notificationCenter = w1.getNotificationCenter();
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
                                                                        notificationCenter.k(e38.v, objArr);
                                                                        if (!vh7.p5(vh7Var9.k) || vh7Var9.n5()) {
                                                                            t1d t1dVar = new t1d();
                                                                            t1dVar.peer = w1.n1(vh7.E0(vh7Var9.k));
                                                                            TLRPC.Message message6 = vh7Var9.k;
                                                                            t1dVar.receiver_id = w1.s1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                            t1dVar.id = vh7Var9.T0();
                                                                            w1.getConnectionsManager().sendRequestTyped(t1dVar, new js0(r3));
                                                                        } else {
                                                                            u1d u1dVar = new u1d();
                                                                            u1dVar.peer = w1.n1(vh7.E0(vh7Var9.k));
                                                                            u1dVar.id = vh7Var9.T0();
                                                                            w1.getConnectionsManager().sendRequestTyped(u1dVar, new js0(r3));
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
                                                                    vh7 vh7Var10 = (vh7) sparseArrayArr2[i47].valueAt(i49);
                                                                    int i50 = i46;
                                                                    long j12 = vh7Var10.k.random_id;
                                                                    if (j12 != 0 && vh7Var10.D != 10) {
                                                                        arrayList6.add(Long.valueOf(j12));
                                                                    }
                                                                    i49++;
                                                                    i46 = i50;
                                                                }
                                                            } else {
                                                                arrayList6 = null;
                                                            }
                                                            int i51 = i46;
                                                            kq7.w1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                            sparseArrayArr2[i47].clear();
                                                            i47--;
                                                            i46 = i51;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            };
                                            if (z12) {
                                                dfVar2 = dfVar5;
                                                str2 = null;
                                                if (i35 == 1) {
                                                    dfVar2.V = qo6.M0(2131751419, null);
                                                } else {
                                                    dfVar2.V = qo6.a0(null, null, 2131751442, qo6.G(i35, "messages", new Object[0]));
                                                }
                                            } else if (i35 == 1) {
                                                str2 = null;
                                                dfVar2 = dfVar5;
                                                dfVar2.V = qo6.M0(2131743285, null);
                                            } else {
                                                dfVar2 = dfVar5;
                                                str2 = null;
                                                dfVar2.V = qo6.a0(null, null, 2131743286, qo6.G(i35, "messages", new Object[0]));
                                            }
                                            if (z12) {
                                                if (chat == null || !z9) {
                                                    if (!z10 || z8 || i34 == i35) {
                                                        if (chat == null || !chat.megagroup || z15) {
                                                            if (i35 == 1) {
                                                                dfVar2.X = qo6.M0(2131754046, null);
                                                            } else {
                                                                dfVar2.X = qo6.M0(2131754054, null);
                                                            }
                                                        } else if (i35 == 1) {
                                                            dfVar2.X = qo6.M0((vh7Var == null || !vh7.o3(vh7Var.k)) ? 2131754045 : 2131754046, null);
                                                        } else {
                                                            dfVar2.X = qo6.M0(2131754053, null);
                                                        }
                                                    } else if (chat != null) {
                                                        dfVar2.X = qo6.a0("DeleteMessagesTextGroup", null, 2131751444, qo6.G(i34, "messages", new Object[0]));
                                                    } else {
                                                        dfVar2.X = an.X2(qo6.a0("DeleteMessagesText", null, 2131751445, qo6.G(i34, "messages", new Object[0]), zfe.k(user, true)));
                                                    }
                                                } else if (z10 && i34 != i35) {
                                                    dfVar2.X = qo6.a0(null, null, 2131751443, qo6.G(i34, "messages", new Object[0]));
                                                } else if (i35 == 1) {
                                                    dfVar2.X = qo6.M0(2131754046, null);
                                                } else {
                                                    dfVar2.X = qo6.M0(2131754054, null);
                                                }
                                            } else if (i35 == 1) {
                                                dfVar2.X = qo6.M0(2131754016, str2);
                                            } else {
                                                dfVar2.X = qo6.M0(2131754017, str2);
                                            }
                                            if (vh7Var == null) {
                                                z13 = vh7Var.G3() && !vh7.x3(vh7Var.k);
                                                if (z13) {
                                                    long j5 = ((TLRPC.TL_messageMediaGiveaway) vh7Var.k.media).until_date * 1000;
                                                    str3 = qo6.D0().t0().format(new Date(j5));
                                                    z13 = System.currentTimeMillis() < j5;
                                                }
                                                str3 = null;
                                            } else if (i35 == 1) {
                                                boolean z23 = false;
                                                str3 = null;
                                                for (int i37 = 1; i37 >= 0; i37--) {
                                                    for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                        vh7 vh7Var7 = (vh7) sparseArrayArr[i37].valueAt(i38);
                                                        boolean z24 = vh7Var7.G3() && !vh7.x3(vh7Var7.k);
                                                        if (z24) {
                                                            long j6 = ((TLRPC.TL_messageMediaGiveaway) vh7Var7.k.media).until_date * 1000;
                                                            str3 = qo6.D0().t0().format(new Date(j6));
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
                                                    int g = (int) kq7.w1(i36).r4.h.g(timeUnit);
                                                    dfVar2.V = qo6.M0(2131743783, null);
                                                    dfVar2.X = an.X2(qo6.a0(null, null, 2131743782, Integer.valueOf(g)));
                                                    alertDialog$Builder4.j(qo6.M0(2131743785, null), veVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else if (!z13 || z12) {
                                                    alertDialog$Builder4.j(qo6.M0(z12 ? 2131745885 : 2131751521, null), veVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else {
                                                    dfVar2.V = qo6.M0(2131753434, null);
                                                    dfVar2.X = an.X2(qo6.a0(null, null, 2131753435, str3));
                                                    alertDialog$Builder4.h(qo6.M0(2131751521, null), veVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                }
                                            } else {
                                                int g2 = (int) kq7.w1(i36).r4.h.g(timeUnit);
                                                r8 = 0;
                                                dfVar2.V = qo6.M0(2131743786, null);
                                                dfVar2.X = an.X2(qo6.a0(null, null, 2131743784, Integer.valueOf(g2)));
                                                AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                                alertDialog$Builder5.j(qo6.M0(2131743785, null), veVar);
                                                alertDialog$Builder = alertDialog$Builder5;
                                            }
                                            alertDialog$Builder.g(qo6.M0(2131752532, r8), r8);
                                            dfVar2.R = new DialogInterface.OnDismissListener() { // from class: ui
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b22 = b4;
                                                    ro1 ro1Var22 = ro1Var;
                                                    switch (b22) {
                                                        case 0:
                                                            ro1Var22.run();
                                                            break;
                                                        case 1:
                                                            if (ro1Var22 != null) {
                                                                ro1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (ro1Var22 != null) {
                                                                ro1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            eVar.showDialog(dfVar2);
                                            textView = (TextView) dfVar2.d(-1);
                                            if (textView != null) {
                                                qsd.X(textView, ord.k7, r8);
                                            }
                                            textView2 = (TextView) dfVar2.d(-3);
                                            if (textView2 == null) {
                                                dfVar2.x0.setPadding(an.M(12.0f), an.M(0.0f), an.M(8.0f), an.M(12.0f));
                                                ((ViewGroup.MarginLayoutParams) dfVar2.x0.getLayoutParams()).topMargin = an.M(-8.0f);
                                                qsd.X(textView2, ord.k7, null);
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
                                    dfVar = dfVar3;
                                    i6 = 0;
                                    z9 = false;
                                    z10 = false;
                                    df dfVar52 = dfVar;
                                    int i342 = i6;
                                    final long j42 = j2;
                                    int i352 = size;
                                    boolean z222 = z2;
                                    z12 = z;
                                    final int i362 = i5;
                                    final byte b42 = 1;
                                    ve veVar2 = new ve() { // from class: wi
                                        /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                        /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                        /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                        /* JADX WARN: Type inference failed for: r3v13 */
                                        /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                        /* JADX WARN: Type inference failed for: r3v15 */
                                        @Override // ve
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final void o(df dfVar6, int i372) {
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
                                            long e = z232 ? mfe.h(i41).e() : j42;
                                            vh7 vh7Var72 = vh7Var;
                                            TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                            long j9 = j;
                                            int i42 = i;
                                            boolean[] zArr2 = zArr;
                                            int i43 = i2;
                                            ArrayList arrayList9 = null;
                                            if (vh7Var72 != null) {
                                                ArrayList arrayList10 = new ArrayList();
                                                ArrayList arrayList11 = new ArrayList();
                                                qh7 qh7Var2 = qh7Var;
                                                if (qh7Var2 != null) {
                                                    ArrayList arrayList12 = qh7Var2.d;
                                                    c = 0;
                                                    int i44 = 0;
                                                    while (i44 < arrayList12.size()) {
                                                        vh7 vh7Var8 = (vh7) arrayList12.get(i44);
                                                        int i45 = i41;
                                                        if (vh7.o3(vh7Var8.k)) {
                                                            arrayList10.add(vh7Var8);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(vh7Var8.i1()));
                                                            if (encryptedChat2 != null) {
                                                                j8 = e;
                                                                if (vh7Var8.k.random_id != 0 && vh7Var8.D != 10) {
                                                                    if (arrayList9 == null) {
                                                                        arrayList9 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList13 = arrayList9;
                                                                    arrayList13.add(Long.valueOf(vh7Var8.k.random_id));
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
                                                    if (vh7.o3(vh7Var72.k)) {
                                                        arrayList10.add(vh7Var72);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(vh7Var72.i1()));
                                                        if (encryptedChat2 != null && vh7Var72.k.random_id != 0 && vh7Var72.D != 10) {
                                                            ArrayList arrayList14 = new ArrayList();
                                                            arrayList14.add(Long.valueOf(vh7Var72.k.random_id));
                                                            arrayList7 = arrayList14;
                                                            long j10 = (j9 == 0 && (peer = vh7Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                            if (arrayList11.isEmpty()) {
                                                                r3 = c;
                                                                arrayList8 = arrayList10;
                                                                j62 = j10;
                                                                i39 = 1;
                                                                kq7.w1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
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
                                                                vh7 vh7Var9 = (vh7) obj;
                                                                kq7 w1 = kq7.w1(i382);
                                                                ArrayList arrayList15 = new ArrayList();
                                                                arrayList15.add(Integer.valueOf(vh7Var9.i1()));
                                                                if (j62 == 0 || !dm3.y(j62)) {
                                                                    j7 = 0;
                                                                } else {
                                                                    TLRPC.Chat O0 = w1.O0(Long.valueOf(-j62));
                                                                    j7 = yg2.T(O0) ? O0.id : 0L;
                                                                }
                                                                w1.y3(arrayList15, j62);
                                                                at7 messagesStorage = w1.getMessagesStorage();
                                                                int T0 = vh7Var9.T0();
                                                                messagesStorage.getClass();
                                                                fv6 fv6Var = new fv6(i39);
                                                                ArrayList arrayList16 = new ArrayList(i39);
                                                                arrayList16.add(Integer.valueOf(T0));
                                                                fv6Var.k(j62, arrayList16);
                                                                messagesStorage.K(new pn7(messagesStorage, fv6Var, (boolean) r3, (byte) 2));
                                                                w1.getMessagesStorage().T0(j62, arrayList15, true, true, vh7.p5(vh7Var9.k) ? 9 : r3, i42);
                                                                w1.getMessagesStorage().X1(j62, j7, arrayList15, null);
                                                                e38 notificationCenter = w1.getNotificationCenter();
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
                                                                notificationCenter.k(e38.v, objArr);
                                                                if (!vh7.p5(vh7Var9.k) || vh7Var9.n5()) {
                                                                    t1d t1dVar = new t1d();
                                                                    t1dVar.peer = w1.n1(vh7.E0(vh7Var9.k));
                                                                    TLRPC.Message message6 = vh7Var9.k;
                                                                    t1dVar.receiver_id = w1.s1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                    t1dVar.id = vh7Var9.T0();
                                                                    w1.getConnectionsManager().sendRequestTyped(t1dVar, new js0(r3));
                                                                } else {
                                                                    u1d u1dVar = new u1d();
                                                                    u1dVar.peer = w1.n1(vh7.E0(vh7Var9.k));
                                                                    u1dVar.id = vh7Var9.T0();
                                                                    w1.getConnectionsManager().sendRequestTyped(u1dVar, new js0(r3));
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
                                                            vh7 vh7Var10 = (vh7) sparseArrayArr2[i47].valueAt(i49);
                                                            int i50 = i46;
                                                            long j12 = vh7Var10.k.random_id;
                                                            if (j12 != 0 && vh7Var10.D != 10) {
                                                                arrayList6.add(Long.valueOf(j12));
                                                            }
                                                            i49++;
                                                            i46 = i50;
                                                        }
                                                    } else {
                                                        arrayList6 = null;
                                                    }
                                                    int i51 = i46;
                                                    kq7.w1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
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
                                    if (vh7Var == null) {
                                    }
                                    TimeUnit timeUnit2 = TimeUnit.HOURS;
                                    if (z6) {
                                    }
                                    alertDialog$Builder.g(qo6.M0(2131752532, r8), r8);
                                    dfVar2.R = new DialogInterface.OnDismissListener() { // from class: ui
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            byte b22 = b42;
                                            ro1 ro1Var22 = ro1Var;
                                            switch (b22) {
                                                case 0:
                                                    ro1Var22.run();
                                                    break;
                                                case 1:
                                                    if (ro1Var22 != null) {
                                                        ro1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (ro1Var22 != null) {
                                                        ro1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    eVar.showDialog(dfVar2);
                                    textView = (TextView) dfVar2.d(-1);
                                    if (textView != null) {
                                    }
                                    textView2 = (TextView) dfVar2.d(-3);
                                    if (textView2 == null) {
                                    }
                                }

                                public static df z(LaunchActivity launchActivity) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                    String M0 = qo6.M0(2131748356, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = qo6.M0(2131748357, null);
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(qo6.M0(2131748359, null), new lf(launchActivity, (byte) 2));
                                    return dfVar;
                                }
                            }
