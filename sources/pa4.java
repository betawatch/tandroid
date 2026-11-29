// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pa4 extends mh0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pa4(int i, wqb wqbVar, Context context) {
        super(context, wqbVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        ye7 t1 = ye7.t1(aec.t0);
        if (i == 0) {
            arrayList2.add(new na4(R.drawable.msg_stories_order, 20, nd6.M0(2131746636, null), nd6.M0(2131746635, null)));
            arrayList2.add(new na4(R.drawable.msg_stories_stealth, 15, nd6.M0(2131746630, null), nd6.M0(2131746629, null)));
            arrayList2.add(new na4(R.drawable.menu_quality_hd, 25, nd6.M0(2131746634, null), nd6.M0(2131746633, null)));
            arrayList2.add(new na4(R.drawable.msg_stories_views, 16, nd6.M0(2131746628, null), nd6.M0(2131746627, null)));
            arrayList2.add(new na4(R.drawable.msg_stories_timer, 17, nd6.M0(2131746640, null), nd6.M0(2131746639, null)));
            arrayList2.add(new na4(R.drawable.msg_stories_save, 18, nd6.M0(2131746632, null), nd6.M0(2131746631, null)));
            arrayList2.add(new na4(R.drawable.msg_stories_caption, 21, nd6.M0(2131746642, null), nd6.M0(2131746641, null)));
            arrayList2.add(new na4(R.drawable.msg_stories_link, 19, nd6.M0(2131746638, null), nd6.M0(2131746637, null)));
        } else if (i == 1) {
            sparseIntArray = t1.F0;
            arrayList2.add(new na4(R.drawable.menu_premium_location, 29, nd6.M0(2131746750, null), nd6.M0(2131746749, null)));
            arrayList2.add(new na4(R.drawable.menu_premium_clock, 30, nd6.M0(2131746748, null), nd6.M0(2131746747, null)));
            arrayList2.add(new na4(R.drawable.menu_quickreply, 31, nd6.M0(2131746746, null), nd6.M0(2131746745, null)));
            arrayList2.add(new na4(R.drawable.menu_feature_status, 32, nd6.M0(2131746754, null), nd6.M0(2131746753, null)));
            arrayList2.add(new na4(R.drawable.menu_premium_away, 33, nd6.M0(2131746761, null), nd6.M0(2131746760, null)));
            arrayList2.add(new na4(R.drawable.menu_premium_chatbot, 34, nd6.M0(2131746756, null), nd6.M0(2131746755, null)));
            arrayList2.add(new na4(R.drawable.menu_feature_intro, 36, nd6.M0(2131746752, null), nd6.M0(2131746751, null)));
            arrayList2.add(new na4(R.drawable.menu_premium_chatlink, 37, nd6.M0(2131746759, null), nd6.M0(2131746758, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new j01(sparseIntArray, (byte) 4));
            }
            arrayList.add(new na4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new na4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{brb.w0(null, brb.Ck, false), brb.w0(null, brb.Dk, false), brb.w0(null, brb.Ek, false), brb.w0(null, brb.Fk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new na4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new na4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{brb.w0(null, brb.Ck, false), brb.w0(null, brb.Dk, false), brb.w0(null, brb.Ek, false), brb.w0(null, brb.Fk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
