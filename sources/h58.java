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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h58 extends e implements o62, m28 {
    public int H;
    public int I;
    public int J;
    public f58 K;
    public boolean L;
    public final SparseArray M;
    public vb2 N;
    public long O;
    public int P;
    public f58 Q;
    public s42 R;
    public Ringtone S;
    public long T;
    public int U;
    public int V;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public pn9 d;
    public zc e;
    public final bqd f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public h58(Bundle bundle, bqd bqdVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.J = 100;
        this.M = new SparseArray();
        this.P = -1;
        this.T = 0L;
        this.f = bqdVar;
    }

    public static void n0(View view, int i, int i2) {
        if (view instanceof x63) {
            x63 x63Var = (x63) view;
            for (int i3 = 0; i3 < x63Var.getChildCount(); i3++) {
                View childAt = x63Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof jr2) {
                        jr2 jr2Var = (jr2) imageView.getDrawable();
                        Drawable drawable = jr2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = jr2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String o0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        return (!TextUtils.isEmpty(str) || document == null) ? str : oo6.a0("SoundNameEmpty", null, 2131744805, oo6.u(document.date, true));
    }

    @Override // o62
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new e58(this, context));
        if (this.O == 0) {
            int i = this.P;
            if (i == 1) {
                this.simpleActionBar.setTitle(oo6.M0(2131747433, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(oo6.M0(2131747434, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(oo6.M0(2131747435, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(oo6.M0(2131747431, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(oo6.M0(2131747432, null));
            }
        } else {
            this.N = new vb2(context, null, false, this.f);
            if (this.O >= 0) {
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.O));
                if (b2 != null) {
                    this.N.setUserAvatar(b2);
                    this.simpleActionBar.setTitle(a03.m(0, b2.first_name, b2.last_name));
                }
            } else if (this.T != 0) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(-this.O, this.T);
                ix4.p(this.N.getAvatarImageView(), g, false, true, this.f);
                this.simpleActionBar.setTitle(g.title);
            } else {
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.O));
                this.N.setChatAvatar(O0);
                this.simpleActionBar.setTitle(O0.title);
            }
            this.simpleActionBar.setSubtitle(oo6.M0(2131747436, null));
            an.F2(this.N.e);
            this.simpleActionBar.addView(this.N.e, hyg.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        u3b B = this.simpleActionBar.B();
        B.c(2, R.drawable.msg_forward, an.M(54.0f), oo6.M0(2131745015, null));
        B.c(1, R.drawable.msg_delete, an.M(54.0f), oo6.M0(2131751521, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pn9 pn9Var = new pn9(context, null);
        this.d = pn9Var;
        pn9Var.z1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, hyg.c(-1.0f, -1));
        zc zcVar = new zc(this, (byte) 9);
        this.e = zcVar;
        zcVar.C(true);
        this.d.setAdapter(this.e);
        ((kh3) this.d.getItemAnimator()).m = false;
        ((kh3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new vh6());
        this.d.setOnItemClickListener(new k0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new as6(this, (byte) 25));
        getMediaDataController().D0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().D0.e.size(); i2++) {
            c3a c3aVar = (c3a) getMediaDataController().D0.e.get(i2);
            f58 f58Var = new f58();
            int i3 = this.J;
            this.J = i3 + 1;
            f58Var.c = i3;
            f58Var.a = true;
            f58Var.d = c3aVar.c;
            TLRPC.Document document3 = c3aVar.a;
            String str = document3.file_name_fixed;
            f58Var.f = str;
            f58Var.e = document3;
            f58Var.f = o0(document3, str);
            f58Var.g = c3aVar.b;
            f58 f58Var2 = this.Q;
            if (f58Var2 != null && (document = f58Var2.e) != null && (document2 = c3aVar.a) != null && document.id == document2.id) {
                this.Q = null;
                this.K = f58Var;
            }
            this.a.add(f58Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        f58 f58Var3 = new f58();
        int i4 = this.J;
        this.J = i4 + 1;
        f58Var3.c = i4;
        f58Var3.f = oo6.M0(2131747720, null);
        this.b.add(f58Var3);
        f58 f58Var4 = new f58();
        int i5 = this.J;
        this.J = i5 + 1;
        f58Var4.c = i5;
        f58Var4.f = oo6.M0(2131751522, null);
        f58Var4.b = true;
        this.b.add(f58Var4);
        f58 f58Var5 = this.Q;
        if (f58Var5 != null && f58Var5.e == null && f58Var5.g.equals("NoSound")) {
            this.Q = null;
            this.K = f58Var3;
        }
        f58 f58Var6 = this.Q;
        if (f58Var6 != null && f58Var6.e == null && f58Var6.g.equals("Default")) {
            this.Q = null;
            this.K = f58Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            f58 f58Var7 = new f58();
            int i6 = this.J;
            this.J = i6 + 1;
            f58Var7.c = i6;
            f58Var7.f = string;
            f58Var7.g = str2;
            f58 f58Var8 = this.Q;
            if (f58Var8 != null && f58Var8.e == null && f58Var8.g.equals(str2)) {
                this.Q = null;
                this.K = f58Var7;
            }
            this.b.add(f58Var7);
        }
        if (getMediaDataController().D0.f && this.K == null) {
            this.K = f58Var4;
            this.L = true;
        }
        q0();
        q0();
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == q28.n5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((f58) arrayList.get(i3)).d), (f58) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().D0.e.size(); i4++) {
                c3a c3aVar = (c3a) getMediaDataController().D0.e.get(i4);
                f58 f58Var = new f58();
                f58 f58Var2 = (f58) hashMap.get(Integer.valueOf(c3aVar.c));
                if (f58Var2 != null) {
                    if (f58Var2 == this.K) {
                        this.K = f58Var;
                    }
                    f58Var.c = f58Var2.c;
                } else {
                    int i5 = this.J;
                    this.J = i5 + 1;
                    f58Var.c = i5;
                }
                f58Var.a = true;
                f58Var.d = c3aVar.c;
                TLRPC.Document document3 = c3aVar.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    f58Var.f = name;
                } else {
                    name = new File(c3aVar.b).getName();
                    f58Var.f = name;
                }
                TLRPC.Document document4 = c3aVar.a;
                f58Var.e = document4;
                f58Var.f = o0(document4, name);
                f58Var.g = c3aVar.b;
                f58 f58Var3 = this.Q;
                if (f58Var3 != null && (document = f58Var3.e) != null && (document2 = c3aVar.a) != null && document.id == document2.id) {
                    this.Q = null;
                    this.K = f58Var;
                }
                arrayList.add(f58Var);
            }
            q0();
            this.e.f();
            if (getMediaDataController().D0.f && this.K == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.Q = null;
                    this.K = (f58) arrayList2.get(0);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bqd getResourceProvider() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(f58 f58Var) {
        int i = f58Var.c;
        SparseArray sparseArray = this.M;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(f58Var.c);
        } else if (!f58Var.a) {
            return;
        } else {
            sparseArray.put(f58Var.c, f58Var);
        }
        p0();
        zc zcVar = this.e;
        zcVar.m(0, ((h58) zcVar.d).h);
    }

    public final void l0() {
        this.M.clear();
        zc zcVar = this.e;
        zcVar.m(0, ((h58) zcVar.d).h);
        p0();
    }

    @Override // o62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().p2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(q28.n5, new Object[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(Context context, View view, int i) {
        h58 h58Var;
        Context context2;
        File file;
        if (i == this.s) {
            h58Var = this;
            context2 = context;
            s42 s42Var = new s42(context2, h58Var, false, false, true, this.f);
            h58Var.R = s42Var;
            s42Var.R0 = true;
            s42Var.E2.setVisibility(8);
            s42Var.y2.setText(oo6.M0(2131752044, null));
            h58Var.R.v0();
            h58Var.R.show();
        } else {
            h58Var = this;
            context2 = context;
        }
        if (view instanceof g58) {
            g58 g58Var = (g58) view;
            if (h58Var.simpleActionBar.M() || g58Var.e == null) {
                h58Var.k0(g58Var.e);
                return;
            }
            Ringtone ringtone = h58Var.S;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                f58 f58Var = g58Var.e;
                if (f58Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    h58Var.S = ringtone2;
                    ringtone2.play();
                } else {
                    String str = f58Var.g;
                    if (str != null && !f58Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(g58Var.e.g));
                        ringtone3.setStreamType(4);
                        h58Var.S = ringtone3;
                        ringtone3.play();
                    } else if (f58Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(g58Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            gk4 fileLoader = h58Var.getFileLoader();
                            TLRPC.Document document = g58Var.e.e;
                            fileLoader.getClass();
                            file = gk4.L(document);
                        }
                        if (file == null || !file.exists()) {
                            gk4 fileLoader2 = h58Var.getFileLoader();
                            TLRPC.Document document2 = g58Var.e.e;
                            fileLoader2.a0(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            h58Var.S = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
            h58Var.Q = null;
            h58Var.K = g58Var.e;
            h58Var.L = true;
            zc zcVar = h58Var.e;
            zcVar.m(0, ((h58) zcVar.d).h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.R == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = q28.n5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String V0 = an.V0(intent.getData());
            if (V0 != null) {
                if (V0.startsWith("content://")) {
                    V0 = MediaController.o(-1L, intent.getData(), "mp3");
                }
                if (this.R.y1.d0(new File(V0))) {
                    getMediaDataController().p2(V0);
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
                    uri2 = MediaController.o(-1L, uri, "mp3");
                }
                if (this.R.y1.d0(new File(uri2))) {
                    getMediaDataController().p2(uri2);
                    getNotificationCenter().k(i3, new Object[0]);
                    z3 = true;
                }
            }
            z2 = z3;
        }
        if (z2) {
            this.R.dismiss();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        String str;
        String str2;
        if (getArguments() != null) {
            this.O = getArguments().getLong("dialog_id", 0L);
            this.T = getArguments().getLong("topic_id", 0L);
            this.P = getArguments().getInt(TeXSymbolParser.TYPE_ATTR, -1);
        }
        long j = this.O;
        if (j != 0) {
            String p = o48.p(j, this.T, false);
            str2 = w50.i("sound_document_id_", p);
            str = w50.i("sound_path_", p);
        } else {
            int i = this.P;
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
                    zq4.h("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        f58 f58Var = new f58();
        this.Q = f58Var;
        if (j2 != 0) {
            f58Var.e = new TLRPC.TL_document();
            this.Q.e.id = j2;
        } else {
            f58Var.g = string;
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
        if (this.K == null || !this.L) {
            return;
        }
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        if (this.O != 0) {
            str = "sound_" + o48.p(this.O, this.T, false);
            str2 = "sound_path_" + o48.p(this.O, this.T, false);
            str3 = "sound_document_id_" + o48.p(this.O, this.T, false);
            edit.putBoolean("sound_enabled_" + o48.p(this.O, this.T, false), true);
        } else {
            int i = this.P;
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
                zq4.h("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        f58 f58Var = this.K;
        if (f58Var.a && (document = f58Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.K.f);
            edit.putString(str2, "NoSound");
        } else if (f58Var.g != null) {
            edit.putString(str, f58Var.f);
            edit.putString(str2, this.K.g);
            edit.remove(str3);
        } else if (f58Var.b) {
            edit.putString(str, "Default");
            edit.putString(str2, "Default");
            edit.remove(str3);
        } else {
            edit.putString(str, "NoSound");
            edit.putString(str2, "NoSound");
            edit.remove(str3);
        }
        edit.apply();
        if (this.O != 0) {
            getNotificationsController().c0(this.O, this.T, true);
        } else {
            getNotificationsController().b0(this.P);
            getNotificationCenter().k(q28.h0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, q28.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, q28.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        bqd bqdVar = this.f;
        try {
            int u0 = fqd.u0(fqd.H6, bqdVar);
            int u02 = fqd.u0(fqd.e7, bqdVar);
            if (this.d != null) {
                if (u0 == this.U && u02 == this.V) {
                    return;
                }
                this.U = u0;
                this.V = u02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    n0(this.d.getChildAt(i), u0, u02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    n0(this.d.S(i2), u0, u02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    n0(this.d.Z(i3), u0, u02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    n0(this.d.R(i4), u0, u02);
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void p0() {
        SparseArray sparseArray = this.M;
        int size = sparseArray.size();
        o3b o3bVar = this.simpleActionBar;
        if (size <= 0) {
            o3bVar.L();
        } else {
            o3bVar.Z(sparseArray.size(), this.simpleActionBar.M());
            this.simpleActionBar.h0();
        }
    }

    public final void q0() {
        this.n = -1;
        this.r = -1;
        this.s = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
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
            this.H = i4;
            int size2 = arrayList2.size() + i4;
            this.h = size2;
            this.I = size2;
        }
        int i5 = this.h;
        this.h = i5 + 1;
        this.x = i5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // o62
    public final void Y() {
    }

    @Override // o62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
