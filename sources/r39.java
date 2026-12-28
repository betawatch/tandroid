// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r39 extends e implements uv7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public FrameLayout a;
    public int a0;
    public kf9 b;
    public int b0;
    public p39 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final wie e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public q39 s;
    public u92 w;
    public int x;
    public int y;

    public r39(Bundle bundle, wie wieVar) {
        super(bundle);
        this.e = wieVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = xx7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new gb2(this, p, (byte) 2));
        wie wieVar = this.e;
        u92 u92Var = new u92(context, null, false, wieVar);
        this.w = u92Var;
        u92Var.setOccupyStatusBar(!nm.S1());
        if (j >= 0) {
            qzc b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                this.w.setUserAvatar(b2);
                this.simpleActionBar.setTitle(hx2.m(0, b2.first_name, b2.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(-j, j2);
            kt4.p(this.w.getAvatarImageView(), g, false, true, wieVar);
            this.simpleActionBar.setTitle(g.title);
        } else {
            tub O0 = getMessagesController().O0(Long.valueOf(-j));
            this.w.setChatAvatar(O0);
            this.simpleActionBar.setTitle(O0.title);
        }
        mta mtaVar = this.simpleActionBar;
        if (this.n) {
            mtaVar.setSubtitle(ki6.M0(2131747460, null));
            this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        } else {
            mtaVar.setSubtitle(ki6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        kf9 kf9Var2 = this.b;
        p39 p39Var = new p39(this, context);
        this.c = p39Var;
        kf9Var2.setAdapter(p39Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new lt((byte) 14));
        this.b.setOnItemClickListener(new us((uv7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wie getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 7);
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
        arrayList.add(new eke(this.b, 0, new Class[]{x5f.class}, new String[]{"statusColor"}, (Drawable[]) null, yb2Var, aje.s6));
        arrayList.add(new eke(this.b, 0, new Class[]{x5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        Ringtone ringtone;
        if (i2 != -1 || intent == null) {
            return;
        }
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
        String str = null;
        if (uri != null && (ringtone = RingtoneManager.getRingtone(a.b, uri)) != null) {
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? ki6.M0(2131751522, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? ki6.M0(2131744807, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
        String p = xx7.p(this.f, this.h, false);
        if (i == 12) {
            if (str != null) {
                edit.putString("sound_" + p, str);
                edit.putString("sound_path_" + p, uri.toString());
            } else {
                edit.putString("sound_" + p, "NoSound");
                edit.putString("sound_path_" + p, "NoSound");
            }
            getNotificationsController().f(this.f, this.h);
        } else if (i == 13) {
            if (str != null) {
                edit.putString("ringtone_" + p, str);
                edit.putString("ringtone_path_" + p, uri.toString());
            } else {
                edit.putString("ringtone_" + p, "NoSound");
                edit.putString("ringtone_path_" + p, "NoSound");
            }
        }
        edit.apply();
        p39 p39Var = this.c;
        if (p39Var != null) {
            p39Var.g(i == 13 ? this.V : this.K);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        int i;
        boolean z;
        long j = this.f;
        if (fj3.D(j)) {
            ArrayList arrayList = getMediaDataController().m1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                cic cicVar = ((tsc) arrayList.get(i2)).peer;
                if ((cicVar instanceof tic) && cicVar.user_id == j) {
                    this.e0 = i2 < 5;
                } else {
                    i2++;
                }
            }
        }
        this.d0 = 0;
        boolean z2 = this.n;
        if (z2) {
            this.y = 0;
            this.d0 = 2;
            this.H = 1;
            i = 2;
        } else {
            this.y = -1;
            this.H = -1;
            i = 0;
        }
        int i3 = i + 1;
        this.d0 = i3;
        this.x = i;
        long j2 = this.h;
        if (z2 || j2 != 0) {
            this.d0 = i + 2;
            this.I = i3;
        } else {
            this.I = -1;
        }
        this.T = -1;
        if (fj3.B(j)) {
            this.J = -1;
        } else {
            int i4 = this.d0;
            this.d0 = i4 + 1;
            this.J = i4;
            if (fj3.D(j)) {
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.T = i5;
            }
        }
        int i6 = this.d0;
        this.K = i6;
        this.d0 = i6 + 2;
        this.L = i6 + 1;
        if (fj3.y(j)) {
            int i7 = this.d0;
            this.d0 = i7 + 1;
            this.M = i7;
        } else {
            this.M = -1;
        }
        int i8 = this.d0;
        this.N = i8;
        this.d0 = i8 + 2;
        this.O = i8 + 1;
        if (fj3.y(j)) {
            tub O0 = gj7.w1(this.currentAccount).O0(Long.valueOf(-j));
            if (pe2.T(O0) && !O0.megagroup) {
                z = true;
                if (!fj3.B(j) || z) {
                    this.P = -1;
                    this.Q = -1;
                    this.R = -1;
                    this.S = -1;
                } else {
                    int i9 = this.d0;
                    this.P = i9;
                    this.Q = i9 + 1;
                    this.R = i9 + 2;
                    this.d0 = i9 + 4;
                    this.S = i9 + 3;
                }
                if (fj3.D(j)) {
                    this.U = -1;
                    this.W = -1;
                    this.V = -1;
                    this.X = -1;
                } else {
                    int i10 = this.d0;
                    this.U = i10;
                    this.W = i10 + 1;
                    this.V = i10 + 2;
                    this.d0 = i10 + 4;
                    this.X = i10 + 3;
                }
                int i11 = this.d0;
                this.Y = i11;
                this.Z = i11 + 1;
                int i12 = i11 + 3;
                this.d0 = i12;
                this.a0 = i11 + 2;
                if (z2) {
                    this.b0 = i12;
                    this.d0 = i11 + 5;
                    this.c0 = i11 + 4;
                } else {
                    this.b0 = -1;
                    this.c0 = -1;
                }
                boolean x = xx7.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).c4;
                    String p = xx7.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int h = ss6.h("notify2_", p, sharedPreferences, 0);
                    if (h == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = xx7.n(this.currentAccount).x(this.f, null, false, false);
                        }
                    } else if (h == 1) {
                        this.r = true;
                    } else if (h == 2) {
                        this.r = false;
                    } else {
                        this.r = false;
                    }
                } else {
                    this.r = !x;
                }
                yv7.f(this.currentAccount).b(this, yv7.h0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (fj3.B(j)) {
        }
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        if (fj3.D(j)) {
        }
        int i112 = this.d0;
        this.Y = i112;
        this.Z = i112 + 1;
        int i122 = i112 + 3;
        this.d0 = i122;
        this.a0 = i112 + 2;
        if (z2) {
        }
        boolean x2 = xx7.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        yv7.f(this.currentAccount).b(this, yv7.h0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String p = xx7.p(this.f, this.h, false);
            gj7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + p, true).apply();
        }
        yv7.f(this.currentAccount).n(this, yv7.h0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        nm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - nm.M(42.0f)) / 2) + this.mSystemInsets.b, nm.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        nm.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, nqh.e(42, 42, 53));
        }
        nm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - nm.M(42.0f)) / 2) + this.mSystemInsets.b, nm.M(6.0f), 0);
    }

    public final void u0(String str) {
        this.f0 = true;
        gj7.w1(this.currentAccount).c4.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        q39 q39Var = this.s;
        if (q39Var != null) {
            q39Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, int i2, String str) {
        gj7.w1(this.currentAccount).c4.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        p39 p39Var = this.c;
        if (p39Var != null) {
            p39Var.g(this.M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0(Context context, String str, View view, int i) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        byte b;
        if (view.isEnabled()) {
            int i2 = this.b0;
            wie wieVar = this.e;
            int i3 = 0;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
                String M0 = ki6.M0(2131745663, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131745664, null);
                alertDialog$Builder.j(ki6.M0(2131745679, null), new n39(this, str));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                    return;
                }
                return;
            }
            if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new py7(bundle, wieVar));
                return;
            }
            final byte b2 = 1;
            if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).c4;
                    Uri uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                    String path = uri != null ? uri.getPath() : null;
                    String string = sharedPreferences.getString("ringtone_path_" + str, path);
                    if (string != null && !string.equals("NoSound")) {
                        parcelable = string.equals(path) ? uri : Uri.parse(string);
                    }
                    intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", parcelable);
                    startActivityForResult(intent, 13);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            }
            if (i == this.L) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: o39
                    public final /* synthetic */ r39 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = objArr;
                        r39 r39Var = this.b;
                        switch (b3) {
                            case 0:
                                p39 p39Var = r39Var.c;
                                if (p39Var != null) {
                                    p39Var.g(r39Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                p39 p39Var2 = r39Var.c;
                                if (p39Var2 != null) {
                                    p39Var2.g(r39Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                p39 p39Var3 = r39Var.c;
                                if (p39Var3 != null) {
                                    p39Var3.g(r39Var.N);
                                    break;
                                }
                                break;
                            default:
                                p39 p39Var4 = r39Var.c;
                                if (p39Var4 != null) {
                                    p39Var4.g(r39Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = qk.a;
                long j = this.f;
                showDialog(qk.V(parentActivity, j, this.h, j != 0 ? ss6.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b3 = 3;
            if (i == this.I) {
                xfe xfeVar = (xfe) view;
                boolean z = !xfeVar.e.h;
                this.r = z;
                xfeVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                while (true) {
                    b = 4;
                    if (i3 >= childCount) {
                        break;
                    }
                    ue9 ue9Var = (ue9) this.b.W(this.b.getChildAt(i3));
                    int i4 = ue9Var.f;
                    View view2 = ue9Var.a;
                    int b4 = ue9Var.b();
                    if (b4 != this.I && b4 != this.b0) {
                        if (i4 == 0) {
                            ((zl5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((rhe) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((jge) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((zfe) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((wa9) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b4 == this.J) {
                            ((xfe) view2).e(arrayList, this.r);
                        }
                    }
                    i3++;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                AnimatorSet animatorSet = this.d;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.d = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.d.addListener(new kw8(this, b));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.J) {
                xfe xfeVar2 = (xfe) view;
                Switch r3 = xfeVar2.e;
                gj7.w1(this.currentAccount).c4.edit().putBoolean(h50.i("content_preview_", str), !r3.h).apply();
                xfeVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.W) {
                showDialog(qk.V(getParentActivity(), this.f, this.h, h50.i("calls_vibrate_", str), new Runnable(this) { // from class: o39
                    public final /* synthetic */ r39 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b2;
                        r39 r39Var = this.b;
                        switch (b32) {
                            case 0:
                                p39 p39Var = r39Var.c;
                                if (p39Var != null) {
                                    p39Var.g(r39Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                p39 p39Var2 = r39Var.c;
                                if (p39Var2 != null) {
                                    p39Var2.g(r39Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                p39 p39Var3 = r39Var.c;
                                if (p39Var3 != null) {
                                    p39Var3.g(r39Var.N);
                                    break;
                                }
                                break;
                            default:
                                p39 p39Var4 = r39Var.c;
                                if (p39Var4 != null) {
                                    p39Var4.g(r39Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.N) {
                showDialog(qk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: o39
                    public final /* synthetic */ r39 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = r2;
                        r39 r39Var = this.b;
                        switch (b32) {
                            case 0:
                                p39 p39Var = r39Var.c;
                                if (p39Var != null) {
                                    p39Var.g(r39Var.L);
                                    break;
                                }
                                break;
                            case 1:
                                p39 p39Var2 = r39Var.c;
                                if (p39Var2 != null) {
                                    p39Var2.g(r39Var.W);
                                    break;
                                }
                                break;
                            case 2:
                                p39 p39Var3 = r39Var.c;
                                if (p39Var3 != null) {
                                    p39Var3.g(r39Var.N);
                                    break;
                                }
                                break;
                            default:
                                p39 p39Var4 = r39Var.c;
                                if (p39Var4 != null) {
                                    p39Var4.g(r39Var.Z);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i != this.M) {
                if (i == this.Z) {
                    if (getParentActivity() != null) {
                        showDialog(qk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: o39
                            public final /* synthetic */ r39 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                r39 r39Var = this.b;
                                switch (b32) {
                                    case 0:
                                        p39 p39Var = r39Var.c;
                                        if (p39Var != null) {
                                            p39Var.g(r39Var.L);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        p39 p39Var2 = r39Var.c;
                                        if (p39Var2 != null) {
                                            p39Var2.g(r39Var.W);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        p39 p39Var3 = r39Var.c;
                                        if (p39Var3 != null) {
                                            p39Var3.g(r39Var.N);
                                            break;
                                        }
                                        break;
                                    default:
                                        p39 p39Var4 = r39Var.c;
                                        if (p39Var4 != null) {
                                            p39Var4.g(r39Var.Z);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, this.e));
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    gj7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((wa9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((wa9) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.R) {
                    gj7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((wa9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((wa9) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.T) {
                    xfe xfeVar3 = (xfe) view;
                    boolean z2 = xfeVar3.e.h;
                    boolean z3 = !z2;
                    xfeVar3.setChecked(z3);
                    SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
                    if (!this.e0 || z2) {
                        edit.putBoolean("stories_" + str, z3);
                    } else {
                        edit.remove("stories_" + str);
                    }
                    edit.apply();
                    getNotificationsController().c0(this.f, this.h, true);
                    return;
                }
                return;
            }
            if (getParentActivity() != null) {
                SharedPreferences sharedPreferences2 = gj7.w1(this.currentAccount).c4;
                int h = ss6.h("smart_max_count_", str, sharedPreferences2, 2);
                int h2 = ss6.h("smart_delay_", str, sharedPreferences2, yv7.J2);
                r9 = h != 0 ? h : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                n39 n39Var = new n39(this, str);
                Pattern pattern2 = qk.a;
                if (parentActivity2 != null) {
                    int i5 = aje.d5;
                    if (wieVar != null) {
                        v0 = wieVar.f(i5);
                        v02 = wieVar.f(aje.b5);
                        wieVar.f(aje.sj);
                        wieVar.f(aje.wj);
                        wieVar.f(aje.y8);
                        wieVar.f(aje.A8);
                        wieVar.f(aje.c6);
                        v03 = wieVar.f(aje.Bi);
                        v04 = wieVar.f(aje.xi);
                        v05 = wieVar.f(aje.zi);
                    } else {
                        v0 = aje.v0(null, i5, false);
                        v02 = aje.v0(null, aje.b5, false);
                        aje.v0(null, aje.sj, false);
                        aje.v0(null, aje.wj, false);
                        aje.v0(null, aje.y8, false);
                        aje.v0(null, aje.A8, false);
                        aje.v0(null, aje.c6, false);
                        v03 = aje.v0(null, aje.Bi, false);
                        v04 = aje.v0(null, aje.xi, false);
                        v05 = aje.v0(null, aje.zi, false);
                    }
                    int i6 = v04;
                    int i7 = v05;
                    i75 i75Var = new i75(parentActivity2, wieVar);
                    ((dz0) i75Var.b).x0 = false;
                    dk dkVar = new dk(parentActivity2, wieVar);
                    dkVar.setMinValue(0);
                    dkVar.setMaxValue(10);
                    dkVar.setTextColor(v0);
                    dkVar.setValue(r9 - 1);
                    dkVar.setWrapSelectorWheel(false);
                    dkVar.setFormatter(new ob3((byte) 29));
                    ek ekVar = new ek(parentActivity2, wieVar);
                    ekVar.setMinValue(0);
                    ekVar.setMaxValue(10);
                    ekVar.setTextColor(v0);
                    ekVar.setValue((h2 / 60) - 1);
                    ekVar.setWrapSelectorWheel(false);
                    ekVar.setFormatter(new sh((byte) 0));
                    wy7 wy7Var = new wy7(parentActivity2, wieVar);
                    wy7Var.setMinValue(0);
                    wy7Var.setMaxValue(0);
                    wy7Var.setTextColor(v0);
                    wy7Var.setValue(0);
                    wy7Var.setWrapSelectorWheel(false);
                    wy7Var.setFormatter(new sh((byte) 1));
                    lj ljVar = new lj(parentActivity2, dkVar, ekVar, wy7Var, (byte) 5);
                    ljVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    ljVar.addView(frameLayout, nqh.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(ki6.M0(2131747686, null));
                    textView2.setTextColor(v0);
                    du2.t(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new q8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ljVar.addView(linearLayout, nqh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    yb ybVar = new yb(parentActivity2, (byte) 9);
                    linearLayout.addView(dkVar, nqh.l(0.4f, 0, yv7.s4));
                    linearLayout.addView(wy7Var, nqh.p(0, -2, 0.2f, 16));
                    linearLayout.addView(ekVar, nqh.l(0.4f, 0, yv7.s4));
                    ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    ybVar.setGravity(17);
                    ybVar.setTextColor(v03);
                    ybVar.setTextSize(1, 14.0f);
                    ybVar.setTypeface(nm.o());
                    int M = nm.M(8.0f);
                    ybVar.setBackgroundDrawable(aje.h0(M, M, M, M, i6, i7, i7));
                    ybVar.setText(ki6.M0(2131753820, null));
                    ljVar.addView(ybVar, nqh.t(-1, 48, 83, 16, 15, 16, 16));
                    sh shVar = new sh((byte) 19);
                    dkVar.setOnValueChangedListener(shVar);
                    ekVar.setOnValueChangedListener(shVar);
                    ybVar.setOnClickListener(new th((Object) dkVar, (Object) ekVar, (Object) n39Var, (Object) i75Var, (byte) 0));
                    dz0 dz0Var = (dz0) i75Var.b;
                    dz0Var.Q = ljVar;
                    dz0Var.show();
                    dz0Var.p0(v02);
                    dz0Var.E(v02);
                }
            }
        }
    }
}
