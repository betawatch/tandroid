// default package

import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class cx8 {
    public final int a;
    public final ImageReceiver b;
    public int c;
    public boolean d;
    public float e;
    public final un f;
    public final un g;
    public final un h;
    public float i;
    public float j;
    public float k;
    public final boolean l;
    public final RectF m;
    public final RectF n;

    public cx8(ProfileStoriesView profileStoriesView, i0d i0dVar) {
        ArrayList<qnc> arrayList;
        md0 md0Var = new md0((ave) null);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        this.c = 0;
        this.d = false;
        this.e = 1.0f;
        q33 q33Var = q33.h;
        this.f = new un(420L, profileStoriesView, q33Var);
        this.g = new un(420L, profileStoriesView, q33Var);
        this.h = new un(420L, profileStoriesView, q33Var);
        this.m = new RectF();
        this.n = new RectF();
        this.a = i0dVar.id;
        imageReceiver.o0(pm.M(200.0f));
        imageReceiver.n0(profileStoriesView);
        this.l = kdi.a(i0dVar) instanceof hfc;
        if (profileStoriesView.y) {
            imageReceiver.H();
        }
        k45[] k45VarArr = c4b.a;
        if (kdi.a(i0dVar) instanceof hfc) {
            TLObject f2 = rd7.w1(imageReceiver.d).f2(i0dVar.dialogId);
            md0Var.n(f2);
            imageReceiver.S(f2, md0Var, null);
        } else {
            if (kdi.a(i0dVar) != null && kdi.a(i0dVar).document != null) {
                imageReceiver.X(vo5.c(sc4.y(kdi.a(i0dVar).document.thumbs, pm.M(25.0f), false, null, true), kdi.a(i0dVar).document), "25_25", null, null, uo5.i(kdi.a(i0dVar).document.thumbs), 0L, null, i0dVar, 0);
                return;
            }
            TLRPC.Photo photo = kdi.a(i0dVar) != null ? kdi.a(i0dVar).photo : null;
            if (photo == null || (arrayList = photo.sizes) == null) {
                imageReceiver.f();
            } else {
                imageReceiver.W(null, null, vo5.h(sc4.y(arrayList, pm.M(25.0f), false, null, true), photo), "25_25", null, null, uo5.i(photo.sizes), 0L, null, i0dVar, 0);
            }
        }
    }
}
