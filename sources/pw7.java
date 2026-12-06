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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pw7 extends e implements x42, ut7 {
    public int E;
    public int F;
    public int G;
    public nw7 H;
    public boolean I;
    public final SparseArray J;
    public y92 K;
    public long L;
    public int M;
    public nw7 N;
    public b32 O;
    public Ringtone P;
    public long Q;
    public int R;
    public int S;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public ce9 d;
    public ry0 e;
    public final nvb f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public pw7(Bundle bundle, nvb nvbVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.G = 100;
        this.J = new SparseArray();
        this.M = -1;
        this.Q = 0L;
        this.f = nvbVar;
    }

    public static void f0(View view, int i, int i2) {
        if (view instanceof h43) {
            h43 h43Var = (h43) view;
            for (int i3 = 0; i3 < h43Var.getChildCount(); i3++) {
                View childAt = h43Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof uo2) {
                        uo2 uo2Var = (uo2) imageView.getDrawable();
                        Drawable drawable = uo2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = uo2Var.b;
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
        return (!TextUtils.isEmpty(str) || document == null) ? str : fg6.a0("SoundNameEmpty", null, 2131744951, fg6.u(document.date, true));
    }

    @Override // x42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void c0(nw7 nw7Var) {
        int i = nw7Var.c;
        SparseArray sparseArray = this.J;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(nw7Var.c);
        } else if (!nw7Var.a) {
            return;
        } else {
            sparseArray.put(nw7Var.c, nw7Var);
        }
        h0();
        ry0 ry0Var = this.e;
        ry0Var.m(0, ((pw7) ry0Var.d).h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new je0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw7(this, context));
        byte b = 5;
        if (this.L == 0) {
            int i = this.M;
            if (i == 1) {
                this.simpleActionBar.setTitle(fg6.M0(2131747543, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(fg6.M0(2131747544, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(fg6.M0(2131747545, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(fg6.M0(2131747541, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(fg6.M0(2131747542, null));
            }
        } else {
            this.K = new y92(context, null, false, this.f);
            if (this.L >= 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
                if (X1 != null) {
                    this.K.setUserAvatar(X1);
                    this.simpleActionBar.setTitle(nx2.m(0, X1.first_name, X1.last_name));
                }
            } else if (this.Q != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(-this.L, this.Q);
                vr4.q(this.K.getAvatarImageView(), f, false, true, this.f);
                this.simpleActionBar.setTitle(f.title);
            } else {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L));
                this.K.setChatAvatar(M0);
                this.simpleActionBar.setTitle(M0.title);
            }
            this.simpleActionBar.setSubtitle(fg6.M0(2131747546, null));
            ul.D2(this.K.e);
            this.simpleActionBar.addView(this.K.e, n0f.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        gta A = this.simpleActionBar.A();
        A.c(2, R.drawable.msg_forward, ul.M(54.0f), fg6.M0(2131745132, null));
        A.c(1, R.drawable.msg_delete, ul.M(54.0f), fg6.M0(2131751556, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ce9 ce9Var = new ce9(context, null);
        this.d = ce9Var;
        ce9Var.y1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, n0f.c(-1.0f, -1));
        ry0 ry0Var = new ry0(this, b);
        this.e = ry0Var;
        ry0Var.C(true);
        this.d.setAdapter(this.e);
        ((ee3) this.d.getItemAnimator()).m = false;
        ((ee3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new l96());
        this.d.setOnItemClickListener(new l0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new sq6(this, (byte) 21));
        getMediaDataController().A0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().A0.e.size(); i2++) {
            wt9 wt9Var = (wt9) getMediaDataController().A0.e.get(i2);
            nw7 nw7Var = new nw7();
            int i3 = this.G;
            this.G = i3 + 1;
            nw7Var.c = i3;
            nw7Var.a = true;
            nw7Var.d = wt9Var.c;
            TLRPC.Document document3 = wt9Var.a;
            String str = document3.file_name_fixed;
            nw7Var.f = str;
            nw7Var.e = document3;
            nw7Var.f = g0(document3, str);
            nw7Var.g = wt9Var.b;
            nw7 nw7Var2 = this.N;
            if (nw7Var2 != null && (document = nw7Var2.e) != null && (document2 = wt9Var.a) != null && document.id == document2.id) {
                this.N = null;
                this.H = nw7Var;
            }
            this.a.add(nw7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        nw7 nw7Var3 = new nw7();
        int i4 = this.G;
        this.G = i4 + 1;
        nw7Var3.c = i4;
        nw7Var3.f = fg6.M0(2131747830, null);
        this.b.add(nw7Var3);
        nw7 nw7Var4 = new nw7();
        int i5 = this.G;
        this.G = i5 + 1;
        nw7Var4.c = i5;
        nw7Var4.f = fg6.M0(2131751557, null);
        nw7Var4.b = true;
        this.b.add(nw7Var4);
        nw7 nw7Var5 = this.N;
        if (nw7Var5 != null && nw7Var5.e == null && nw7Var5.g.equals("NoSound")) {
            this.N = null;
            this.H = nw7Var3;
        }
        nw7 nw7Var6 = this.N;
        if (nw7Var6 != null && nw7Var6.e == null && nw7Var6.g.equals("Default")) {
            this.N = null;
            this.H = nw7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            nw7 nw7Var7 = new nw7();
            int i6 = this.G;
            this.G = i6 + 1;
            nw7Var7.c = i6;
            nw7Var7.f = string;
            nw7Var7.g = str2;
            nw7 nw7Var8 = this.N;
            if (nw7Var8 != null && nw7Var8.e == null && nw7Var8.g.equals(str2)) {
                this.N = null;
                this.H = nw7Var7;
            }
            this.b.add(nw7Var7);
        }
        if (getMediaDataController().A0.f && this.H == null) {
            this.H = nw7Var4;
            this.I = true;
        }
        i0();
        i0();
        return this.fragmentView;
    }

    public final void d0() {
        this.J.clear();
        ry0 ry0Var = this.e;
        ry0Var.m(0, ((pw7) ry0Var.d).h);
        h0();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == yt7.j5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((nw7) arrayList.get(i3)).d), (nw7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().A0.e.size(); i4++) {
                wt9 wt9Var = (wt9) getMediaDataController().A0.e.get(i4);
                nw7 nw7Var = new nw7();
                nw7 nw7Var2 = (nw7) hashMap.get(Integer.valueOf(wt9Var.c));
                if (nw7Var2 != null) {
                    if (nw7Var2 == this.H) {
                        this.H = nw7Var;
                    }
                    nw7Var.c = nw7Var2.c;
                } else {
                    int i5 = this.G;
                    this.G = i5 + 1;
                    nw7Var.c = i5;
                }
                nw7Var.a = true;
                nw7Var.d = wt9Var.c;
                TLRPC.Document document3 = wt9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    nw7Var.f = name;
                } else {
                    name = new File(wt9Var.b).getName();
                    nw7Var.f = name;
                }
                TLRPC.Document document4 = wt9Var.a;
                nw7Var.e = document4;
                nw7Var.f = g0(document4, name);
                nw7Var.g = wt9Var.b;
                nw7 nw7Var3 = this.N;
                if (nw7Var3 != null && (document = nw7Var3.e) != null && (document2 = wt9Var.a) != null && document.id == document2.id) {
                    this.N = null;
                    this.H = nw7Var;
                }
                arrayList.add(nw7Var);
            }
            i0();
            this.e.f();
            if (getMediaDataController().A0.f && this.H == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.N = null;
                    this.H = (nw7) arrayList2.get(0);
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
        pw7 pw7Var;
        Context context2;
        File file;
        if (i == this.s) {
            pw7Var = this;
            context2 = context;
            b32 b32Var = new b32(context2, pw7Var, false, false, true, this.f);
            pw7Var.O = b32Var;
            b32Var.O0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v2.setText(fg6.M0(2131752079, null));
            pw7Var.O.v0();
            pw7Var.O.show();
        } else {
            pw7Var = this;
            context2 = context;
        }
        if (view instanceof ow7) {
            ow7 ow7Var = (ow7) view;
            if (pw7Var.simpleActionBar.M() || ow7Var.e == null) {
                pw7Var.c0(ow7Var.e);
                return;
            }
            Ringtone ringtone = pw7Var.P;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                nw7 nw7Var = ow7Var.e;
                if (nw7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    pw7Var.P = ringtone2;
                    ringtone2.play();
                } else {
                    String str = nw7Var.g;
                    if (str != null && !nw7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(ow7Var.e.g));
                        ringtone3.setStreamType(4);
                        pw7Var.P = ringtone3;
                        ringtone3.play();
                    } else if (nw7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(ow7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            df4 fileLoader = pw7Var.getFileLoader();
                            TLRPC.Document document = ow7Var.e.e;
                            fileLoader.getClass();
                            file = df4.K(document);
                        }
                        if (file == null || !file.exists()) {
                            df4 fileLoader2 = pw7Var.getFileLoader();
                            TLRPC.Document document2 = ow7Var.e.e;
                            fileLoader2.Z(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            pw7Var.P = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            pw7Var.N = null;
            pw7Var.H = ow7Var.e;
            pw7Var.I = true;
            ry0 ry0Var = pw7Var.e;
            ry0Var.m(0, ((pw7) ry0Var.d).h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final nvb getResourceProvider() {
        return this.f;
    }

    public final void h0() {
        SparseArray sparseArray = this.J;
        int size = sparseArray.size();
        ata ataVar = this.simpleActionBar;
        if (size <= 0) {
            ataVar.L();
        } else {
            ataVar.Z(sparseArray.size(), this.simpleActionBar.M());
            this.simpleActionBar.g0();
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

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().o2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(yt7.j5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.O == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = yt7.j5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String T0 = ul.T0(intent.getData());
            if (T0 != null) {
                if (T0.startsWith("content://")) {
                    T0 = MediaController.q(-1L, intent.getData(), "mp3");
                }
                if (this.O.v1.d0(new File(T0))) {
                    getMediaDataController().o2(T0);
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
                if (this.O.v1.d0(new File(uri2))) {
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
            String p = xv7.p(j, this.Q, false);
            str2 = f10.i("sound_document_id_", p);
            str = f10.i("sound_path_", p);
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
                    ql4.i("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        nw7 nw7Var = new nw7();
        this.N = nw7Var;
        if (j2 != 0) {
            nw7Var.e = new TLRPC.TL_document();
            this.N.e.id = j2;
        } else {
            nw7Var.g = string;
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
            str = "sound_" + xv7.p(this.L, this.Q, false);
            str2 = "sound_path_" + xv7.p(this.L, this.Q, false);
            str3 = "sound_document_id_" + xv7.p(this.L, this.Q, false);
            edit.putBoolean("sound_enabled_" + xv7.p(this.L, this.Q, false), true);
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
                ql4.i("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        nw7 nw7Var = this.H;
        if (nw7Var.a && (document = nw7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.H.f);
            edit.putString(str2, "NoSound");
        } else if (nw7Var.g != null) {
            edit.putString(str, nw7Var.f);
            edit.putString(str2, this.H.g);
            edit.remove(str3);
        } else if (nw7Var.b) {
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
            getNotificationCenter().k(yt7.h0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, yt7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, yt7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        nvb nvbVar = this.f;
        try {
            int w0 = svb.w0(svb.N6, nvbVar);
            int w02 = svb.w0(svb.k7, nvbVar);
            if (this.d != null) {
                if (w0 == this.R && w02 == this.S) {
                    return;
                }
                this.R = w0;
                this.S = w02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    f0(this.d.getChildAt(i), w0, w02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    f0(this.d.Q(i2), w0, w02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    f0(this.d.X(i3), w0, w02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    f0(this.d.P(i4), w0, w02);
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // x42
    public final void T() {
    }

    @Override // x42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
