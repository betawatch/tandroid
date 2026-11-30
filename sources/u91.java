// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class u91 implements hz5, Serializable {
    public static final Object NO_RECEIVER = t91.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient hz5 reflected;
    private final String signature;

    public u91(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // hz5
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // hz5
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public hz5 compute() {
        hz5 hz5Var = this.reflected;
        if (hz5Var != null) {
            return hz5Var;
        }
        hz5 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public hz5 computeReflected() {
        hc9.a.getClass();
        return this;
    }

    @Override // gz5
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public iz5 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return hc9.a(cls);
        }
        hc9.a.getClass();
        return new sx7(cls);
    }

    @Override // hz5
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract hz5 getReflected();

    @Override // hz5
    public mz5 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // hz5
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // hz5
    public nz5 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // hz5
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // hz5
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // hz5
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
