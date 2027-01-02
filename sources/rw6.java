// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rw6 extends d89 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ sw6 r;

    public rw6(sw6 sw6Var) {
        this.r = sw6Var;
        Context context = sw6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = z3i.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = z3i.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = z3i.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = z3i.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        sw6 sw6Var = this.r;
        arrayList.add(new pw6(sw6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = sw6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new pw6((qx6) obj));
        }
        f();
    }

    @Override // d89
    public final int b() {
        return this.c.size();
    }

    @Override // d89
    public final int d(int i) {
        return ((pw6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        pw6 pw6Var = (pw6) this.c.get(i);
        if (d == 1) {
            ((ow6) z89Var).v.setText(pw6Var.a.toString());
            return;
        }
        byte b = 2;
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        qw6 qw6Var = (qw6) z89Var;
        qx6 qx6Var = (qx6) pw6Var.a;
        View view = qw6Var.v;
        view.setVisibility(0);
        qw6Var.x.setVisibility(4);
        view.setOnClickListener(new yc3(qw6Var, qx6Var, b));
        qw6Var.y.setText(qx6Var.d);
        ImageView imageView = qw6Var.w;
        rw6 rw6Var = qw6Var.z;
        Uri uri = qx6Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(rw6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = qx6Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? qx6Var.e() ? rw6Var.n : rw6Var.e : rw6Var.h : rw6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new qw6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            fce.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        ow6 ow6Var = new ow6(inflate);
        ow6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return ow6Var;
    }
}
