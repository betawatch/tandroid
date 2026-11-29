// default package

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gs7 extends e implements l42, kp7 {
    public int E;
    public int F;
    public int G;
    public es7 H;
    public boolean I;
    public final SparseArray J;
    public i92 K;
    public long L;
    public int M;
    public es7 N;
    public o22 O;
    public Ringtone P;
    public long Q;
    public int R;
    public int S;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public u99 d;
    public ny0 e;
    public final wqb f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public gs7(Bundle bundle, wqb wqbVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.G = 100;
        this.J = new SparseArray();
        this.M = -1;
        this.Q = 0L;
        this.f = wqbVar;
    }

    public static void f0(View view, int i, int i2) {
        if (view instanceof l33) {
            l33 l33Var = (l33) view;
            for (int i3 = 0; i3 < l33Var.getChildCount(); i3++) {
                View childAt = l33Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof go2) {
                        go2 go2Var = (go2) imageView.getDrawable();
                        Drawable drawable = go2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = go2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String g0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        return (!TextUtils.isEmpty(str) || document == null) ? str : nd6.a0("SoundNameEmpty", null, 2131744974, nd6.u(document.date, true));
    }

    public final void c0(es7 es7Var) {
        int i = es7Var.c;
        SparseArray sparseArray = this.J;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(es7Var.c);
        } else if (!es7Var.a) {
            return;
        } else {
            sparseArray.put(es7Var.c, es7Var);
        }
        h0();
        ny0 ny0Var = this.e;
        ny0Var.l(0, ((gs7) ny0Var.d).h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ds7(this, context));
        byte b = 5;
        if (this.L == 0) {
            int i = this.M;
            if (i == 1) {
                this.simpleActionBar.setTitle(nd6.M0(2131747563, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(nd6.M0(2131747564, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(nd6.M0(2131747565, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(nd6.M0(2131747561, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(nd6.M0(2131747562, null));
            }
        } else {
            this.K = new i92(context, null, false, this.f);
            if (this.L >= 0) {
                TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.L));
                if (Y1 != null) {
                    this.K.setUserAvatar(Y1);
                    this.simpleActionBar.setTitle(rw2.m(0, Y1.first_name, Y1.last_name));
                }
            } else if (this.Q != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(-this.L, this.Q);
                up4.q(this.K.getAvatarImageView(), f, false, true, this.f);
                this.simpleActionBar.setTitle(f.title);
            } else {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.L));
                this.K.setChatAvatar(N0);
                this.simpleActionBar.setTitle(N0.title);
            }
            this.simpleActionBar.setSubtitle(nd6.M0(2131747566, null));
            hm.B2(this.K.e);
            this.simpleActionBar.addView(this.K.e, dve.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        loa s = this.simpleActionBar.s();
        s.c(2, R.drawable.msg_forward, hm.L(54.0f), nd6.M0(2131745155, null));
        s.c(1, R.drawable.msg_delete, hm.L(54.0f), nd6.M0(2131751531, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.d = u99Var;
        u99Var.t1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, dve.c(-1.0f, -1));
        ny0 ny0Var = new ny0(this, b);
        this.e = ny0Var;
        ny0Var.C(true);
        this.d.setAdapter(this.e);
        ((hd3) this.d.getItemAnimator()).m = false;
        ((hd3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new v66());
        this.d.setOnItemClickListener(new l0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new lh6(this, (byte) 24));
        getMediaDataController().A0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().A0.e.size(); i2++) {
            pp9 pp9Var = (pp9) getMediaDataController().A0.e.get(i2);
            es7 es7Var = new es7();
            int i3 = this.G;
            this.G = i3 + 1;
            es7Var.c = i3;
            es7Var.a = true;
            es7Var.d = pp9Var.c;
            TLRPC.Document document3 = pp9Var.a;
            String str = document3.file_name_fixed;
            es7Var.f = str;
            es7Var.e = document3;
            es7Var.f = g0(document3, str);
            es7Var.g = pp9Var.b;
            es7 es7Var2 = this.N;
            if (es7Var2 != null && (document = es7Var2.e) != null && (document2 = pp9Var.a) != null && document.id == document2.id) {
                this.N = null;
                this.H = es7Var;
            }
            this.a.add(es7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        es7 es7Var3 = new es7();
        int i4 = this.G;
        this.G = i4 + 1;
        es7Var3.c = i4;
        es7Var3.f = nd6.M0(2131747850, null);
        this.b.add(es7Var3);
        es7 es7Var4 = new es7();
        int i5 = this.G;
        this.G = i5 + 1;
        es7Var4.c = i5;
        es7Var4.f = nd6.M0(2131751532, null);
        es7Var4.b = true;
        this.b.add(es7Var4);
        es7 es7Var5 = this.N;
        if (es7Var5 != null && es7Var5.e == null && es7Var5.g.equals("NoSound")) {
            this.N = null;
            this.H = es7Var3;
        }
        es7 es7Var6 = this.N;
        if (es7Var6 != null && es7Var6.e == null && es7Var6.g.equals("Default")) {
            this.N = null;
            this.H = es7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            es7 es7Var7 = new es7();
            int i6 = this.G;
            this.G = i6 + 1;
            es7Var7.c = i6;
            es7Var7.f = string;
            es7Var7.g = str2;
            es7 es7Var8 = this.N;
            if (es7Var8 != null && es7Var8.e == null && es7Var8.g.equals(str2)) {
                this.N = null;
                this.H = es7Var7;
            }
            this.b.add(es7Var7);
        }
        if (getMediaDataController().A0.f && this.H == null) {
            this.H = es7Var4;
            this.I = true;
        }
        i0();
        i0();
        return this.fragmentView;
    }

    public final void d0() {
        this.J.clear();
        ny0 ny0Var = this.e;
        ny0Var.l(0, ((gs7) ny0Var.d).h);
        h0();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == op7.h5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((es7) arrayList.get(i3)).d), (es7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().A0.e.size(); i4++) {
                pp9 pp9Var = (pp9) getMediaDataController().A0.e.get(i4);
                es7 es7Var = new es7();
                es7 es7Var2 = (es7) hashMap.get(Integer.valueOf(pp9Var.c));
                if (es7Var2 != null) {
                    if (es7Var2 == this.H) {
                        this.H = es7Var;
                    }
                    es7Var.c = es7Var2.c;
                } else {
                    int i5 = this.G;
                    this.G = i5 + 1;
                    es7Var.c = i5;
                }
                es7Var.a = true;
                es7Var.d = pp9Var.c;
                TLRPC.Document document3 = pp9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    es7Var.f = name;
                } else {
                    name = new File(pp9Var.b).getName();
                    es7Var.f = name;
                }
                TLRPC.Document document4 = pp9Var.a;
                es7Var.e = document4;
                es7Var.f = g0(document4, name);
                es7Var.g = pp9Var.b;
                es7 es7Var3 = this.N;
                if (es7Var3 != null && (document = es7Var3.e) != null && (document2 = pp9Var.a) != null && document.id == document2.id) {
                    this.N = null;
                    this.H = es7Var;
                }
                arrayList.add(es7Var);
            }
            i0();
            this.e.f();
            if (getMediaDataController().A0.f && this.H == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.N = null;
                    this.H = (es7) arrayList2.get(0);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0(Context context, View view, int i) {
        gs7 gs7Var;
        Context context2;
        File file;
        if (i == this.s) {
            gs7Var = this;
            context2 = context;
            o22 o22Var = new o22(context2, gs7Var, false, false, true, this.f);
            gs7Var.O = o22Var;
            o22Var.H1 = true;
            o22Var.u3.setVisibility(8);
            o22Var.g3.setText(nd6.M0(2131752054, null));
            gs7Var.O.a1();
            gs7Var.O.show();
        } else {
            gs7Var = this;
            context2 = context;
        }
        if (view instanceof fs7) {
            fs7 fs7Var = (fs7) view;
            if (gs7Var.simpleActionBar.z() || fs7Var.e == null) {
                gs7Var.c0(fs7Var.e);
                return;
            }
            Ringtone ringtone = gs7Var.P;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                es7 es7Var = fs7Var.e;
                if (es7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    gs7Var.P = ringtone2;
                    ringtone2.play();
                } else {
                    String str = es7Var.g;
                    if (str != null && !es7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(fs7Var.e.g));
                        ringtone3.setStreamType(4);
                        gs7Var.P = ringtone3;
                        ringtone3.play();
                    } else if (es7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(fs7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            ad4 fileLoader = gs7Var.getFileLoader();
                            TLRPC.Document document = fs7Var.e.e;
                            fileLoader.getClass();
                            file = ad4.I(document);
                        }
                        if (file == null || !file.exists()) {
                            ad4 fileLoader2 = gs7Var.getFileLoader();
                            TLRPC.Document document2 = fs7Var.e.e;
                            fileLoader2.X(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            gs7Var.P = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
            gs7Var.N = null;
            gs7Var.H = fs7Var.e;
            gs7Var.I = true;
            ny0 ny0Var = gs7Var.e;
            ny0Var.l(0, ((gs7) ny0Var.d).h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wqb getResourceProvider() {
        return this.f;
    }

    public final void h0() {
        SparseArray sparseArray = this.J;
        int size = sparseArray.size();
        eoa eoaVar = this.simpleActionBar;
        if (size <= 0) {
            eoaVar.y();
        } else {
            eoaVar.I(sparseArray.size(), this.simpleActionBar.z());
            this.simpleActionBar.M();
        }
    }

    public final void i0() {
        this.n = -1;
        this.r = -1;
        this.s = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.h = 1;
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            int i = this.h;
            this.n = i;
            int size = arrayList.size() + i;
            this.h = size;
            this.r = size;
        }
        int i2 = this.h;
        this.s = i2;
        this.h = i2 + 2;
        this.w = i2 + 1;
        ArrayList arrayList2 = this.b;
        if (!arrayList2.isEmpty()) {
            int i3 = this.h;
            int i4 = i3 + 1;
            this.h = i4;
            this.y = i3;
            this.E = i4;
            int size2 = arrayList2.size() + i4;
            this.h = size2;
            this.F = size2;
        }
        int i5 = this.h;
        this.h = i5 + 1;
        this.x = i5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // l42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().o2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(op7.h5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.O == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = op7.h5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String S0 = hm.S0(intent.getData());
            if (S0 != null) {
                if (S0.startsWith("content://")) {
                    S0 = MediaController.q(-1L, intent.getData(), "mp3");
                }
                if (this.O.j2.P(new File(S0))) {
                    getMediaDataController().o2(S0);
                    getNotificationCenter().k(i3, new Object[0]);
                    z2 = z;
                }
            }
            z = false;
            z2 = z;
        } else if (intent.getClipData() != null) {
            ClipData clipData = intent.getClipData();
            boolean z3 = false;
            for (int i4 = 0; i4 < clipData.getItemCount(); i4++) {
                Uri uri = clipData.getItemAt(i4).getUri();
                String uri2 = uri.toString();
                if (uri2.startsWith("content://")) {
                    uri2 = MediaController.q(-1L, uri, "mp3");
                }
                if (this.O.j2.P(new File(uri2))) {
                    getMediaDataController().o2(uri2);
                    getNotificationCenter().k(i3, new Object[0]);
                    z3 = true;
                }
            }
            z2 = z3;
        }
        if (z2) {
            this.O.dismiss();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        String str;
        String str2;
        if (getArguments() != null) {
            this.L = getArguments().getLong("dialog_id", 0L);
            this.Q = getArguments().getLong("topic_id", 0L);
            this.M = getArguments().getInt(TeXSymbolParser.TYPE_ATTR, -1);
        }
        long j = this.L;
        if (j != 0) {
            String p = nr7.p(j, this.Q, false);
            str2 = b10.i("sound_document_id_", p);
            str = b10.i("sound_path_", p);
        } else {
            int i = this.M;
            if (i == 1) {
                str = "GlobalSoundPath";
                str2 = "GlobalSoundDocId";
            } else if (i == 0) {
                str = "GroupSoundPath";
                str2 = "GroupSoundDocId";
            } else if (i == 2) {
                str = "ChannelSoundPath";
                str2 = "ChannelSoundDocId";
            } else if (i == 3) {
                str = "StoriesSoundPath";
                str2 = "StoriesSoundDocId";
            } else {
                if (i != 4 && i != 5) {
                    qj4.k("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        es7 es7Var = new es7();
        this.N = es7Var;
        if (j2 != 0) {
            es7Var.e = new TLRPC.TL_document();
            this.N.e.id = j2;
        } else {
            es7Var.g = string;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        String str;
        String str2;
        String str3;
        TLRPC.Document document;
        super.onFragmentDestroy();
        if (this.H == null || !this.I) {
            return;
        }
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        if (this.L != 0) {
            str = "sound_" + nr7.p(this.L, this.Q, false);
            str2 = "sound_path_" + nr7.p(this.L, this.Q, false);
            str3 = "sound_document_id_" + nr7.p(this.L, this.Q, false);
            edit.putBoolean("sound_enabled_" + nr7.p(this.L, this.Q, false), true);
        } else {
            int i = this.M;
            if (i == 1) {
                str = "GlobalSound";
                str2 = "GlobalSoundPath";
                str3 = "GlobalSoundDocId";
            } else if (i == 0) {
                str = "GroupSound";
                str2 = "GroupSoundPath";
                str3 = "GroupSoundDocId";
            } else if (i == 2) {
                str = "ChannelSound";
                str2 = "ChannelSoundPath";
                str3 = "ChannelSoundDocId";
            } else if (i == 3) {
                str = "StoriesSound";
                str2 = "StoriesSoundPath";
                str3 = "StoriesSoundDocId";
            } else if (i != 5 && i != 4) {
                qj4.k("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        es7 es7Var = this.H;
        if (es7Var.a && (document = es7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.H.f);
            edit.putString(str2, "NoSound");
        } else if (es7Var.g != null) {
            edit.putString(str, es7Var.f);
            edit.putString(str2, this.H.g);
            edit.remove(str3);
        } else if (es7Var.b) {
            edit.putString(str, "Default");
            edit.putString(str2, "Default");
            edit.remove(str3);
        } else {
            edit.putString(str, "NoSound");
            edit.putString(str2, "NoSound");
            edit.remove(str3);
        }
        edit.apply();
        if (this.L != 0) {
            getNotificationsController().c0(this.L, this.Q, true);
        } else {
            getNotificationsController().b0(this.M);
            getNotificationCenter().k(op7.f0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, op7.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, op7.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        wqb wqbVar = this.f;
        try {
            int v0 = brb.v0(brb.N6, wqbVar);
            int v02 = brb.v0(brb.k7, wqbVar);
            if (this.d != null) {
                if (v0 == this.R && v02 == this.S) {
                    return;
                }
                this.R = v0;
                this.S = v02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    f0(this.d.getChildAt(i), v0, v02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    f0(this.d.Q(i2), v0, v02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    f0(this.d.X(i3), v0, v02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    f0(this.d.P(i4), v0, v02);
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // l42
    public final void y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // l42
    public final void S() {
    }

    @Override // l42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
