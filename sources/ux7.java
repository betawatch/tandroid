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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ux7 extends e implements b52, zu7 {
    public int E;
    public int F;
    public int G;
    public sx7 H;
    public boolean I;
    public final SparseArray J;
    public ca2 K;
    public long L;
    public int M;
    public sx7 N;
    public f32 O;
    public Ringtone P;
    public long Q;
    public int R;
    public int S;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public hf9 d;
    public wy0 e;
    public final iwb f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ux7(Bundle bundle, iwb iwbVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.G = 100;
        this.J = new SparseArray();
        this.M = -1;
        this.Q = 0L;
        this.f = iwbVar;
    }

    public static void f0(View view, int i, int i2) {
        if (view instanceof n43) {
            n43 n43Var = (n43) view;
            for (int i3 = 0; i3 < n43Var.getChildCount(); i3++) {
                View childAt = n43Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof zo2) {
                        zo2 zo2Var = (zo2) imageView.getDrawable();
                        Drawable drawable = zo2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = zo2Var.b;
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
        return (!TextUtils.isEmpty(str) || document == null) ? str : kh6.a0("SoundNameEmpty", null, 2131744942, kh6.u(document.date, true));
    }

    @Override // b52
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void c0(sx7 sx7Var) {
        int i = sx7Var.c;
        SparseArray sparseArray = this.J;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(sx7Var.c);
        } else if (!sx7Var.a) {
            return;
        } else {
            sparseArray.put(sx7Var.c, sx7Var);
        }
        h0();
        wy0 wy0Var = this.e;
        wy0Var.m(0, ((ux7) wy0Var.d).h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx7(this, context));
        if (this.L == 0) {
            int i = this.M;
            if (i == 1) {
                this.simpleActionBar.setTitle(kh6.M0(2131747534, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(kh6.M0(2131747535, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(kh6.M0(2131747536, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(kh6.M0(2131747532, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(kh6.M0(2131747533, null));
            }
        } else {
            this.K = new ca2(context, null, false, this.f);
            if (this.L >= 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
                if (X1 != null) {
                    this.K.setUserAvatar(X1);
                    this.simpleActionBar.setTitle(sx2.m(0, X1.first_name, X1.last_name));
                }
            } else if (this.Q != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(-this.L, this.Q);
                bs4.q(this.K.getAvatarImageView(), f, false, true, this.f);
                this.simpleActionBar.setTitle(f.title);
            } else {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L));
                this.K.setChatAvatar(M0);
                this.simpleActionBar.setTitle(M0.title);
            }
            this.simpleActionBar.setSubtitle(kh6.M0(2131747537, null));
            bm.E2(this.K.e);
            this.simpleActionBar.addView(this.K.e, k1f.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        dua A = this.simpleActionBar.A();
        A.c(2, R.drawable.msg_forward, bm.M(54.0f), kh6.M0(2131745123, null));
        A.c(1, R.drawable.msg_delete, bm.M(54.0f), kh6.M0(2131751556, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hf9 hf9Var = new hf9(context, null);
        this.d = hf9Var;
        hf9Var.y1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, k1f.c(-1.0f, -1));
        wy0 wy0Var = new wy0(this, (byte) 6);
        this.e = wy0Var;
        wy0Var.C(true);
        this.d.setAdapter(this.e);
        ((je3) this.d.getItemAnimator()).m = false;
        ((je3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new ra6());
        this.d.setOnItemClickListener(new l0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new dp6(this, (byte) 22));
        getMediaDataController().A0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().A0.e.size(); i2++) {
            su9 su9Var = (su9) getMediaDataController().A0.e.get(i2);
            sx7 sx7Var = new sx7();
            int i3 = this.G;
            this.G = i3 + 1;
            sx7Var.c = i3;
            sx7Var.a = true;
            sx7Var.d = su9Var.c;
            TLRPC.Document document3 = su9Var.a;
            String str = document3.file_name_fixed;
            sx7Var.f = str;
            sx7Var.e = document3;
            sx7Var.f = g0(document3, str);
            sx7Var.g = su9Var.b;
            sx7 sx7Var2 = this.N;
            if (sx7Var2 != null && (document = sx7Var2.e) != null && (document2 = su9Var.a) != null && document.id == document2.id) {
                this.N = null;
                this.H = sx7Var;
            }
            this.a.add(sx7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        sx7 sx7Var3 = new sx7();
        int i4 = this.G;
        this.G = i4 + 1;
        sx7Var3.c = i4;
        sx7Var3.f = kh6.M0(2131747821, null);
        this.b.add(sx7Var3);
        sx7 sx7Var4 = new sx7();
        int i5 = this.G;
        this.G = i5 + 1;
        sx7Var4.c = i5;
        sx7Var4.f = kh6.M0(2131751557, null);
        sx7Var4.b = true;
        this.b.add(sx7Var4);
        sx7 sx7Var5 = this.N;
        if (sx7Var5 != null && sx7Var5.e == null && sx7Var5.g.equals("NoSound")) {
            this.N = null;
            this.H = sx7Var3;
        }
        sx7 sx7Var6 = this.N;
        if (sx7Var6 != null && sx7Var6.e == null && sx7Var6.g.equals("Default")) {
            this.N = null;
            this.H = sx7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            sx7 sx7Var7 = new sx7();
            int i6 = this.G;
            this.G = i6 + 1;
            sx7Var7.c = i6;
            sx7Var7.f = string;
            sx7Var7.g = str2;
            sx7 sx7Var8 = this.N;
            if (sx7Var8 != null && sx7Var8.e == null && sx7Var8.g.equals(str2)) {
                this.N = null;
                this.H = sx7Var7;
            }
            this.b.add(sx7Var7);
        }
        if (getMediaDataController().A0.f && this.H == null) {
            this.H = sx7Var4;
            this.I = true;
        }
        i0();
        i0();
        return this.fragmentView;
    }

    public final void d0() {
        this.J.clear();
        wy0 wy0Var = this.e;
        wy0Var.m(0, ((ux7) wy0Var.d).h);
        h0();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == dv7.j5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((sx7) arrayList.get(i3)).d), (sx7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().A0.e.size(); i4++) {
                su9 su9Var = (su9) getMediaDataController().A0.e.get(i4);
                sx7 sx7Var = new sx7();
                sx7 sx7Var2 = (sx7) hashMap.get(Integer.valueOf(su9Var.c));
                if (sx7Var2 != null) {
                    if (sx7Var2 == this.H) {
                        this.H = sx7Var;
                    }
                    sx7Var.c = sx7Var2.c;
                } else {
                    int i5 = this.G;
                    this.G = i5 + 1;
                    sx7Var.c = i5;
                }
                sx7Var.a = true;
                sx7Var.d = su9Var.c;
                TLRPC.Document document3 = su9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    sx7Var.f = name;
                } else {
                    name = new File(su9Var.b).getName();
                    sx7Var.f = name;
                }
                TLRPC.Document document4 = su9Var.a;
                sx7Var.e = document4;
                sx7Var.f = g0(document4, name);
                sx7Var.g = su9Var.b;
                sx7 sx7Var3 = this.N;
                if (sx7Var3 != null && (document = sx7Var3.e) != null && (document2 = su9Var.a) != null && document.id == document2.id) {
                    this.N = null;
                    this.H = sx7Var;
                }
                arrayList.add(sx7Var);
            }
            i0();
            this.e.f();
            if (getMediaDataController().A0.f && this.H == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.N = null;
                    this.H = (sx7) arrayList2.get(0);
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
        ux7 ux7Var;
        Context context2;
        File file;
        if (i == this.s) {
            ux7Var = this;
            context2 = context;
            f32 f32Var = new f32(context2, ux7Var, false, false, true, this.f);
            ux7Var.O = f32Var;
            f32Var.O0 = true;
            f32Var.B2.setVisibility(8);
            f32Var.v2.setText(kh6.M0(2131752079, null));
            ux7Var.O.v0();
            ux7Var.O.show();
        } else {
            ux7Var = this;
            context2 = context;
        }
        if (view instanceof tx7) {
            tx7 tx7Var = (tx7) view;
            if (ux7Var.simpleActionBar.M() || tx7Var.e == null) {
                ux7Var.c0(tx7Var.e);
                return;
            }
            Ringtone ringtone = ux7Var.P;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                sx7 sx7Var = tx7Var.e;
                if (sx7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    ux7Var.P = ringtone2;
                    ringtone2.play();
                } else {
                    String str = sx7Var.g;
                    if (str != null && !sx7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(tx7Var.e.g));
                        ringtone3.setStreamType(4);
                        ux7Var.P = ringtone3;
                        ringtone3.play();
                    } else if (sx7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(tx7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            hf4 fileLoader = ux7Var.getFileLoader();
                            TLRPC.Document document = tx7Var.e.e;
                            fileLoader.getClass();
                            file = hf4.K(document);
                        }
                        if (file == null || !file.exists()) {
                            hf4 fileLoader2 = ux7Var.getFileLoader();
                            TLRPC.Document document2 = tx7Var.e.e;
                            fileLoader2.Z(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            ux7Var.P = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
            ux7Var.N = null;
            ux7Var.H = tx7Var.e;
            ux7Var.I = true;
            wy0 wy0Var = ux7Var.e;
            wy0Var.m(0, ((ux7) wy0Var.d).h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final iwb getResourceProvider() {
        return this.f;
    }

    public final void h0() {
        SparseArray sparseArray = this.J;
        int size = sparseArray.size();
        xta xtaVar = this.simpleActionBar;
        if (size <= 0) {
            xtaVar.L();
        } else {
            xtaVar.Z(sparseArray.size(), this.simpleActionBar.M());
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

    @Override // b52
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().o2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(dv7.j5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.O == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = dv7.j5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String U0 = bm.U0(intent.getData());
            if (U0 != null) {
                if (U0.startsWith("content://")) {
                    U0 = MediaController.q(-1L, intent.getData(), "mp3");
                }
                if (this.O.v1.d0(new File(U0))) {
                    getMediaDataController().o2(U0);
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
            String p = cx7.p(j, this.Q, false);
            str2 = k10.i("sound_document_id_", p);
            str = k10.i("sound_path_", p);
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
                    ul4.j("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        sx7 sx7Var = new sx7();
        this.N = sx7Var;
        if (j2 != 0) {
            sx7Var.e = new TLRPC.TL_document();
            this.N.e.id = j2;
        } else {
            sx7Var.g = string;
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
            str = "sound_" + cx7.p(this.L, this.Q, false);
            str2 = "sound_path_" + cx7.p(this.L, this.Q, false);
            str3 = "sound_document_id_" + cx7.p(this.L, this.Q, false);
            edit.putBoolean("sound_enabled_" + cx7.p(this.L, this.Q, false), true);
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
                ul4.j("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        sx7 sx7Var = this.H;
        if (sx7Var.a && (document = sx7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.H.f);
            edit.putString(str2, "NoSound");
        } else if (sx7Var.g != null) {
            edit.putString(str, sx7Var.f);
            edit.putString(str2, this.H.g);
            edit.remove(str3);
        } else if (sx7Var.b) {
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
            getNotificationCenter().k(dv7.h0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, dv7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, dv7.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        iwb iwbVar = this.f;
        try {
            int w0 = nwb.w0(nwb.N6, iwbVar);
            int w02 = nwb.w0(nwb.k7, iwbVar);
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
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // b52
    public final void T() {
    }

    @Override // b52
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
