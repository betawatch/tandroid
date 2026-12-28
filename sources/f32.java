// default package

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f32 extends j22 implements uv7, kc4 {
    public int A0;
    public boolean B0;
    public final fo0 M;
    public final FrameLayout N;
    public final n22 O;
    public final xa P;
    public final t22 Q;
    public final cn3 R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public ArrayList W;
    public final HashSet a0;
    public final bj7 b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public c32 f0;
    public xa7 g0;
    public final boolean h0;
    public final byte i0;
    public final byte j0;
    public final w22 k0;
    public int l0;
    public int m0;
    public String n0;
    public boolean o0;
    public final w22 p0;
    public int q0;
    public boolean r0;
    public int s0;
    public String t0;
    public final w22 u0;
    public boolean v0;
    public qzc w0;
    public boolean x0;
    public boolean y0;
    public String z0;

    /* JADX WARN: Type inference failed for: r0v7, types: [w22] */
    /* JADX WARN: Type inference failed for: r3v1, types: [w22] */
    /* JADX WARN: Type inference failed for: r3v2, types: [w22] */
    public f32(v22 v22Var, wie wieVar, Context context) {
        super(v22Var, wieVar, context);
        ViewGroup viewGroup;
        this.M = new fo0(0, this, h63.h, 380L, false);
        this.T = -1;
        this.W = new ArrayList();
        this.a0 = new HashSet();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        final byte b = 1;
        this.h0 = true;
        final byte b2 = 2;
        this.i0 = (byte) 2;
        final byte b3 = 3;
        this.j0 = (byte) 3;
        final byte b4 = 0;
        this.k0 = new Runnable(this) { // from class: w22
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b4) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        f32 f32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    mu6 mu6Var = new mu6();
                                    query.getInt(0);
                                    mu6Var.a = query.getString(1);
                                    mu6Var.b = query.getString(2);
                                    mu6Var.d = query.getString(3);
                                    mu6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(mu6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new tic();
                                    tic ticVar = new tic();
                                    tL_message.from_id = ticVar;
                                    cic cicVar = tL_message.peer_id;
                                    long e = b6f.h(f32Var.d.Q2).e();
                                    ticVar.user_id = e;
                                    cicVar.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = mu6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = og4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = mu6Var.c;
                                    tL_documentAttributeAudio.title = mu6Var.b;
                                    tL_documentAttributeAudio.performer = mu6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    mu6Var.e = new xa7(f32Var.d.Q2, tL_message, false, true);
                                    h20 a = h20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = nm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            mu6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            mu6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(mu6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                        nm.h3(new az1(f32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        f32 f32Var2 = this.b;
                        f32Var2.d0();
                        f32Var2.Q.invalidate();
                        f32Var2.d.q1(f32Var2, 0);
                        return;
                }
            }
        };
        this.m0 = -1;
        this.p0 = new Runnable(this) { // from class: w22
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b2) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        f32 f32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    mu6 mu6Var = new mu6();
                                    query.getInt(0);
                                    mu6Var.a = query.getString(1);
                                    mu6Var.b = query.getString(2);
                                    mu6Var.d = query.getString(3);
                                    mu6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(mu6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new tic();
                                    tic ticVar = new tic();
                                    tL_message.from_id = ticVar;
                                    cic cicVar = tL_message.peer_id;
                                    long e = b6f.h(f32Var.d.Q2).e();
                                    ticVar.user_id = e;
                                    cicVar.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = mu6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = og4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = mu6Var.c;
                                    tL_documentAttributeAudio.title = mu6Var.b;
                                    tL_documentAttributeAudio.performer = mu6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    mu6Var.e = new xa7(f32Var.d.Q2, tL_message, false, true);
                                    h20 a = h20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = nm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            mu6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            mu6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(mu6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                        nm.h3(new az1(f32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        f32 f32Var2 = this.b;
                        f32Var2.d0();
                        f32Var2.Q.invalidate();
                        f32Var2.d.q1(f32Var2, 0);
                        return;
                }
            }
        };
        this.s0 = -1;
        this.u0 = new Runnable(this) { // from class: w22
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b3) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        f32 f32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    mu6 mu6Var = new mu6();
                                    query.getInt(0);
                                    mu6Var.a = query.getString(1);
                                    mu6Var.b = query.getString(2);
                                    mu6Var.d = query.getString(3);
                                    mu6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(mu6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new tic();
                                    tic ticVar = new tic();
                                    tL_message.from_id = ticVar;
                                    cic cicVar = tL_message.peer_id;
                                    long e = b6f.h(f32Var.d.Q2).e();
                                    ticVar.user_id = e;
                                    cicVar.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = mu6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = og4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = mu6Var.c;
                                    tL_documentAttributeAudio.title = mu6Var.b;
                                    tL_documentAttributeAudio.performer = mu6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    mu6Var.e = new xa7(f32Var.d.Q2, tL_message, false, true);
                                    h20 a = h20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = nm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            mu6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            mu6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(mu6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                        nm.h3(new az1(f32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        f32 f32Var2 = this.b;
                        f32Var2.d0();
                        f32Var2.Q.invalidate();
                        f32Var2.d.q1(f32Var2, 0);
                        return;
                }
            }
        };
        this.A0 = -1000000000;
        yv7.f(this.d.Q2).b(this, yv7.h2);
        yv7.f(this.d.Q2).b(this, yv7.j2);
        yv7.f(this.d.Q2).b(this, yv7.i2);
        yv7.f(this.d.Q2).b(this, yv7.a4);
        this.V = true;
        Utilities.e.b(new Runnable(this) { // from class: w22
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        f32 f32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    mu6 mu6Var = new mu6();
                                    query.getInt(0);
                                    mu6Var.a = query.getString(1);
                                    mu6Var.b = query.getString(2);
                                    mu6Var.d = query.getString(3);
                                    mu6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(mu6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new tic();
                                    tic ticVar = new tic();
                                    tL_message.from_id = ticVar;
                                    cic cicVar = tL_message.peer_id;
                                    long e = b6f.h(f32Var.d.Q2).e();
                                    ticVar.user_id = e;
                                    cicVar.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = mu6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = og4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = mu6Var.c;
                                    tL_documentAttributeAudio.title = mu6Var.b;
                                    tL_documentAttributeAudio.performer = mu6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    mu6Var.e = new xa7(f32Var.d.Q2, tL_message, false, true);
                                    h20 a = h20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = nm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            mu6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            mu6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(mu6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                        nm.h3(new az1(f32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        f32 f32Var2 = this.b;
                        f32Var2.d0();
                        f32Var2.Q.invalidate();
                        f32Var2.d.q1(f32Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        n22 n22Var = new n22(this.d, wieVar, context);
        this.O = n22Var;
        t22 t22Var = new t22(context, this.d, new z22(this));
        this.Q = t22Var;
        n22Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        n22Var.r.addTextChangedListener(new u(this, (byte) 9));
        n22Var.r.setHint(ki6.M0(2131745302, null));
        frameLayout.addView(t22Var, nqh.g());
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(n22Var, d);
        cn3 cn3Var = new cn3(context);
        this.R = cn3Var;
        cn3Var.setPadding(nm.M(11.0f), nm.M(21.0f), nm.M(11.0f), nm.M(21.0f));
        final byte b5 = 4;
        cn3Var.setOnAnimatedHeightChangedListener(new Runnable(this) { // from class: w22
            public final /* synthetic */ f32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b5) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        f32 f32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    mu6 mu6Var = new mu6();
                                    query.getInt(0);
                                    mu6Var.a = query.getString(1);
                                    mu6Var.b = query.getString(2);
                                    mu6Var.d = query.getString(3);
                                    mu6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(mu6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new tic();
                                    tic ticVar = new tic();
                                    tL_message.from_id = ticVar;
                                    cic cicVar = tL_message.peer_id;
                                    long e = b6f.h(f32Var.d.Q2).e();
                                    ticVar.user_id = e;
                                    cicVar.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = mu6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = og4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = mu6Var.c;
                                    tL_documentAttributeAudio.title = mu6Var.b;
                                    tL_documentAttributeAudio.performer = mu6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    mu6Var.e = new xa7(f32Var.d.Q2, tL_message, false, true);
                                    h20 a = h20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = nm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            mu6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            mu6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(mu6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                        nm.h3(new az1(f32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        f32 f32Var2 = this.b;
                        f32Var2.d0();
                        f32Var2.Q.invalidate();
                        f32Var2.d.q1(f32Var2, 0);
                        return;
                }
            }
        });
        if (v22Var.n1 != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            cn3Var.addView(frameLayout2);
            cn3Var.j(frameLayout2, true, false);
            FragmentContextView b32Var = new b32(this, context, v22Var.n1, frameLayout, wieVar, frameLayout2);
            viewGroup = frameLayout;
            frameLayout2.addView(b32Var);
            cn3Var.setCallFragmentContextView(b32Var);
        } else {
            viewGroup = frameLayout;
        }
        FrameLayout.LayoutParams d2 = nqh.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = g59.v(27.0f, this.d.W.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        viewGroup.addView(cn3Var, d2);
        xa xaVar = new xa(this, context, v22Var.Q2, new d(this, (byte) 27), new z22(this), new z22(this), wieVar);
        this.P = xaVar;
        xaVar.j3.r = false;
        xaVar.z1();
        setBlur3Capture(xaVar);
        this.r = true;
        this.n = true;
        xaVar.setClipToPadding(false);
        xaVar.setHorizontalScrollBarEnabled(false);
        xaVar.setVerticalScrollBarEnabled(false);
        addView(xaVar, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        cke.l(xaVar, 21, aje.u5, wieVar);
        xaVar.setOnScrollListener(new x(this, (byte) 18));
        addView(viewGroup, nqh.e(-1, yv7.d3, 51));
        xaVar.j3.O(false);
        d0();
        int i = this.d.Q2;
        this.b0 = new bj7(i, b6f.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        v22 v22Var = this.d;
        if (v22Var.K1 == this || v22Var.L1 == this) {
            v22Var.M = z;
        }
    }

    @Override // j22
    public final void B() {
        this.a0.clear();
    }

    @Override // j22
    public final void C() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().k(true, true);
        }
        this.g0 = null;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            this.Q.setFadeAlpha(f);
        }
    }

    @Override // j22
    public final void M(int i, int i2) {
        this.l0 = i2;
        d0();
    }

    @Override // j22
    public final void T(j22 j22Var) {
        f0();
        this.b0.b();
        xa xaVar = this.P;
        xaVar.i3.g1(0, 0);
        xaVar.j3.O(false);
    }

    @Override // j22
    public final void V() {
        this.P.E0(0);
    }

    @Override // j22
    public final boolean W(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.a0;
        if (hashSet.size() == 0 || this.f0 == null || this.U) {
            return false;
        }
        this.U = true;
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((mu6) it.next()).e);
        }
        v22 v22Var = this.d;
        return qk.Y(v22Var.Q2, v22Var.k0(), v22Var.f0() + arrayList.size(), new d8f() { // from class: a32
            @Override // d8f
            public final void a(Object obj) {
                f32 f32Var = f32.this;
                c32 c32Var = f32Var.f0;
                v22 v22Var2 = f32Var.d;
                c32Var.d(arrayList, v22Var2.j0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                v22Var2.V(true);
            }
        }, 0L);
    }

    @Override // j22
    public final boolean Z() {
        return false;
    }

    public final void d0() {
        int i;
        v22 v22Var = this.d;
        if (v22Var.B2.J() > nm.M(20.0f)) {
            i = nm.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = v22Var.l();
            int i2 = this.l0;
            i = l ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            setAllowNestedScrollIfShown(true);
        }
        this.P.setPadding(0, (int) (this.R.c(0.0f) + nm.M(56.0f) + i + v22Var.W.c), 0, this.f);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.i2;
        int i4 = yv7.j2;
        xa xaVar = this.P;
        int i5 = yv7.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == yv7.a4 && objArr[0] == this.b0 && xaVar != null) {
                xaVar.j3.O(true);
                return;
            }
            return;
        }
        if (i == i5 || i == i3) {
            int childCount = xaVar.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = xaVar.getChildAt(i6);
                if (childAt instanceof dna) {
                    dna dnaVar = (dna) childAt;
                    if (dnaVar.getMessage() != null) {
                        dnaVar.g(false, true);
                    }
                }
            }
            return;
        }
        if (i == i4 && ((xa7) objArr[0]).T == 0) {
            int childCount2 = xaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = xaVar.getChildAt(i7);
                if (childAt2 instanceof dna) {
                    dna dnaVar2 = (dna) childAt2;
                    if (dnaVar2.getMessage() != null) {
                        dnaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void e0(d3f d3fVar, View view) {
        if (d3fVar != null) {
            int i = d3fVar.d;
            if (i == this.j0) {
                this.b0.b();
                return;
            } else if (i == this.h0) {
                f0();
                return;
            } else if (i == this.i0) {
                g0();
                return;
            }
        }
        if (view instanceof dna) {
            dna dnaVar = (dna) view;
            mu6 mu6Var = (mu6) dnaVar.getTag();
            v22 v22Var = this.d;
            v22Var.getClass();
            int i2 = 1;
            if (v22Var.L0) {
                this.U = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(mu6Var.e);
                this.f0.d(arrayList, v22Var.j0().getText(), false, 0, 0, 0L, false, 0L);
            } else {
                HashSet hashSet = this.a0;
                if (hashSet.contains(mu6Var)) {
                    hashSet.remove(mu6Var);
                    d3fVar.e = false;
                    dnaVar.e(false, true);
                    i2 = 2;
                } else {
                    if (this.T >= 0) {
                        int size = hashSet.size();
                        int i3 = this.T;
                        if (size >= i3) {
                            String a0 = ki6.a0(null, null, 2131747016, ki6.G(i3, "Files", new Object[0]));
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                            String M0 = ki6.M0(R.string.AppName, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = a0;
                            h50.v(null, 2131747396, alertDialog$Builder, null);
                            return;
                        }
                    }
                    d3fVar.e = true;
                    hashSet.add(mu6Var);
                    dnaVar.e(true, true);
                }
            }
            v22Var.m1(i2);
        }
    }

    public final void f0() {
        nm.r(this.p0);
        String str = this.S;
        byte b = 0;
        if (str != null && str.length() > 0 && this.S.length() < 3) {
            if (this.o0) {
                this.o0 = false;
                h0();
                return;
            }
            return;
        }
        boolean equals = TextUtils.equals(this.n0, this.S);
        ArrayList arrayList = this.d0;
        if (!equals) {
            arrayList.clear();
            this.q0 = 0;
            this.r0 = false;
        }
        if (!arrayList.isEmpty() && !this.r0) {
            if (this.o0) {
                this.o0 = false;
                h0();
                return;
            }
            return;
        }
        int i = this.d.Q2;
        gj7 w1 = gj7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.m0;
        byte b2 = 1;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.m0 = -1;
        }
        q2e q2eVar = new q2e();
        q2eVar.filter = new egc();
        String str2 = this.S;
        this.n0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        q2eVar.q = str2;
        q2eVar.limit = arrayList.isEmpty() ? 3 : 15;
        if (arrayList.size() > 0) {
            xa7 xa7Var = ((mu6) h50.g(1, arrayList)).e;
            q2eVar.offset_id = xa7Var.j1();
            q2eVar.offset_rate = this.q0;
            q2eVar.offset_peer = w1.n1(xa7.G1(xa7Var.k.peer_id));
        } else {
            q2eVar.offset_rate = 0;
            q2eVar.offset_id = 0;
            q2eVar.offset_peer = new x5c();
        }
        this.m0 = connectionsManager.sendRequestTyped(q2eVar, new lc(b), new y22(this, w1, i, b2));
        h0();
    }

    public final void g0() {
        String str;
        nm.r(this.u0);
        byte b = 0;
        if (TextUtils.isEmpty(this.S) || this.S.length() < 3) {
            if (this.B0) {
                this.B0 = false;
                h0();
                return;
            }
            return;
        }
        if (!TextUtils.equals(this.t0, this.S)) {
            this.e0.clear();
            this.v0 = false;
        }
        int i = this.d.Q2;
        gj7 w1 = gj7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.s0;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.s0 = -1;
        }
        String str2 = (String) w1.r4.W.g;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        qzc qzcVar = this.w0;
        if (qzcVar == null) {
            TLObject g2 = w1.g2(str2);
            qzcVar = g2 instanceof qzc ? (qzc) g2 : null;
            this.w0 = qzcVar;
        }
        if (qzcVar == null) {
            if (this.x0 || this.y0) {
                return;
            }
            this.x0 = true;
            w1.e2().a(str2, null, new av1(this, w1, (byte) 6));
            return;
        }
        qzc f = b6f.h(i).f();
        wyd wydVar = new wyd();
        wydVar.bot = w1.u1(this.w0);
        wydVar.peer = gj7.q1(f);
        if (this.e0.isEmpty() || (str = this.z0) == null) {
            str = "";
        }
        wydVar.offset = str;
        String str3 = this.S;
        String str4 = str3 != null ? str3 : "";
        this.t0 = str4;
        wydVar.query = str4;
        this.s0 = connectionsManager.sendRequestTyped(wydVar, new lc(b), new y22(this, w1, i, b));
        h0();
    }

    @Override // j22
    public int getCurrentItemTop() {
        xa xaVar = this.P;
        if (xaVar.getChildCount() > 0) {
            boolean z = false;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < xaVar.getChildCount(); i2++) {
                View childAt = xaVar.getChildAt(i2);
                int U = RecyclerView.U(childAt);
                if (U == 0) {
                    z = true;
                }
                if (U >= 0 && childAt.getTop() < i) {
                    i = childAt.getTop();
                }
            }
            if (i != Integer.MAX_VALUE) {
                int M = (((i - nm.M(56.0f)) - ((int) this.R.c(0.0f))) - this.d.W.c) - nm.M(8.0f);
                int i3 = (M <= 0 || !z) ? 0 : M;
                fo0 fo0Var = this.M;
                if (M < 0 || !z) {
                    fo0Var.a(true, true);
                    M = i3;
                } else {
                    fo0Var.a(false, true);
                }
                this.N.setTranslationY(M);
                return nm.M(12.0f) + M;
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // j22
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
    }

    @Override // j22
    public int getListTopPadding() {
        return (this.P.getPaddingTop() - nm.M(56.0f)) - ((int) this.R.c(0.0f));
    }

    public ArrayList<xa7> getSelected() {
        ArrayList<xa7> arrayList = new ArrayList<>();
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            arrayList.add(((mu6) it.next()).e);
        }
        return arrayList;
    }

    @Override // j22
    public int getSelectedItemsCount() {
        return this.a0.size();
    }

    @Override // j22
    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        int i = aje.u5;
        xa xaVar = this.P;
        arrayList.add(new eke(xaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(xaVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.c6));
        arrayList.add(new eke(xaVar, 0, new Class[]{View.class}, aje.h0, (Drawable[]) null, (dke) null, aje.X6));
        arrayList.add(new eke(xaVar, TLObject.FLAG_13, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.c7));
        arrayList.add(new eke(xaVar, TLObject.FLAG_14, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.e7));
        arrayList.add(new eke(xaVar, 4, new Class[]{dna.class}, aje.Z2, (Drawable[]) null, (dke) null, aje.A6));
        arrayList.add(new eke(xaVar, 4, new Class[]{dna.class}, aje.a3, (Drawable[]) null, (dke) null, aje.t6));
        return arrayList;
    }

    public final void h0() {
        w22 w22Var = this.k0;
        nm.r(w22Var);
        nm.h3(w22Var);
    }

    @Override // j22
    public final boolean s() {
        return this.O.h();
    }

    public void setDelegate(c32 c32Var) {
        this.f0 = c32Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.T = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(kn0 kn0Var) {
        wie wieVar = this.c;
        n22 n22Var = this.O;
        if (n22Var != null) {
            n22Var.setupBlurredBackground(kn0Var.c(n22Var, ksg.o(wieVar), false));
        }
        cn3 cn3Var = this.R;
        if (cn3Var != null) {
            in0 c = kn0Var.c(cn3Var, ksg.o(wieVar), false);
            c.s(nm.M(24.0f));
            c.r(nm.M(7.0f));
            cn3Var.setBlurredBackground(c);
        }
    }

    @Override // j22
    public final void w() {
        C();
        v22 v22Var = this.d;
        yv7.f(v22Var.Q2).n(this, yv7.h2);
        int i = v22Var.Q2;
        yv7.f(i).n(this, yv7.j2);
        yv7.f(i).n(this, yv7.i2);
        yv7.f(i).n(this, yv7.a4);
    }

    @Override // j22
    public final boolean x() {
        if (this.g0 == null || !MediaController.x().H(this.g0)) {
            return false;
        }
        MediaController.x().k(true, true);
        return false;
    }

    @Override // j22
    public final void u() {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
