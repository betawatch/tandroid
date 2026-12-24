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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class b69 extends e implements tw7 {
    public int E;
    public int F;
    public int G;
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
    public bi9 b;
    public boolean b0;
    public z59 c;
    public boolean c0;
    public AnimatorSet d;
    public final k0c e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public a69 s;
    public z92 w;
    public int x;
    public int y;

    public b69(Bundle bundle, k0c k0cVar) {
        super(bundle);
        this.e = k0cVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.b7));
        hashSet.add(Integer.valueOf(p0c.a7));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = vy7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new y59(this, p));
        k0c k0cVar = this.e;
        z92 z92Var = new z92(context, null, false, k0cVar);
        this.w = z92Var;
        z92Var.setOccupyStatusBar(!bm.S1());
        if (j >= 0) {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j));
            if (Z1 != null) {
                this.w.setUserAvatar(Z1);
                this.simpleActionBar.setTitle(yx2.m(0, Z1.first_name, Z1.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic g = getMessagesController().j4.g(-j, j2);
            ps4.p(this.w.getAvatarImageView(), g, false, true, k0cVar);
            this.simpleActionBar.setTitle(g.title);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
            this.w.setChatAvatar(M0);
            this.simpleActionBar.setTitle(M0.title);
        }
        dxa dxaVar = this.simpleActionBar;
        if (this.n) {
            dxaVar.setSubtitle(wi6.M0(2131747488, null));
            this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        } else {
            dxaVar.setSubtitle(wi6.M0(2131751640, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, o6f.c(-1.0f, -1));
        bi9 bi9Var2 = this.b;
        z59 z59Var = new z59(this, context);
        this.c = z59Var;
        bi9Var2.setAdapter(z59Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new ys((byte) 14));
        this.b.setOnItemClickListener(new is((tw7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final k0c getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ec2 ec2Var = new ec2(this, (byte) 7);
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        arrayList.add(new t1c(this.b, 0, new Class[]{vnc.class}, new String[]{"statusColor"}, (Drawable[]) null, ec2Var, p0c.s6));
        arrayList.add(new t1c(this.b, 0, new Class[]{vnc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ec2Var, p0c.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(String str) {
        this.c0 = true;
        pk7.u1(this.currentAccount).Z3.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        a69 a69Var = this.s;
        if (a69Var != null) {
            a69Var.h();
        }
    }

    public final void n0(int i, int i2, String str) {
        pk7.u1(this.currentAccount).Z3.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        z59 z59Var = this.c;
        if (z59Var != null) {
            z59Var.g(this.J);
        }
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
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? wi6.M0(2131751555, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? wi6.M0(2131744835, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
        String p = vy7.p(this.f, this.h, false);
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
        z59 z59Var = this.c;
        if (z59Var != null) {
            z59Var.g(i == 13 ? this.S : this.H);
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
        if (qi3.D(j)) {
            ArrayList arrayList = getMediaDataController().j1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                TLRPC.Peer peer = ((TLRPC.TL_topPeer) arrayList.get(i2)).peer;
                if ((peer instanceof TLRPC.TL_peerUser) && peer.user_id == j) {
                    this.b0 = i2 < 5;
                } else {
                    i2++;
                }
            }
        }
        this.a0 = 0;
        boolean z2 = this.n;
        if (z2) {
            this.y = 0;
            this.a0 = 2;
            this.E = 1;
            i = 2;
        } else {
            this.y = -1;
            this.E = -1;
            i = 0;
        }
        int i3 = i + 1;
        this.a0 = i3;
        this.x = i;
        long j2 = this.h;
        if (z2 || j2 != 0) {
            this.a0 = i + 2;
            this.F = i3;
        } else {
            this.F = -1;
        }
        this.Q = -1;
        if (qi3.B(j)) {
            this.G = -1;
        } else {
            int i4 = this.a0;
            this.a0 = i4 + 1;
            this.G = i4;
            if (qi3.D(j)) {
                int i5 = this.a0;
                this.a0 = i5 + 1;
                this.Q = i5;
            }
        }
        int i6 = this.a0;
        this.H = i6;
        this.a0 = i6 + 2;
        this.I = i6 + 1;
        if (qi3.y(j)) {
            int i7 = this.a0;
            this.a0 = i7 + 1;
            this.J = i7;
        } else {
            this.J = -1;
        }
        int i8 = this.a0;
        this.K = i8;
        this.a0 = i8 + 2;
        this.L = i8 + 1;
        if (qi3.y(j)) {
            TLRPC.Chat M0 = pk7.u1(this.currentAccount).M0(Long.valueOf(-j));
            if (bf2.T(M0) && !M0.megagroup) {
                z = true;
                if (!qi3.B(j) || z) {
                    this.M = -1;
                    this.N = -1;
                    this.O = -1;
                    this.P = -1;
                } else {
                    int i9 = this.a0;
                    this.M = i9;
                    this.N = i9 + 1;
                    this.O = i9 + 2;
                    this.a0 = i9 + 4;
                    this.P = i9 + 3;
                }
                if (qi3.D(j)) {
                    this.R = -1;
                    this.T = -1;
                    this.S = -1;
                    this.U = -1;
                } else {
                    int i10 = this.a0;
                    this.R = i10;
                    this.T = i10 + 1;
                    this.S = i10 + 2;
                    this.a0 = i10 + 4;
                    this.U = i10 + 3;
                }
                int i11 = this.a0;
                this.V = i11;
                this.W = i11 + 1;
                int i12 = i11 + 3;
                this.a0 = i12;
                this.X = i11 + 2;
                if (z2) {
                    this.Y = i12;
                    this.a0 = i11 + 5;
                    this.Z = i11 + 4;
                } else {
                    this.Y = -1;
                    this.Z = -1;
                }
                boolean x = vy7.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = pk7.u1(this.currentAccount).Z3;
                    String p = vy7.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = j47.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = vy7.n(this.currentAccount).x(this.f, null, false, false);
                        }
                    } else if (g == 1) {
                        this.r = true;
                    } else if (g == 2) {
                        this.r = false;
                    } else {
                        this.r = false;
                    }
                } else {
                    this.r = !x;
                }
                xw7.f(this.currentAccount).b(this, xw7.h0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (qi3.B(j)) {
        }
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        if (qi3.D(j)) {
        }
        int i112 = this.a0;
        this.V = i112;
        this.W = i112 + 1;
        int i122 = i112 + 3;
        this.a0 = i122;
        this.X = i112 + 2;
        if (z2) {
        }
        boolean x2 = vy7.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        xw7.f(this.currentAccount).b(this, xw7.h0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = vy7.p(this.f, this.h, false);
            pk7.u1(this.currentAccount).Z3.edit().putBoolean("custom_" + p, true).apply();
        }
        xw7.f(this.currentAccount).n(this, xw7.h0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        bm.z3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        bm.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, o6f.e(42, 42, 53));
        }
        bm.z3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0(Context context, String str, View view, int i) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (view.isEnabled()) {
            int i2 = this.Y;
            k0c k0cVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                String M0 = wi6.M0(2131745691, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131745692, null);
                alertDialog$Builder.j(wi6.M0(2131745707, null), new w59(this, str));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, null);
                    return;
                }
                return;
            }
            if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new nz7(bundle, k0cVar));
                return;
            }
            final byte b = 1;
            if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = pk7.u1(this.currentAccount).Z3;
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
                    zf4.g(e, true);
                    return;
                }
            }
            if (i == this.I) {
                Activity parentActivity = getParentActivity();
                final Object[] objArr = null == true ? 1 : 0;
                Runnable runnable = new Runnable(this) { // from class: x59
                    public final /* synthetic */ b69 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr;
                        b69 b69Var = this.b;
                        switch (b2) {
                            case 0:
                                z59 z59Var = b69Var.c;
                                if (z59Var != null) {
                                    z59Var.g(b69Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                z59 z59Var2 = b69Var.c;
                                if (z59Var2 != null) {
                                    z59Var2.g(b69Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                z59 z59Var3 = b69Var.c;
                                if (z59Var3 != null) {
                                    z59Var3.g(b69Var.K);
                                    break;
                                }
                                break;
                            default:
                                z59 z59Var4 = b69Var.c;
                                if (z59Var4 != null) {
                                    z59Var4.g(b69Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = dk.a;
                long j = this.f;
                showDialog(dk.V(parentActivity, j, this.h, j != 0 ? j47.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b2 = 3;
            if (i == this.F) {
                kxb kxbVar = (kxb) view;
                boolean z = !kxbVar.e.h;
                this.r = z;
                kxbVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    lh9 lh9Var = (lh9) this.b.W(this.b.getChildAt(i3));
                    int i4 = lh9Var.f;
                    View view2 = lh9Var.a;
                    int b3 = lh9Var.b();
                    if (b3 != this.F && b3 != this.Y) {
                        if (i4 == 0) {
                            ((jm5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((fzb) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((wxb) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((mxb) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((jd9) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b3 == this.G) {
                            ((kxb) view2).e(arrayList, this.r);
                        }
                    }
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
                this.d.addListener(new o29(this, b));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.G) {
                kxb kxbVar2 = (kxb) view;
                Switch r3 = kxbVar2.e;
                pk7.u1(this.currentAccount).Z3.edit().putBoolean(o40.j("content_preview_", str), !r3.h).apply();
                kxbVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.T) {
                showDialog(dk.V(getParentActivity(), this.f, this.h, o40.j("calls_vibrate_", str), new Runnable(this) { // from class: x59
                    public final /* synthetic */ b69 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b;
                        b69 b69Var = this.b;
                        switch (b22) {
                            case 0:
                                z59 z59Var = b69Var.c;
                                if (z59Var != null) {
                                    z59Var.g(b69Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                z59 z59Var2 = b69Var.c;
                                if (z59Var2 != null) {
                                    z59Var2.g(b69Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                z59 z59Var3 = b69Var.c;
                                if (z59Var3 != null) {
                                    z59Var3.g(b69Var.K);
                                    break;
                                }
                                break;
                            default:
                                z59 z59Var4 = b69Var.c;
                                if (z59Var4 != null) {
                                    z59Var4.g(b69Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.K) {
                showDialog(dk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: x59
                    public final /* synthetic */ b69 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = r2;
                        b69 b69Var = this.b;
                        switch (b22) {
                            case 0:
                                z59 z59Var = b69Var.c;
                                if (z59Var != null) {
                                    z59Var.g(b69Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                z59 z59Var2 = b69Var.c;
                                if (z59Var2 != null) {
                                    z59Var2.g(b69Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                z59 z59Var3 = b69Var.c;
                                if (z59Var3 != null) {
                                    z59Var3.g(b69Var.K);
                                    break;
                                }
                                break;
                            default:
                                z59 z59Var4 = b69Var.c;
                                if (z59Var4 != null) {
                                    z59Var4.g(b69Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i != this.J) {
                if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(dk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: x59
                            public final /* synthetic */ b69 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                b69 b69Var = this.b;
                                switch (b22) {
                                    case 0:
                                        z59 z59Var = b69Var.c;
                                        if (z59Var != null) {
                                            z59Var.g(b69Var.I);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        z59 z59Var2 = b69Var.c;
                                        if (z59Var2 != null) {
                                            z59Var2.g(b69Var.T);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        z59 z59Var3 = b69Var.c;
                                        if (z59Var3 != null) {
                                            z59Var3.g(b69Var.K);
                                            break;
                                        }
                                        break;
                                    default:
                                        z59 z59Var4 = b69Var.c;
                                        if (z59Var4 != null) {
                                            z59Var4.g(b69Var.W);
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
                if (i == this.N) {
                    pk7.u1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((jd9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((jd9) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.O) {
                    pk7.u1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((jd9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((jd9) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    kxb kxbVar3 = (kxb) view;
                    boolean z2 = kxbVar3.e.h;
                    boolean z3 = !z2;
                    kxbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
                    if (!this.b0 || z2) {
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
                SharedPreferences sharedPreferences2 = pk7.u1(this.currentAccount).Z3;
                int g = j47.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = j47.g("smart_delay_", str, sharedPreferences2, xw7.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                w59 w59Var = new w59(this, str);
                Pattern pattern2 = dk.a;
                if (parentActivity2 != null) {
                    int i5 = p0c.d5;
                    if (k0cVar != null) {
                        v0 = k0cVar.f(i5);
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
                        v0 = p0c.v0(null, i5, false);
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
                    int i6 = v04;
                    int i7 = v05;
                    mnd mndVar = new mnd(parentActivity2, k0cVar);
                    Object obj = mndVar.b;
                    ((ry0) obj).u0 = false;
                    nj njVar = new nj(parentActivity2, k0cVar);
                    njVar.setMinValue(0);
                    njVar.setMaxValue(10);
                    njVar.setTextColor(v0);
                    njVar.setValue(r9 - 1);
                    njVar.setWrapSelectorWheel(false);
                    njVar.setFormatter(new e((byte) 28));
                    oj ojVar = new oj(parentActivity2, k0cVar);
                    ojVar.setMinValue(0);
                    ojVar.setMaxValue(10);
                    ojVar.setTextColor(v0);
                    ojVar.setValue((g2 / 60) - 1);
                    ojVar.setWrapSelectorWheel(false);
                    ojVar.setFormatter(new e((byte) 29));
                    uz7 uz7Var = new uz7(parentActivity2, k0cVar);
                    uz7Var.setMinValue(0);
                    uz7Var.setMaxValue(0);
                    uz7Var.setTextColor(v0);
                    uz7Var.setValue(0);
                    uz7Var.setWrapSelectorWheel(false);
                    uz7Var.setFormatter(new vg((byte) (null == true ? 1 : 0)));
                    ui uiVar = new ui(parentActivity2, njVar, ojVar, uz7Var, (byte) 5);
                    uiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    uiVar.addView(frameLayout, o6f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(wi6.M0(2131747714, null));
                    textView2.setTextColor(v0);
                    xu2.r(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, o6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new s8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    uiVar.addView(linearLayout, o6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    ac acVar = new ac(parentActivity2, (byte) 5);
                    linearLayout.addView(njVar, o6f.l(0.4f, 0, xw7.s4));
                    linearLayout.addView(uz7Var, o6f.p(0, -2, 0.2f, 16));
                    linearLayout.addView(ojVar, o6f.l(0.4f, 0, xw7.s4));
                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(v03);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(bm.o());
                    int M = bm.M(8.0f);
                    acVar.setBackgroundDrawable(p0c.h0(M, M, M, M, i6, i7, i7));
                    acVar.setText(wi6.M0(2131753852, null));
                    uiVar.addView(acVar, o6f.t(-1, 48, 83, 16, 15, 16, 16));
                    vg vgVar = new vg((byte) 18);
                    njVar.setOnValueChangedListener(vgVar);
                    ojVar.setOnValueChangedListener(vgVar);
                    acVar.setOnClickListener(new wg((Object) njVar, (Object) ojVar, (Object) w59Var, (Object) mndVar, (byte) 0));
                    ry0 ry0Var = (ry0) obj;
                    ry0Var.N = uiVar;
                    ry0Var.show();
                    ry0Var.p0(v02);
                    ry0Var.G(v02);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
