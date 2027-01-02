// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public interface p63 extends h63 {
    void addTransferListener(m9f m9fVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(v63 v63Var);
}
