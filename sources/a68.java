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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a68 extends e implements w62, f38 {
    public int H;
    public int I;
    public int J;
    public y58 K;
    public boolean L;
    public final SparseArray M;
    public ec2 N;
    public long O;
    public int P;
    public y58 Q;
    public a52 R;
    public Ringtone S;
    public long T;
    public int U;
    public int V;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public uo9 d;
    public j01 e;
    public final h8c f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public a68(Bundle bundle, h8c h8cVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.J = 100;
        this.M = new SparseArray();
        this.P = -1;
        this.T = 0L;
        this.f = h8cVar;
    }

    public static void m0(View view, int i, int i2) {
        if (view instanceof g73) {
            g73 g73Var = (g73) view;
            for (int i3 = 0; i3 < g73Var.getChildCount(); i3++) {
                View childAt = g73Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof sr2) {
                        sr2 sr2Var = (sr2) imageView.getDrawable();
                        Drawable drawable = sr2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = sr2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String n0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        return (!TextUtils.isEmpty(str) || document == null) ? str : xo6.a0("SoundNameEmpty", null, 2131744802, xo6.u(document.date, true));
    }

    @Override // w62
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new x58(this, context));
        if (this.O == 0) {
            int i = this.P;
            if (i == 1) {
                this.simpleActionBar.setTitle(xo6.M0(2131747430, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(xo6.M0(2131747431, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(xo6.M0(2131747432, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(xo6.M0(2131747428, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(xo6.M0(2131747429, null));
            }
        } else {
            this.N = new ec2(context, null, false, this.f);
            if (this.O >= 0) {
                TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.O));
                if (a2 != null) {
                    this.N.setUserAvatar(a2);
                    this.simpleActionBar.setTitle(j03.m(0, a2.first_name, a2.last_name));
                }
            } else if (this.T != 0) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(-this.O, this.T);
                px4.p(this.N.getAvatarImageView(), g, false, true, this.f);
                this.simpleActionBar.setTitle(g.title);
            } else {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.O));
                this.N.setChatAvatar(N0);
                this.simpleActionBar.setTitle(N0.title);
            }
            this.simpleActionBar.setSubtitle(xo6.M0(2131747433, null));
            cn.F2(this.N.e);
            this.simpleActionBar.addView(this.N.e, mgf.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        b5b B = this.simpleActionBar.B();
        B.c(2, R.drawable.msg_forward, cn.M(54.0f), xo6.M0(2131745012, null));
        B.c(1, R.drawable.msg_delete, cn.M(54.0f), xo6.M0(2131751521, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.d = uo9Var;
        uo9Var.z1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, mgf.c(-1.0f, -1));
        j01 j01Var = new j01(this, (byte) 6);
        this.e = j01Var;
        j01Var.C(true);
        this.d.setAdapter(this.e);
        ((th3) this.d.getItemAnimator()).m = false;
        ((th3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new di6());
        this.d.setOnItemClickListener(new k0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new xs6(this, (byte) 25));
        getMediaDataController().D0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().D0.e.size(); i2++) {
            i4a i4aVar = (i4a) getMediaDataController().D0.e.get(i2);
            y58 y58Var = new y58();
            int i3 = this.J;
            this.J = i3 + 1;
            y58Var.c = i3;
            y58Var.a = true;
            y58Var.d = i4aVar.c;
            TLRPC.Document document3 = i4aVar.a;
            String str = document3.file_name_fixed;
            y58Var.f = str;
            y58Var.e = document3;
            y58Var.f = n0(document3, str);
            y58Var.g = i4aVar.b;
            y58 y58Var2 = this.Q;
            if (y58Var2 != null && (document = y58Var2.e) != null && (document2 = i4aVar.a) != null && document.id == document2.id) {
                this.Q = null;
                this.K = y58Var;
            }
            this.a.add(y58Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        y58 y58Var3 = new y58();
        int i4 = this.J;
        this.J = i4 + 1;
        y58Var3.c = i4;
        y58Var3.f = xo6.M0(2131747717, null);
        this.b.add(y58Var3);
        y58 y58Var4 = new y58();
        int i5 = this.J;
        this.J = i5 + 1;
        y58Var4.c = i5;
        y58Var4.f = xo6.M0(2131751522, null);
        y58Var4.b = true;
        this.b.add(y58Var4);
        y58 y58Var5 = this.Q;
        if (y58Var5 != null && y58Var5.e == null && y58Var5.g.equals("NoSound")) {
            this.Q = null;
            this.K = y58Var3;
        }
        y58 y58Var6 = this.Q;
        if (y58Var6 != null && y58Var6.e == null && y58Var6.g.equals("Default")) {
            this.Q = null;
            this.K = y58Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            y58 y58Var7 = new y58();
            int i6 = this.J;
            this.J = i6 + 1;
            y58Var7.c = i6;
            y58Var7.f = string;
            y58Var7.g = str2;
            y58 y58Var8 = this.Q;
            if (y58Var8 != null && y58Var8.e == null && y58Var8.g.equals(str2)) {
                this.Q = null;
                this.K = y58Var7;
            }
            this.b.add(y58Var7);
        }
        if (getMediaDataController().D0.f && this.K == null) {
            this.K = y58Var4;
            this.L = true;
        }
        p0();
        p0();
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == j38.n5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((y58) arrayList.get(i3)).d), (y58) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().D0.e.size(); i4++) {
                i4a i4aVar = (i4a) getMediaDataController().D0.e.get(i4);
                y58 y58Var = new y58();
                y58 y58Var2 = (y58) hashMap.get(Integer.valueOf(i4aVar.c));
                if (y58Var2 != null) {
                    if (y58Var2 == this.K) {
                        this.K = y58Var;
                    }
                    y58Var.c = y58Var2.c;
                } else {
                    int i5 = this.J;
                    this.J = i5 + 1;
                    y58Var.c = i5;
                }
                y58Var.a = true;
                y58Var.d = i4aVar.c;
                TLRPC.Document document3 = i4aVar.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    y58Var.f = name;
                } else {
                    name = new File(i4aVar.b).getName();
                    y58Var.f = name;
                }
                TLRPC.Document document4 = i4aVar.a;
                y58Var.e = document4;
                y58Var.f = n0(document4, name);
                y58Var.g = i4aVar.b;
                y58 y58Var3 = this.Q;
                if (y58Var3 != null && (document = y58Var3.e) != null && (document2 = i4aVar.a) != null && document.id == document2.id) {
                    this.Q = null;
                    this.K = y58Var;
                }
                arrayList.add(y58Var);
            }
            p0();
            this.e.f();
            if (getMediaDataController().D0.f && this.K == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.Q = null;
                    this.K = (y58) arrayList2.get(0);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h8c getResourceProvider() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(y58 y58Var) {
        int i = y58Var.c;
        SparseArray sparseArray = this.M;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(y58Var.c);
        } else if (!y58Var.a) {
            return;
        } else {
            sparseArray.put(y58Var.c, y58Var);
        }
        o0();
        j01 j01Var = this.e;
        j01Var.m(0, ((a68) j01Var.d).h);
    }

    public final void k0() {
        this.M.clear();
        j01 j01Var = this.e;
        j01Var.m(0, ((a68) j01Var.d).h);
        o0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(Context context, View view, int i) {
        a68 a68Var;
        Context context2;
        File file;
        if (i == this.s) {
            a68Var = this;
            context2 = context;
            a52 a52Var = new a52(context2, a68Var, false, false, true, this.f);
            a68Var.R = a52Var;
            a52Var.R0 = true;
            a52Var.E2.setVisibility(8);
            a52Var.y2.setText(xo6.M0(2131752044, null));
            a68Var.R.u0();
            a68Var.R.show();
        } else {
            a68Var = this;
            context2 = context;
        }
        if (view instanceof z58) {
            z58 z58Var = (z58) view;
            if (a68Var.simpleActionBar.M() || z58Var.e == null) {
                a68Var.j0(z58Var.e);
                return;
            }
            Ringtone ringtone = a68Var.S;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                y58 y58Var = z58Var.e;
                if (y58Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    a68Var.S = ringtone2;
                    ringtone2.play();
                } else {
                    String str = y58Var.g;
                    if (str != null && !y58Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(z58Var.e.g));
                        ringtone3.setStreamType(4);
                        a68Var.S = ringtone3;
                        ringtone3.play();
                    } else if (y58Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(z58Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            ok4 fileLoader = a68Var.getFileLoader();
                            TLRPC.Document document = z58Var.e.e;
                            fileLoader.getClass();
                            file = ok4.L(document);
                        }
                        if (file == null || !file.exists()) {
                            ok4 fileLoader2 = a68Var.getFileLoader();
                            TLRPC.Document document2 = z58Var.e.e;
                            fileLoader2.a0(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            a68Var.S = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            a68Var.Q = null;
            a68Var.K = z58Var.e;
            a68Var.L = true;
            j01 j01Var = a68Var.e;
            j01Var.m(0, ((a68) j01Var.d).h);
        }
    }

    @Override // w62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().p2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(j38.n5, new Object[0]);
    }

    public final void o0() {
        SparseArray sparseArray = this.M;
        int size = sparseArray.size();
        v4b v4bVar = this.simpleActionBar;
        if (size <= 0) {
            v4bVar.L();
        } else {
            v4bVar.Y(sparseArray.size(), this.simpleActionBar.M());
            this.simpleActionBar.f0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.R == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = j38.n5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String V0 = cn.V0(intent.getData());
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
            String p = h58.p(j, this.T, false);
            str2 = y50.i("sound_document_id_", p);
            str = y50.i("sound_path_", p);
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
                    jr4.h("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        y58 y58Var = new y58();
        this.Q = y58Var;
        if (j2 != 0) {
            y58Var.e = new TLRPC.TL_document();
            this.Q.e.id = j2;
        } else {
            y58Var.g = string;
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
            str = "sound_" + h58.p(this.O, this.T, false);
            str2 = "sound_path_" + h58.p(this.O, this.T, false);
            str3 = "sound_document_id_" + h58.p(this.O, this.T, false);
            edit.putBoolean("sound_enabled_" + h58.p(this.O, this.T, false), true);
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
                jr4.h("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        y58 y58Var = this.K;
        if (y58Var.a && (document = y58Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.K.f);
            edit.putString(str2, "NoSound");
        } else if (y58Var.g != null) {
            edit.putString(str, y58Var.f);
            edit.putString(str2, this.K.g);
            edit.remove(str3);
        } else if (y58Var.b) {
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
            getNotificationCenter().k(j38.h0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, j38.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, j38.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        h8c h8cVar = this.f;
        try {
            int u0 = l8c.u0(l8c.H6, h8cVar);
            int u02 = l8c.u0(l8c.e7, h8cVar);
            if (this.d != null) {
                if (u0 == this.U && u02 == this.V) {
                    return;
                }
                this.U = u0;
                this.V = u02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    m0(this.d.getChildAt(i), u0, u02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    m0(this.d.S(i2), u0, u02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    m0(this.d.Z(i3), u0, u02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    m0(this.d.R(i4), u0, u02);
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void p0() {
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

    @Override // w62
    public final void Y() {
    }

    @Override // w62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
