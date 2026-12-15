// default package

import java.io.Serializable;

/* loaded from: classes.dex */
public enum a1e {
    b(Void.class, null),
    c(Integer.class, 0),
    d(Long.class, 0L),
    e(Float.class, Float.valueOf(0.0f)),
    f(Double.class, Double.valueOf(0.0d)),
    h(Boolean.class, Boolean.FALSE),
    n(String.class, ""),
    r(ysd.class, ysd.c),
    s(Integer.class, null),
    w(Object.class, null);

    public final Class a;

    a1e(Class cls, Serializable serializable) {
        this.a = cls;
    }
}
