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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class py7 extends e implements r42, uv7 {
    public int H;
    public int I;
    public int J;
    public ny7 K;
    public boolean L;
    public final SparseArray M;
    public u92 N;
    public long O;
    public int P;
    public ny7 Q;
    public v22 R;
    public Ringtone S;
    public long T;
    public int U;
    public int V;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public kf9 d;
    public vc e;
    public final wie f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public py7(Bundle bundle, wie wieVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.J = 100;
        this.M = new SparseArray();
        this.P = -1;
        this.T = 0L;
        this.f = wieVar;
    }

    public static void n0(View view, int i, int i2) {
        if (view instanceof a43) {
            a43 a43Var = (a43) view;
            for (int i3 = 0; i3 < a43Var.getChildCount(); i3++) {
                View childAt = a43Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof vo2) {
                        vo2 vo2Var = (vo2) imageView.getDrawable();
                        Drawable drawable = vo2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = vo2Var.b;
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
        return (!TextUtils.isEmpty(str) || document == null) ? str : ki6.a0("SoundNameEmpty", null, 2131744805, ki6.u(document.date, true));
    }

    @Override // r42
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new my7(this, context));
        if (this.O == 0) {
            int i = this.P;
            if (i == 1) {
                this.simpleActionBar.setTitle(ki6.M0(2131747433, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(ki6.M0(2131747434, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(ki6.M0(2131747435, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(ki6.M0(2131747431, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(ki6.M0(2131747432, null));
            }
        } else {
            this.N = new u92(context, null, false, this.f);
            if (this.O >= 0) {
                qzc b2 = getMessagesController().b2(Long.valueOf(this.O));
                if (b2 != null) {
                    this.N.setUserAvatar(b2);
                    this.simpleActionBar.setTitle(hx2.m(0, b2.first_name, b2.last_name));
                }
            } else if (this.T != 0) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(-this.O, this.T);
                kt4.p(this.N.getAvatarImageView(), g, false, true, this.f);
                this.simpleActionBar.setTitle(g.title);
            } else {
                tub O0 = getMessagesController().O0(Long.valueOf(-this.O));
                this.N.setChatAvatar(O0);
                this.simpleActionBar.setTitle(O0.title);
            }
            this.simpleActionBar.setSubtitle(ki6.M0(2131747436, null));
            nm.F2(this.N.e);
            this.simpleActionBar.addView(this.N.e, nqh.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        sta B = this.simpleActionBar.B();
        B.c(2, R.drawable.msg_forward, nm.M(54.0f), ki6.M0(2131745015, null));
        B.c(1, R.drawable.msg_delete, nm.M(54.0f), ki6.M0(2131751521, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.d = kf9Var;
        kf9Var.z1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, nqh.c(-1.0f, -1));
        vc vcVar = new vc(this, (byte) 13);
        this.e = vcVar;
        vcVar.C(true);
        this.d.setAdapter(this.e);
        ((qe3) this.d.getItemAnimator()).m = false;
        ((qe3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new tb6());
        this.d.setOnItemClickListener(new k0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new vl6(this, (byte) 25));
        getMediaDataController().D0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().D0.e.size(); i2++) {
            tu9 tu9Var = (tu9) getMediaDataController().D0.e.get(i2);
            ny7 ny7Var = new ny7();
            int i3 = this.J;
            this.J = i3 + 1;
            ny7Var.c = i3;
            ny7Var.a = true;
            ny7Var.d = tu9Var.c;
            TLRPC.Document document3 = tu9Var.a;
            String str = document3.file_name_fixed;
            ny7Var.f = str;
            ny7Var.e = document3;
            ny7Var.f = o0(document3, str);
            ny7Var.g = tu9Var.b;
            ny7 ny7Var2 = this.Q;
            if (ny7Var2 != null && (document = ny7Var2.e) != null && (document2 = tu9Var.a) != null && document.id == document2.id) {
                this.Q = null;
                this.K = ny7Var;
            }
            this.a.add(ny7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        ny7 ny7Var3 = new ny7();
        int i4 = this.J;
        this.J = i4 + 1;
        ny7Var3.c = i4;
        ny7Var3.f = ki6.M0(2131747720, null);
        this.b.add(ny7Var3);
        ny7 ny7Var4 = new ny7();
        int i5 = this.J;
        this.J = i5 + 1;
        ny7Var4.c = i5;
        ny7Var4.f = ki6.M0(2131751522, null);
        ny7Var4.b = true;
        this.b.add(ny7Var4);
        ny7 ny7Var5 = this.Q;
        if (ny7Var5 != null && ny7Var5.e == null && ny7Var5.g.equals("NoSound")) {
            this.Q = null;
            this.K = ny7Var3;
        }
        ny7 ny7Var6 = this.Q;
        if (ny7Var6 != null && ny7Var6.e == null && ny7Var6.g.equals("Default")) {
            this.Q = null;
            this.K = ny7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            ny7 ny7Var7 = new ny7();
            int i6 = this.J;
            this.J = i6 + 1;
            ny7Var7.c = i6;
            ny7Var7.f = string;
            ny7Var7.g = str2;
            ny7 ny7Var8 = this.Q;
            if (ny7Var8 != null && ny7Var8.e == null && ny7Var8.g.equals(str2)) {
                this.Q = null;
                this.K = ny7Var7;
            }
            this.b.add(ny7Var7);
        }
        if (getMediaDataController().D0.f && this.K == null) {
            this.K = ny7Var4;
            this.L = true;
        }
        q0();
        q0();
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == yv7.n5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((ny7) arrayList.get(i3)).d), (ny7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().D0.e.size(); i4++) {
                tu9 tu9Var = (tu9) getMediaDataController().D0.e.get(i4);
                ny7 ny7Var = new ny7();
                ny7 ny7Var2 = (ny7) hashMap.get(Integer.valueOf(tu9Var.c));
                if (ny7Var2 != null) {
                    if (ny7Var2 == this.K) {
                        this.K = ny7Var;
                    }
                    ny7Var.c = ny7Var2.c;
                } else {
                    int i5 = this.J;
                    this.J = i5 + 1;
                    ny7Var.c = i5;
                }
                ny7Var.a = true;
                ny7Var.d = tu9Var.c;
                TLRPC.Document document3 = tu9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    ny7Var.f = name;
                } else {
                    name = new File(tu9Var.b).getName();
                    ny7Var.f = name;
                }
                TLRPC.Document document4 = tu9Var.a;
                ny7Var.e = document4;
                ny7Var.f = o0(document4, name);
                ny7Var.g = tu9Var.b;
                ny7 ny7Var3 = this.Q;
                if (ny7Var3 != null && (document = ny7Var3.e) != null && (document2 = tu9Var.a) != null && document.id == document2.id) {
                    this.Q = null;
                    this.K = ny7Var;
                }
                arrayList.add(ny7Var);
            }
            q0();
            this.e.f();
            if (getMediaDataController().D0.f && this.K == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.Q = null;
                    this.K = (ny7) arrayList2.get(0);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wie getResourceProvider() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(ny7 ny7Var) {
        int i = ny7Var.c;
        SparseArray sparseArray = this.M;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(ny7Var.c);
        } else if (!ny7Var.a) {
            return;
        } else {
            sparseArray.put(ny7Var.c, ny7Var);
        }
        p0();
        vc vcVar = this.e;
        vcVar.m(0, ((py7) vcVar.d).h);
    }

    public final void l0() {
        this.M.clear();
        vc vcVar = this.e;
        vcVar.m(0, ((py7) vcVar.d).h);
        p0();
    }

    @Override // r42
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().p2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(yv7.n5, new Object[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(Context context, View view, int i) {
        py7 py7Var;
        Context context2;
        File file;
        if (i == this.s) {
            py7Var = this;
            context2 = context;
            v22 v22Var = new v22(context2, py7Var, false, false, true, this.f);
            py7Var.R = v22Var;
            v22Var.R0 = true;
            v22Var.E2.setVisibility(8);
            v22Var.y2.setText(ki6.M0(2131752044, null));
            py7Var.R.v0();
            py7Var.R.show();
        } else {
            py7Var = this;
            context2 = context;
        }
        if (view instanceof oy7) {
            oy7 oy7Var = (oy7) view;
            if (py7Var.simpleActionBar.N() || oy7Var.e == null) {
                py7Var.k0(oy7Var.e);
                return;
            }
            Ringtone ringtone = py7Var.S;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                ny7 ny7Var = oy7Var.e;
                if (ny7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    py7Var.S = ringtone2;
                    ringtone2.play();
                } else {
                    String str = ny7Var.g;
                    if (str != null && !ny7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(oy7Var.e.g));
                        ringtone3.setStreamType(4);
                        py7Var.S = ringtone3;
                        ringtone3.play();
                    } else if (ny7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(oy7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            og4 fileLoader = py7Var.getFileLoader();
                            TLRPC.Document document = oy7Var.e.e;
                            fileLoader.getClass();
                            file = og4.L(document);
                        }
                        if (file == null || !file.exists()) {
                            og4 fileLoader2 = py7Var.getFileLoader();
                            TLRPC.Document document2 = oy7Var.e.e;
                            fileLoader2.a0(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            py7Var.S = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            py7Var.Q = null;
            py7Var.K = oy7Var.e;
            py7Var.L = true;
            vc vcVar = py7Var.e;
            vcVar.m(0, ((py7) vcVar.d).h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.R == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = yv7.n5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String V0 = nm.V0(intent.getData());
            if (V0 != null) {
                if (V0.startsWith("content://")) {
                    V0 = MediaController.o(-1L, intent.getData(), "mp3");
                }
                if (this.R.y1.e0(new File(V0))) {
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
                if (this.R.y1.e0(new File(uri2))) {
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
            String p = xx7.p(j, this.T, false);
            str2 = h50.i("sound_document_id_", p);
            str = h50.i("sound_path_", p);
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
                    fn4.g("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        ny7 ny7Var = new ny7();
        this.Q = ny7Var;
        if (j2 != 0) {
            ny7Var.e = new TLRPC.TL_document();
            this.Q.e.id = j2;
        } else {
            ny7Var.g = string;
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
            str = "sound_" + xx7.p(this.O, this.T, false);
            str2 = "sound_path_" + xx7.p(this.O, this.T, false);
            str3 = "sound_document_id_" + xx7.p(this.O, this.T, false);
            edit.putBoolean("sound_enabled_" + xx7.p(this.O, this.T, false), true);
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
                fn4.g("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        ny7 ny7Var = this.K;
        if (ny7Var.a && (document = ny7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.K.f);
            edit.putString(str2, "NoSound");
        } else if (ny7Var.g != null) {
            edit.putString(str, ny7Var.f);
            edit.putString(str2, this.K.g);
            edit.remove(str3);
        } else if (ny7Var.b) {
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
            getNotificationCenter().k(yv7.h0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, yv7.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, yv7.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        wie wieVar = this.f;
        try {
            int u0 = aje.u0(aje.H6, wieVar);
            int u02 = aje.u0(aje.e7, wieVar);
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
            tg4.g(e, true);
        }
    }

    public final void p0() {
        SparseArray sparseArray = this.M;
        int size = sparseArray.size();
        mta mtaVar = this.simpleActionBar;
        if (size <= 0) {
            mtaVar.M();
        } else {
            mtaVar.Z(sparseArray.size(), this.simpleActionBar.N());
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

    @Override // r42
    public final void Z() {
    }

    @Override // r42
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
