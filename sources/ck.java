// default package

import android.app.Activity;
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
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class ck {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ce A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder V2 = am.V2(jh6.M0(2131746962, null));
        ce ceVar = alertDialog$Builder.a;
        ceVar.U = V2;
        int i = jwb.L5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, jwb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(jh6.M0(2131746958, null), new hf(activity, (byte) 0));
        alertDialog$Builder.g(jh6.M0(2131751731, null), null);
        return ceVar;
    }

    public static ce B(Activity activity, boolean z, TLRPC.User user, sk7 sk7Var, ewb ewbVar) {
        int[] iArr = new int[1];
        String[] strArr = {jh6.M0(2131745267, null), jh6.M0(2131745266, null), jh6.M0(2131745265, null), jh6.M0(2131745264, null)};
        LinearLayout l = ku2.l(activity, 1);
        l.setPadding(0, 0, 0, am.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(jh6.M0(2131748571, null));
        } else if (user != null) {
            textView.setText(jh6.a0(null, null, 2131748568, rjc.k(user, true)));
        } else {
            textView.setText(jh6.M0(2131748569, null));
        }
        hxb.X(textView, jwb.j5, ewbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((jh6.a0 ? 5 : 3) | 48);
        l.addView(textView, b1f.t(-2, -2, (jh6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            ha9 ha9Var = new ha9(activity, ewbVar);
            ha9Var.d = (byte) 42;
            ha9Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
            ha9Var.setTag(Integer.valueOf(i));
            a(ha9Var, jwb.g7, jwb.E5, ewbVar);
            ha9Var.b(strArr[i], iArr[0] == i);
            l.addView(ha9Var);
            ha9Var.setOnClickListener(new gg(iArr, l));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        ce ceVar = alertDialog$Builder.a;
        if (z) {
            ceVar.S = jh6.M0(2131748570, null);
        } else {
            int i2 = jwb.L5;
            int g = ewbVar != null ? ewbVar.g(i2) : jwb.x0(null, i2, false);
            ceVar.c0 = new kma(activity, 0);
            ceVar.d0 = g;
            ceVar.e0 = -1;
            if (ewbVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(jh6.M0(2131745109, null), new o(iArr, sk7Var, (byte) 7));
        alertDialog$Builder.h(jh6.M0(2131752564, null), null);
        return ceVar;
    }

    public static vy0 C(final long j, final long j2, final ewb ewbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        vy0 i = zr8.i(eVar.getParentActivity(), false, 1, ewbVar);
        i.O = jh6.M0(2131747582, null);
        i.P = true;
        CharSequence[] charSequenceArr = {jh6.a0("MuteFor", null, 2131748039, jh6.G(1, "Hours", new Object[0])), jh6.a0("MuteFor", null, 2131748039, jh6.G(8, "Hours", new Object[0])), jh6.a0("MuteFor", null, 2131748039, jh6.G(2, "Days", new Object[0])), jh6.M0(2131748040, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: mh
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                pw7.n(djc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (m41.a(eVar2)) {
                    m41.z(eVar2, i3, 0, ewbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, ewb ewbVar, ak akVar) {
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        if (context == null) {
            return;
        }
        int i = jwb.j5;
        if (ewbVar != null) {
            x0 = ewbVar.g(i);
            x02 = ewbVar.g(jwb.h5);
            ewbVar.g(jwb.yj);
            ewbVar.g(jwb.Cj);
            ewbVar.g(jwb.E8);
            ewbVar.g(jwb.G8);
            ewbVar.g(jwb.i6);
            x03 = ewbVar.g(jwb.Hi);
            x04 = ewbVar.g(jwb.Di);
            x05 = ewbVar.g(jwb.Fi);
        } else {
            x0 = jwb.x0(null, i, false);
            x02 = jwb.x0(null, jwb.h5, false);
            jwb.x0(null, jwb.yj, false);
            jwb.x0(null, jwb.Cj, false);
            jwb.x0(null, jwb.E8, false);
            jwb.x0(null, jwb.G8, false);
            jwb.x0(null, jwb.i6, false);
            x03 = jwb.x0(null, jwb.Hi, false);
            x04 = jwb.x0(null, jwb.Di, false);
            x05 = jwb.x0(null, jwb.Fi, false);
        }
        int i2 = x04;
        int i3 = x05;
        xhd xhdVar = new xhd(context, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        int[] iArr = {30, 60, ru7.E1, ru7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        pj pjVar = new pj(context, ewbVar, iArr);
        pjVar.setMinValue(0);
        pjVar.setMaxValue(20);
        pjVar.setTextColor(x0);
        pjVar.setValue(0);
        byte b = 1;
        pjVar.setFormatter(new ih(iArr, b));
        kj kjVar = new kj(context, pjVar, b);
        kjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        kjVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131748037, null));
        textView.setTextColor(x0);
        ku2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        kjVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        zb zbVar = new zb(context, (byte) 6);
        linearLayout.addView(pjVar, b1f.l(1.0f, 0, ru7.s4));
        pjVar.setOnValueChangedListener(new ug((byte) 18));
        zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        zbVar.setGravity(17);
        zbVar.setTextColor(x03);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(am.o());
        int M = am.M(8.0f);
        zbVar.setBackgroundDrawable(jwb.i0(M, M, M, M, i2, i3, i3));
        zbVar.setText(jh6.M0(2131753852, null));
        kjVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
        zbVar.setOnClickListener(new vg((Object) iArr, (Object) pjVar, (Object) akVar, (Object) xhdVar, (byte) 2));
        vy0 vy0Var = (vy0) xhdVar.a;
        vy0Var.N = kjVar;
        vy0Var.show();
        vy0Var.o0(x02);
        vy0Var.G(x02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        HashMap hashMap = new HashMap();
        int i = jwb.L5;
        hashMap.put("info1", Integer.valueOf(jwb.x0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(jwb.x0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, jwb.x0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        ceVar.X = true;
        alertDialog$Builder.j(jh6.M0(2131752000, null), null);
        ceVar.U = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ce F(Activity activity, long j, final long j2, int i, final Runnable runnable, ewb ewbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = li7.s1(djc.t0).Z3;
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
            charSequenceArr = new String[]{jh6.M0(2131747538, null), jh6.M0(2131747540, null), jh6.M0(2131747539, null), jh6.M0(2131747541, null), jh6.M0(2131747537, null)};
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
                charSequenceArr2[0] = jh6.M0(2131747540, null);
                charSequenceArr2[1] = jh6.M0(2131747539, null);
                charSequenceArr2[c] = jh6.M0(2131747541, null);
                charSequenceArr2[3] = jh6.M0(2131747537, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = jh6.M0(2131747540, null);
            charSequenceArr22[1] = jh6.M0(2131747539, null);
            charSequenceArr22[c] = jh6.M0(2131747541, null);
            charSequenceArr22[3] = jh6.M0(2131747537, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout l = ku2.l(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, ewbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            ha9 ha9Var = new ha9(activity, ewbVar);
            ha9Var.setPadding(am.M(4.0f), i7, am.M(4.0f), i7);
            ha9Var.setTag(Integer.valueOf(i8));
            a(ha9Var, jwb.g7, jwb.E5, ewbVar);
            ha9Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            l.addView(ha9Var);
            ha9Var.setOnClickListener(new View.OnClickListener() { // from class: rg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = li7.s1(djc.t0).Z3.edit();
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
                        pw7.n(djc.t0).f(j4, j2);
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
                        pw7.n(djc.t0).g(i13);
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
        String M0 = jh6.M0(2131747564, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(jh6.M0(2131752564, null), null);
        return ceVar;
    }

    public static void G(int i, long j, e83 e83Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            gh ghVar = new gh(i, j, e83Var, context, photo);
            vy0 vy0Var = new vy0(1, (ewb) e83Var, context, true);
            vy0Var.F();
            vy0Var.O = jh6.M0(2131745868, null);
            vy0Var.P = true;
            CharSequence[] charSequenceArr = {jh6.M0(2131745877, null), jh6.M0(2131745883, null), jh6.M0(2131745876, null), jh6.M0(2131745885, null), jh6.M0(2131745882, null), jh6.M0(2131745880, null), jh6.M0(2131745879, null), jh6.M0(2131745881, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            hh hhVar = new hh(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, e83Var, ghVar, (byte) 0);
            vy0Var.L = charSequenceArr;
            vy0Var.M = iArr;
            vy0Var.K = hhVar;
            vy0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r2v45, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [bf7] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static xhd H(final Context context, final long j, long j2, int i, boolean z, final ak akVar, Runnable runnable, zj zjVar, ewb ewbVar) {
        ?? r22;
        ti tiVar;
        Context context2;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        boolean[] zArr;
        ox7 ox7Var;
        long j3;
        int i2;
        t7 t7Var;
        boolean[] zArr2;
        int[] iArr;
        String[] strArr;
        TextView textView;
        Calendar calendar;
        boolean[] zArr3;
        int i3;
        int i4;
        ti tiVar2;
        String[] strArr2;
        int[] iArr2;
        t7 t7Var2;
        TextView textView2;
        TextView textView3;
        ?? r8;
        vy0 vy0Var;
        final t7 t7Var3;
        int i5;
        ca9 ca9Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = djc.h(djc.t0).e();
        final xhd xhdVar = new xhd(context, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        ox7 ox7Var2 = new ox7(context, ewbVar);
        int i6 = zjVar.a;
        int i7 = zjVar.c;
        int i8 = zjVar.b;
        ox7Var2.setTextColor(i6);
        ox7Var2.setTextOffset(am.M(10.0f));
        ox7Var2.setItemCount(5);
        final wi wiVar = new wi(context, ewbVar);
        wiVar.setWrapSelectorWheel(true);
        wiVar.setAllItemsCount(24);
        wiVar.setItemCount(5);
        wiVar.setTextColor(i6);
        wiVar.setTextOffset(-am.M(10.0f));
        final xi xiVar = new xi(context, ewbVar);
        xiVar.setWrapSelectorWheel(true);
        xiVar.setAllItemsCount(60);
        xiVar.setItemCount(5);
        xiVar.setTextColor(i6);
        xiVar.setTextOffset(-am.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        ti tiVar3 = new ti(context, ox7Var2, wiVar, xiVar, (byte) 1);
        tiVar3.setClipToPadding(false);
        tiVar3.setClipChildren(false);
        tiVar3.setOrientation(1);
        frameLayout2.addView(tiVar3, b1f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        tiVar3.addView(frameLayout4, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView4.setText(jh6.M0(2131745164, null));
        } else {
            r22 = 0;
            textView4.setText(jh6.M0(2131745515, null));
        }
        textView4.setTextColor(i6);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(am.o());
        frameLayout4.addView(textView4, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new r8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[r22] = true;
        if (!fi3.D(j) || j == e || (X1 = li7.s1(djc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            tiVar = tiVar3;
            context2 = context;
            viewGroup = frameLayout4;
            frameLayout = frameLayout3;
            zArr = zArr4;
            ox7Var = ox7Var2;
            j3 = e;
            i2 = -1;
            t7Var = null;
        } else {
            String k = rjc.k(X1, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            frameLayout = frameLayout3;
            zArr = zArr4;
            tiVar = tiVar3;
            ox7Var = ox7Var2;
            j3 = e;
            i2 = -1;
            t7 t7Var4 = new t7(context, null, 0, zjVar.a, false, ewbVar);
            context2 = context;
            t7Var4.setLongClickEnabled(z2);
            t7Var4.setSubMenuOpenSide(2);
            t7Var4.setIcon(R.drawable.ic_ab_other);
            t7Var4.setBackground(jwb.f0(i7, 1, -1));
            viewGroup = frameLayout4;
            viewGroup.addView(t7Var4, b1f.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var4.g(1, jh6.a0(null, null, 2131745506, str));
            t7Var4.setContentDescription(jh6.M0(2131754834, null));
            t7Var = t7Var4;
        }
        byte b = 13;
        if (t7Var != null) {
            t7Var.setOnClickListener(new t(t7Var, zjVar, b));
            zArr2 = zArr;
            t7Var.setDelegate(new bf((Object) akVar, (Object) zArr2, (Object) xhdVar, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        ca9 ca9Var2 = new ca9(context2);
        final z99 z99Var = new z99(R.raw.notify_toggle, am.M(24.0f), am.M(24.0f), true, null);
        z99Var.F(true);
        z99Var.h = true;
        z99Var.start();
        z99Var.I(40);
        z99Var.L(40);
        ca9Var2.setScaleType(ImageView.ScaleType.CENTER);
        ca9Var2.setAnimation(z99Var);
        ca9Var2.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
        ca9Var2.setBackground(jwb.f0(i7, 1, i2));
        viewGroup.addView(ca9Var2, b1f.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ti tiVar4 = tiVar;
        tiVar4.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final zb zbVar = new zb(context2, (byte) 1);
        linearLayout.addView(ox7Var, b1f.l(0.5f, 0, ru7.s4));
        ox7Var.setMinValue(0);
        ox7Var.setMaxValue(365);
        ox7Var.setWrapSelectorWheel(false);
        ox7Var.setFormatter(new e((byte) 18));
        final ox7 ox7Var3 = ox7Var;
        final long j4 = j3;
        mx7 mx7Var = new mx7() { // from class: rf
            @Override // mx7
            public final void i(ox7 ox7Var4, int i9) {
                ck.g(zb.this, null, 0L, 0L, j4 == j ? 1 : 0, ox7Var3, wiVar, xiVar);
            }
        };
        ox7Var3.setOnValueChangedListener(mx7Var);
        wiVar.setMinValue(0);
        wiVar.setMaxValue(23);
        linearLayout.addView(wiVar, b1f.l(0.2f, 0, ru7.s4));
        wiVar.setFormatter(new e((byte) 20));
        wiVar.setOnValueChangedListener(mx7Var);
        xiVar.setMinValue(0);
        xiVar.setMaxValue(59);
        xiVar.setValue(0);
        xiVar.setFormatter(new e((byte) 21));
        linearLayout.addView(xiVar, b1f.l(0.3f, 0, ru7.s4));
        xiVar.setOnValueChangedListener(mx7Var);
        if (j2 > 0 && j2 != 2147483646) {
            long j5 = 1000 * j2;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                xiVar.setValue(calendar2.get(12));
                wiVar.setValue(calendar2.get(11));
                ox7Var3 = ox7Var3;
                ox7Var3.setValue(timeInMillis);
            } else {
                ox7Var3 = ox7Var3;
            }
        }
        final boolean[] zArr5 = {true};
        g(zbVar, null, 0L, 0L, j4 == j ? 1 : 0, ox7Var3, wiVar, xiVar);
        if (ConnectionsManager.getInstance(djc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, ru7.W4, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{jh6.M0(2131748227, null), "Every minute", "Every 5 minutes", jh6.M0(2131748229, null), jh6.M0(2131748226, null), jh6.M0(2131748230, null), jh6.M0(2131748228, null), jh6.M0(2131748232, null), jh6.M0(2131748231, null), jh6.M0(2131748225, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{jh6.M0(2131748227, null), jh6.M0(2131748229, null), jh6.M0(2131748226, null), jh6.M0(2131748230, null), jh6.M0(2131748228, null), jh6.M0(2131748232, null), jh6.M0(2131748231, null), jh6.M0(2131748225, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i3 = i8;
            i4 = 0;
            tiVar2 = tiVar4;
            strArr2 = strArr;
            iArr2 = iArr;
            t7Var2 = t7Var;
            textView2 = textView;
            textView3 = textView2;
            r8 = textView3;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            int v = jwb.v(i8, jwb.r1(0.075f, i6));
            String[] strArr3 = strArr;
            int r1 = jwb.r1(0.1f, i6);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i6);
            i4 = 0;
            textView3.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
            int M = am.M(14.0f);
            int v2 = jwb.v(v, r1);
            textView3.setBackground(jwb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i3 = i8;
            strArr2 = strArr3;
            bf7 bf7Var = new bf7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            bf7Var.run();
            frameLayout5.addView(textView3, b1f.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ?? r2 = tiVar4;
            r2.addView(frameLayout5, b1f.o(-1, -2));
            t7Var2 = t7Var;
            r8 = bf7Var;
            textView2 = frameLayout5;
            tiVar2 = r2;
        }
        zbVar.setPadding(am.M(34.0f), i4, am.M(34.0f), i4);
        zbVar.setGravity(17);
        zbVar.setTextColor(zjVar.g);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(am.o());
        int i9 = zjVar.h;
        float[] fArr = new float[1];
        fArr[i4] = 24.0f;
        zbVar.setBackground(awb.e(i9, fArr));
        tiVar2.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
        int i10 = i3;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        zbVar.setOnClickListener(new View.OnClickListener() { // from class: mg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr5[0] = false;
                int i11 = j4 == j ? 1 : 0;
                ox7 ox7Var4 = ox7Var3;
                wi wiVar2 = wiVar;
                xi xiVar2 = xiVar;
                boolean g = ck.g(null, null, 0L, 0L, i11, ox7Var4, wiVar2, xiVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, ox7Var4.getValue());
                calendar4.set(11, wiVar2.getValue());
                calendar4.set(12, xiVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                akVar.s((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr6[0]);
                ((vy0) xhdVar.a).w0.run();
            }
        });
        vy0 vy0Var2 = (vy0) xhdVar.a;
        vy0Var2.N = frameLayout2;
        vy0Var2.show();
        vy0Var2.setOnDismissListener(new pg(runnable, zArr5));
        vy0Var2.o0(i10);
        vy0Var2.G(i10);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            t7Var3 = t7Var2;
            i5 = 1;
            ca9Var = ca9Var2;
            vy0Var = vy0Var2;
            textView3.setOnClickListener(new rh(frameLayout, ewbVar, vy0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (bf7) r8));
        } else {
            vy0Var = vy0Var2;
            t7Var3 = t7Var2;
            i5 = 1;
            ca9Var = ca9Var2;
        }
        final xl5[] xl5VarArr = new xl5[i5];
        final vy0 vy0Var3 = vy0Var;
        final boolean[] zArr7 = zArr3;
        ca9Var.setOnClickListener(new View.OnClickListener() { // from class: qe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr8 = zArr7;
                byte b2 = 0;
                boolean z3 = zArr8[0];
                zArr8[0] = !z3;
                z99 z99Var2 = z99Var;
                int i11 = z99Var2.b0;
                if (z3) {
                    if (i11 < 40) {
                        z99Var2.I(40);
                    }
                    z99Var2.L(80);
                    z99Var2.start();
                } else {
                    if (i11 >= 40) {
                        z99Var2.I(0);
                    }
                    z99Var2.L(40);
                    z99Var2.start();
                }
                xl5[] xl5VarArr2 = xl5VarArr;
                xl5 xl5Var = xl5VarArr2[0];
                if (xl5Var != null) {
                    xl5Var.f(true);
                    xl5VarArr2[0] = null;
                }
                li7 s1 = li7.s1(djc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = li7.s1(djc.t0).M0(Long.valueOf(-j6));
                xl5 xl5Var2 = new xl5(context, 3);
                xl5VarArr2[0] = xl5Var2;
                xl5Var2.s();
                xl5Var2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                xl5Var2.r(20.0f);
                xl5Var2.t(am.M(12.0f), am.M(4.0f), jwb.r1(0.25f, -16777216));
                if (ve2.V(M02)) {
                    M0 = jh6.M0(zArr8[0] ? 2131745510 : 2131745514, null);
                } else if (M02 != null || X12 == null) {
                    M0 = jh6.M0(zArr8[0] ? 2131745508 : 2131745512, null);
                } else if (j6 == j4) {
                    M0 = jh6.M0(zArr8[0] ? 2131745507 : 2131745511, null);
                } else {
                    M0 = jh6.a0(null, null, zArr8[0] ? 2131745509 : 2131745513, rjc.l(X12));
                }
                xl5Var2.u(M0);
                xl5Var2.d = 5000L;
                xl5Var2.o(1.0f, -((t7Var3 != null ? 42 : -8) + 20));
                xl5Var2.r0 = new nh(xl5Var2, b2);
                vy0 vy0Var4 = vy0Var3;
                vy0Var4.b.setClipToPadding(false);
                vy0Var4.b.setClipChildren(false);
                vy0Var4.b.addView(xl5Var2, b1f.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                xl5Var2.w();
            }
        });
        return xhdVar;
    }

    public static xhd I(Context context, long j, ak akVar, ewb ewbVar) {
        return H(context, j, -1L, 0, false, akVar, null, new zj(ewbVar), ewbVar);
    }

    public static void J(Context context, long j, ak akVar) {
        H(context, j, -1L, 0, false, akVar, null, new zj(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, ewb ewbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        if (str == null) {
            str = jh6.M0(R.string.AppName, null);
        }
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        ceVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(str3, new ne(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ce M(Context context, ewb ewbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        ceVar.U = charSequence;
        alertDialog$Builder.j(str2, new ne(runnable, (byte) 4));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        return ceVar;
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, ewb ewbVar, xk7 xk7Var) {
        ewb b1 = jwb.b1(ewbVar);
        Activity X = am.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        ce[] ceVarArr = new ce[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b1, context);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        ceVar.U = str2;
        bk bkVar = new bk(context);
        bkVar.setTextSize(1, 16.0f);
        int i2 = jwb.j5;
        hxb.X(bkVar, i2, b1);
        hxb.D(bkVar, jwb.Mi, b1);
        bkVar.setHint(str3);
        bkVar.setFocusable(true);
        bkVar.setInputType(147457);
        bkVar.setImeOptions(6);
        bkVar.setMaxLines(10);
        bkVar.setPadding(am.M(16.0f), am.M(11.0f), am.M(16.0f), am.M(11.0f));
        bkVar.setCursorWidth(1.5f);
        bkVar.B(jwb.q6, b1);
        if (str4 != null) {
            bkVar.setText(str4);
        }
        bkVar.setOnEditorActionListener(new uf(bkVar, i, xk7Var, ceVarArr, currentFocus, (byte) 0));
        bkVar.addTextChangedListener(new zi(i, bkVar));
        ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.r1(0.06f, jwb.w0(i2, b1)));
        dxb K = hxb.K(0.06f, i2);
        bkVar.setBackground(b0);
        hxb.j(bkVar, b0, K, null, b1);
        LinearLayout j = gp9.j(context, 1);
        j.addView(bkVar, b1f.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        ceVar.a = Math.min(am.M(320.0f), (am.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new vf(bkVar, i, xk7Var, b));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new e((byte) 19));
        ceVarArr[0] = ceVar;
        if (eVar != null) {
            am.X2(X, eVar.getClassGuid());
        }
        ce ceVar2 = ceVarArr[0];
        ceVar2.k0 = false;
        ceVar2.setOnDismissListener(new wf(bkVar, eVar, X, b));
        ceVarArr[0].setOnShowListener(new xf(bkVar, b));
        ceVarArr[0].show();
        bkVar.setSelection(bkVar.getText().length());
    }

    public static void P(Context context, e eVar, ewb ewbVar, xk7 xk7Var) {
        O(context, eVar, jh6.M0(2131744375, null), jh6.M0(2131744382, null), jh6.M0(2131744356, null), null, 12, jh6.M0(2131751712, null), ewbVar, xk7Var);
    }

    public static xhd Q(Context context, long j, final ak akVar, ewb ewbVar, int i) {
        int i2;
        int i3;
        int x0 = jwb.x0(null, jwb.j5, false);
        int x02 = jwb.x0(null, jwb.h5, false);
        jwb.x0(null, jwb.yj, false);
        jwb.x0(null, jwb.Cj, false);
        jwb.x0(null, jwb.E8, false);
        jwb.x0(null, jwb.G8, false);
        int i4 = jwb.i6;
        jwb.x0(null, i4, false);
        int x03 = jwb.x0(null, jwb.Hi, false);
        int x04 = jwb.x0(null, jwb.Di, false);
        jwb.x0(null, jwb.Fi, false);
        if (context == null) {
            return null;
        }
        final xhd xhdVar = new xhd(context, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        final ox7 ox7Var = new ox7(context, ewbVar);
        ox7Var.setTextColor(x0);
        ox7Var.setTextOffset(am.M(10.0f));
        ox7Var.setItemCount(5);
        final uj ujVar = new uj(context, ewbVar);
        ujVar.setWrapSelectorWheel(true);
        ujVar.setAllItemsCount(24);
        ujVar.setItemCount(5);
        ujVar.setTextColor(x0);
        ujVar.setTextOffset(-am.M(10.0f));
        final vj vjVar = new vj(context, ewbVar);
        vjVar.setWrapSelectorWheel(true);
        vjVar.setAllItemsCount(60);
        vjVar.setItemCount(5);
        vjVar.setTextColor(x0);
        vjVar.setTextOffset(-am.M(34.0f));
        ti tiVar = new ti(context, ox7Var, ujVar, vjVar, (byte) 7);
        tiVar.setOrientation(1);
        LinearLayout j2 = gp9.j(context, 1);
        tiVar.addView(j2, b1f.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(i == 1 ? 2131743946 : 2131746753, null));
        textView.setTextColor(x0);
        ku2.s(textView, 1, 20.0f);
        j2.addView(textView, b1f.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new r8((byte) 2));
        TextView textView2 = new TextView(context);
        hxb.X(textView2, jwb.z6, ewbVar);
        ku2.q(14.0f, 1, 2131746752, textView2, null);
        j2.addView(textView2, b1f.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new r8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        tiVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        su2 su2Var = li7.s1(djc.t0).n4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = su2Var.g(timeUnit) << 1;
        final long g2 = li7.s1(djc.t0).n4.j.g(timeUnit) - 86400;
        final zb zbVar = new zb(context, (byte) 8);
        linearLayout.addView(ox7Var, b1f.l(0.5f, 0, ru7.s4));
        ox7Var.setMinValue(0);
        ox7Var.setMaxValue(365);
        ox7Var.setWrapSelectorWheel(false);
        ox7Var.setFormatter(new se(i5, (byte) 1));
        final int i6 = i == 1 ? 5 : 3;
        mx7 mx7Var = new mx7() { // from class: ng
            @Override // mx7
            public final void i(ox7 ox7Var2, int i7) {
                ck.g(zb.this, null, g, g2, i6, ox7Var, ujVar, vjVar);
            }
        };
        ox7Var.setOnValueChangedListener(mx7Var);
        ujVar.setMinValue(0);
        ujVar.setMaxValue(23);
        linearLayout.addView(ujVar, b1f.l(0.2f, 0, ru7.s4));
        ujVar.setFormatter(new e((byte) 23));
        ujVar.setOnValueChangedListener(mx7Var);
        vjVar.setMinValue(0);
        vjVar.setMaxValue(59);
        vjVar.setValue(0);
        vjVar.setFormatter(new e((byte) 24));
        linearLayout.addView(vjVar, b1f.l(0.3f, 0, ru7.s4));
        vjVar.setOnValueChangedListener(mx7Var);
        if (j <= 0 || j == 2147483646) {
            i2 = x02;
            i3 = i4;
        } else {
            long j3 = 1000 * j;
            i2 = x02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                vjVar.setValue(calendar.get(12));
                ujVar.setValue(calendar.get(11));
                ox7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(zbVar, null, g, g2, i6, ox7Var, ujVar, vjVar);
        zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        zbVar.setGravity(17);
        zbVar.setTextColor(x03);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(am.o());
        zbVar.setBackground(awb.e(x04, 8.0f));
        tiVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i6;
        zbVar.setOnClickListener(new View.OnClickListener() { // from class: og
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i7;
                ox7 ox7Var2 = ox7Var;
                uj ujVar2 = ujVar;
                vj vjVar2 = vjVar;
                boolean g3 = ck.g(null, null, j4, j5, b, ox7Var2, ujVar2, vjVar2);
                long epochMilli = LocalDate.now().plusDays(ox7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, ujVar2.getValue());
                calendar2.set(12, vjVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                akVar.s((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((vy0) xhdVar.a).w0.run();
            }
        });
        n7f.b(zbVar, 0.02f, 1.2f);
        zb zbVar2 = new zb(context, (byte) 9);
        zbVar2.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        zbVar2.setGravity(17);
        zbVar2.setText(jh6.M0(i == 1 ? 2131748198 : 2131746750, null));
        zbVar2.setTextColor(x04);
        zbVar2.setTextSize(1, 14.0f);
        int M = am.M(8.0f);
        int i8 = jwb.d6;
        int x05 = jwb.x0(null, i8, false);
        int x06 = jwb.x0(null, i3, false);
        pg0 i0 = jwb.i0(M, M, M, M, x05, x06, x06);
        dxb M2 = hxb.M(i8);
        dxb M3 = hxb.M(i3);
        zbVar2.setBackground(i0);
        hxb.j(zbVar2, i0, M2, M3, null);
        tiVar.addView(zbVar2, b1f.t(-1, 48, 83, 16, 0, 16, 16));
        zbVar2.setOnClickListener(new c0(zArr, akVar, xhdVar, (byte) 3));
        n7f.b(zbVar2, 0.02f, 1.2f);
        vy0 vy0Var = (vy0) xhdVar.a;
        vy0Var.N = tiVar;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(zArr));
        vy0Var.o0(i2);
        vy0Var.G(i2);
        return xhdVar;
    }

    public static ce R(e eVar, ewb ewbVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        hc6 hc6Var = new hc6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(jh6.M0(2131753970, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new oj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        hc6Var.setText(spannableString);
        hc6Var.setTextSize(1, 16.0f);
        hxb.G(hc6Var, jwb.k5, ewbVar);
        hxb.C(hc6Var, jwb.l5, ewbVar);
        hc6Var.setPadding(am.M(23.0f), 0, am.M(23.0f), 0);
        hc6Var.setMovementMethod(new wl(b));
        hxb.X(hc6Var, jwb.j5, ewbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, eVar.getParentActivity());
        alertDialog$Builder.n(hc6Var);
        String M0 = jh6.M0(2131753971, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.j(jh6.M0(2131753969, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        return ceVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, ewb ewbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        alertDialog$Builder.a.S = jh6.M0(2131748314, null);
        ox7 ox7Var = new ox7(context, null);
        ox7Var.setMinValue(0);
        ox7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            ox7Var.setValue(i);
        } else if (i == 30) {
            ox7Var.setValue(16);
        } else if (i == 60) {
            ox7Var.setValue(17);
        } else if (i == 3600) {
            ox7Var.setValue(18);
        } else if (i == 86400) {
            ox7Var.setValue(19);
        } else if (i == 604800) {
            ox7Var.setValue(20);
        } else if (i == 0) {
            ox7Var.setValue(0);
        }
        ox7Var.setFormatter(new ug((byte) 8));
        alertDialog$Builder.n(ox7Var);
        alertDialog$Builder.g(jh6.M0(2131751313, null), new o(encryptedChat, ox7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, iwb iwbVar, hwb hwbVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        bk bkVar = new bk(parentActivity);
        String str2 = null;
        bkVar.setBackground(null);
        hxb.F(bkVar, jwb.u5, jwb.v5, jwb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = jh6.M0(2131747985, null);
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131751712, null), new sma((byte) 1));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(am.V2(jh6.M0(2131751073, null)));
        } else {
            textView.setText(jh6.M0(2131751074, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(am.M(23.0f), am.M(12.0f), am.M(23.0f), am.M(6.0f));
        int i3 = jwb.j5;
        hxb.X(textView, i3, null);
        linearLayout.addView(textView, b1f.o(-1, -2));
        bkVar.setTextSize(1, 16.0f);
        hxb.X(bkVar, i3, null);
        bkVar.setMaxLines(1);
        bkVar.setLines(1);
        bkVar.setInputType(16385);
        bkVar.setGravity(51);
        bkVar.setSingleLine(true);
        bkVar.setImeOptions(6);
        bkVar.B(jwb.G6, null);
        bkVar.setCursorSize(am.M(20.0f));
        bkVar.setCursorWidth(1.5f);
        bkVar.setPadding(0, am.M(4.0f), 0, 0);
        linearLayout.addView(bkVar, b1f.t(-1, 36, 51, 24, 6, 24, 0));
        bkVar.setOnEditorActionListener(new fi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        j10.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        j10.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        j10.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        j10.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        j10.r(16711680, hashMap, "Red", 16711807, "Rose");
        j10.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        j10.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        j10.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        j10.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        j10.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        j10.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        j10.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        j10.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        j10.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        j10.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        j10.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        j10.r(65280, hashMap, "Green", 43115, "Jade");
        j10.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        j10.r(776785, hashMap, "Malachite", 10026904, "Mint");
        j10.r(11394989, hashMap, "Moss", 3234721, "Azure");
        j10.r(ru7.d4, hashMap, "Blue", 18347, "Cobalt");
        j10.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        j10.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        j10.r(128, hashMap, "Navy", 3101086, "Sapphire");
        j10.r(7788522, hashMap, "Sky", 32896, "Teal");
        j10.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        j10.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        j10.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        j10.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        j10.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        j10.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        j10.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        j10.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        j10.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        j10.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        j10.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        j10.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        j10.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        j10.r(15653316, hashMap, "Almond", 16776656, "Cream");
        j10.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        j10.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        j10.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        j10.r(16777215, hashMap, "White", 8421504, "Gray");
        j10.r(0, hashMap, "Black", 15266260, "Chrome");
        j10.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        j10.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        j10.r(2499381, hashMap, "Steel", 5220413, "Apple");
        j10.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        j10.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        hwb i4 = hwbVar == null ? jwb.C0().i(false) : hwbVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = am.q(jwb.r0())[0];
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
            str = xz6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        bkVar.setText(str);
        bkVar.setSelection(bkVar.length());
        xf xfVar = new xf(bkVar, b);
        ce ceVar = alertDialog$Builder.a;
        ceVar.setOnShowListener(xfVar);
        eVar.showDialog(ceVar);
        bkVar.requestFocus();
        ceVar.d(-1).setOnClickListener(new gi(eVar, bkVar, hwbVar, iwbVar, ceVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, xkc xkcVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int x0 = jwb.x0(null, jwb.j5, false);
        int x02 = jwb.x0(null, jwb.h5, false);
        jwb.x0(null, jwb.yj, false);
        jwb.x0(null, jwb.Cj, false);
        jwb.x0(null, jwb.E8, false);
        jwb.x0(null, jwb.G8, false);
        jwb.x0(null, jwb.i6, false);
        jwb.x0(null, jwb.Hi, false);
        jwb.x0(null, jwb.Di, false);
        jwb.x0(null, jwb.Fi, false);
        final byte b2 = 1;
        vy0 i4 = zr8.i(activity, false, 1, null);
        i4.u0 = false;
        si siVar = new si(activity, null);
        ti tiVar = new ti(activity, siVar);
        tiVar.setOrientation(0);
        tiVar.setWeightSum(1.0f);
        siVar.setAllItemsCount(24);
        siVar.setItemCount(5);
        siVar.setTextColor(x0);
        siVar.setGravity(5);
        siVar.setTextOffset(-am.M(12.0f));
        ui uiVar = new ui(activity, null);
        uiVar.setWrapSelectorWheel(true);
        uiVar.setAllItemsCount(60);
        uiVar.setItemCount(5);
        uiVar.setTextColor(x0);
        uiVar.setGravity(3);
        uiVar.setTextOffset(am.M(12.0f));
        final ch chVar = new ch(i2, i3, siVar, uiVar, i, tiVar);
        tiVar.addView(siVar, b1f.l(0.5f, 0, ru7.s4));
        siVar.setFormatter(new ug((byte) 9));
        siVar.setOnValueChangedListener(new mx7() { // from class: dh
            @Override // mx7
            public final void i(ox7 ox7Var, int i5) {
                byte b3 = b;
                ch chVar2 = chVar;
                switch (b3) {
                    case 0:
                        chVar2.a(Boolean.TRUE);
                        break;
                    default:
                        chVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        tiVar.addView(uiVar, b1f.l(0.5f, 0, ru7.s4));
        uiVar.setFormatter(new ug((byte) 10));
        uiVar.setOnValueChangedListener(new mx7() { // from class: dh
            @Override // mx7
            public final void i(ox7 ox7Var, int i5) {
                byte b3 = b2;
                ch chVar2 = chVar;
                switch (b3) {
                    case 0:
                        chVar2.a(Boolean.TRUE);
                        break;
                    default:
                        chVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        chVar.a(Boolean.FALSE);
        vi viVar = new vi(activity, siVar, uiVar);
        viVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(x0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 8));
        viVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        viVar.addView(tiVar, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        l61 l61Var = new l61(null, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(jh6.M0(2131745322, null), false, true);
        l61Var.setOnClickListener(new g5(r1, b2));
        viVar.addView(l61Var, b1f.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = viVar;
        i4.show();
        i4.setOnDismissListener(new wf(xkcVar, siVar, uiVar, b2));
        i4.o0(x02);
        i4.G(x02);
        vy0[] vy0VarArr = {i4};
    }

    public static ce V(Activity activity, final long j, final long j2, String str, final Runnable runnable, ewb ewbVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = li7.s1(djc.t0).Z3;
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
            strArr = new String[]{jh6.M0(2131743187, null), jh6.M0(2131745016, null), jh6.M0(2131748450, null), jh6.M0(2131743186, null)};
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
            strArr = new String[]{jh6.M0(2131743186, null), jh6.M0(2131743187, null), jh6.M0(2131745016, null), jh6.M0(2131748450, null), jh6.M0(2131747479, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout l = ku2.l(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            ha9 ha9Var = new ha9(activity, ewbVar);
            ha9Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
            ha9Var.setTag(Integer.valueOf(i3));
            a(ha9Var, jwb.g7, jwb.E5, ewbVar);
            ha9Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            l.addView(ha9Var);
            ha9Var.setOnClickListener(new View.OnClickListener() { // from class: ig
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = li7.s1(djc.t0).Z3.edit();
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
                        pw7.n(djc.t0).f(j3, j2);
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
                            pw7.n(djc.t0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            pw7.n(djc.t0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = djc.t0;
                            if (equals) {
                                pw7.n(i6).g(4);
                            } else {
                                pw7.n(i6).g(1);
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
        String M0 = jh6.M0(2131743188, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(jh6.M0(2131752564, null), null);
        return ceVar;
    }

    public static ce W(Context context, ewb ewbVar, String[] strArr, int i, String str, String str2, tv2 tv2Var) {
        ewb ewbVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    ewbVar2 = ewbVar;
                    z = true;
                    break;
                }
            }
        }
        ewbVar2 = ewbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, context);
        int i2 = jwb.L5;
        alertDialog$Builder.l(i, 72, jwb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder V2 = am.V2(str);
        ce ceVar = alertDialog$Builder.a;
        ceVar.U = V2;
        alertDialog$Builder.j(jh6.M0(z ? 2131746958 : 2131752884, null), new tg(z, (Object) context, (Object) atomicBoolean, (Object) tv2Var, (byte) 0));
        alertDialog$Builder.g(jh6.M0(2131752879, null), new o(atomicBoolean, tv2Var, (byte) 6));
        ceVar.setOnDismissListener(new ag(atomicBoolean, tv2Var, b));
        return ceVar;
    }

    public static void X(int i, long j, int i2, xkc xkcVar) {
        Y(i, j, i2, xkcVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, xkc xkcVar, long j2) {
        ewb e83Var;
        ewb ewbVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long M1 = li7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = fi3.j(li7.s1(i).P2(j));
        }
        long j3 = i2 * M1;
        o5b.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            xkcVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = M1;
        final ve veVar = new ve(i, j3, j, xkcVar, j4, (byte) 1);
        if (j4 <= li7.s1(i).a4.getLong(zr8.n(j, "ask_paid_message_", "_price"), 0L)) {
            veVar.run();
            return true;
        }
        Activity v0 = am.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                ewbVar = null;
                String r = fi3.r(i, j);
                if (ve2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) am.V2(jh6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, jh6.M0(2131748281, null), spannableStringBuilder, jh6.M0(2131748294, null), jh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new xkc() { // from class: ff
                    @Override // xkc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = li7.s1(i4).a4.edit();
                            long j5 = j;
                            edit.putLong(zr8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            o5b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        am.f3(veVar);
                    }
                }, ewbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                e83Var = S.getResourceProvider();
                ewbVar = e83Var;
                String r2 = fi3.r(i, j);
                if (ve2.o0(i, j)) {
                    r2 = zr4.i(i, j);
                } else if (S instanceof hw1) {
                    hw1 hw1Var = (hw1) S;
                    if (hw1Var.v4 && hw1Var.a() == j && (chat = hw1Var.u4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = fi3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) am.V2(jh6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) am.V2(jh6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) am.V2(jh6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) am.V2(jh6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, jh6.M0(2131748281, null), spannableStringBuilder2, jh6.M0(2131748294, null), jh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new xkc() { // from class: ff
                            @Override // xkc
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = li7.s1(i4).a4.edit();
                                    long j5 = j;
                                    edit.putLong(zr8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    o5b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                am.f3(veVar);
                            }
                        }, ewbVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) am.V2(jh6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, jh6.M0(2131748281, null), spannableStringBuilder22, jh6.M0(2131748294, null), jh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new xkc() { // from class: ff
                    @Override // xkc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = li7.s1(i4).a4.edit();
                            long j5 = j;
                            edit.putLong(zr8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            o5b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        am.f3(veVar);
                    }
                }, ewbVar, true);
                return true;
            }
        }
        e83Var = new e83();
        ewbVar = e83Var;
        String r22 = fi3.r(i, j);
        if (ve2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) am.V2(jh6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, jh6.M0(2131748281, null), spannableStringBuilder222, jh6.M0(2131748294, null), jh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new xkc() { // from class: ff
            @Override // xkc
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = li7.s1(i4).a4.edit();
                    long j5 = j;
                    edit.putLong(zr8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    o5b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                am.f3(veVar);
            }
        }, ewbVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, xkc xkcVar) {
        ewb e83Var;
        ewb ewbVar;
        if (arrayList.isEmpty()) {
            xkcVar.a(new HashMap());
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
            long M1 = li7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = fi3.j(li7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            o5b.v(i, false).P.put(l, Integer.valueOf(i2));
            if (M1 > j3) {
                i5++;
            }
            if (M1 > j3 && z && li7.s1(i).a4.getLong(zr8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            xkcVar.a(hashMap);
            return false;
        }
        Activity v0 = am.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                ewbVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) am.V2(jh6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) am.V2(jh6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', jh6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, jh6.M0(2131748281, null), spannableStringBuilder, jh6.M0(2131748294, null), jh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ef(i, max, ewbVar, xkcVar, v0, arrayList, hashMap), ewbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                e83Var = S.getResourceProvider();
                ewbVar = e83Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) am.V2(jh6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) am.V2(jh6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', jh6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, jh6.M0(2131748281, null), spannableStringBuilder2, jh6.M0(2131748294, null), jh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ef(i, max, ewbVar, xkcVar, v0, arrayList, hashMap), ewbVar, true);
                return true;
            }
        }
        e83Var = new e83();
        ewbVar = e83Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) am.V2(jh6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) am.V2(jh6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', jh6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, jh6.M0(2131748281, null), spannableStringBuilder22, jh6.M0(2131748294, null), jh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ef(i, max, ewbVar, xkcVar, v0, arrayList, hashMap), ewbVar, true);
        return true;
    }

    public static void a(ha9 ha9Var, int i, int i2, ewb ewbVar) {
        for (int i3 = 0; i3 < ha9Var.getChildCount(); i3++) {
            View childAt = ha9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                hxb.O((RadioButton) childAt, i, i2, ewbVar);
                return;
            }
        }
        ha9Var.a(jwb.w0(i, ewbVar), jwb.w0(i2, ewbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = li7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = fi3.j(li7.s1(i).P2(j));
        }
        return M1 > 0 && M1 > li7.s1(i).a4.getLong(zr8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3) {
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
        ox7Var3.setMaxValue(i5);
        ox7Var3.setMinValue(i2);
        int value = ox7Var3.getValue();
        ox7Var2.setMaxValue(value == i5 ? i6 : 11);
        ox7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = ox7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        ox7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        ox7Var.setMinValue(i);
    }

    public static void b0(bk bkVar, ce ceVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            am.w1(bkVar);
            String obj = bkVar.getText().toString();
            int i = jwb.a;
            iwb iwbVar = new iwb();
            iwbVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            iwbVar.a = obj;
            jwb.g0 = jwb.a1(jwb.I.j0);
            iwbVar.F = djc.t0;
            jwb.x1(iwbVar, true, true, false);
            ru7.e().k(ru7.t4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), iwbVar);
            ceVar.dismiss();
            SharedPreferences e1 = li7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), jh6.M0(2131751669, null), 1).show();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public static long c(l61 l61Var, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3, ox7 ox7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((ox7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (ox7Var2.getValue() - 120) % 12);
        ox7Var.setMinValue(1);
        ox7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = ox7Var.getValue();
        int value3 = ox7Var3.getValue();
        int value4 = ox7Var4.getValue();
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
            l61Var.setText(jh6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ce c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null) {
            if ("BALANCE_TOO_LOW".equalsIgnoreCase(str)) {
                final long l = o5b.l(tLObject);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    m = fi3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                    m = fi3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
                    m = fi3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
                    m = fi3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                    m = fi3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                } else {
                    j = 0;
                    if (l > 0) {
                        o5b.v(i, false).n(new Runnable() { // from class: lh
                            @Override // java.lang.Runnable
                            public final void run() {
                                ewb e83Var;
                                Activity v0 = am.v0();
                                e S = LaunchActivity.S();
                                if (!PhotoViewer.r0().V0()) {
                                    if (S == null) {
                                        e83Var = null;
                                    } else if (!S.hasShownSheet()) {
                                        e83Var = S.getResourceProvider();
                                    }
                                    ewb ewbVar = e83Var;
                                    int i2 = i;
                                    long j2 = j;
                                    new i7b(v0, ewbVar, l, 13, fi3.r(i2, j2), new uc((byte) 10), j2).show();
                                }
                                e83Var = new e83();
                                ewb ewbVar2 = e83Var;
                                int i22 = i;
                                long j22 = j;
                                new i7b(v0, ewbVar2, l, 13, fi3.r(i22, j22), new uc((byte) 10), j22).show();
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
                    r0(eVar, jh6.M0(2131749096, null), jh6.M0(2131749097, null), null);
                    return null;
                }
                boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                    long m2 = fi3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    if (m2 >= 0) {
                        str2 = rjc.k(li7.s1(i).X1(Long.valueOf(m2)), true);
                    } else {
                        TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-m2));
                        str2 = M0 != null ? M0.title : "";
                    }
                    r0(eVar == null ? LaunchActivity.Q() : eVar, jh6.M0(2131748266, null), jh6.a0(null, null, 2131748267, str2), null);
                    li7.s1(i).k2(0, m2);
                    return null;
                }
                boolean z2 = tLObject instanceof TLRPC.TL_messages_initHistoryImport;
                if (z2 || (tLObject instanceof TLRPC.TL_messages_checkHistoryImportPeer) || (tLObject instanceof TLRPC.TL_messages_checkHistoryImport) || (tLObject instanceof TLRPC.TL_messages_startHistoryImport)) {
                    TLRPC.InputPeer inputPeer = z2 ? ((TLRPC.TL_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLRPC.TL_messages_startHistoryImport ? ((TLRPC.TL_messages_startHistoryImport) tLObject).peer : null;
                    e Q = eVar == null ? LaunchActivity.Q() : eVar;
                    if (tL_error.text.contains("USER_IS_BLOCKED")) {
                        r0(Q, jh6.M0(2131748983, null), jh6.M0(2131748982, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                        r0(Q, jh6.M0(2131748983, null), jh6.M0(2131748974, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            r0(Q, jh6.M0(2131748983, null), jh6.M0(2131748988, null), null);
                            return null;
                        }
                        r0(Q, jh6.M0(2131748983, null), jh6.M0(2131748989, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                        r0(Q, jh6.M0(2131748983, null), jh6.M0(2131748985, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                        r0(Q, jh6.M0(2131748983, null), jh6.M0(2131748987, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                        r0(Q, jh6.M0(2131748983, null), jh6.M0(2131748984, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                        r0(Q, jh6.M0(2131748983, null), jh6.M0(2131748986, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                        r0(Q, jh6.M0(2131748983, null), jh6.M0(2131748981, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        j0(tL_error.text, Q);
                        return null;
                    }
                    r0(Q, jh6.M0(2131748983, null), jh6.M0(2131751064, null) + "\n" + tL_error.text, null);
                } else {
                    if ((tLObject instanceof TL_account.saveSecureValue) || (tLObject instanceof TL_account.getAuthorizationForm)) {
                        e Q2 = eVar == null ? LaunchActivity.Q() : eVar;
                        if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                            r0(Q2, null, jh6.M0(2131748909, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            r0(Q2, null, jh6.M0(2131750641, null), null);
                            return null;
                        }
                        if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                            u0(Q2.getParentActivity(), jh6.M0(2131743394, null), true);
                            return null;
                        }
                        r0(Q2, null, jh6.M0(2131751064, null) + "\n" + tL_error.text, null);
                        return null;
                    }
                    boolean z3 = tLObject instanceof TLRPC.TL_channels_joinChannel;
                    int i2 = ru7.O0;
                    if (z3 || (tLObject instanceof TLRPC.TL_channels_editAdmin) || (tLObject instanceof TLRPC.TL_channels_inviteToChannel) || (tLObject instanceof TLRPC.TL_messages_addChatUser) || (tLObject instanceof TLRPC.TL_messages_startBot) || (tLObject instanceof TLRPC.TL_channels_editBanned) || (tLObject instanceof TLRPC.TL_messages_editChatDefaultBannedRights) || (tLObject instanceof TLRPC.TL_messages_editChatAdmin) || (tLObject instanceof TLRPC.TL_messages_migrateChat) || (tLObject instanceof TL_phone.inviteToGroupCall)) {
                        String str3 = tL_error.text;
                        if (eVar != null) {
                            if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                return null;
                            }
                            if (eVar.getParentActivity() != null) {
                                eVar.showDialog(new da6(5, i, null, eVar.getParentActivity(), eVar));
                                return null;
                            }
                            if (z3 || (tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                eVar.presentFragment(new j5c(0));
                                return null;
                            }
                            eVar.presentFragment(new j5c(1));
                            return null;
                        }
                        if (str3.equals("PEER_FLOOD")) {
                            ru7.f(i).k(i2, 1);
                            return null;
                        }
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_createChat) {
                            e Q3 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q3.getParentActivity() != null) {
                                    Q3.showDialog(new da6(5, i, null, Q3.getParentActivity(), Q3));
                                    return null;
                                }
                                Q3.presentFragment(new j5c(2));
                                return null;
                            }
                            e eVar2 = Q3;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar2);
                                return null;
                            }
                            e0(tL_error, eVar2, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                            e Q4 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q4.getParentActivity() != null) {
                                    Q4.showDialog(new da6(5, i, null, Q4.getParentActivity(), Q4));
                                    return null;
                                }
                                Q4.presentFragment(new j5c(2));
                                return null;
                            }
                            e eVar3 = Q4;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar3);
                                return null;
                            }
                            e0(tL_error, eVar3, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_messages_editMessage) {
                            if (!tL_error.text.equals("MESSAGE_NOT_MODIFIED")) {
                                if (eVar != null) {
                                    r0(eVar, null, jh6.M0(2131751230, null), null);
                                    return null;
                                }
                                t0(jh6.M0(2131751230, null), null);
                                return null;
                            }
                        } else {
                            if (z || (tLObject instanceof TL_ephemeral.TL_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) || (tLObject instanceof TLRPC.TL_messages_forwardMessages) || (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) || (tLObject instanceof TLRPC.TL_messages_sendScheduledMessages)) {
                                long m3 = z ? fi3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? fi3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TL_ephemeral.TL_sendMessage ? fi3.m(((TL_ephemeral.TL_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendInlineBotResult ? fi3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_forwardMessages ? fi3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLRPC.TL_messages_sendMultiMedia ? fi3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendScheduledMessages ? fi3.m(((TLRPC.TL_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                String str4 = tL_error.text;
                                if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                    String str5 = tL_error.text;
                                    str5.getClass();
                                    switch (str5) {
                                        case "USER_BANNED_IN_CHANNEL":
                                            ru7.f(i).k(i2, 5);
                                            break;
                                        case "PEER_FLOOD":
                                            ru7.f(i).k(i2, 0);
                                            break;
                                        case "SCHEDULE_TOO_MUCH":
                                            t0(jh6.M0(2131748256, null), eVar);
                                            break;
                                    }
                                    return null;
                                }
                                String str6 = tL_error.text;
                                TLRPC.Chat M02 = m3 < 0 ? li7.s1(i).M0(Long.valueOf(-m3)) : null;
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
                                    Method dump skipped, instructions count: 2628
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: ck.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):ce");
                            }

                            public static void d(ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i = 1;
                                int i2 = calendar.get(1);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(5);
                                ox7Var3.setMinValue(i2);
                                int value = ox7Var3.getValue();
                                ox7Var2.setMinValue(value == i2 ? i3 : 0);
                                int value2 = ox7Var2.getValue();
                                if (value == i2 && value2 == i3) {
                                    i = i4;
                                }
                                ox7Var.setMinValue(i);
                            }

                            public static void d0(Context context, ewb ewbVar, String str, TLRPC.WebPage webPage, final xkc xkcVar, y72 y72Var) {
                                Activity X = am.X(context);
                                final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                final ce[] ceVarArr = new ce[1];
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                                String M0 = jh6.M0(2131746811, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = jh6.M0(2131746812, null);
                                final gj gjVar = new gj(context);
                                gjVar.setTextSize(1, 16.0f);
                                int i = jwb.j5;
                                hxb.X(gjVar, i, ewbVar);
                                hxb.D(gjVar, jwb.Mi, ewbVar);
                                gjVar.setHint(jh6.M0(2131746810, null));
                                gjVar.setInputType(17);
                                gjVar.setImeOptions(6);
                                gjVar.setMaxLines(10);
                                gjVar.setSingleLine(false);
                                gjVar.setPadding(am.M(16.0f), am.M(13.0f), am.M(16.0f), am.M(13.0f));
                                gjVar.setCursorWidth(1.5f);
                                gjVar.B(jwb.q6, ewbVar);
                                if (str != null) {
                                    gjVar.setText(str);
                                    gjVar.setSelection(str.length());
                                }
                                gjVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ah
                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                        if (i2 != 6) {
                                            return false;
                                        }
                                        gj gjVar2 = gj.this;
                                        String trim = gjVar2.getText().toString().trim();
                                        if (!(TextUtils.isEmpty(trim) ? false : ck.a.matcher(trim.trim()).matches())) {
                                            am.C3(gjVar2);
                                            return true;
                                        }
                                        xkcVar.a(trim);
                                        ce ceVar2 = ceVarArr[0];
                                        if (ceVar2 != null) {
                                            ceVar2.dismiss();
                                        }
                                        View view = currentFocus;
                                        if (view != null) {
                                            view.requestFocus();
                                        }
                                        return true;
                                    }
                                });
                                ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.r1(0.06f, jwb.w0(i, ewbVar)));
                                dxb K = hxb.K(0.06f, i);
                                gjVar.setBackground(b0);
                                hxb.j(gjVar, b0, K, null, ewbVar);
                                LinearLayout j = gp9.j(context, 1);
                                j.addView(gjVar, b1f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                int i2 = x6d.f;
                                if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                    x6d x6dVar = new x6d(context, ewbVar);
                                    x6dVar.setWebPage(webPage);
                                    j.addView(x6dVar, b1f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                }
                                alertDialog$Builder.b();
                                alertDialog$Builder.n(j);
                                ceVar.a = Math.min(am.M(320.0f), (am.q.x * 85) / 100);
                                alertDialog$Builder.j(jh6.M0(2131751313, null), new o(gjVar, xkcVar, (byte) 8));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), new ug((byte) 7));
                                if (y72Var != null) {
                                    alertDialog$Builder.h(jh6.M0(2131751557, null), new m0(y72Var, (byte) 14));
                                }
                                ceVarArr[0] = ceVar;
                                ceVar.k0 = false;
                                ceVar.setOnDismissListener(new o1(gjVar, (byte) 2));
                                ceVarArr[0].setOnShowListener(new bh(gjVar, b));
                                ceVarArr[0].show();
                                TextView textView = (TextView) ceVarArr[0].d(-3);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, null);
                                }
                            }

                            public static void e(TextView textView, ox7 ox7Var, ej ejVar, fj fjVar) {
                                int value = ox7Var.getValue();
                                int value2 = ejVar.getValue();
                                int value3 = fjVar.getValue();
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
                                textView.setText(jh6.a0(null, null, 2131746832, jh6.a0(null, null, 2131746831, i > 0 ? jh6.G(i, "Days", new Object[0]) : "", i2 > 0 ? jh6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? jh6.G(i3, "Minutes", new Object[0]) : "").trim()));
                            }

                            public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                AlertDialog$Builder alertDialog$Builder;
                                ce ceVar;
                                byte b;
                                if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = jh6.M0(R.string.AppName, null);
                                ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                String str = tL_error.text;
                                str.getClass();
                                b = 1;
                                switch (str) {
                                    case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                        ceVar.U = jh6.M0(2131748485, null);
                                        break;
                                    case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                        ceVar.U = jh6.M0(2131746250, null);
                                        break;
                                    case "USERS_TOO_FEW":
                                        ceVar.U = jh6.M0(2131751707, null);
                                        break;
                                    case "USER_BLOCKED":
                                    case "USER_BOT":
                                    case "USER_ID_INVALID":
                                        if (!z) {
                                            ceVar.U = jh6.M0(2131749119, null);
                                            break;
                                        } else {
                                            ceVar.U = jh6.M0(2131752230, null);
                                            break;
                                        }
                                    case "USER_RESTRICTED":
                                        ceVar.U = jh6.M0(2131743302, null);
                                        break;
                                    case "PEER_FLOOD":
                                        ceVar.U = jh6.M0(2131747788, null);
                                        alertDialog$Builder.g(jh6.M0(2131748058, null), new i6(eVar, b));
                                        break;
                                    case "BOTS_TOO_MUCH":
                                        if (!z) {
                                            ceVar.U = jh6.M0(2131749117, null);
                                            break;
                                        } else {
                                            ceVar.U = jh6.M0(2131752228, null);
                                            break;
                                        }
                                    case "USER_KICKED":
                                    case "CHAT_ADMIN_BAN_REQUIRED":
                                        if (!(tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                            ceVar.U = jh6.M0(2131754470, null);
                                            break;
                                        } else {
                                            ceVar.U = jh6.M0(2131754357, null);
                                            break;
                                        }
                                    case "YOU_BLOCKED_USER":
                                        ceVar.U = jh6.M0(2131742319, null);
                                        break;
                                    case "USER_ADMIN_INVALID":
                                        ceVar.U = jh6.M0(2131754458, null);
                                        break;
                                    case "USERS_TOO_MUCH":
                                        if (!z) {
                                            ceVar.U = jh6.M0(2131749120, null);
                                            break;
                                        } else {
                                            ceVar.U = jh6.M0(2131752231, null);
                                            break;
                                        }
                                    case "ADMINS_TOO_MUCH":
                                        if (!z) {
                                            ceVar.U = jh6.M0(2131749118, null);
                                            break;
                                        } else {
                                            ceVar.U = jh6.M0(2131752229, null);
                                            break;
                                        }
                                    case "CHANNELS_TOO_MUCH":
                                        ceVar.S = jh6.M0(2131752242, null);
                                        if (!(tLObject instanceof TLRPC.TL_channels_createChannel)) {
                                            ceVar.U = jh6.M0(2131752243, null);
                                            break;
                                        } else {
                                            ceVar.U = jh6.M0(2131752244, null);
                                            break;
                                        }
                                    case "USER_CHANNELS_TOO_MUCH":
                                        ceVar.S = jh6.M0(2131752242, null);
                                        ceVar.U = jh6.M0(2131743331, null);
                                        break;
                                    case "USER_NOT_MUTUAL_CONTACT":
                                        if (!z) {
                                            ceVar.U = jh6.M0(2131749116, null);
                                            break;
                                        } else {
                                            ceVar.U = jh6.M0(2131752227, null);
                                            break;
                                        }
                                    case "CHAT_ADMIN_INVITE_REQUIRED":
                                        ceVar.U = jh6.M0(2131754469, null);
                                        break;
                                    case "USER_PRIVACY_RESTRICTED":
                                        if (!z2) {
                                            if (!z) {
                                                ceVar.U = jh6.M0(2131748839, null);
                                                break;
                                            } else {
                                                ceVar.U = jh6.M0(2131748842, null);
                                                break;
                                            }
                                        } else {
                                            ceVar.U = jh6.M0(2131748841, null);
                                            break;
                                        }
                                    case "USER_ALREADY_PARTICIPANT":
                                        ceVar.S = jh6.M0(2131742877, null);
                                        ceVar.U = jh6.M0(2131742947, null);
                                        break;
                                    default:
                                        ceVar.U = jh6.M0(2131751064, null) + "\n" + tL_error.text;
                                        break;
                                }
                                j10.u(null, 2131747489, alertDialog$Builder, null);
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
                                        user = li7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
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
                                am.g3(new ad7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                            }

                            public static ce f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, xkc xkcVar, ewb ewbVar, boolean z) {
                                if (activity == null) {
                                    xkcVar.a(Boolean.FALSE);
                                    return null;
                                }
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
                                byte b2 = 1;
                                ri2[] ri2VarArr = new ri2[1];
                                boolean[] zArr = {false};
                                zb zbVar = new zb(activity, (byte) 10);
                                ru7.i(zbVar);
                                hxb.X(zbVar, jwb.j5, ewbVar);
                                zbVar.setTextSize(1, 16.0f);
                                zbVar.setGravity((jh6.a0 ? 5 : 3) | 48);
                                zbVar.setText(charSequence);
                                li liVar = new li(activity, ri2VarArr, b2);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.H = (byte) 6;
                                alertDialog$Builder.n(liVar);
                                TextView textView = new TextView(activity);
                                ah4.w(textView, jwb.E8, ewbVar, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((jh6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(str);
                                liVar.addView(textView, b1f.d(-1, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                liVar.addView(zbVar, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                if (!TextUtils.isEmpty(charSequence2)) {
                                    ri2 ri2Var = new ri2(1, ewbVar, activity);
                                    ri2VarArr[0] = ri2Var;
                                    int i = jwb.i6;
                                    pg0 f0 = jwb.f0(jwb.w0(i, ewbVar), 7, am.M(12.0f));
                                    dxb M = hxb.M(i);
                                    ri2Var.setBackground(f0);
                                    hxb.j(ri2Var, f0, null, M, ewbVar);
                                    ri2VarArr[0].setMultiline(true);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2VarArr[0].getCheckBoxView().getLayoutParams();
                                    layoutParams.topMargin = 0;
                                    layoutParams.gravity = (jh6.a0 ? 5 : 3) | 16;
                                    ri2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                    ri2VarArr[0].e(charSequence2, "", false, false, false);
                                    ri2VarArr[0].setPadding(jh6.a0 ? am.M(4.0f) : 0, am.M(12.0f), jh6.a0 ? 0 : am.M(4.0f), am.M(12.0f));
                                    liVar.addView(ri2VarArr[0], b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                    ri2VarArr[0].setOnClickListener(new we(zArr, b));
                                }
                                alertDialog$Builder.j(str2, new xe(b, xkcVar, zArr));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                if (z) {
                                    ceVar.V0 = true;
                                }
                                ceVar.show();
                                return ceVar;
                            }

                            public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3) {
                                long j3;
                                int i2;
                                long j4;
                                int i3;
                                int i4;
                                int i5;
                                boolean z;
                                boolean z2;
                                String G;
                                int value = ox7Var.getValue();
                                int value2 = ox7Var2.getValue();
                                int value3 = ox7Var3.getValue();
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
                                ox7Var.setMinValue(0);
                                if (j6 > 0) {
                                    ox7Var.setMaxValue(i3);
                                }
                                int value4 = ox7Var.getValue();
                                ox7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                if (j6 > 0) {
                                    ox7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                }
                                int value5 = ox7Var2.getValue();
                                ox7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                if (j6 > 0) {
                                    ox7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                }
                                int value6 = ox7Var3.getValue();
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
                                    textView.setText(jh6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                }
                                if (textView2 != null) {
                                    int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                    if (i11 > 86400) {
                                        z2 = false;
                                        G = jh6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                    } else {
                                        z2 = false;
                                        z2 = false;
                                        z2 = false;
                                        G = i11 >= 3600 ? jh6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? jh6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : jh6.G(i11, "SecondsSchedule", new Object[0]);
                                    }
                                    if (textView2.getTag() != null) {
                                        z = true;
                                        Object[] objArr = new Object[1];
                                        objArr[z2 ? 1 : 0] = G;
                                        textView2.setText(jh6.a0("VoipChannelScheduleInfo", null, 2131743034, objArr));
                                    } else {
                                        z = true;
                                        Object[] objArr2 = new Object[1];
                                        objArr2[z2 ? 1 : 0] = G;
                                        textView2.setText(jh6.a0("VoipGroupScheduleInfo", null, 2131742913, objArr2));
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
                            /* JADX WARN: Type inference failed for: r14v6, types: [ewb, java.lang.String, ud] */
                            /* JADX WARN: Type inference failed for: r14v7 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r16v3 */
                            /* JADX WARN: Type inference failed for: r17v0, types: [ri2] */
                            /* JADX WARN: Type inference failed for: r23v0, types: [ri2] */
                            /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                            /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r9v0 */
                            /* JADX WARN: Type inference failed for: r9v1 */
                            /* JADX WARN: Type inference failed for: r9v5, types: [ri2[]] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final sk7 sk7Var, ewb ewbVar) {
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
                                ?? alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, eVar.getParentActivity());
                                SharedPreferences sharedPreferences = li7.s1(eVar.getCurrentAccount()).Z3;
                                int i = 1;
                                if (encryptedChat == null) {
                                    j2 = j;
                                    if (!xz6.v("dialog_bar_report", j2, sharedPreferences, false)) {
                                        z2 = false;
                                        ce ceVar = alertDialog$Builder.a;
                                        if (user == null) {
                                            ceVar.S = jh6.a0("BlockUserTitle", null, 2131753671, rjc.k(user, true));
                                            ceVar.U = am.V2(jh6.a0("BlockUserAlert", null, 2131753677, rjc.k(user, true)));
                                            String M02 = jh6.M0(2131753679, null);
                                            int i2 = 2;
                                            r9 = new ri2[2];
                                            int i3 = 0;
                                            ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                            linearLayout.setOrientation(1);
                                            int i4 = 0;
                                            while (i4 < i2) {
                                                if (i4 != 0 || z2) {
                                                    ri2 ri2Var = new ri2(i, ewbVar, eVar.getParentActivity());
                                                    r9[i4] = ri2Var;
                                                    ri2Var.setBackgroundDrawable(jwb.M0(i3));
                                                    r9[i4].setTag(Integer.valueOf(i4));
                                                    if (i4 == 0) {
                                                        r9[i4].e(jh6.M0(2131751461, null), "", true, false, false);
                                                        str2 = M02;
                                                    } else {
                                                        str2 = M02;
                                                        r9[i4].e(jh6.a0("DeleteThisChat", null, 2131751441, new Object[i3]), "", true, false, false);
                                                    }
                                                    byte b = 0;
                                                    r9[i4].setPadding(jh6.a0 ? am.M(16.0f) : am.M(8.0f), 0, jh6.a0 ? am.M(8.0f) : am.M(16.0f), 0);
                                                    linearLayout.addView(r9[i4], b1f.o(-1, -2));
                                                    r9[i4].setOnClickListener(new cf(r9, b));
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
                                                ceVar.S = jh6.M0(2131745856, null);
                                                if (!ve2.T(chat) || chat.megagroup) {
                                                    ceVar.U = jh6.M0(2131745860, null);
                                                } else {
                                                    ceVar.U = jh6.M0(2131745861, null);
                                                }
                                            } else {
                                                ceVar.S = jh6.M0(2131745845, null);
                                                if (chatFull != null) {
                                                    TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                        str = null;
                                                        ceVar.U = am.V2(jh6.a0("ReportUnrelatedGroupText", null, 2131745844, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                    }
                                                }
                                                str = null;
                                                ceVar.U = jh6.M0(2131745843, null);
                                            }
                                            M0 = jh6.M0(2131745886, str);
                                            r9 = str;
                                            r14 = str;
                                        }
                                        final ri2[] ri2VarArr = r9;
                                        final long j3 = j2;
                                        alertDialog$Builder.j(M0, new ud() { // from class: df
                                            @Override // ud
                                            public final void p(ce ceVar2, int i5) {
                                                ri2 ri2Var2;
                                                TLRPC.User user2 = TLRPC.User.this;
                                                k5 k5Var = accountInstance;
                                                if (user2 != null) {
                                                    li7.s1(k5Var.a).u(user2.id);
                                                }
                                                ri2[] ri2VarArr2 = ri2VarArr;
                                                long j4 = j3;
                                                TLRPC.Chat chat2 = chat;
                                                if (ri2VarArr2 == null || ((ri2Var2 = ri2VarArr2[0]) != null && ri2Var2.b())) {
                                                    li7.s1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                }
                                                sk7 sk7Var2 = sk7Var;
                                                if (ri2VarArr2 != null && !ri2VarArr2[1].b()) {
                                                    sk7Var2.a(0);
                                                    return;
                                                }
                                                if (chat2 == null) {
                                                    li7.s1(k5Var.a).V(0, j4, false);
                                                } else if (ve2.r0(chat2)) {
                                                    li7.s1(k5Var.a).V(0, j4, false);
                                                } else {
                                                    int i6 = k5Var.a;
                                                    li7.s1(i6).d0(-j4, li7.s1(i6).X1(Long.valueOf(djc.h(i6).e())));
                                                }
                                                sk7Var2.a(1);
                                            }
                                        });
                                        alertDialog$Builder.g(jh6.M0(2131752564, r14), r14);
                                        eVar.showDialog(ceVar);
                                        textView = (TextView) ceVar.d(-1);
                                        if (textView == null) {
                                            hxb.X(textView, jwb.q7, r14);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    j2 = j;
                                }
                                z2 = true;
                                ce ceVar2 = alertDialog$Builder.a;
                                if (user == null) {
                                }
                                final ri2[] ri2VarArr2 = r9;
                                final long j32 = j2;
                                alertDialog$Builder.j(M0, new ud() { // from class: df
                                    @Override // ud
                                    public final void p(ce ceVar22, int i5) {
                                        ri2 ri2Var2;
                                        TLRPC.User user2 = TLRPC.User.this;
                                        k5 k5Var = accountInstance;
                                        if (user2 != null) {
                                            li7.s1(k5Var.a).u(user2.id);
                                        }
                                        ri2[] ri2VarArr22 = ri2VarArr2;
                                        long j4 = j32;
                                        TLRPC.Chat chat2 = chat;
                                        if (ri2VarArr22 == null || ((ri2Var2 = ri2VarArr22[0]) != null && ri2Var2.b())) {
                                            li7.s1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                        }
                                        sk7 sk7Var2 = sk7Var;
                                        if (ri2VarArr22 != null && !ri2VarArr22[1].b()) {
                                            sk7Var2.a(0);
                                            return;
                                        }
                                        if (chat2 == null) {
                                            li7.s1(k5Var.a).V(0, j4, false);
                                        } else if (ve2.r0(chat2)) {
                                            li7.s1(k5Var.a).V(0, j4, false);
                                        } else {
                                            int i6 = k5Var.a;
                                            li7.s1(i6).d0(-j4, li7.s1(i6).X1(Long.valueOf(djc.h(i6).e())));
                                        }
                                        sk7Var2.a(1);
                                    }
                                });
                                alertDialog$Builder.g(jh6.M0(2131752564, r14), r14);
                                eVar.showDialog(ceVar2);
                                textView = (TextView) ceVar2.d(-1);
                                if (textView == null) {
                                }
                            }

                            public static boolean h(Context context, int i, long j, boolean z) {
                                TLRPC.Chat M0;
                                if (!fi3.y(j) || (M0 = li7.s1(i).M0(Long.valueOf(-j))) == null || !M0.slowmode_enabled || ve2.N(M0)) {
                                    return false;
                                }
                                if (!z) {
                                    TLRPC.ChatFull N0 = li7.s1(i).N0(M0.id);
                                    if (N0 == null) {
                                        N0 = zk7.a0(i).F0(M0.id, ve2.T(M0), new CountDownLatch(1), false, false, 0);
                                    }
                                    if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    return false;
                                }
                                K(context, M0.title, jh6.M0(2131744952, null)).o();
                                return true;
                            }

                            public static void h0(hw1 hw1Var, ca7 ca7Var, long j, ewb ewbVar, pn1 pn1Var) {
                                if (hw1Var.getParentActivity() == null || ca7Var == null) {
                                    return;
                                }
                                k5 accountInstance = hw1Var.getAccountInstance();
                                TLRPC.User X1 = j > 0 ? li7.s1(accountInstance.a).X1(Long.valueOf(j)) : null;
                                TLRPC.Chat M0 = j < 0 ? li7.s1(accountInstance.a).M0(Long.valueOf(-j)) : null;
                                if (X1 == null && M0 == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, hw1Var.getParentActivity());
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.N0 = false;
                                ceVar.O = new o1(pn1Var, (byte) 3);
                                ceVar.S = jh6.M0(2131753678, null);
                                byte b = 1;
                                if (X1 != null) {
                                    ceVar.U = am.V2(jh6.a0("BlockUserReplyAlert", null, 2131753672, rjc.k(X1, true)));
                                } else {
                                    ceVar.U = am.V2(jh6.a0("BlockUserReplyAlert", null, 2131753672, M0.title));
                                }
                                LinearLayout linearLayout = new LinearLayout(hw1Var.getParentActivity());
                                linearLayout.setOrientation(1);
                                ri2[] ri2VarArr = {new ri2(1, ewbVar, hw1Var.getParentActivity())};
                                ri2VarArr[0].setBackgroundDrawable(jwb.M0(false));
                                ri2VarArr[0].setTag(0);
                                ri2VarArr[0].e(jh6.M0(2131751461, null), "", true, false, false);
                                ri2VarArr[0].setPadding(jh6.a0 ? am.M(16.0f) : am.M(8.0f), 0, jh6.a0 ? am.M(8.0f) : am.M(16.0f), 0);
                                linearLayout.addView(ri2VarArr[0], b1f.o(-1, -2));
                                ri2VarArr[0].setOnClickListener(new cf(ri2VarArr, b));
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(jh6.M0(2131753681, null), new di(X1, accountInstance, hw1Var, M0, ca7Var, ri2VarArr, ewbVar));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                hw1Var.showDialog(ceVar);
                                TextView textView = (TextView) ceVar.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, null);
                                }
                            }

                            public static ce i(Activity activity, yj yjVar) {
                                if (djc.c() < 2) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                ce ceVar = alertDialog$Builder.a;
                                ed edVar = ceVar.J0;
                                ce[] ceVarArr = new ce[1];
                                LinearLayout l = ku2.l(activity, 1);
                                int i = 0;
                                while (true) {
                                    byte b = 4;
                                    if (i >= 4) {
                                        ceVar.S = jh6.M0(2131745321, null);
                                        alertDialog$Builder.n(l);
                                        alertDialog$Builder.j(jh6.M0(2131752564, null), null);
                                        ceVarArr[0] = ceVar;
                                        return ceVar;
                                    }
                                    if (djc.h(i).f() != null) {
                                        l5 l5Var = new l5(activity, false);
                                        l5Var.f = i;
                                        TLRPC.User f = djc.h(i).f();
                                        zc0 zc0Var = l5Var.e;
                                        zc0Var.q(f);
                                        l5Var.a.l(px2.m(0, f.first_name, f.last_name), false);
                                        lf0 lf0Var = l5Var.c;
                                        lf0Var.getImageReceiver().d = i;
                                        lf0Var.g(f, zc0Var);
                                        l5Var.d.setVisibility(4);
                                        l5Var.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
                                        l5Var.setBackgroundDrawable(jwb.M0(false));
                                        l.addView(l5Var, b1f.o(-1, 50));
                                        l5Var.setOnClickListener(new c0(ceVarArr, edVar, yjVar, b));
                                    }
                                    i++;
                                }
                            }

                            public static void i0(Context context, int i, long j) {
                                vy0 h = gp9.h(1, null, context, false);
                                LinearLayout j2 = gp9.j(context, 1);
                                j2.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(8.0f));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.setClipChildren(false);
                                frameLayout.setClipToPadding(false);
                                j2.addView(frameLayout, b1f.t(-1, 92, 17, 0, 0, 0, 0));
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                ImageView imageView = new ImageView(context);
                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                imageView.setImageResource(R.drawable.story_link);
                                imageView.setScaleX(2.0f);
                                imageView.setScaleY(2.0f);
                                frameLayout2.addView(imageView, b1f.e(-1, -1, 17));
                                int M = am.M(80.0f);
                                int i2 = jwb.Di;
                                ShapeDrawable K = jwb.K(M, jwb.x0(null, i2, false));
                                dxb M2 = hxb.M(i2);
                                frameLayout2.setBackground(K);
                                hxb.j(frameLayout2, K, M2, null, null);
                                frameLayout.addView(frameLayout2, b1f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                TextView textView = new TextView(context);
                                int i3 = jwb.G6;
                                ah4.w(textView, i3, null, 1, 20.0f);
                                textView.setText(jh6.M0(2131752599, null));
                                textView.setGravity(17);
                                TextView m = zr8.m(j2, textView, b1f.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                hxb.X(m, i3, null);
                                m.setTextSize(1, 14.0f);
                                gp9.r(null, null, 2131752600, new Object[]{fi3.k(i, j)}, m);
                                m.setGravity(17);
                                j2.addView(m, b1f.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                l61 l61Var = new l61(null, context, true);
                                l61Var.i(jh6.M0(2131752601, null), false, true);
                                j2.addView(l61Var, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                h.N = j2;
                                l61Var.setOnClickListener(new ci(i, l61Var, h, j));
                                h.F();
                                h.show();
                            }

                            public static ce j(Context context, ewb ewbVar) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                                String M0 = jh6.M0(2131754228, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.U = M0;
                                int i = jwb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_apk, 72, jwb.x0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.j(jh6.M0(2131746958, null), new jh(context, (byte) 0));
                                alertDialog$Builder.g(jh6.M0(2131751731, null), null);
                                return ceVar;
                            }

                            public static void j0(String str, e eVar) {
                                if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                int intValue = Utilities.z(str).intValue();
                                String G = intValue < 60 ? jh6.G(intValue, "Seconds", new Object[0]) : jh6.G(intValue / 60, "Minutes", new Object[0]);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = jh6.M0(R.string.AppName, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = jh6.a0("FloodWaitTime", null, 2131750640, G);
                                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                eVar.showDialog(ceVar, true, null);
                            }

                            public static void k(Context context, ewb ewbVar, ak akVar) {
                                int x0;
                                int x02;
                                int x03;
                                int x04;
                                int x05;
                                if (context == null) {
                                    return;
                                }
                                boolean z = false;
                                int i = jwb.j5;
                                if (ewbVar != null) {
                                    x0 = ewbVar.g(i);
                                    x02 = ewbVar.g(jwb.h5);
                                    ewbVar.g(jwb.yj);
                                    ewbVar.g(jwb.Cj);
                                    ewbVar.g(jwb.E8);
                                    ewbVar.g(jwb.G8);
                                    ewbVar.g(jwb.i6);
                                    x03 = ewbVar.g(jwb.Hi);
                                    x04 = ewbVar.g(jwb.Di);
                                    x05 = ewbVar.g(jwb.Fi);
                                } else {
                                    x0 = jwb.x0(null, i, false);
                                    x02 = jwb.x0(null, jwb.h5, false);
                                    jwb.x0(null, jwb.yj, false);
                                    jwb.x0(null, jwb.Cj, false);
                                    jwb.x0(null, jwb.E8, false);
                                    jwb.x0(null, jwb.G8, false);
                                    jwb.x0(null, jwb.i6, false);
                                    x03 = jwb.x0(null, jwb.Hi, false);
                                    x04 = jwb.x0(null, jwb.Di, false);
                                    x05 = jwb.x0(null, jwb.Fi, false);
                                }
                                int i2 = x04;
                                int i3 = x05;
                                int i4 = x02;
                                int i5 = x03;
                                xhd xhdVar = new xhd(context, ewbVar);
                                ((vy0) xhdVar.a).u0 = false;
                                int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                jj jjVar = new jj(context, ewbVar, iArr);
                                jjVar.setMinValue(0);
                                jjVar.setMaxValue(16);
                                jjVar.setTextColor(x0);
                                jjVar.setValue(0);
                                byte b = 0;
                                jjVar.setFormatter(new ih(iArr, b));
                                kj kjVar = new kj(context, jjVar, b);
                                boolean z2 = true;
                                kjVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                kjVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(jh6.M0(2131753863, null));
                                textView.setTextColor(x0);
                                ku2.s(textView, 1, 20.0f);
                                frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new r8((byte) 9));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                kjVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                lj ljVar = new lj(context, z2, z2, z, (byte) 0);
                                linearLayout.addView(jjVar, b1f.l(1.0f, 0, ru7.s4));
                                ljVar.setPadding(0, 0, 0, 0);
                                ljVar.setGravity(17);
                                ljVar.setTextColor(i5);
                                ljVar.setTextSize(am.M(14.0f));
                                ljVar.setTypeface(am.o());
                                int M = am.M(8.0f);
                                ljVar.setBackgroundDrawable(jwb.i0(M, M, M, M, i2, i3, i3));
                                kjVar.addView(ljVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                                ljVar.setText(jh6.M0(2131751393, null));
                                jjVar.setOnValueChangedListener(new m0(ljVar, (byte) 15));
                                ljVar.setOnClickListener(new vg((Object) iArr, (Object) jjVar, (Object) akVar, (Object) xhdVar, (byte) 1));
                                vy0 vy0Var = (vy0) xhdVar.a;
                                vy0Var.N = kjVar;
                                vy0Var.show();
                                vy0Var.o0(i4);
                                vy0Var.G(i4);
                            }

                            public static void k0(Context context, ewb ewbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                TLObject b2 = li7.s1(i).b2(j);
                                LinearLayout j2 = gp9.j(context, 1);
                                j2.addView(new c2b(context, starGift, b2), b1f.t(-1, -2, 48, 0, -4, 0, 0));
                                TextView textView = new TextView(context);
                                hxb.X(textView, jwb.j5, ewbVar);
                                textView.setTextSize(1, 16.0f);
                                gp9.r(null, null, 2131749341, new Object[]{fi3.G(null, null, b2)}, textView);
                                j2.addView(textView, b1f.t(-1, -2, 48, 24, 0, 24, 4));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                                alertDialog$Builder.n(j2);
                                alertDialog$Builder.j(jh6.M0(2131749342, null), new ne(runnable, (byte) 1));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder.o();
                            }

                            public static xhd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, xkc xkcVar, Runnable runnable, boolean z, boolean z2, ewb ewbVar) {
                                if (context == null) {
                                    return null;
                                }
                                xhd xhdVar = new xhd(context, ewbVar);
                                byte b = 0;
                                ((vy0) xhdVar.a).u0 = false;
                                ox7 ox7Var = new ox7(context, ewbVar);
                                ox7Var.setTextOffset(am.M(10.0f));
                                ox7Var.setItemCount(5);
                                ox7 ox7Var2 = new ox7(context, ewbVar);
                                ox7Var2.setItemCount(5);
                                ox7Var2.setTextOffset(-am.M(10.0f));
                                ox7 ox7Var3 = new ox7(context, ewbVar);
                                ox7Var3.setItemCount(5);
                                ox7Var3.setTextOffset(-am.M(24.0f));
                                bj bjVar = new bj(context, ox7Var, ox7Var2, ox7Var3);
                                bjVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                bjVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                ah4.w(textView, jwb.j5, ewbVar, 1, 20.0f);
                                frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new r8((byte) 1));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setGravity(17);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                bjVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                int i = calendar.get(1) - 149;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(5);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(1);
                                int i5 = i4 + 1;
                                re reVar = new re(ox7Var3, i5, ox7Var, ox7Var2, i4, i3, i2);
                                System.currentTimeMillis();
                                cj cjVar = new cj(context);
                                linearLayout.addView(ox7Var, b1f.l(0.25f, 0, ru7.s4));
                                ox7Var.setMinValue(1);
                                ox7Var.setMaxValue(31);
                                ox7Var.setWrapSelectorWheel(false);
                                ox7Var.setFormatter(new e((byte) 16));
                                m0 m0Var = new m0(reVar, (byte) 9);
                                ox7Var.setOnScrollListener(m0Var);
                                ox7Var2.setMinValue(0);
                                ox7Var2.setMaxValue(11);
                                ox7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(ox7Var2, b1f.l(0.5f, 0, ru7.s4));
                                ox7Var2.setFormatter(new e((byte) 17));
                                ox7Var2.setOnScrollListener(m0Var);
                                ox7Var3.setMinValue(i);
                                ox7Var3.setMaxValue(i5);
                                ox7Var3.setWrapSelectorWheel(false);
                                ox7Var3.setFormatter(new se(i5, b));
                                linearLayout.addView(ox7Var3, b1f.l(0.25f, 0, ru7.s4));
                                ox7Var3.setOnScrollListener(m0Var);
                                if (tL_birthday != null) {
                                    ox7Var.setValue(tL_birthday.day);
                                    ox7Var2.setValue(tL_birthday.month - 1);
                                    if ((tL_birthday.flags & 1) != 0) {
                                        ox7Var3.setValue(tL_birthday.year);
                                    } else {
                                        ox7Var3.setValue(i5);
                                    }
                                } else {
                                    ox7Var.setValue(calendar.get(5));
                                    ox7Var2.setValue(calendar.get(2));
                                    ox7Var3.setValue(i5);
                                }
                                reVar.run();
                                if (runnable != null) {
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    hc6 hc6Var = new hc6(context, null);
                                    hc6Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                                    hc6Var.setTextSize(1, 13.0f);
                                    hxb.X(hc6Var, jwb.q5, ewbVar);
                                    hxb.G(hc6Var, jwb.Xc, ewbVar);
                                    hc6Var.setGravity(17);
                                    frameLayout2.addView(hc6Var, b1f.e(-2, -2, 17));
                                    bjVar.addView(frameLayout2, b1f.o(-1, -2));
                                    int i6 = djc.t0;
                                    ae aeVar = new ae(i6, (Object) hc6Var, (byte) 1);
                                    aeVar.run();
                                    ru7.f(i6).h(frameLayout2, ru7.m0, new rg2(aeVar, (byte) 3));
                                    px2.r(i6).D(false);
                                }
                                if (z) {
                                    l61 l61Var = new l61(ewbVar, context, false);
                                    l61Var.i(jh6.M0(2131751629, null), false, true);
                                    l61Var.setOnClickListener(new te(ox7Var3, i5, reVar, b));
                                    bjVar.addView(l61Var, b1f.t(-1, 48, 83, 16, 15, 16, 4));
                                }
                                cjVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                cjVar.setGravity(17);
                                hxb.X(cjVar, jwb.Hi, ewbVar);
                                cjVar.setTextSize(1, 14.0f);
                                cjVar.setTypeface(am.o());
                                cjVar.setText(str2);
                                int M = am.M(24.0f);
                                int i7 = jwb.Di;
                                int w0 = jwb.w0(i7, ewbVar);
                                int i8 = jwb.Fi;
                                int w02 = jwb.w0(i8, ewbVar);
                                pg0 i0 = jwb.i0(M, M, M, M, w0, w02, w02);
                                dxb M2 = hxb.M(i7);
                                dxb M3 = hxb.M(i8);
                                cjVar.setBackground(i0);
                                hxb.j(cjVar, i0, M2, M3, ewbVar);
                                n7f.b(cjVar, 0.02f, 1.2f);
                                bjVar.addView(cjVar, b1f.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                cjVar.setOnClickListener(new ue(ox7Var, ox7Var2, ox7Var3, i5, xhdVar, xkcVar));
                                if (z2) {
                                    l61 l61Var2 = new l61(ewbVar, context, false);
                                    l61Var2.i(jh6.M0(2131753701, null), false, true);
                                    l61Var2.f();
                                    l61Var2.setOnClickListener(new t(xhdVar, xkcVar, (byte) 12));
                                    bjVar.addView(l61Var2, b1f.t(-1, 48, 83, 16, 4, 16, 16));
                                }
                                ((vy0) xhdVar.a).N = bjVar;
                                return xhdVar;
                            }

                            public static void l0(Context context, ewb ewbVar, String str, boolean z, final qkc qkcVar) {
                                if (am.F1(context)) {
                                    final byte b = 1;
                                    final ce[] ceVarArr = new ce[1];
                                    final byte b2 = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                                    String M0 = jh6.M0(2131747437, null);
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextSize(1, 14.0f);
                                    int i = jwb.j5;
                                    hxb.X(textView, i, ewbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(am.M(14.0f), am.M(12.0f), am.M(14.0f), am.M(12.0f));
                                    ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.r1(0.06f, jwb.w0(i, ewbVar)));
                                    dxb K = hxb.K(0.06f, i);
                                    textView.setBackground(b0);
                                    hxb.j(textView, b0, K, null, ewbVar);
                                    final ri2 ri2Var = new ri2(1, ewbVar, context);
                                    ri2Var.setMultiline(true);
                                    ri2Var.getTextView().getLayoutParams().width = -1;
                                    ri2Var.getTextView().setSingleLine(false);
                                    ri2Var.getTextView().setMaxLines(3);
                                    ri2Var.getTextView().setTextSize(1, 16.0f);
                                    ri2Var.e(jh6.M0(z ? 2131752852 : 2131752851, null), "", false, false, false);
                                    ri2Var.setOnClickListener(new ke(ri2Var, b2));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.addView(textView, b1f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    linearLayout.addView(ri2Var, b1f.t(-1, -2, 3, 8, 6, 8, 4));
                                    alertDialog$Builder.n(linearLayout);
                                    ceVar.a = Math.min(am.M(320.0f), (am.q.x * 85) / 100);
                                    alertDialog$Builder.j(jh6.M0(2131747475, null), new ud() { // from class: le
                                        @Override // ud
                                        public final void p(ce ceVar2, int i2) {
                                            byte b3 = b2;
                                            ce[] ceVarArr2 = ceVarArr;
                                            ri2 ri2Var2 = ri2Var;
                                            qkc qkcVar2 = qkcVar;
                                            switch (b3) {
                                                case 0:
                                                    qkcVar2.a(Boolean.TRUE, Boolean.valueOf(ri2Var2.b()));
                                                    ce ceVar3 = ceVarArr2[0];
                                                    if (ceVar3 != null) {
                                                        ceVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    qkcVar2.a(Boolean.FALSE, Boolean.valueOf(ri2Var2.b()));
                                                    ce ceVar4 = ceVarArr2[0];
                                                    if (ceVar4 != null) {
                                                        ceVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(jh6.M0(2131752564, null), new ud() { // from class: le
                                        @Override // ud
                                        public final void p(ce ceVar2, int i2) {
                                            byte b3 = b;
                                            ce[] ceVarArr2 = ceVarArr;
                                            ri2 ri2Var2 = ri2Var;
                                            qkc qkcVar2 = qkcVar;
                                            switch (b3) {
                                                case 0:
                                                    qkcVar2.a(Boolean.TRUE, Boolean.valueOf(ri2Var2.b()));
                                                    ce ceVar3 = ceVarArr2[0];
                                                    if (ceVar3 != null) {
                                                        ceVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    qkcVar2.a(Boolean.FALSE, Boolean.valueOf(ri2Var2.b()));
                                                    ce ceVar4 = ceVarArr2[0];
                                                    if (ceVar4 != null) {
                                                        ceVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    ceVarArr[0] = alertDialog$Builder.o();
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
                            /* JADX WARN: Type inference failed for: r8v8, types: [ewb, java.lang.String, ud] */
                            /* JADX WARN: Type inference failed for: r8v9 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                ri2[] ri2VarArr;
                                ri2 ri2Var;
                                ?? r8;
                                if (eVar == null) {
                                    return;
                                }
                                Context context = eVar.getContext();
                                ri2[] ri2VarArr2 = new ri2[1];
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                wj wjVar = new wj(context, null);
                                ru7.i(wjVar);
                                hxb.X(wjVar, jwb.j5, null);
                                hxb.G(wjVar, jwb.Xc, null);
                                wjVar.setTextSize(1, 16.0f);
                                wjVar.setGravity((jh6.a0 ? 5 : 3) | 48);
                                xj xjVar = new xj(context, ri2VarArr2);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.H = (byte) 6;
                                alertDialog$Builder.n(xjVar);
                                zc0 zc0Var = new zc0((ewb) null);
                                zc0Var.s(am.M(18.0f));
                                lf0 lf0Var = new lf0(context);
                                lf0Var.setRoundRadius(am.M(20.0f));
                                xjVar.addView(lf0Var, b1f.d(40, 40.0f, (jh6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                kua kuaVar = new kua(context);
                                hxb.W(kuaVar, jwb.E8, null);
                                kuaVar.setTextSize(20);
                                kuaVar.setTypeface(am.o());
                                kuaVar.setGravity((jh6.a0 ? 5 : 3) | 16);
                                kuaVar.setEllipsizeByGradient(true);
                                kuaVar.l(user.first_name, false);
                                if (user.scam) {
                                    kuaVar.i(jwb.f1);
                                } else if (user.fake) {
                                    kuaVar.i(jwb.g1);
                                } else if (user.verified) {
                                    Drawable e = j10.e(context, R.drawable.verified_area);
                                    int i = jwb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    hxb.x(kuaVar, e, i, null, mode);
                                    Drawable e2 = j10.e(context, R.drawable.verified_check);
                                    ri2VarArr = ri2VarArr2;
                                    hxb.x(kuaVar, e2, jwb.A9, null, mode);
                                    kuaVar.i(new zo2(e, e2));
                                    TextView textView = new TextView(context);
                                    hxb.X(textView, jwb.m5, null);
                                    byte b = 1;
                                    zr8.w(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((!jh6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new me(user, eVar, alertDialog$Builder, b));
                                    SpannableString valueOf = SpannableString.valueOf(jh6.M0(2131748062, null).concat("  "));
                                    wo2 wo2Var = new wo2(R.drawable.attach_arrow_right, 0);
                                    wo2Var.n = 1;
                                    wo2Var.c(am.M(10.0f));
                                    valueOf.setSpan(wo2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = jh6.a0;
                                    xjVar.addView(kuaVar, b1f.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                    boolean z2 = jh6.a0;
                                    xjVar.addView(textView, b1f.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    xjVar.addView(wjVar, b1f.d(-2, -2.0f, (!jh6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    ri2Var = new ri2(1, eVar.getResourceProvider(), context);
                                    ri2VarArr[0] = ri2Var;
                                    if (!ri2Var.I) {
                                        cg1 cg1Var = ri2Var.c;
                                        cg1Var.setLines(3);
                                        cg1Var.setMaxLines(3);
                                        cg1Var.setSingleLine(false);
                                    }
                                    ri2VarArr[0].setBackgroundDrawable(jwb.M0(false));
                                    ri2VarArr[0].e(am.V2(jh6.a0(null, null, 2131747438, rjc.r(user))), "", true, false, false);
                                    ri2VarArr[0].setPadding(!jh6.a0 ? am.M(16.0f) : am.M(8.0f), 0, !jh6.a0 ? am.M(8.0f) : am.M(16.0f), 0);
                                    ri2VarArr[0].c(true, false);
                                    xjVar.addView(ri2VarArr[0], b1f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    ri2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 9));
                                    if (rjc.B(user)) {
                                        r8 = 0;
                                        zc0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        zc0Var.q(user);
                                        lf0Var.g(user, zc0Var);
                                    } else {
                                        zc0Var.p = 0.8f;
                                        zc0Var.f(12);
                                        r8 = 0;
                                        lf0Var.n(null, null, zc0Var, user);
                                    }
                                    alertDialog$Builder.j(jh6.M0(2131744491, r8), new ne(runnable, (byte) 2));
                                    alertDialog$Builder.g(jh6.M0(2131752564, r8), r8);
                                    eVar.showDialog(ceVar);
                                    wjVar.setText(am.Q2(jh6.M0(2131752871, r8), -1, 0, new pe(ceVar, context, (byte) 1), r8));
                                }
                                ri2VarArr = ri2VarArr2;
                                TextView textView2 = new TextView(context);
                                hxb.X(textView2, jwb.m5, null);
                                byte b2 = 1;
                                zr8.w(textView2, 1, 14.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setGravity((!jh6.a0 ? 5 : 3) | 16);
                                textView2.setEllipsize(TextUtils.TruncateAt.END);
                                textView2.setOnClickListener(new me(user, eVar, alertDialog$Builder, b2));
                                SpannableString valueOf2 = SpannableString.valueOf(jh6.M0(2131748062, null).concat("  "));
                                wo2 wo2Var2 = new wo2(R.drawable.attach_arrow_right, 0);
                                wo2Var2.n = 1;
                                wo2Var2.c(am.M(10.0f));
                                valueOf2.setSpan(wo2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                textView2.setText(valueOf2);
                                boolean z3 = jh6.a0;
                                xjVar.addView(kuaVar, b1f.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                boolean z22 = jh6.a0;
                                xjVar.addView(textView2, b1f.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                xjVar.addView(wjVar, b1f.d(-2, -2.0f, (!jh6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                atomicBoolean.set(true);
                                ri2Var = new ri2(1, eVar.getResourceProvider(), context);
                                ri2VarArr[0] = ri2Var;
                                if (!ri2Var.I) {
                                }
                                ri2VarArr[0].setBackgroundDrawable(jwb.M0(false));
                                ri2VarArr[0].e(am.V2(jh6.a0(null, null, 2131747438, rjc.r(user))), "", true, false, false);
                                ri2VarArr[0].setPadding(!jh6.a0 ? am.M(16.0f) : am.M(8.0f), 0, !jh6.a0 ? am.M(8.0f) : am.M(16.0f), 0);
                                ri2VarArr[0].c(true, false);
                                xjVar.addView(ri2VarArr[0], b1f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                ri2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 9));
                                if (rjc.B(user)) {
                                }
                                alertDialog$Builder.j(jh6.M0(2131744491, r8), new ne(runnable, (byte) 2));
                                alertDialog$Builder.g(jh6.M0(2131752564, r8), r8);
                                eVar.showDialog(ceVar);
                                wjVar.setText(am.Q2(jh6.M0(2131752871, r8), -1, 0, new pe(ceVar, context, (byte) 1), r8));
                            }

                            public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, u11 u11Var, TLRPC.WebPage webPage, ewb ewbVar) {
                                if (am.F1(context)) {
                                    String scheme = str == null ? null : Uri.parse(str).getScheme();
                                    if (v11.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                        v11.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), u11Var, null, false, true, false, false);
                                        return;
                                    }
                                    String d = v11.d(str, z);
                                    pg2 pg2Var = new pg2(context, str, j, z2, u11Var);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                                    String M0 = jh6.M0(2131747437, null);
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(d);
                                    textView.setTextSize(1, 14.0f);
                                    int i = jwb.j5;
                                    hxb.X(textView, i, ewbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(am.M(14.0f), am.M(12.0f), am.M(14.0f), am.M(12.0f));
                                    ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.r1(0.06f, jwb.w0(i, ewbVar)));
                                    dxb K = hxb.K(0.06f, i);
                                    textView.setBackground(b0);
                                    hxb.j(textView, b0, K, null, ewbVar);
                                    LinearLayout j2 = gp9.j(context, 1);
                                    j2.addView(textView, b1f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    int i2 = x6d.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        x6d x6dVar = new x6d(context, ewbVar);
                                        x6dVar.setWebPage(webPage);
                                        j2.addView(x6dVar, b1f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.n(j2);
                                    ceVar.a = Math.min(am.M(320.0f), (am.q.x * 85) / 100);
                                    alertDialog$Builder.j(jh6.M0(2131747475, null), new m0(pg2Var, (byte) 16));
                                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                    alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v17 */
                            /* JADX WARN: Type inference failed for: r5v18, types: [ewb, java.lang.String, ud] */
                            /* JADX WARN: Type inference failed for: r5v21 */
                            public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                ?? r5;
                                Context context = eVar.getContext();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                sj sjVar = new sj(context, null);
                                ru7.i(sjVar);
                                hxb.X(sjVar, jwb.j5, null);
                                hxb.G(sjVar, jwb.Xc, null);
                                sjVar.setTextSize(1, 16.0f);
                                sjVar.setGravity((jh6.a0 ? 5 : 3) | 48);
                                FrameLayout frameLayout = new FrameLayout(context);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.H = (byte) 6;
                                alertDialog$Builder.n(frameLayout);
                                zc0 zc0Var = new zc0((ewb) null);
                                zc0Var.s(am.M(18.0f));
                                lf0 lf0Var = new lf0(context);
                                lf0Var.setRoundRadius(am.M(20.0f));
                                frameLayout.addView(lf0Var, b1f.d(40, 40.0f, (jh6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                kua kuaVar = new kua(context);
                                hxb.W(kuaVar, jwb.E8, null);
                                kuaVar.setTextSize(20);
                                kuaVar.setTypeface(am.o());
                                kuaVar.setGravity((jh6.a0 ? 5 : 3) | 16);
                                kuaVar.setEllipsizeByGradient(true);
                                kuaVar.l(user.first_name, false);
                                if (user.scam) {
                                    kuaVar.i(jwb.f1);
                                } else if (user.fake) {
                                    kuaVar.i(jwb.g1);
                                } else if (user.verified) {
                                    Drawable e = j10.e(context, R.drawable.verified_area);
                                    int i = jwb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    hxb.x(kuaVar, e, i, null, mode);
                                    Drawable e2 = j10.e(context, R.drawable.verified_check);
                                    hxb.x(kuaVar, e2, jwb.A9, null, mode);
                                    kuaVar.i(new zo2(e, e2));
                                }
                                TextView textView = new TextView(context);
                                hxb.X(textView, jwb.m5, null);
                                zr8.w(textView, 1, 14.0f, 1, 1);
                                textView.setSingleLine(true);
                                textView.setGravity((jh6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setOnClickListener(new me(user, eVar, alertDialog$Builder, (byte) 0));
                                SpannableString valueOf = SpannableString.valueOf(jh6.M0(2131748062, null).concat("  "));
                                wo2 wo2Var = new wo2(R.drawable.attach_arrow_right, 0);
                                wo2Var.n = 1;
                                wo2Var.c(am.M(10.0f));
                                valueOf.setSpan(wo2Var, valueOf.length() - 1, valueOf.length(), 33);
                                textView.setText(valueOf);
                                boolean z = jh6.a0;
                                frameLayout.addView(kuaVar, b1f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                boolean z2 = jh6.a0;
                                frameLayout.addView(textView, b1f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(sjVar, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                if (rjc.B(user)) {
                                    zc0Var.p = 0.8f;
                                    zc0Var.f(12);
                                    r5 = 0;
                                    lf0Var.n(null, null, zc0Var, user);
                                } else {
                                    r5 = 0;
                                    zc0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    zc0Var.q(user);
                                    lf0Var.g(user, zc0Var);
                                }
                                byte b = 0;
                                alertDialog$Builder.j(jh6.M0(2131744491, r5), new ne(runnable, b));
                                alertDialog$Builder.g(jh6.M0(2131752564, r5), r5);
                                eVar.showDialog(ceVar, false, new oe(runnable2, b));
                                sjVar.setText(am.Q2(jh6.M0(2131752871, r5), -1, 0, new pe(ceVar, context, b), r5));
                            }

                            public static void n0(e eVar, String str, boolean z, boolean z2) {
                                o0(eVar, str, z, true, z2, false, null, null, null);
                            }

                            public static xhd o(Activity activity, sk7 sk7Var, ewb ewbVar) {
                                if (activity == null) {
                                    return null;
                                }
                                xhd xhdVar = new xhd(activity, ewbVar);
                                ((vy0) xhdVar.a).u0 = false;
                                ox7 ox7Var = new ox7(activity, ewbVar);
                                ox7Var.setTextOffset(am.M(10.0f));
                                ox7Var.setItemCount(5);
                                ox7 ox7Var2 = new ox7(activity, ewbVar);
                                ox7Var2.setItemCount(5);
                                ox7Var2.setTextOffset(-am.M(10.0f));
                                ox7 ox7Var3 = new ox7(activity, ewbVar);
                                ox7Var3.setItemCount(5);
                                ox7Var3.setTextOffset(-am.M(24.0f));
                                ti tiVar = new ti(activity, ox7Var, ox7Var2, ox7Var3, (byte) 6);
                                tiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(activity);
                                tiVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(activity);
                                textView.setText(jh6.M0(2131752091, null));
                                ah4.w(textView, jwb.j5, ewbVar, 1, 20.0f);
                                frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new r8((byte) 10));
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                tiVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                System.currentTimeMillis();
                                zb zbVar = new zb(activity, (byte) 7);
                                linearLayout.addView(ox7Var, b1f.l(0.25f, 0, ru7.s4));
                                ox7Var.setMinValue(1);
                                ox7Var.setMaxValue(31);
                                ox7Var.setWrapSelectorWheel(false);
                                ox7Var.setFormatter(new ug((byte) 11));
                                kg kgVar = new kg(ox7Var, ox7Var2, ox7Var3, (byte) 2);
                                ox7Var.setOnValueChangedListener(kgVar);
                                ox7Var2.setMinValue(0);
                                ox7Var2.setMaxValue(11);
                                ox7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(ox7Var2, b1f.l(0.5f, 0, ru7.s4));
                                ox7Var2.setFormatter(new ug((byte) 12));
                                ox7Var2.setOnValueChangedListener(kgVar);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(1375315200000L);
                                int i = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(1);
                                ox7Var3.setMinValue(i);
                                ox7Var3.setMaxValue(i2);
                                ox7Var3.setWrapSelectorWheel(false);
                                ox7Var3.setFormatter(new ug((byte) 13));
                                linearLayout.addView(ox7Var3, b1f.l(0.25f, 0, ru7.s4));
                                ox7Var3.setOnValueChangedListener(kgVar);
                                ox7Var.setValue(31);
                                ox7Var2.setValue(12);
                                ox7Var3.setValue(i2);
                                b(ox7Var, ox7Var2, ox7Var3);
                                zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                zbVar.setGravity(17);
                                hxb.X(zbVar, jwb.Hi, ewbVar);
                                zbVar.setTextSize(1, 14.0f);
                                zbVar.setTypeface(am.o());
                                zbVar.setText(jh6.M0(2131748795, null));
                                int M = am.M(8.0f);
                                int i3 = jwb.Di;
                                int w0 = jwb.w0(i3, ewbVar);
                                int i4 = jwb.Fi;
                                int w02 = jwb.w0(i4, ewbVar);
                                pg0 i0 = jwb.i0(M, M, M, M, w0, w02, w02);
                                dxb M2 = hxb.M(i3);
                                dxb M3 = hxb.M(i4);
                                zbVar.setBackground(i0);
                                hxb.j(zbVar, i0, M2, M3, ewbVar);
                                tiVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                                zbVar.setOnClickListener(new qg(ox7Var, ox7Var2, ox7Var3, calendar, sk7Var, xhdVar, (byte) 2));
                                ((vy0) xhdVar.a).N = tiVar;
                                return xhdVar;
                            }

                            public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, u11 u11Var, TLRPC.WebPage webPage, ewb ewbVar) {
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof hw1 ? ((hw1) eVar).y8 : 0L, u11Var, webPage, ewbVar);
                            }

                            public static void p(e eVar, TLRPC.User user, boolean z) {
                                String M0;
                                String a0;
                                if (eVar.getParentActivity() == null || user == null || rjc.z(user) || djc.h(eVar.getCurrentAccount()).e() == user.id) {
                                    return;
                                }
                                eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                FrameLayout frameLayout = new FrameLayout(parentActivity);
                                byte b = 0;
                                if (z) {
                                    M0 = jh6.M0(2131743183, null);
                                    a0 = jh6.a0("VideoCallAlert", null, 2131743184, rjc.r(user));
                                } else {
                                    M0 = jh6.M0(2131752606, null);
                                    a0 = jh6.a0("CallAlert", null, 2131752607, rjc.r(user));
                                }
                                oi oiVar = new oi(parentActivity);
                                ru7.i(oiVar);
                                hxb.X(oiVar, jwb.j5, null);
                                oiVar.setTextSize(1, 16.0f);
                                oiVar.setGravity((jh6.a0 ? 5 : 3) | 48);
                                oiVar.setText(am.V2(a0));
                                zc0 zc0Var = new zc0((ewb) null);
                                zc0Var.s(am.M(12.0f));
                                zc0Var.p = 1.0f;
                                eVar.getCurrentAccount();
                                zc0Var.q(user);
                                lf0 lf0Var = new lf0(parentActivity);
                                lf0Var.setRoundRadius(am.M(20.0f));
                                lf0Var.g(user, zc0Var);
                                frameLayout.addView(lf0Var, b1f.d(40, 40.0f, (jh6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                TextView textView = new TextView(parentActivity);
                                ah4.w(textView, jwb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((jh6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(M0);
                                boolean z2 = jh6.a0;
                                frameLayout.addView(textView, b1f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(oiVar, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(jh6.M0(2131752609, null), new uh(eVar, user, z, b));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                eVar.showDialog(alertDialog$Builder.a);
                            }

                            public static void p0(Activity activity, int i, Runnable runnable, boolean z, ewb ewbVar) {
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = li7.s1(i).i3;
                                if ((i2 & 1) != 0) {
                                    j10.s(null, 2131748413, arrayList, 0, arrayList2);
                                }
                                if ((i2 & 2) != 0) {
                                    j10.s(null, 2131748415, arrayList, 1, arrayList2);
                                }
                                if ((i2 & 4) != 0) {
                                    j10.s(null, 2131748411, arrayList, 3, arrayList2);
                                }
                                arrayList.add(jh6.M0(2131748414, null));
                                byte b = 2;
                                arrayList2.add(2);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
                                alertDialog$Builder.a.S = jh6.M0(2131748412, null);
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder.n(linearLayout);
                                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                    ha9 ha9Var = new ha9(activity, ewbVar);
                                    ha9Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                                    ha9Var.setTag(Integer.valueOf(i3));
                                    a(ha9Var, jwb.g7, jwb.E5, null);
                                    ha9Var.b((CharSequence) arrayList.get(i3), uma.k0 == ((Integer) arrayList2.get(i3)).intValue());
                                    int i4 = jwb.i6;
                                    pg0 f0 = jwb.f0(jwb.x0(null, i4, false), 2, -1);
                                    dxb M = hxb.M(i4);
                                    ha9Var.setBackground(f0);
                                    hxb.j(ha9Var, f0, null, M, null);
                                    linearLayout.addView(ha9Var);
                                    ha9Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, b));
                                }
                                if (!z) {
                                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                }
                                ce o = alertDialog$Builder.o();
                                if (z) {
                                    o.setCanceledOnTouchOutside(false);
                                }
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                            
                                if (ve2.p0(r35) == false) goto L60;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                            
                                r8 = new ri2(1, r38, r6);
                                r11[0] = r8;
                                r8.setBackgroundDrawable(jwb.M0(false));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                            
                                if (r35 == null) goto L63;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                            
                                r11[0].e(jh6.M0(2131751483, null), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                            
                                r2 = r11[0];
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                            
                                if (jh6.a0 == false) goto L67;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                            
                                r4 = am.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                            
                                if (jh6.a0 == false) goto L72;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                            
                                r5 = am.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                            
                                r2.setPadding(r4, 0, r5, 0);
                                r15.addView(r11[0], b1f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                r11[0].c(false, false);
                                r11[0].setOnClickListener(new we(r1, 2));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                            
                                r5 = am.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                            
                                r4 = am.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                            
                                r11[0].e(jh6.a0("DeleteMessagesOptionAlso", null, 2131751484, rjc.k(r34, true)), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                            
                                if (ve2.p0(r35) == false) goto L60;
                             */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, qk7 qk7Var, ewb ewbVar) {
                                boolean z2;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (user == null && chat == null) {
                                    return;
                                }
                                int currentAccount = eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, parentActivity);
                                long e = djc.h(currentAccount).e();
                                ri2[] ri2VarArr = new ri2[1];
                                mi miVar = new mi(parentActivity);
                                ru7.i(miVar);
                                hxb.X(miVar, jwb.j5, null);
                                miVar.setTextSize(1, 16.0f);
                                miVar.setGravity((jh6.a0 ? 5 : 3) | 48);
                                ni niVar = new ni(parentActivity, ri2VarArr);
                                alertDialog$Builder.n(niVar);
                                TextView textView = new TextView(parentActivity);
                                ah4.w(textView, jwb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((jh6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                niVar.addView(textView, b1f.d(-1, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                niVar.addView(miVar, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                if (i == -1) {
                                    textView.setText(jh6.a0("ClearHistory", null, 2131752048, new Object[0]));
                                    if (user != null) {
                                        miVar.setText(am.V2(jh6.a0("AreYouSureClearHistoryWithUser", null, 2131754092, rjc.r(user))));
                                    } else if (z) {
                                        if (ve2.V(chat)) {
                                            miVar.setText(am.V2(jh6.a0("AreYouSureClearHistoryWithChannel", null, 2131754095, chat.title)));
                                            z2 = false;
                                        } else {
                                            miVar.setText(am.V2(jh6.a0("AreYouSureClearHistoryWithChat", null, 2131754094, chat.title)));
                                        }
                                    } else if (chat.megagroup) {
                                        miVar.setText(jh6.M0(2131754097, null));
                                    } else {
                                        miVar.setText(jh6.M0(2131754099, null));
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    textView.setText(jh6.G(i, "DeleteDays", new Object[0]));
                                    miVar.setText(jh6.M0(2131751494, null));
                                }
                                boolean[] zArr = new boolean[1];
                                zArr[z2 ? 1 : 0] = z2;
                                if (chat != null && z && ve2.t0(chat)) {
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
                                        if (!ve2.t0(chat)) {
                                            if (!ve2.V(chat)) {
                                            }
                                        }
                                    }
                                }
                                CharSequence M0 = jh6.M0(2131751557, null);
                                if (chat != null && z && ve2.t0(chat) && !ve2.V(chat)) {
                                    M0 = jh6.M0(2131752050, null);
                                }
                                alertDialog$Builder.j(M0, new o(qk7Var, zArr, (byte) 10));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                ce ceVar = alertDialog$Builder.a;
                                eVar.showDialog(ceVar);
                                TextView textView2 = (TextView) ceVar.d(-1);
                                if (textView2 != null) {
                                    hxb.X(textView2, jwb.q7, null);
                                }
                            }

                            public static void q0(int i, ewb ewbVar, e eVar) {
                                if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, eVar.getParentActivity());
                                String M0 = jh6.M0(2131743490, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                if (i == 1) {
                                    ceVar.U = jh6.M0(2131751046, null);
                                } else if (i == 2) {
                                    ceVar.U = jh6.M0(2131751058, null);
                                } else if (i == 3) {
                                    ceVar.U = jh6.M0(2131751052, null);
                                } else if (i == 4) {
                                    ceVar.U = jh6.M0(2131751045, null);
                                } else if (i == 5) {
                                    ceVar.U = jh6.M0(2131751057, null);
                                } else if (i == 6) {
                                    ceVar.U = jh6.M0(2131751051, null);
                                } else if (i == 7) {
                                    ceVar.U = jh6.M0(2131751049, null);
                                } else if (i == 8) {
                                    ceVar.U = jh6.M0(2131751050, null);
                                } else if (i == 9) {
                                    ceVar.U = jh6.M0(2131751041, null);
                                } else if (i == 10) {
                                    ceVar.U = jh6.M0(2131751053, null);
                                } else if (i == 11) {
                                    ceVar.U = jh6.M0(2131751042, null);
                                } else if (i == 12) {
                                    ceVar.U = jh6.M0(2131751054, null);
                                } else if (i == 13) {
                                    ceVar.U = jh6.M0(2131751039, null);
                                } else if (i == 14) {
                                    ceVar.U = jh6.M0(2131751040, null);
                                } else if (i == 15) {
                                    ceVar.U = jh6.M0(2131751047, null);
                                } else if (i == 16) {
                                    ceVar.U = jh6.M0(2131751048, null);
                                } else if (i == 17) {
                                    ceVar.U = jh6.M0(2131751059, null);
                                } else if (i == 18) {
                                    ceVar.U = jh6.M0(2131751060, null);
                                } else if (i == 19) {
                                    ceVar.U = jh6.M0(2131751055, null);
                                } else if (i == 20) {
                                    ceVar.U = jh6.M0(2131751056, null);
                                } else if (i == 21) {
                                    ceVar.U = jh6.M0(2131751043, null);
                                } else if (i == 22) {
                                    ceVar.U = jh6.M0(2131751044, null);
                                }
                                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                eVar.showDialog(ceVar, true, null);
                            }

                            public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, qk7 qk7Var) {
                                s(eVar, z, false, chat, user, z2, z3, z4, z5, qk7Var, eVar != null ? eVar.getResourceProvider() : null);
                            }

                            public static ce r0(e eVar, String str, String str2, ewb ewbVar) {
                                if (eVar == null) {
                                    eVar = LaunchActivity.S();
                                }
                                if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                    return null;
                                }
                                ce ceVar = L(eVar.getParentActivity(), str, str2, null, null, ewbVar).a;
                                eVar.showDialog(ceVar);
                                return ceVar;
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
                            public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final qk7 qk7Var, final ewb ewbVar) {
                                long j;
                                boolean z7;
                                zc0 zc0Var;
                                TLRPC.Chat chat2;
                                ri2[] ri2VarArr;
                                ii iiVar;
                                ArrayList arrayList;
                                ce ceVar;
                                zc0 zc0Var2;
                                float f;
                                float f2;
                                boolean z8;
                                zc0 zc0Var3;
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
                                final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, parentActivity);
                                long e = djc.h(currentAccount).e();
                                ri2[] ri2VarArr2 = new ri2[1];
                                ii iiVar2 = new ii(parentActivity);
                                ru7.i(iiVar2);
                                hxb.X(iiVar2, jwb.j5, null);
                                iiVar2.setTextSize(1, 16.0f);
                                iiVar2.setGravity((jh6.a0 ? 5 : 3) | 48);
                                if (!z6 && ve2.T(chat) && ve2.t0(chat)) {
                                    j = e;
                                    z7 = true;
                                } else {
                                    j = e;
                                    z7 = false;
                                }
                                ji jiVar = new ji(parentActivity, ri2VarArr2);
                                ce ceVar2 = alertDialog$Builder.a;
                                ceVar2.H = (byte) 6;
                                alertDialog$Builder.n(jiVar);
                                zc0 zc0Var4 = new zc0((ewb) null);
                                zc0Var4.s(am.M(18.0f));
                                lf0 lf0Var = new lf0(parentActivity);
                                lf0Var.setRoundRadius(am.M(15.0f));
                                jiVar.addView(lf0Var, b1f.d(30, 30.0f, (jh6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                io ioVar = new io(parentActivity, false, false, false);
                                hxb.U(ioVar, jwb.E8, null);
                                ioVar.setTextSize(am.M(20.0f));
                                ioVar.setTypeface(am.o());
                                ioVar.setGravity((jh6.a0 ? 5 : 3) | 16);
                                ioVar.setEllipsizeByGradient(true);
                                final boolean z11 = z7;
                                if (z) {
                                    if (z7) {
                                        ioVar.setText(jh6.M0(2131752047, null));
                                    } else {
                                        ioVar.setText(jh6.M0(2131752048, null));
                                    }
                                } else if (chat == null) {
                                    ioVar.setText(jh6.M0(2131751512, null));
                                } else if (ve2.Y(chat)) {
                                    ioVar.setText(jh6.M0(2131751893, null));
                                } else if (!ve2.T(chat)) {
                                    ioVar.setText(jh6.M0(2131748718, null));
                                } else if (chat.monoforum) {
                                    ioVar.setText(jh6.M0(2131748722, null));
                                } else if (chat.megagroup) {
                                    ioVar.setText(jh6.M0(2131748718, null));
                                } else {
                                    ioVar.setText(jh6.M0(2131748731, null));
                                }
                                boolean z12 = jh6.a0;
                                jiVar.addView(ioVar, b1f.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                jiVar.addView(iiVar2, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                if (ve2.p0(chat)) {
                                    zc0Var = zc0Var4;
                                    chat2 = eVar.getMessagesController().u1(chat.id);
                                } else {
                                    zc0Var = zc0Var4;
                                    chat2 = null;
                                }
                                boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && li7.s1(currentAccount).X2) && (user != null ? li7.s1(currentAccount).W2 : li7.s1(currentAccount).V2) == Integer.MAX_VALUE;
                                final boolean[] zArr = new boolean[1];
                                if (user != null) {
                                    ri2VarArr = ri2VarArr2;
                                    iiVar = iiVar2;
                                    arrayList = (ArrayList) li7.s1(currentAccount).U.f(user.id);
                                } else {
                                    ri2VarArr = ri2VarArr2;
                                    iiVar = iiVar2;
                                    arrayList = null;
                                }
                                boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((ca7) arrayList.get(0)).k == null || (!(((ca7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((ca7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                if (user != null) {
                                    f = 10.0f;
                                    if (user.bot) {
                                        zc0Var2 = zc0Var;
                                        f2 = 8.0f;
                                        if (user.id != 489000) {
                                            ri2 ri2Var = new ri2(1, ewbVar, parentActivity);
                                            ri2VarArr[0] = ri2Var;
                                            ri2Var.setBackground(jwb.M0(false));
                                            ri2VarArr[0].e(jh6.M0(2131753680, null), "", false, false, false);
                                            ceVar = ceVar2;
                                            ri2VarArr[0].setPadding(jh6.a0 ? am.M(16.0f) : am.M(8.0f), am.M(10.0f), jh6.a0 ? am.M(8.0f) : am.M(16.0f), am.M(10.0f));
                                            ri2 ri2Var2 = ri2VarArr[0];
                                            zArr[0] = true;
                                            ri2Var2.c(true, false);
                                            ri2VarArr[0].setMultiline(true);
                                            jiVar.addView(ri2VarArr[0], b1f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            ri2VarArr[0].setOnClickListener(new we(zArr, (byte) 1));
                                            zc0Var3 = zc0Var2;
                                            z9 = false;
                                            if (user == null) {
                                                zc0 zc0Var5 = zc0Var3;
                                                if (rjc.B(user)) {
                                                    zc0Var5.p = 0.6f;
                                                    zc0Var5.f(12);
                                                    lf0Var.n(null, null, zc0Var5, user);
                                                } else if (user.id == j) {
                                                    zc0Var5.p = 0.6f;
                                                    zc0Var5.f(1);
                                                    lf0Var.n(null, null, zc0Var5, user);
                                                } else {
                                                    zc0Var5.p = 1.0f;
                                                    eVar.getCurrentAccount();
                                                    zc0Var5.q(user);
                                                    lf0Var.g(user, zc0Var5);
                                                }
                                            } else {
                                                zc0 zc0Var6 = zc0Var3;
                                                eVar.getCurrentAccount();
                                                zc0Var6.p(chat2 != null ? chat2 : chat);
                                                lf0Var.g(chat2 != null ? chat2 : chat, zc0Var6);
                                            }
                                            if (z2) {
                                                ii iiVar3 = iiVar;
                                                if (!z) {
                                                    str = null;
                                                    if (user != null) {
                                                        if (z3) {
                                                            iiVar3.setText(am.V2(jh6.a0(null, null, 2131754072, rjc.r(user))));
                                                        } else if (user.id == j) {
                                                            iiVar3.setText(am.V2(jh6.M0(2131754075, null)));
                                                            str = null;
                                                        } else if (!user.bot || user.support) {
                                                            str = null;
                                                            iiVar3.setText(am.V2(jh6.a0(null, null, 2131754071, rjc.r(user))));
                                                        } else {
                                                            str = null;
                                                            iiVar3.setText(am.V2(jh6.a0(null, null, 2131754073, rjc.r(user))));
                                                        }
                                                    } else if (ve2.T(chat)) {
                                                        String a0 = chat2 != null ? jh6.a0(null, null, 2131748073, chat2.title) : chat.title;
                                                        if (chat.megagroup) {
                                                            iiVar3.setText(am.V2(jh6.a0(null, null, 2131748370, a0)));
                                                        } else {
                                                            iiVar3.setText(am.V2(jh6.a0(null, null, 2131752355, a0)));
                                                        }
                                                    } else {
                                                        iiVar3.setText(am.V2(jh6.a0(null, null, 2131754089, chat.title)));
                                                    }
                                                } else if (user == null) {
                                                    String a02 = chat2 != null ? jh6.a0(null, null, 2131748073, chat2.title) : chat.title;
                                                    if (!ve2.T(chat) || (chat.megagroup && !ve2.t0(chat))) {
                                                        str = null;
                                                        iiVar3.setText(am.V2(jh6.a0(null, null, 2131754094, a02)));
                                                    } else if (chat.megagroup) {
                                                        str = null;
                                                        iiVar3.setText(jh6.M0(2131754097, null));
                                                    } else {
                                                        str = null;
                                                        iiVar3.setText(jh6.M0(2131754099, null));
                                                    }
                                                } else if (z3) {
                                                    str = null;
                                                    iiVar3.setText(am.V2(jh6.a0(null, null, 2131754093, rjc.r(user))));
                                                } else {
                                                    str = null;
                                                    if (user.id == j) {
                                                        iiVar3.setText(am.V2(jh6.M0(2131754096, null)));
                                                    } else {
                                                        iiVar3.setText(am.V2(jh6.a0(null, null, 2131754092, rjc.r(user))));
                                                    }
                                                }
                                            } else if (rjc.D(user)) {
                                                str = null;
                                                iiVar.setText(am.V2(jh6.M0(2131751540, null)));
                                            } else {
                                                ii iiVar4 = iiVar;
                                                str = null;
                                                if (chat == null || !ve2.V(chat)) {
                                                    iiVar4.setText(am.V2(jh6.M0(2131751544, null)));
                                                    str = null;
                                                } else {
                                                    iiVar4.setText(am.V2(jh6.M0(2131751543, null)));
                                                }
                                            }
                                            if (!z2) {
                                                M0 = jh6.M0(2131751549, str);
                                            } else if (z) {
                                                M0 = z11 ? jh6.M0(2131752047, str) : jh6.M0(2131752049, str);
                                            } else if (z9 && zArr[0]) {
                                                M0 = jh6.M0(ve2.V(chat) ? 2131752390 : 2131751489, str);
                                            } else {
                                                M0 = ve2.T(chat) ? chat.monoforum ? jh6.M0(2131748722, str) : chat.megagroup ? jh6.M0(2131748717, str) : jh6.M0(2131748729, str) : jh6.M0(2131751512, str);
                                            }
                                            ce ceVar3 = ceVar;
                                            alertDialog$Builder.j(M0, new ud() { // from class: fh
                                                @Override // ud
                                                public final void p(ce ceVar4, int i) {
                                                    boolean z15 = z11;
                                                    final boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final qk7 qk7Var2 = qk7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = rjc.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final ewb ewbVar2 = ewbVar;
                                                        if (D) {
                                                            ck.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, qk7Var2, ewbVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            zk7 a03 = zk7.a0(eVar2.getCurrentAccount());
                                                            a03.a.b(new zj7(a03, user2.id, new sk7() { // from class: ye
                                                                @Override // sk7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    qk7 qk7Var3 = qk7Var2;
                                                                    if (i2 < 50) {
                                                                        qk7Var3.f(zArr3[0]);
                                                                    } else {
                                                                        ck.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, qk7Var3, ewbVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (ve2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            final u11 h = alertDialog$Builder.a.h(-1, true, true);
                                                            h.d();
                                                            TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                            tL_channels_getFutureCreatorAfterLeave.channel = li7.i1(chat3);
                                                            final int i2 = currentAccount;
                                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                            sc scVar = new sc((byte) 0);
                                                            final Activity activity = parentActivity;
                                                            connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, scVar, new qkc() { // from class: ze
                                                                @Override // qkc
                                                                public final void a(Object obj, Object obj2) {
                                                                    TLRPC.User user3 = (TLRPC.User) obj;
                                                                    u11.this.c(false);
                                                                    TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                    qk7 qk7Var3 = qk7Var2;
                                                                    if (user4 == null) {
                                                                        qk7Var3.f(z16 || zArr2[0]);
                                                                        return;
                                                                    }
                                                                    Activity activity2 = activity;
                                                                    TLRPC.Chat chat4 = chat3;
                                                                    nf nfVar = new nf(activity2, chat4, user4, i2, qk7Var3, ewbVar2, (byte) 0);
                                                                    of ofVar = new of(qk7Var3, (byte) 0);
                                                                    e eVar3 = eVar2;
                                                                    if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                        return;
                                                                    }
                                                                    Context context = eVar3.getContext();
                                                                    TLRPC.User f3 = djc.h(eVar3.getCurrentAccount()).f();
                                                                    boolean V = ve2.V(chat4);
                                                                    FrameLayout frameLayout = new FrameLayout(context);
                                                                    frameLayout.setClipToPadding(false);
                                                                    frameLayout.setClipChildren(false);
                                                                    lf0 lf0Var2 = new lf0(context);
                                                                    zc0 zc0Var7 = new zc0((ewb) null);
                                                                    zc0Var7.q(f3);
                                                                    lf0Var2.setRoundRadius(am.M(30.0f));
                                                                    lf0Var2.g(f3, zc0Var7);
                                                                    frameLayout.addView(lf0Var2, b1f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                    ImageView imageView = new ImageView(context);
                                                                    imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                    hxb.s(imageView, jwb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                    frameLayout.addView(imageView, b1f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                    ki kiVar = new ki(context);
                                                                    zc0 zc0Var8 = new zc0((ewb) null);
                                                                    zc0Var8.q(user4);
                                                                    kiVar.setRoundRadius(am.M(30.0f));
                                                                    kiVar.g(user4, zc0Var8);
                                                                    frameLayout.addView(kiVar, b1f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                    lf0 lf0Var3 = new lf0(context);
                                                                    zc0 zc0Var9 = new zc0((ewb) null);
                                                                    zc0Var9.p(chat4);
                                                                    lf0Var3.setRoundRadius(am.M(12.0f));
                                                                    lf0Var3.g(chat4, zc0Var9);
                                                                    frameLayout.addView(lf0Var3, b1f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                    ce ceVar5 = alertDialog$Builder2.a;
                                                                    ceVar5.M0 = -1.0f;
                                                                    ceVar5.W = frameLayout;
                                                                    ceVar5.S = jh6.M0(V ? 2131748727 : 2131748719, null);
                                                                    ceVar5.U = am.V2(jh6.a0(null, null, V ? 2131748728 : 2131748720, rjc.r(user4), chat4.title));
                                                                    alertDialog$Builder2.g(jh6.M0(2131754195, null), new m0(nfVar, (byte) 11));
                                                                    alertDialog$Builder2.h(jh6.M0(2131752564, null), null);
                                                                    alertDialog$Builder2.j(jh6.M0(V ? 2131748731 : 2131748717, null), new m0(ofVar, (byte) 12));
                                                                    ceVar5.show();
                                                                    View d = ceVar5.d(-1);
                                                                    if (d instanceof TextView) {
                                                                        hxb.X((TextView) d, jwb.q7, null);
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        qk7Var2 = qk7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    qk7Var2.f(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                            eVar.showDialog(ceVar3);
                                            textView = (TextView) ceVar3.d(-1);
                                            if (textView == null) {
                                                hxb.X(textView, jwb.q7, null);
                                                return;
                                            }
                                            return;
                                        }
                                        ceVar = ceVar2;
                                        if (!z2 || (((!z3 || z) && !z13) || rjc.z(user) || z14)) {
                                            z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                            if (!z8) {
                                                zc0Var3 = zc0Var2;
                                                z9 = z8;
                                                if (user == null) {
                                                }
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                                ce ceVar32 = ceVar;
                                                alertDialog$Builder.j(M0, new ud() { // from class: fh
                                                    @Override // ud
                                                    public final void p(ce ceVar4, int i) {
                                                        boolean z15 = z11;
                                                        final boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final qk7 qk7Var2 = qk7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = rjc.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final ewb ewbVar2 = ewbVar;
                                                            if (D) {
                                                                ck.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, qk7Var2, ewbVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                zk7 a03 = zk7.a0(eVar2.getCurrentAccount());
                                                                a03.a.b(new zj7(a03, user2.id, new sk7() { // from class: ye
                                                                    @Override // sk7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        qk7 qk7Var3 = qk7Var2;
                                                                        if (i2 < 50) {
                                                                            qk7Var3.f(zArr3[0]);
                                                                        } else {
                                                                            ck.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, qk7Var3, ewbVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (ve2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                final u11 h = alertDialog$Builder.a.h(-1, true, true);
                                                                h.d();
                                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                                tL_channels_getFutureCreatorAfterLeave.channel = li7.i1(chat3);
                                                                final int i2 = currentAccount;
                                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                                sc scVar = new sc((byte) 0);
                                                                final Activity activity = parentActivity;
                                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, scVar, new qkc() { // from class: ze
                                                                    @Override // qkc
                                                                    public final void a(Object obj, Object obj2) {
                                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                                        u11.this.c(false);
                                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                        qk7 qk7Var3 = qk7Var2;
                                                                        if (user4 == null) {
                                                                            qk7Var3.f(z16 || zArr2[0]);
                                                                            return;
                                                                        }
                                                                        Activity activity2 = activity;
                                                                        TLRPC.Chat chat4 = chat3;
                                                                        nf nfVar = new nf(activity2, chat4, user4, i2, qk7Var3, ewbVar2, (byte) 0);
                                                                        of ofVar = new of(qk7Var3, (byte) 0);
                                                                        e eVar3 = eVar2;
                                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                            return;
                                                                        }
                                                                        Context context = eVar3.getContext();
                                                                        TLRPC.User f3 = djc.h(eVar3.getCurrentAccount()).f();
                                                                        boolean V = ve2.V(chat4);
                                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                                        frameLayout.setClipToPadding(false);
                                                                        frameLayout.setClipChildren(false);
                                                                        lf0 lf0Var2 = new lf0(context);
                                                                        zc0 zc0Var7 = new zc0((ewb) null);
                                                                        zc0Var7.q(f3);
                                                                        lf0Var2.setRoundRadius(am.M(30.0f));
                                                                        lf0Var2.g(f3, zc0Var7);
                                                                        frameLayout.addView(lf0Var2, b1f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                        ImageView imageView = new ImageView(context);
                                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                        hxb.s(imageView, jwb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                        frameLayout.addView(imageView, b1f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                        ki kiVar = new ki(context);
                                                                        zc0 zc0Var8 = new zc0((ewb) null);
                                                                        zc0Var8.q(user4);
                                                                        kiVar.setRoundRadius(am.M(30.0f));
                                                                        kiVar.g(user4, zc0Var8);
                                                                        frameLayout.addView(kiVar, b1f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                        lf0 lf0Var3 = new lf0(context);
                                                                        zc0 zc0Var9 = new zc0((ewb) null);
                                                                        zc0Var9.p(chat4);
                                                                        lf0Var3.setRoundRadius(am.M(12.0f));
                                                                        lf0Var3.g(chat4, zc0Var9);
                                                                        frameLayout.addView(lf0Var3, b1f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                        ce ceVar5 = alertDialog$Builder2.a;
                                                                        ceVar5.M0 = -1.0f;
                                                                        ceVar5.W = frameLayout;
                                                                        ceVar5.S = jh6.M0(V ? 2131748727 : 2131748719, null);
                                                                        ceVar5.U = am.V2(jh6.a0(null, null, V ? 2131748728 : 2131748720, rjc.r(user4), chat4.title));
                                                                        alertDialog$Builder2.g(jh6.M0(2131754195, null), new m0(nfVar, (byte) 11));
                                                                        alertDialog$Builder2.h(jh6.M0(2131752564, null), null);
                                                                        alertDialog$Builder2.j(jh6.M0(V ? 2131748731 : 2131748717, null), new m0(ofVar, (byte) 12));
                                                                        ceVar5.show();
                                                                        View d = ceVar5.d(-1);
                                                                        if (d instanceof TextView) {
                                                                            hxb.X((TextView) d, jwb.q7, null);
                                                                        }
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            qk7Var2 = qk7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        qk7Var2.f(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                                eVar.showDialog(ceVar32);
                                                textView = (TextView) ceVar32.d(-1);
                                                if (textView == null) {
                                                }
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        ri2 ri2Var3 = new ri2(1, ewbVar, parentActivity);
                                        ri2VarArr[0] = ri2Var3;
                                        ri2Var3.setBackground(jwb.M0(false));
                                        if (!z8) {
                                            if (!ve2.T(chat) || chat.megagroup) {
                                                ri2VarArr[0].e(jh6.M0(2131751495, null), "", false, false, false);
                                            } else {
                                                ri2VarArr[0].e(jh6.M0(2131751516, null), "", false, false, false);
                                            }
                                            z10 = true;
                                        } else if (z) {
                                            z10 = true;
                                            ri2VarArr[0].e(jh6.a0(null, null, 2131752039, rjc.k(user, true)), "", false, false, false);
                                        } else {
                                            z10 = true;
                                            ri2VarArr[0].e(jh6.a0(null, null, 2131751484, rjc.k(user, true)), "", false, false, false);
                                        }
                                        ri2VarArr[0].setMultiline(z10);
                                        zc0Var3 = zc0Var2;
                                        ri2VarArr[0].setPadding(!jh6.a0 ? am.M(16.0f) : am.M(f2), am.M(f), !jh6.a0 ? am.M(f2) : am.M(16.0f), am.M(f));
                                        jiVar.addView(ri2VarArr[0], b1f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        eh ehVar = new eh(z8, chat, alertDialog$Builder, zArr);
                                        ri2VarArr[0].setOnClickListener(new t(zArr, ehVar, (byte) 15));
                                        if (z5) {
                                            ri2 ri2Var4 = ri2VarArr[0];
                                            zArr[0] = true;
                                            ri2Var4.c(true, false);
                                            ehVar.run();
                                        }
                                        z9 = z8;
                                        if (user == null) {
                                        }
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                        ce ceVar322 = ceVar;
                                        alertDialog$Builder.j(M0, new ud() { // from class: fh
                                            @Override // ud
                                            public final void p(ce ceVar4, int i) {
                                                boolean z15 = z11;
                                                final boolean z16 = z2;
                                                final boolean[] zArr2 = zArr;
                                                final qk7 qk7Var2 = qk7Var;
                                                boolean z17 = true;
                                                if (!z15 && !z16 && !z3) {
                                                    final TLRPC.User user2 = user;
                                                    boolean D = rjc.D(user2);
                                                    final e eVar2 = eVar;
                                                    final boolean z18 = z;
                                                    final TLRPC.Chat chat3 = chat;
                                                    final boolean z19 = z4;
                                                    final boolean z20 = z6;
                                                    final ewb ewbVar2 = ewbVar;
                                                    if (D) {
                                                        ck.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, qk7Var2, ewbVar2);
                                                        return;
                                                    }
                                                    if (user2 != null && zArr2[0]) {
                                                        zk7 a03 = zk7.a0(eVar2.getCurrentAccount());
                                                        a03.a.b(new zj7(a03, user2.id, new sk7() { // from class: ye
                                                            @Override // sk7
                                                            public final void a(int i2) {
                                                                boolean[] zArr3 = zArr2;
                                                                qk7 qk7Var3 = qk7Var2;
                                                                if (i2 < 50) {
                                                                    qk7Var3.f(zArr3[0]);
                                                                } else {
                                                                    ck.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, qk7Var3, ewbVar2);
                                                                }
                                                            }
                                                        }, (byte) 0));
                                                        return;
                                                    }
                                                    if (ve2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                        final u11 h = alertDialog$Builder.a.h(-1, true, true);
                                                        h.d();
                                                        TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                        tL_channels_getFutureCreatorAfterLeave.channel = li7.i1(chat3);
                                                        final int i2 = currentAccount;
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                        sc scVar = new sc((byte) 0);
                                                        final Activity activity = parentActivity;
                                                        connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, scVar, new qkc() { // from class: ze
                                                            @Override // qkc
                                                            public final void a(Object obj, Object obj2) {
                                                                TLRPC.User user3 = (TLRPC.User) obj;
                                                                u11.this.c(false);
                                                                TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                qk7 qk7Var3 = qk7Var2;
                                                                if (user4 == null) {
                                                                    qk7Var3.f(z16 || zArr2[0]);
                                                                    return;
                                                                }
                                                                Activity activity2 = activity;
                                                                TLRPC.Chat chat4 = chat3;
                                                                nf nfVar = new nf(activity2, chat4, user4, i2, qk7Var3, ewbVar2, (byte) 0);
                                                                of ofVar = new of(qk7Var3, (byte) 0);
                                                                e eVar3 = eVar2;
                                                                if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                    return;
                                                                }
                                                                Context context = eVar3.getContext();
                                                                TLRPC.User f3 = djc.h(eVar3.getCurrentAccount()).f();
                                                                boolean V = ve2.V(chat4);
                                                                FrameLayout frameLayout = new FrameLayout(context);
                                                                frameLayout.setClipToPadding(false);
                                                                frameLayout.setClipChildren(false);
                                                                lf0 lf0Var2 = new lf0(context);
                                                                zc0 zc0Var7 = new zc0((ewb) null);
                                                                zc0Var7.q(f3);
                                                                lf0Var2.setRoundRadius(am.M(30.0f));
                                                                lf0Var2.g(f3, zc0Var7);
                                                                frameLayout.addView(lf0Var2, b1f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                ImageView imageView = new ImageView(context);
                                                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                hxb.s(imageView, jwb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                frameLayout.addView(imageView, b1f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                ki kiVar = new ki(context);
                                                                zc0 zc0Var8 = new zc0((ewb) null);
                                                                zc0Var8.q(user4);
                                                                kiVar.setRoundRadius(am.M(30.0f));
                                                                kiVar.g(user4, zc0Var8);
                                                                frameLayout.addView(kiVar, b1f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                lf0 lf0Var3 = new lf0(context);
                                                                zc0 zc0Var9 = new zc0((ewb) null);
                                                                zc0Var9.p(chat4);
                                                                lf0Var3.setRoundRadius(am.M(12.0f));
                                                                lf0Var3.g(chat4, zc0Var9);
                                                                frameLayout.addView(lf0Var3, b1f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                ce ceVar5 = alertDialog$Builder2.a;
                                                                ceVar5.M0 = -1.0f;
                                                                ceVar5.W = frameLayout;
                                                                ceVar5.S = jh6.M0(V ? 2131748727 : 2131748719, null);
                                                                ceVar5.U = am.V2(jh6.a0(null, null, V ? 2131748728 : 2131748720, rjc.r(user4), chat4.title));
                                                                alertDialog$Builder2.g(jh6.M0(2131754195, null), new m0(nfVar, (byte) 11));
                                                                alertDialog$Builder2.h(jh6.M0(2131752564, null), null);
                                                                alertDialog$Builder2.j(jh6.M0(V ? 2131748731 : 2131748717, null), new m0(ofVar, (byte) 12));
                                                                ceVar5.show();
                                                                View d = ceVar5.d(-1);
                                                                if (d instanceof TextView) {
                                                                    hxb.X((TextView) d, jwb.q7, null);
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    qk7Var2 = qk7Var2;
                                                }
                                                if (!z16 && !zArr2[0]) {
                                                    z17 = false;
                                                }
                                                qk7Var2.f(z17);
                                            }
                                        });
                                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                        eVar.showDialog(ceVar322);
                                        textView = (TextView) ceVar322.d(-1);
                                        if (textView == null) {
                                        }
                                    } else {
                                        ceVar = ceVar2;
                                        zc0Var2 = zc0Var;
                                    }
                                } else {
                                    ceVar = ceVar2;
                                    zc0Var2 = zc0Var;
                                    f = 10.0f;
                                }
                                f2 = 8.0f;
                                if (z2) {
                                }
                                if (z4) {
                                }
                                if (!z8) {
                                }
                                ri2 ri2Var32 = new ri2(1, ewbVar, parentActivity);
                                ri2VarArr[0] = ri2Var32;
                                ri2Var32.setBackground(jwb.M0(false));
                                if (!z8) {
                                }
                                ri2VarArr[0].setMultiline(z10);
                                zc0Var3 = zc0Var2;
                                ri2VarArr[0].setPadding(!jh6.a0 ? am.M(16.0f) : am.M(f2), am.M(f), !jh6.a0 ? am.M(f2) : am.M(16.0f), am.M(f));
                                jiVar.addView(ri2VarArr[0], b1f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                eh ehVar2 = new eh(z8, chat, alertDialog$Builder, zArr);
                                ri2VarArr[0].setOnClickListener(new t(zArr, ehVar2, (byte) 15));
                                if (z5) {
                                }
                                z9 = z8;
                                if (user == null) {
                                }
                                if (z2) {
                                }
                                if (!z2) {
                                }
                                ce ceVar3222 = ceVar;
                                alertDialog$Builder.j(M0, new ud() { // from class: fh
                                    @Override // ud
                                    public final void p(ce ceVar4, int i) {
                                        boolean z15 = z11;
                                        final boolean z16 = z2;
                                        final boolean[] zArr2 = zArr;
                                        final qk7 qk7Var2 = qk7Var;
                                        boolean z17 = true;
                                        if (!z15 && !z16 && !z3) {
                                            final TLRPC.User user2 = user;
                                            boolean D = rjc.D(user2);
                                            final e eVar2 = eVar;
                                            final boolean z18 = z;
                                            final TLRPC.Chat chat3 = chat;
                                            final boolean z19 = z4;
                                            final boolean z20 = z6;
                                            final ewb ewbVar2 = ewbVar;
                                            if (D) {
                                                ck.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, qk7Var2, ewbVar2);
                                                return;
                                            }
                                            if (user2 != null && zArr2[0]) {
                                                zk7 a03 = zk7.a0(eVar2.getCurrentAccount());
                                                a03.a.b(new zj7(a03, user2.id, new sk7() { // from class: ye
                                                    @Override // sk7
                                                    public final void a(int i2) {
                                                        boolean[] zArr3 = zArr2;
                                                        qk7 qk7Var3 = qk7Var2;
                                                        if (i2 < 50) {
                                                            qk7Var3.f(zArr3[0]);
                                                        } else {
                                                            ck.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, qk7Var3, ewbVar2);
                                                        }
                                                    }
                                                }, (byte) 0));
                                                return;
                                            }
                                            if (ve2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                final u11 h = alertDialog$Builder.a.h(-1, true, true);
                                                h.d();
                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                tL_channels_getFutureCreatorAfterLeave.channel = li7.i1(chat3);
                                                final int i2 = currentAccount;
                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                sc scVar = new sc((byte) 0);
                                                final Activity activity = parentActivity;
                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, scVar, new qkc() { // from class: ze
                                                    @Override // qkc
                                                    public final void a(Object obj, Object obj2) {
                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                        u11.this.c(false);
                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                        qk7 qk7Var3 = qk7Var2;
                                                        if (user4 == null) {
                                                            qk7Var3.f(z16 || zArr2[0]);
                                                            return;
                                                        }
                                                        Activity activity2 = activity;
                                                        TLRPC.Chat chat4 = chat3;
                                                        nf nfVar = new nf(activity2, chat4, user4, i2, qk7Var3, ewbVar2, (byte) 0);
                                                        of ofVar = new of(qk7Var3, (byte) 0);
                                                        e eVar3 = eVar2;
                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                            return;
                                                        }
                                                        Context context = eVar3.getContext();
                                                        TLRPC.User f3 = djc.h(eVar3.getCurrentAccount()).f();
                                                        boolean V = ve2.V(chat4);
                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                        frameLayout.setClipToPadding(false);
                                                        frameLayout.setClipChildren(false);
                                                        lf0 lf0Var2 = new lf0(context);
                                                        zc0 zc0Var7 = new zc0((ewb) null);
                                                        zc0Var7.q(f3);
                                                        lf0Var2.setRoundRadius(am.M(30.0f));
                                                        lf0Var2.g(f3, zc0Var7);
                                                        frameLayout.addView(lf0Var2, b1f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                        ImageView imageView = new ImageView(context);
                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                        hxb.s(imageView, jwb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                        frameLayout.addView(imageView, b1f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                        ki kiVar = new ki(context);
                                                        zc0 zc0Var8 = new zc0((ewb) null);
                                                        zc0Var8.q(user4);
                                                        kiVar.setRoundRadius(am.M(30.0f));
                                                        kiVar.g(user4, zc0Var8);
                                                        frameLayout.addView(kiVar, b1f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                        lf0 lf0Var3 = new lf0(context);
                                                        zc0 zc0Var9 = new zc0((ewb) null);
                                                        zc0Var9.p(chat4);
                                                        lf0Var3.setRoundRadius(am.M(12.0f));
                                                        lf0Var3.g(chat4, zc0Var9);
                                                        frameLayout.addView(lf0Var3, b1f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                        ce ceVar5 = alertDialog$Builder2.a;
                                                        ceVar5.M0 = -1.0f;
                                                        ceVar5.W = frameLayout;
                                                        ceVar5.S = jh6.M0(V ? 2131748727 : 2131748719, null);
                                                        ceVar5.U = am.V2(jh6.a0(null, null, V ? 2131748728 : 2131748720, rjc.r(user4), chat4.title));
                                                        alertDialog$Builder2.g(jh6.M0(2131754195, null), new m0(nfVar, (byte) 11));
                                                        alertDialog$Builder2.h(jh6.M0(2131752564, null), null);
                                                        alertDialog$Builder2.j(jh6.M0(V ? 2131748731 : 2131748717, null), new m0(ofVar, (byte) 12));
                                                        ceVar5.show();
                                                        View d = ceVar5.d(-1);
                                                        if (d instanceof TextView) {
                                                            hxb.X((TextView) d, jwb.q7, null);
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            qk7Var2 = qk7Var2;
                                        }
                                        if (!z16 && !zArr2[0]) {
                                            z17 = false;
                                        }
                                        qk7Var2.f(z17);
                                    }
                                });
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                eVar.showDialog(ceVar3222);
                                textView = (TextView) ceVar3222.d(-1);
                                if (textView == null) {
                                }
                            }

                            public static ce s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                TextView textView;
                                ce M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                eVar.showDialog(M);
                                if (z && (textView = (TextView) M.d(-1)) != null) {
                                    hxb.X(textView, jwb.q7, null);
                                }
                                return M;
                            }

                            public static ce t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, ewb ewbVar) {
                                int i2;
                                SharedPreferences sharedPreferences = li7.s1(djc.t0).Z3;
                                final String p = pw7.p(j, j2, false);
                                if (j != 0) {
                                    StringBuilder sb = new StringBuilder("color_");
                                    sb.append(p);
                                    i2 = sharedPreferences.contains(sb.toString()) ? xz6.g("color_", p, sharedPreferences, -16776961) : fi3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                } else {
                                    i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                }
                                LinearLayout l = ku2.l(activity, 1);
                                String[] strArr = {jh6.M0(2131751971, null), jh6.M0(2131751976, null), jh6.M0(2131751965, null), jh6.M0(2131751977, null), jh6.M0(2131751978, null), jh6.M0(2131751979, null), jh6.M0(2131751967, null), jh6.M0(2131751972, null), jh6.M0(2131751966, null)};
                                final int[] iArr = {i2};
                                for (int i3 = 0; i3 < 9; i3++) {
                                    ha9 ha9Var = new ha9(activity, ewbVar);
                                    ha9Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                                    ha9Var.setTag(Integer.valueOf(i3));
                                    int i4 = htb.e[i3];
                                    ha9Var.a(i4, i4);
                                    ha9Var.b(strArr[i3], i2 == htb.f[i3]);
                                    l.addView(ha9Var);
                                    ha9Var.setOnClickListener(new gg(l, iArr));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
                                String M0 = jh6.M0(2131748716, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                alertDialog$Builder.n(l);
                                alertDialog$Builder.j(jh6.M0(2131745200, null), new ud() { // from class: hg
                                    @Override // ud
                                    public final void p(ce ceVar2, int i5) {
                                        SharedPreferences.Editor edit = li7.s1(djc.t0).Z3.edit();
                                        long j3 = j;
                                        int[] iArr2 = iArr;
                                        if (j3 != 0) {
                                            edit.putInt(j10.i("color_", p), iArr2[0]);
                                            pw7.n(djc.t0).f(j3, j2);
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
                                            pw7.n(djc.t0).g(i6);
                                        }
                                        edit.commit();
                                        runnable.run();
                                    }
                                });
                                alertDialog$Builder.h(jh6.M0(2131748715, null), new eg(j, i, (Object) runnable, (byte) 1));
                                if (j != 0) {
                                    alertDialog$Builder.g(jh6.M0(2131751559, null), new o(p, runnable, (byte) 5));
                                }
                                return ceVar;
                            }

                            public static void t0(String str, e eVar) {
                                if (str == null) {
                                    return;
                                }
                                Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                            }

                            public static void u(e eVar, String str, String str2, String str3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = jh6.M0(2131751747, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = jh6.a0("ContactNotRegistered", null, 2131751748, px2.m(0, str, str2));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder.j(jh6.M0(2131748904, null), new tf((byte) 0, str3, eVar));
                                eVar.showDialog(ceVar);
                            }

                            public static ce u0(Context context, String str, boolean z) {
                                if (context == null || str == null) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                String M0 = jh6.M0(R.string.AppName, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = str;
                                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                if (z) {
                                    alertDialog$Builder.g(jh6.M0(2131743395, null), new jh(context, (byte) 1));
                                }
                                return alertDialog$Builder.o();
                            }

                            public static AlertDialog$Builder v(Activity activity, final sk7 sk7Var) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                int i = jwb.L5;
                                final byte b = 0;
                                alertDialog$Builder.l(R.raw.permission_request_contacts, 72, jwb.x0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.a.U = am.V2(jh6.M0(2131751733, null));
                                alertDialog$Builder.j(jh6.M0(2131751732, null), new ud() { // from class: oh
                                    @Override // ud
                                    public final void p(ce ceVar, int i2) {
                                        byte b2 = b;
                                        sk7 sk7Var2 = sk7Var;
                                        switch (b2) {
                                            case 0:
                                                sk7Var2.a(1);
                                                break;
                                            default:
                                                sk7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                final byte b2 = 1;
                                alertDialog$Builder.g(jh6.M0(2131751731, null), new ud() { // from class: oh
                                    @Override // ud
                                    public final void p(ce ceVar, int i2) {
                                        byte b22 = b2;
                                        sk7 sk7Var2 = sk7Var;
                                        switch (b22) {
                                            case 0:
                                                sk7Var2.a(1);
                                                break;
                                            default:
                                                sk7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                return alertDialog$Builder;
                            }

                            public static void v0(ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(2, ox7Var2.getValue());
                                calendar.set(1, ox7Var3.getValue());
                                ox7Var.setMinValue(1);
                                ox7Var.setMaxValue(calendar.getActualMaximum(5));
                            }

                            public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, vf vfVar) {
                                if (context == null) {
                                    return null;
                                }
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                final ox7 ox7Var = new ox7(context, null);
                                final ox7 ox7Var2 = new ox7(context, null);
                                final ox7 ox7Var3 = new ox7(context, null);
                                linearLayout.addView(ox7Var2, b1f.l(0.3f, 0, -2));
                                final byte b = 0;
                                ox7Var2.setOnScrollListener(new lx7() { // from class: jg
                                    @Override // lx7
                                    public final void b(int i7) {
                                        byte b2 = b;
                                        ox7 ox7Var4 = ox7Var3;
                                        ox7 ox7Var5 = ox7Var;
                                        ox7 ox7Var6 = ox7Var2;
                                        boolean z2 = z;
                                        switch (b2) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    ck.d(ox7Var6, ox7Var5, ox7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    ck.d(ox7Var6, ox7Var5, ox7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    ck.d(ox7Var6, ox7Var5, ox7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ox7Var.setMinValue(0);
                                ox7Var.setMaxValue(11);
                                linearLayout.addView(ox7Var, b1f.l(0.3f, 0, -2));
                                ox7Var.setFormatter(new e((byte) 22));
                                ox7Var.setOnValueChangedListener(new kg(ox7Var2, ox7Var, ox7Var3, (byte) 0));
                                final byte b2 = 1;
                                ox7Var.setOnScrollListener(new lx7() { // from class: jg
                                    @Override // lx7
                                    public final void b(int i7) {
                                        byte b22 = b2;
                                        ox7 ox7Var4 = ox7Var3;
                                        ox7 ox7Var5 = ox7Var;
                                        ox7 ox7Var6 = ox7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    ck.d(ox7Var6, ox7Var5, ox7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    ck.d(ox7Var6, ox7Var5, ox7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    ck.d(ox7Var6, ox7Var5, ox7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i7 = calendar.get(1);
                                ox7Var3.setMinValue(i + i7);
                                ox7Var3.setMaxValue(i2 + i7);
                                ox7Var3.setValue(i7 + i3);
                                linearLayout.addView(ox7Var3, b1f.l(0.4f, 0, -2));
                                ox7Var3.setOnValueChangedListener(new kg(ox7Var2, ox7Var, ox7Var3, (byte) 1));
                                final byte b3 = 2;
                                ox7Var3.setOnScrollListener(new lx7() { // from class: jg
                                    @Override // lx7
                                    public final void b(int i72) {
                                        byte b22 = b3;
                                        ox7 ox7Var4 = ox7Var3;
                                        ox7 ox7Var5 = ox7Var;
                                        ox7 ox7Var6 = ox7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i72 == 0) {
                                                    ck.d(ox7Var6, ox7Var5, ox7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i72 == 0) {
                                                    ck.d(ox7Var6, ox7Var5, ox7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i72 == 0) {
                                                    ck.d(ox7Var6, ox7Var5, ox7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                v0(ox7Var2, ox7Var, ox7Var3);
                                if (z) {
                                    d(ox7Var2, ox7Var, ox7Var3);
                                }
                                if (i4 != -1) {
                                    ox7Var2.setValue(i4);
                                    ox7Var.setValue(i5);
                                    ox7Var3.setValue(i6);
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                alertDialog$Builder.a.S = str;
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(jh6.M0(2131745200, null), new lg(z, ox7Var2, ox7Var, ox7Var3, vfVar));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                return alertDialog$Builder;
                            }

                            public static void x(Context context, String str, String str2, long j, ak akVar) {
                                if (context == null) {
                                    return;
                                }
                                int x0 = jwb.x0(null, jwb.j5, false);
                                int x02 = jwb.x0(null, jwb.h5, false);
                                jwb.x0(null, jwb.yj, false);
                                jwb.x0(null, jwb.Cj, false);
                                jwb.x0(null, jwb.E8, false);
                                jwb.x0(null, jwb.G8, false);
                                jwb.x0(null, jwb.i6, false);
                                int x03 = jwb.x0(null, jwb.Hi, false);
                                int x04 = jwb.x0(null, jwb.Di, false);
                                int x05 = jwb.x0(null, jwb.Fi, false);
                                xhd xhdVar = new xhd(context, null);
                                ((vy0) xhdVar.a).u0 = false;
                                ox7 ox7Var = new ox7(context, null);
                                ox7Var.setTextColor(x0);
                                ox7Var.setTextOffset(am.M(10.0f));
                                ox7Var.setItemCount(5);
                                yi yiVar = new yi(context, null);
                                yiVar.setItemCount(5);
                                yiVar.setTextColor(x0);
                                yiVar.setTextOffset(-am.M(10.0f));
                                aj ajVar = new aj(context, null);
                                ajVar.setItemCount(5);
                                ajVar.setTextColor(x0);
                                ajVar.setTextOffset(-am.M(34.0f));
                                ox7 ox7Var2 = ox7Var;
                                ti tiVar = new ti(context, ox7Var2, yiVar, ajVar, (byte) 2);
                                tiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                tiVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                textView.setTextColor(x0);
                                textView.setTextSize(1, 20.0f);
                                textView.setTypeface(am.o());
                                frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new r8((byte) 4));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                tiVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                zb zbVar = new zb(context, (byte) 2);
                                linearLayout.addView(ox7Var2, b1f.l(0.5f, 0, ru7.s4));
                                ox7Var2.setMinValue(0);
                                ox7Var2.setMaxValue(365);
                                ox7Var2.setWrapSelectorWheel(false);
                                ox7Var2.setFormatter(new e((byte) 25));
                                bf bfVar = new bf((Object) ox7Var2, (Object) yiVar, (Object) ajVar, (byte) 1);
                                ox7Var2.setOnValueChangedListener(bfVar);
                                yiVar.setMinValue(0);
                                yiVar.setMaxValue(23);
                                linearLayout.addView(yiVar, b1f.l(0.2f, 0, ru7.s4));
                                yiVar.setFormatter(new e((byte) 26));
                                yiVar.setOnValueChangedListener(bfVar);
                                ajVar.setMinValue(0);
                                ajVar.setMaxValue(59);
                                ajVar.setValue(0);
                                ajVar.setFormatter(new e((byte) 27));
                                linearLayout.addView(ajVar, b1f.l(0.3f, 0, ru7.s4));
                                ajVar.setOnValueChangedListener(bfVar);
                                if (j > 0 && j != 2147483646) {
                                    long j2 = j * 1000;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.set(12, 0);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    calendar.set(11, 0);
                                    int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                                    calendar.setTimeInMillis(j2);
                                    if (timeInMillis >= 0) {
                                        ajVar.setValue(calendar.get(12));
                                        yiVar.setValue(calendar.get(11));
                                        ox7Var2 = ox7Var2;
                                        ox7Var2.setValue(timeInMillis);
                                    } else {
                                        ox7Var2 = ox7Var2;
                                    }
                                }
                                g(null, null, 0L, 0L, 0, ox7Var2, yiVar, ajVar);
                                zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                                zbVar.setGravity(17);
                                zbVar.setTextColor(x03);
                                zbVar.setTextSize(1, 14.0f);
                                zbVar.setTypeface(am.o());
                                int M = am.M(8.0f);
                                zbVar.setBackgroundDrawable(jwb.i0(M, M, M, M, x04, x05, x05));
                                zbVar.setText(str2);
                                tiVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                                zbVar.setOnClickListener(new qg(ox7Var2, yiVar, ajVar, calendar, akVar, xhdVar, (byte) 0));
                                vy0 vy0Var = (vy0) xhdVar.a;
                                vy0Var.N = tiVar;
                                vy0Var.show();
                                vy0Var.o0(x02);
                                vy0Var.G(x02);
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
                            /* JADX WARN: Type inference failed for: r8v32, types: [ewb, java.lang.String, ud] */
                            /* JADX WARN: Type inference failed for: r8v34 */
                            /* JADX WARN: Type inference failed for: r8v57 */
                            /* JADX WARN: Type inference failed for: r8v58 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final ca7 ca7Var, final SparseArray[] sparseArrayArr, final x97 x97Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final pn1 pn1Var, final ewb ewbVar) {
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
                                ce ceVar;
                                int i6;
                                boolean z9;
                                boolean z10;
                                boolean z11;
                                ri2 ri2Var;
                                String str;
                                int i7;
                                int i8;
                                TLRPC.MessageAction messageAction;
                                final boolean z12;
                                ce ceVar2;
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
                                ca7 ca7Var2 = ca7Var;
                                boolean z15 = i2 == 1;
                                boolean z16 = i2 == 3;
                                if (eVar == null) {
                                    return;
                                }
                                if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ewbVar, parentActivity);
                                float f = pn1Var != null ? 0.5f : 0.6f;
                                ce ceVar3 = alertDialog$Builder2.a;
                                ceVar3.O0 = f;
                                int size = x97Var != null ? x97Var.d.size() : ca7Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                if (encryptedChat != null) {
                                    z = z16;
                                    j2 = fi3.E(encryptedChat.id);
                                } else {
                                    z = z16;
                                    j2 = user != null ? user.id : -chat.id;
                                }
                                if (z15) {
                                    if (ca7Var2 == null || (message = ca7Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                        if (x97Var != null) {
                                            ArrayList arrayList = x97Var.d;
                                            if (!arrayList.isEmpty() && arrayList.get(0) != null && ((ca7) arrayList.get(0)).k != null && ((ca7) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                int i15 = ((ca7) arrayList.get(0)).k.date;
                                                i13 = ((ca7) arrayList.get(0)).k.schedule_repeat_period;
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
                                        String a0 = jh6.a0(null, null, 2131748244, Integer.valueOf(i13));
                                        if (i13 == 31536000) {
                                            a0 = jh6.M0(2131748240, null);
                                        } else if (i13 >= 2592000) {
                                            a0 = jh6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                        } else if (i13 >= 604800) {
                                            a0 = jh6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                        } else if (i13 >= 86400) {
                                            a0 = jh6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                        }
                                        String str4 = a0;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ewbVar, parentActivity);
                                        String M0 = jh6.M0(2131748238, null);
                                        ce ceVar4 = alertDialog$Builder3.a;
                                        ceVar4.S = M0;
                                        ceVar4.U = jh6.M0(2131748239, null);
                                        final int i16 = i12;
                                        alertDialog$Builder3.g(str4, new ud() { // from class: sh
                                            @Override // ud
                                            public final void p(ce ceVar5, int i17) {
                                                x97 x97Var2 = x97.this;
                                                int i18 = currentAccount;
                                                e eVar2 = eVar;
                                                int i19 = i16;
                                                int i20 = i13;
                                                if (x97Var2 != null) {
                                                    ArrayList arrayList2 = x97Var2.d;
                                                    if (!arrayList2.isEmpty()) {
                                                        ifa.B(i18).t((ca7) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                        return;
                                                    }
                                                }
                                                ifa.B(i18).t(ca7Var, eVar2, i19 + i20, i20);
                                            }
                                        });
                                        final long j3 = j2;
                                        final boolean z17 = z;
                                        alertDialog$Builder3.h(jh6.M0(2131748251, null), new ud() { // from class: wh
                                            @Override // ud
                                            public final void p(ce ceVar5, int i17) {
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
                                                long e = z18 ? djc.h(i20).e() : j3;
                                                ca7 ca7Var3 = ca7Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j6 = j;
                                                int i21 = i;
                                                int i22 = i2;
                                                ArrayList arrayList5 = null;
                                                if (ca7Var3 != null) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    x97 x97Var2 = x97Var;
                                                    if (x97Var2 != null) {
                                                        ArrayList arrayList7 = x97Var2.d;
                                                        int i23 = 0;
                                                        while (i23 < arrayList7.size()) {
                                                            ca7 ca7Var4 = (ca7) arrayList7.get(i23);
                                                            arrayList6.add(Integer.valueOf(ca7Var4.f1()));
                                                            if (encryptedChat2 != null) {
                                                                arrayList4 = arrayList6;
                                                                if (ca7Var4.k.random_id == 0 || ca7Var4.D == 10) {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                } else {
                                                                    if (arrayList5 == null) {
                                                                        arrayList5 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList8 = arrayList5;
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList8.add(Long.valueOf(ca7Var4.k.random_id));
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
                                                        arrayList6.add(Integer.valueOf(ca7Var3.f1()));
                                                        if (encryptedChat2 != null && ca7Var3.k.random_id != 0 && ca7Var3.D != 10) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(Long.valueOf(ca7Var3.k.random_id));
                                                            arrayList3 = arrayList9;
                                                            li7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = ca7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                        }
                                                    }
                                                    arrayList3 = arrayList5;
                                                    li7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = ca7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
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
                                                                ca7 ca7Var5 = (ca7) sparseArrayArr2[i24].valueAt(i26);
                                                                long j8 = ca7Var5.k.random_id;
                                                                if (j8 != 0 && ca7Var5.D != 10) {
                                                                    arrayList11.add(Long.valueOf(j8));
                                                                }
                                                            }
                                                            arrayList2 = arrayList11;
                                                        } else {
                                                            arrayList2 = null;
                                                        }
                                                        li7.s1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                        sparseArrayArr2[i24].clear();
                                                        i24--;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        });
                                        alertDialog$Builder3.j(jh6.M0(2131752564, null), null);
                                        alertDialog$Builder3.c(-2);
                                        alertDialog$Builder3.c(-3);
                                        final byte b = 2;
                                        ceVar4.O = new DialogInterface.OnDismissListener() { // from class: th
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b2 = b;
                                                pn1 pn1Var2 = pn1Var;
                                                switch (b2) {
                                                    case 0:
                                                        pn1Var2.run();
                                                        break;
                                                    case 1:
                                                        if (pn1Var2 != null) {
                                                            pn1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (pn1Var2 != null) {
                                                            pn1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                    ca7Var2 = ca7Var;
                                }
                                final pn1 pn1Var2 = pn1Var;
                                final int i17 = currentAccount;
                                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                li7.s1(i17).n4.h.g(TimeUnit.SECONDS);
                                if (ca7Var2 != null) {
                                    z3 = !ca7Var2.U2() || Math.abs(currentTime - ca7Var2.k.date) > 86400;
                                    if (ca7Var2.Q3()) {
                                        TLRPC.Message message2 = ca7Var2.k;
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
                                                ca7 ca7Var3 = (ca7) sparseArrayArr[i3].valueAt(i19);
                                                if (ca7Var3.U2()) {
                                                    i4 = i19;
                                                } else {
                                                    i4 = i19;
                                                }
                                                z18 = true;
                                                if (ca7Var3.Q3()) {
                                                    TLRPC.Message message3 = ca7Var3.k;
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
                                if (x97Var != null) {
                                    ArrayList arrayList2 = x97Var.d;
                                    z6 = z4;
                                    z5 = z3;
                                    int i20 = 0;
                                    while (i20 < arrayList2.size()) {
                                        ca7 ca7Var4 = (ca7) arrayList2.get(i20);
                                        if (ca7Var4.Q3()) {
                                            TLRPC.Message message4 = ca7Var4.k;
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
                                boolean z20 = user != null && li7.s1(i17).X2;
                                int i21 = user != null ? li7.s1(i17).W2 : li7.s1(i17).V2;
                                if (encryptedChat == null && user != null && z20) {
                                    z7 = z20;
                                    if (i21 == Integer.MAX_VALUE) {
                                        z8 = true;
                                        if (chat != null || !chat.megagroup || z15 || z) {
                                            i5 = i17;
                                            if (!z15 || z || ve2.T(chat) || encryptedChat != null) {
                                                ceVar = ceVar3;
                                                i6 = 0;
                                                z9 = false;
                                            } else {
                                                if ((user == null || user.id == djc.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                    i6 = 0;
                                                    z11 = false;
                                                } else if (ca7Var2 != null) {
                                                    i6 = (ca7Var2.n4() || !((messageAction = ca7Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(ca7Var2.O3() || z7 || ve2.N(chat)) || currentTime - ca7Var2.k.date > i21)) ? 0 : 1;
                                                    z11 = !ca7Var2.O3();
                                                } else {
                                                    int i22 = 1;
                                                    z11 = false;
                                                    int i23 = 0;
                                                    while (i22 >= 0) {
                                                        int i24 = 0;
                                                        while (true) {
                                                            i8 = i22;
                                                            if (i24 < sparseArrayArr[i22].size()) {
                                                                ca7 ca7Var5 = (ca7) sparseArrayArr[i8].valueAt(i24);
                                                                int i25 = i24;
                                                                TLRPC.MessageAction messageAction3 = ca7Var5.k.action;
                                                                boolean z21 = z11;
                                                                if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((ca7Var5.O3() || z7 || (chat != null && ve2.w(2, chat))) && currentTime - ca7Var5.k.date <= i21)) {
                                                                    i23++;
                                                                    if (!z21 && !ca7Var5.O3()) {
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
                                                if (i6 <= 0 || !z5 || (user != null && rjc.z(user))) {
                                                    ceVar = ceVar3;
                                                    z9 = z11;
                                                } else {
                                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                    ri2 ri2Var2 = new ri2(1, ewbVar, parentActivity);
                                                    ri2Var2.setBackgroundDrawable(jwb.M0(false));
                                                    if (z8) {
                                                        ri2Var = ri2Var2;
                                                        ri2Var.e(jh6.a0("DeleteMessagesOptionAlso", null, 2131751484, rjc.k(user, true)), "", false, false, false);
                                                    } else {
                                                        ri2Var = ri2Var2;
                                                        if (chat == null) {
                                                            str = null;
                                                            i7 = 2131751485;
                                                        } else if (z11 || i6 == size) {
                                                            ri2Var.e(jh6.M0(2131751499, null), "", false, false, false);
                                                        } else {
                                                            i7 = 2131751485;
                                                            str = null;
                                                        }
                                                        ri2Var.e(jh6.M0(i7, str), "", false, false, false);
                                                    }
                                                    ri2 ri2Var3 = ri2Var;
                                                    ri2Var3.setPadding(jh6.a0 ? am.M(16.0f) : am.M(8.0f), 0, jh6.a0 ? am.M(8.0f) : am.M(16.0f), 0);
                                                    frameLayout.addView(ri2Var3, b1f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    ri2Var3.setOnClickListener(new we(zArr, (byte) 4));
                                                    alertDialog$Builder2.n(frameLayout);
                                                    ceVar3.H = (byte) 9;
                                                    ceVar = ceVar3;
                                                    z9 = z11;
                                                    z10 = true;
                                                }
                                            }
                                            z10 = false;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            if (ca7Var2 != null) {
                                                TLRPC.MessageAction messageAction4 = ca7Var2.k.action;
                                                if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                    if (x97Var != null) {
                                                        arrayList3.addAll(x97Var.d);
                                                    } else {
                                                        arrayList3.add(ca7Var2);
                                                    }
                                                }
                                                i9 = (!ca7Var2.n4() && ca7.B0(ca7Var2.k) == j && ((messageAction2 = ca7Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && ca7Var2.O3() && currentTime - ca7Var2.k.date <= i21) ? 1 : 0;
                                            } else {
                                                int i26 = 1;
                                                int i27 = 0;
                                                while (i26 >= 0) {
                                                    int i28 = i27;
                                                    int i29 = 0;
                                                    while (i29 < sparseArrayArr[i26].size()) {
                                                        ca7 ca7Var6 = (ca7) sparseArrayArr[i26].valueAt(i29);
                                                        int i30 = i29;
                                                        if (i26 == 1 && ca7Var6.O3()) {
                                                            TLRPC.Message message5 = ca7Var6.k;
                                                            i10 = i26;
                                                            if (message5.action == null && currentTime - message5.date <= i21) {
                                                                i28++;
                                                            }
                                                        } else {
                                                            i10 = i26;
                                                        }
                                                        arrayList3.add(ca7Var6);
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
                                            ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new xh(b2)).mapToLong(new yh(b2)).distinct().mapToObj(new LongFunction() { // from class: zh
                                                @Override // java.util.function.LongFunction
                                                public final Object apply(long j4) {
                                                    int i32 = i17;
                                                    return j4 > 0 ? li7.s1(i32).X1(Long.valueOf(j4)) : li7.s1(i32).M0(Long.valueOf(-j4));
                                                }
                                            }).filter(new xh((byte) 1)).filter(new ai((byte) 0, djc.h(i17).e())).collect(Collectors.toCollection(new in1((byte) 0)));
                                            if (!arrayList4.isEmpty()) {
                                                if (channelParticipantArr != null) {
                                                    vg3 vg3Var = new vg3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                    if (pn1Var2 != null) {
                                                        final byte b3 = 0;
                                                        vg3Var.G0 = new DialogInterface.OnDismissListener() { // from class: th
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b22 = b3;
                                                                pn1 pn1Var22 = pn1Var2;
                                                                switch (b22) {
                                                                    case 0:
                                                                        pn1Var22.run();
                                                                        break;
                                                                    case 1:
                                                                        if (pn1Var22 != null) {
                                                                            pn1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        if (pn1Var22 != null) {
                                                                            pn1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                    }
                                                    vg3Var.show();
                                                    return;
                                                }
                                                final ce[] ceVarArr = {new ce(3, null, parentActivity)};
                                                final int size2 = arrayList4.size();
                                                final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                int[] iArr = new int[size2];
                                                int[] iArr2 = new int[1];
                                                final int i32 = 0;
                                                while (i32 < size2) {
                                                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                                                    tL_channels_getParticipant.channel = li7.i1(chat);
                                                    tL_channels_getParticipant.participant = li7.k1((TLObject) arrayList4.get(i32));
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                    ArrayList arrayList5 = arrayList4;
                                                    final int[] iArr3 = iArr2;
                                                    final int[] iArr4 = iArr;
                                                    final pn1 pn1Var3 = pn1Var2;
                                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: bi
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            final int[] iArr5 = iArr3;
                                                            final int[] iArr6 = iArr4;
                                                            final int i33 = i32;
                                                            final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                            final int i34 = size2;
                                                            final ce[] ceVarArr2 = ceVarArr;
                                                            final e eVar2 = eVar;
                                                            final TLRPC.User user2 = user;
                                                            final TLRPC.Chat chat2 = chat;
                                                            final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                            final TLRPC.ChatFull chatFull2 = chatFull;
                                                            final long j4 = j;
                                                            final ca7 ca7Var7 = ca7Var;
                                                            final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                            final x97 x97Var2 = x97Var;
                                                            final int i35 = i;
                                                            final int i36 = i2;
                                                            final Runnable runnable2 = runnable;
                                                            final pn1 pn1Var4 = pn1Var3;
                                                            final ewb ewbVar2 = ewbVar;
                                                            am.f3(new Runnable() { // from class: jf
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    ce[] ceVarArr3 = ceVarArr2;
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
                                                                            ceVarArr3[0].dismiss();
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        ceVarArr3[0] = null;
                                                                        ck.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, ca7Var7, sparseArrayArr2, x97Var2, i35, i36, channelParticipantArr4, runnable2, pn1Var4, ewbVar2);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    };
                                                    int i33 = i32;
                                                    iArr4[i33] = connectionsManager.sendRequest(tL_channels_getParticipant, requestDelegate);
                                                    pn1Var2 = pn1Var;
                                                    size2 = size2;
                                                    iArr = iArr4;
                                                    iArr2 = iArr3;
                                                    i32 = i33 + 1;
                                                    i17 = i17;
                                                    arrayList4 = arrayList5;
                                                }
                                                am.g3(new ad7((Object) ceVarArr, (Object) iArr, i17, (Object) pn1Var, (Object) eVar, (byte) 3), 1000L);
                                                return;
                                            }
                                            i5 = i17;
                                            if (i31 <= 0 || !z5) {
                                                z14 = false;
                                            } else {
                                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                ri2 ri2Var4 = new ri2(1, ewbVar, parentActivity);
                                                ri2Var4.setBackgroundDrawable(jwb.M0(false));
                                                ri2Var4.e(jh6.M0(2131751485, null), "", false, false, false);
                                                ri2Var4.setPadding(jh6.a0 ? am.M(16.0f) : am.M(8.0f), 0, jh6.a0 ? am.M(8.0f) : am.M(16.0f), 0);
                                                frameLayout2.addView(ri2Var4, b1f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                ri2Var4.setOnClickListener(new we(zArr, (byte) 3));
                                                alertDialog$Builder2.n(frameLayout2);
                                                ceVar3.H = (byte) 9;
                                                z14 = true;
                                            }
                                            ceVar = ceVar3;
                                            z10 = z14;
                                            i6 = i31;
                                            z9 = false;
                                        }
                                        ce ceVar5 = ceVar;
                                        int i34 = i6;
                                        final long j4 = j2;
                                        int i35 = size;
                                        boolean z22 = z2;
                                        z12 = z;
                                        final int i36 = i5;
                                        final byte b4 = 1;
                                        ud udVar = new ud() { // from class: vh
                                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                            /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                            /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                            /* JADX WARN: Type inference failed for: r3v13 */
                                            /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                            /* JADX WARN: Type inference failed for: r3v15 */
                                            @Override // ud
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final void p(ce ceVar6, int i37) {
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
                                                long e = z23 ? djc.h(i41).e() : j4;
                                                ca7 ca7Var7 = ca7Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j9 = j;
                                                int i42 = i;
                                                boolean[] zArr2 = zArr;
                                                int i43 = i2;
                                                ArrayList arrayList9 = null;
                                                if (ca7Var7 != null) {
                                                    ArrayList arrayList10 = new ArrayList();
                                                    ArrayList arrayList11 = new ArrayList();
                                                    x97 x97Var2 = x97Var;
                                                    if (x97Var2 != null) {
                                                        ArrayList arrayList12 = x97Var2.d;
                                                        c = 0;
                                                        int i44 = 0;
                                                        while (i44 < arrayList12.size()) {
                                                            ca7 ca7Var8 = (ca7) arrayList12.get(i44);
                                                            int i45 = i41;
                                                            if (ca7.d3(ca7Var8.k)) {
                                                                arrayList10.add(ca7Var8);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(ca7Var8.f1()));
                                                                if (encryptedChat2 != null) {
                                                                    j8 = e;
                                                                    if (ca7Var8.k.random_id != 0 && ca7Var8.D != 10) {
                                                                        if (arrayList9 == null) {
                                                                            arrayList9 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList13 = arrayList9;
                                                                        arrayList13.add(Long.valueOf(ca7Var8.k.random_id));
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
                                                        if (ca7.d3(ca7Var7.k)) {
                                                            arrayList10.add(ca7Var7);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(ca7Var7.f1()));
                                                            if (encryptedChat2 != null && ca7Var7.k.random_id != 0 && ca7Var7.D != 10) {
                                                                ArrayList arrayList14 = new ArrayList();
                                                                arrayList14.add(Long.valueOf(ca7Var7.k.random_id));
                                                                arrayList7 = arrayList14;
                                                                long j10 = (j9 == 0 && (peer = ca7Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                if (arrayList11.isEmpty()) {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                    li7.s1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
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
                                                                    ca7 ca7Var9 = (ca7) obj;
                                                                    li7 s1 = li7.s1(i38);
                                                                    ArrayList arrayList15 = new ArrayList();
                                                                    arrayList15.add(Integer.valueOf(ca7Var9.f1()));
                                                                    if (j6 == 0 || !fi3.y(j6)) {
                                                                        j7 = 0;
                                                                    } else {
                                                                        TLRPC.Chat M02 = s1.M0(Long.valueOf(-j6));
                                                                        j7 = ve2.T(M02) ? M02.id : 0L;
                                                                    }
                                                                    s1.t3(arrayList15, j6);
                                                                    zk7 messagesStorage = s1.getMessagesStorage();
                                                                    int Q0 = ca7Var9.Q0();
                                                                    messagesStorage.getClass();
                                                                    vn6 vn6Var = new vn6(i39);
                                                                    ArrayList arrayList16 = new ArrayList(i39);
                                                                    arrayList16.add(Integer.valueOf(Q0));
                                                                    vn6Var.k(j6, arrayList16);
                                                                    messagesStorage.J(new pf7((Object) messagesStorage, (Object) vn6Var, (boolean) r3, (byte) 2));
                                                                    s1.getMessagesStorage().Q0(j6, arrayList15, true, true, ca7.d5(ca7Var9.k) ? 9 : r3, i42);
                                                                    s1.getMessagesStorage().U1(j6, j7, arrayList15, null);
                                                                    ru7 notificationCenter = s1.getNotificationCenter();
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
                                                                    notificationCenter.k(ru7.v, objArr);
                                                                    if (!ca7.d5(ca7Var9.k) || ca7Var9.b5()) {
                                                                        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                        tL_deleteMessage.peer = s1.j1(ca7.B0(ca7Var9.k));
                                                                        TLRPC.Message message6 = ca7Var9.k;
                                                                        tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                        tL_deleteMessage.id = ca7Var9.Q0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new yq0(r3));
                                                                    } else {
                                                                        TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                        tL_deleteWelcomeMessage.peer = s1.j1(ca7.B0(ca7Var9.k));
                                                                        tL_deleteWelcomeMessage.id = ca7Var9.Q0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new yq0(r3));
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
                                                                ca7 ca7Var10 = (ca7) sparseArrayArr2[i47].valueAt(i49);
                                                                int i50 = i46;
                                                                long j12 = ca7Var10.k.random_id;
                                                                if (j12 != 0 && ca7Var10.D != 10) {
                                                                    arrayList6.add(Long.valueOf(j12));
                                                                }
                                                                i49++;
                                                                i46 = i50;
                                                            }
                                                        } else {
                                                            arrayList6 = null;
                                                        }
                                                        int i51 = i46;
                                                        li7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                        sparseArrayArr2[i47].clear();
                                                        i47--;
                                                        i46 = i51;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        };
                                        if (z12) {
                                            ceVar2 = ceVar5;
                                            str2 = null;
                                            if (i35 == 1) {
                                                ceVar2.S = jh6.M0(2131751455, null);
                                            } else {
                                                ceVar2.S = jh6.a0(null, null, 2131751478, jh6.G(i35, "messages", new Object[0]));
                                            }
                                        } else if (i35 == 1) {
                                            str2 = null;
                                            ceVar2 = ceVar5;
                                            ceVar2.S = jh6.M0(2131743410, null);
                                        } else {
                                            ceVar2 = ceVar5;
                                            str2 = null;
                                            ceVar2.S = jh6.a0(null, null, 2131743411, jh6.G(i35, "messages", new Object[0]));
                                        }
                                        if (z12) {
                                            if (chat == null || !z9) {
                                                if (!z10 || z8 || i34 == i35) {
                                                    if (chat == null || !chat.megagroup || z15) {
                                                        if (i35 == 1) {
                                                            ceVar2.U = jh6.M0(2131754078, null);
                                                        } else {
                                                            ceVar2.U = jh6.M0(2131754086, null);
                                                        }
                                                    } else if (i35 == 1) {
                                                        ceVar2.U = jh6.M0((ca7Var == null || !ca7.d3(ca7Var.k)) ? 2131754077 : 2131754078, null);
                                                    } else {
                                                        ceVar2.U = jh6.M0(2131754085, null);
                                                    }
                                                } else if (chat != null) {
                                                    ceVar2.U = jh6.a0("DeleteMessagesTextGroup", null, 2131751480, jh6.G(i34, "messages", new Object[0]));
                                                } else {
                                                    ceVar2.U = am.V2(jh6.a0("DeleteMessagesText", null, 2131751481, jh6.G(i34, "messages", new Object[0]), rjc.k(user, true)));
                                                }
                                            } else if (z10 && i34 != i35) {
                                                ceVar2.U = jh6.a0(null, null, 2131751479, jh6.G(i34, "messages", new Object[0]));
                                            } else if (i35 == 1) {
                                                ceVar2.U = jh6.M0(2131754078, null);
                                            } else {
                                                ceVar2.U = jh6.M0(2131754086, null);
                                            }
                                        } else if (i35 == 1) {
                                            ceVar2.U = jh6.M0(2131754048, str2);
                                        } else {
                                            ceVar2.U = jh6.M0(2131754049, str2);
                                        }
                                        if (ca7Var == null) {
                                            z13 = ca7Var.v3() && !ca7.m3(ca7Var.k);
                                            if (z13) {
                                                long j5 = ((TLRPC.TL_messageMediaGiveaway) ca7Var.k.media).until_date * 1000;
                                                str3 = jh6.D0().t0().format(new Date(j5));
                                                z13 = System.currentTimeMillis() < j5;
                                            }
                                            str3 = null;
                                        } else if (i35 == 1) {
                                            boolean z23 = false;
                                            str3 = null;
                                            for (int i37 = 1; i37 >= 0; i37--) {
                                                for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                    ca7 ca7Var7 = (ca7) sparseArrayArr[i37].valueAt(i38);
                                                    boolean z24 = ca7Var7.v3() && !ca7.m3(ca7Var7.k);
                                                    if (z24) {
                                                        long j6 = ((TLRPC.TL_messageMediaGiveaway) ca7Var7.k.media).until_date * 1000;
                                                        str3 = jh6.D0().t0().format(new Date(j6));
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
                                                int g = (int) li7.s1(i36).n4.h.g(timeUnit);
                                                ceVar2.S = jh6.M0(2131743906, null);
                                                ceVar2.U = am.V2(jh6.a0(null, null, 2131743905, Integer.valueOf(g)));
                                                alertDialog$Builder4.j(jh6.M0(2131743908, null), udVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else if (!z13 || z12) {
                                                alertDialog$Builder4.j(jh6.M0(z12 ? 2131745979 : 2131751557, null), udVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else {
                                                ceVar2.S = jh6.M0(2131753466, null);
                                                ceVar2.U = am.V2(jh6.a0(null, null, 2131753467, str3));
                                                alertDialog$Builder4.h(jh6.M0(2131751557, null), udVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            }
                                        } else {
                                            int g2 = (int) li7.s1(i36).n4.h.g(timeUnit);
                                            r8 = 0;
                                            ceVar2.S = jh6.M0(2131743909, null);
                                            ceVar2.U = am.V2(jh6.a0(null, null, 2131743907, Integer.valueOf(g2)));
                                            AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                            alertDialog$Builder5.j(jh6.M0(2131743908, null), udVar);
                                            alertDialog$Builder = alertDialog$Builder5;
                                        }
                                        alertDialog$Builder.g(jh6.M0(2131752564, r8), r8);
                                        ceVar2.O = new DialogInterface.OnDismissListener() { // from class: th
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b22 = b4;
                                                pn1 pn1Var22 = pn1Var;
                                                switch (b22) {
                                                    case 0:
                                                        pn1Var22.run();
                                                        break;
                                                    case 1:
                                                        if (pn1Var22 != null) {
                                                            pn1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (pn1Var22 != null) {
                                                            pn1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        eVar.showDialog(ceVar2);
                                        textView = (TextView) ceVar2.d(-1);
                                        if (textView != null) {
                                            hxb.X(textView, jwb.q7, r8);
                                        }
                                        textView2 = (TextView) ceVar2.d(-3);
                                        if (textView2 == null) {
                                            ceVar2.u0.setPadding(am.M(12.0f), am.M(0.0f), am.M(8.0f), am.M(12.0f));
                                            ((ViewGroup.MarginLayoutParams) ceVar2.u0.getLayoutParams()).topMargin = am.M(-8.0f);
                                            hxb.X(textView2, jwb.q7, null);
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
                                ceVar = ceVar3;
                                i6 = 0;
                                z9 = false;
                                z10 = false;
                                ce ceVar52 = ceVar;
                                int i342 = i6;
                                final long j42 = j2;
                                int i352 = size;
                                boolean z222 = z2;
                                z12 = z;
                                final int i362 = i5;
                                final byte b42 = 1;
                                ud udVar2 = new ud() { // from class: vh
                                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                    /* JADX WARN: Type inference failed for: r3v13 */
                                    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                    /* JADX WARN: Type inference failed for: r3v15 */
                                    @Override // ud
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void p(ce ceVar6, int i372) {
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
                                        long e = z232 ? djc.h(i41).e() : j42;
                                        ca7 ca7Var72 = ca7Var;
                                        TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                        long j9 = j;
                                        int i42 = i;
                                        boolean[] zArr2 = zArr;
                                        int i43 = i2;
                                        ArrayList arrayList9 = null;
                                        if (ca7Var72 != null) {
                                            ArrayList arrayList10 = new ArrayList();
                                            ArrayList arrayList11 = new ArrayList();
                                            x97 x97Var2 = x97Var;
                                            if (x97Var2 != null) {
                                                ArrayList arrayList12 = x97Var2.d;
                                                c = 0;
                                                int i44 = 0;
                                                while (i44 < arrayList12.size()) {
                                                    ca7 ca7Var8 = (ca7) arrayList12.get(i44);
                                                    int i45 = i41;
                                                    if (ca7.d3(ca7Var8.k)) {
                                                        arrayList10.add(ca7Var8);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(ca7Var8.f1()));
                                                        if (encryptedChat2 != null) {
                                                            j8 = e;
                                                            if (ca7Var8.k.random_id != 0 && ca7Var8.D != 10) {
                                                                if (arrayList9 == null) {
                                                                    arrayList9 = new ArrayList();
                                                                }
                                                                ArrayList arrayList13 = arrayList9;
                                                                arrayList13.add(Long.valueOf(ca7Var8.k.random_id));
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
                                                if (ca7.d3(ca7Var72.k)) {
                                                    arrayList10.add(ca7Var72);
                                                } else {
                                                    arrayList11.add(Integer.valueOf(ca7Var72.f1()));
                                                    if (encryptedChat2 != null && ca7Var72.k.random_id != 0 && ca7Var72.D != 10) {
                                                        ArrayList arrayList14 = new ArrayList();
                                                        arrayList14.add(Long.valueOf(ca7Var72.k.random_id));
                                                        arrayList7 = arrayList14;
                                                        long j10 = (j9 == 0 && (peer = ca7Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                        if (arrayList11.isEmpty()) {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                            li7.s1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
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
                                                            ca7 ca7Var9 = (ca7) obj;
                                                            li7 s1 = li7.s1(i382);
                                                            ArrayList arrayList15 = new ArrayList();
                                                            arrayList15.add(Integer.valueOf(ca7Var9.f1()));
                                                            if (j62 == 0 || !fi3.y(j62)) {
                                                                j7 = 0;
                                                            } else {
                                                                TLRPC.Chat M02 = s1.M0(Long.valueOf(-j62));
                                                                j7 = ve2.T(M02) ? M02.id : 0L;
                                                            }
                                                            s1.t3(arrayList15, j62);
                                                            zk7 messagesStorage = s1.getMessagesStorage();
                                                            int Q0 = ca7Var9.Q0();
                                                            messagesStorage.getClass();
                                                            vn6 vn6Var = new vn6(i39);
                                                            ArrayList arrayList16 = new ArrayList(i39);
                                                            arrayList16.add(Integer.valueOf(Q0));
                                                            vn6Var.k(j62, arrayList16);
                                                            messagesStorage.J(new pf7((Object) messagesStorage, (Object) vn6Var, (boolean) r3, (byte) 2));
                                                            s1.getMessagesStorage().Q0(j62, arrayList15, true, true, ca7.d5(ca7Var9.k) ? 9 : r3, i42);
                                                            s1.getMessagesStorage().U1(j62, j7, arrayList15, null);
                                                            ru7 notificationCenter = s1.getNotificationCenter();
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
                                                            notificationCenter.k(ru7.v, objArr);
                                                            if (!ca7.d5(ca7Var9.k) || ca7Var9.b5()) {
                                                                TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                tL_deleteMessage.peer = s1.j1(ca7.B0(ca7Var9.k));
                                                                TLRPC.Message message6 = ca7Var9.k;
                                                                tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                tL_deleteMessage.id = ca7Var9.Q0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new yq0(r3));
                                                            } else {
                                                                TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                tL_deleteWelcomeMessage.peer = s1.j1(ca7.B0(ca7Var9.k));
                                                                tL_deleteWelcomeMessage.id = ca7Var9.Q0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new yq0(r3));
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
                                                        ca7 ca7Var10 = (ca7) sparseArrayArr2[i47].valueAt(i49);
                                                        int i50 = i46;
                                                        long j12 = ca7Var10.k.random_id;
                                                        if (j12 != 0 && ca7Var10.D != 10) {
                                                            arrayList6.add(Long.valueOf(j12));
                                                        }
                                                        i49++;
                                                        i46 = i50;
                                                    }
                                                } else {
                                                    arrayList6 = null;
                                                }
                                                int i51 = i46;
                                                li7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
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
                                if (ca7Var == null) {
                                }
                                TimeUnit timeUnit2 = TimeUnit.HOURS;
                                if (z6) {
                                }
                                alertDialog$Builder.g(jh6.M0(2131752564, r8), r8);
                                ceVar2.O = new DialogInterface.OnDismissListener() { // from class: th
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b22 = b42;
                                        pn1 pn1Var22 = pn1Var;
                                        switch (b22) {
                                            case 0:
                                                pn1Var22.run();
                                                break;
                                            case 1:
                                                if (pn1Var22 != null) {
                                                    pn1Var22.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (pn1Var22 != null) {
                                                    pn1Var22.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                eVar.showDialog(ceVar2);
                                textView = (TextView) ceVar2.d(-1);
                                if (textView != null) {
                                }
                                textView2 = (TextView) ceVar2.d(-3);
                                if (textView2 == null) {
                                }
                            }

                            public static ce z(LaunchActivity launchActivity) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                String M0 = jh6.M0(2131748444, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M0;
                                ceVar.U = jh6.M0(2131748445, null);
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder.j(jh6.M0(2131748447, null), new je(launchActivity, (byte) 2));
                                return ceVar;
                            }
                        }
